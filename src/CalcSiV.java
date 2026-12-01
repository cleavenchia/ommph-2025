import java.util.*;

import com.comsol.model.*;

public class CalcSiV {
    // 20250425: port over from testStrainRot

    public static String[][][] prepStrainTensorExprs() {
        // get strain tensors in respective sectors

        // from Plot
        // String[][] vars = new String[48][3];
        String[][][] vars = new String[8][6][3];
        // String[][] exprs = new String[8][6];
        String[] ecomps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};

        // counter
        // int cnt = 0;
        for (int si=0; si<8; si++) {
            // get X_Y_Z_ labels
            String sec = SymOps.secLblLUT()[si];

            for (int vi=0; vi<6; vi++) {
                // compt.geX_Y_Z_(solid.eIJ)
                SymbExp exprge = new SymbExp("solid."+ecomps[vi]).brac("compt.ge"+sec);

                // prefactor
                // SymbExp prefac = new SymbExp(SymOps.eVoSecPre(ecomps)[si][vi]);
                SymbExp prefac = new SymbExp(SymOps.eVoSecPre(vi+1)[si]);
                SymbExp exprpge = prefac.times(exprge);
                
                // exprs[si][vi] = exprpge.getString();

                // var name
                int vo = vi + 1;
                vars[si][vi][0] = "e" + vo + sec;
                vars[si][vi][1] = exprpge.getString();
                vars[si][vi][2] = ecomps[vi] + ", simulation frame, sector " + sec;
                // System.out.println("" + si + " " + vi + " " + Arrays.toString(vars[si][vi]));
                // cnt += 1;
            }

        }


        // String[][] vars = {{}};

        return vars;
    }

    public static String[][] prepRotZExprs() {
        String[][] vars = { {"cr", "cos(rxtal)", "Rotation about z-axis - cos(rxtal)"},
                            {"sr", "sin(rxtal)", "Rotation about z-axis - sin(rxtal)"}};
        return vars;
    }

    public static String[][][] prepSiVExprs() {
        String[] orientations = {"111", "m111", "m1m11", "1m11"};
        String[] axes = {"x", "y", "z"};
        String[] dirs = {"i", "j", "k"};
        String[] basis = {  "1/sqrt(6)", "1/sqrt(6)", "2/sqrt(6)",
                            "1/sqrt(2)", "1/sqrt(2)", "0",
                            "1/sqrt(3)", "1/sqrt(3)", "1/sqrt(3)"};
        String[][] signs = {{"-", "-",  "",  "", "-",  "",  "",  "",  ""},
                            { "", "-", "-",  "",  "",  "", "-",  "",  ""},
                            { "",  "",  "", "-",  "",  "", "-", "-",  ""},
                            {"-",  "",  "", "-", "-",  "",  "", "-",  ""}};
        
        String[][][] vars = new String[4][9][3];
        String varname = "";
        String expr = "";
        String descr = "";

        // int iTot = 0;
        int iOri = 0;
        // loop over orientations
        for (String ori : orientations) {
            varname = "SiV" + ori;
            int iAxdi = 0;

            // loop over SiV axes
            for (String ax : axes) {
                // varname = varname + ax;

                // loop over directions in SiV axes
                for (String di : dirs) {
                    varname = "SiV" + ori + ax + di;
                    
                    expr = signs[iOri][iAxdi] + basis[iAxdi];

                    descr = "[" + ori + "]-SiV, " + ax + "-axis, " + di + "-compt";
                    // descr.replace("1", " 1").replace("m 1", " -1");
                    // descr.replaceAll("(1)", " 1").replaceAll("(m 1)", " -1");

                    // vars[iTot][0] = varname;
                    // vars[iTot][1] = expr;
                    // vars[iTot][2] = descr;
                    vars[iOri][iAxdi][0] = varname;
                    vars[iOri][iAxdi][1] = expr;
                    vars[iOri][iAxdi][2] = descr;

                    // System.out.println("" + iOri + " " + iAxdi + " " + Arrays.toString(vars[iOri][iAxdi]));

                    iAxdi += 1;
                    // iTot += 1;
                }
                
            }
            iOri += 1;
        }
        // int cntDir = 0;

        // String[][] vars = { {"SiV111xi", "-1/sqrt(6)", "SiV x-axis, x-coord"},
        //                     {"SiV111xj", "-1/sqrt(6)", "SiV x-axis, y-coord"},
        //                     {"SiV111xk",  "2/sqrt(6)", "SiV x-axis, z-coord"},

        //                     {"SiV111yi",  "1/sqrt(2)", "SiV y-axis, x-coord"},
        //                     {"SiV111yj", "-1/sqrt(2)", "SiV y-axis, y-coord"},
        //                     {"SiV111yk",          "0", "SiV y-axis, z-coord"},
                            
        //                     {"SiV111zi",  "1/sqrt(3)", "SiV z-axis, x-coord"},
        //                     {"SiV111zj",  "1/sqrt(3)", "SiV z-axis, y-coord"},
        //                     {"SiV111zk",  "1/sqrt(3)", "SiV z-axis, z-coord"}};
        
        return vars;
    }

    public static String[][][][] prepStrainRotSiVExprs(){
        // int Nexprs = 4*8*6; 
        // String[][] vars = new String[Nexprs][3];
        String[][][][] vars = new String[4][8][6][3];

        String[] seclbls = SymOps.secLblLUT();

        // load strain tensor expressions in each sector
        String[][][] eVoSecs = new String[8][3][3];
        
        for (int si=0; si<8; si++) {
            // get X_Y_Z_ labels
            String sec = seclbls[si];

            // load strain tensor for specified sector
            for (int vi=1; vi<=6; vi++) {
                int ci = TensorOps.getCart2DFrVo1D(vi)[0] -1;
                int cj = TensorOps.getCart2DFrVo1D(vi)[1] -1;

                // fill in upper diagonal block
                eVoSecs[si][ci][cj] = "e" + vi + sec;
                // fill in lower diagonal block
                if (ci!=cj) {
                    eVoSecs[si][cj][ci] = "e" + vi + sec;
                }
                
            }
            // System.out.println("" + si + " " + sec);
            // System.out.println(Arrays.deepToString(eVoSecs[si]));
            // System.out.println("");
            
        }

        // rotation about z
        String[][] RZstr = {{"cr", "-sr", "0"},
                            {"sr", "cr", "0"},
                            {"0", "0", "1"}};
        SymbMat RZ = new SymbMat(RZstr);

        // rotation from geom xyz to SiV basis
        // SiV<ori><i><j>: SiV in orientation ori, jth component of SiV i-axis
        String[] orientations = {"111", "m111", "m1m11", "1m11"};
        String[] axes = {"x", "y", "z"};
        String[] dirs = {"i", "j", "k"};

        // load SiV bases
        String[][][] RSiVOris = new String[4][3][3];

        for (int iOri=0; iOri<orientations.length; iOri++) {
            String ori = orientations[iOri];
            // String[][] RSstr = new String[3][3];

            for (int iAx=0; iAx<3; iAx++) {
                String ax = axes[iAx];
                for (int iDi=0; iDi<3; iDi++) {
                    String di = dirs[iDi];
                    // RSstr[iAx][iDi] = "SiV" + ori + ax + di;
                    RSiVOris[iOri][iAx][iDi] = "SiV" + ori + ax + di;
                }
            }
            // SymbMat RS = new SymbMat(RSstr);
            // RS.show();

            // System.out.println(""+ iOri + " " + ori);
            // System.out.println(Arrays.deepToString(RSiVOris[iOri]));
            // System.out.println("");
        }

        // perform rotation
        // loop over SiV orientation
        // for each SiV orientation, loop over sym
        // int jCnt = 0;
        String varname = "";
        String expr = "";
        String descr = "";
        for (int iOri=0; iOri<orientations.length; iOri++) {
            String ori = orientations[iOri];

            // load SiV rotation matrix
            SymbMat RS = new SymbMat(RSiVOris[iOri]);

            // load strain tensor
            for (int si=0; si<8; si++) {
                String sec = seclbls[si];

                SymbMat eS = new SymbMat(eVoSecs[si]);

                // rotate strain into SiV basis
                // RTot = RS*RZ
                // eSiV = RTot*eS*RTot.transpose
                // SymbMat A.times(B) = A*B
                SymbMat RTot = RS.times(RZ, true);
                SymbMat eSiV = RTot.times(eS, true).times(RTot.transpose(), false);
                String[][] eSiVdat = eSiV.getData();



                // populate results array
                for (int vi=0; vi<6; vi++) {
                    int ij = TensorOps.vo1DToCart2DLUT()[vi];
                    int ci = ij % 10;
                    int cj = ij / 10;

                    // int jCnt = iOri*6*8 + si*6 + vi;
                    varname = "e" + (vi+1) + "SiV" + ori + sec;
                    expr = eSiVdat[ci-1][cj-1];
                    descr = "e" + (vi+1) + ", rotated into frame of SiV<" + ori + "> in sector " + sec;

                    // vars[jCnt][0] = varname;
                    // vars[jCnt][1] = expr;
                    // vars[jCnt][2] = descr;
                    vars[iOri][si][vi][0] = varname;
                    vars[iOri][si][vi][1] = expr;
                    vars[iOri][si][vi][2] = descr;

                    // System.out.println("" + si + " " + sec);
                    // System.out.println(jCnt);

                    // System.out.println("" + iOri + " " + si + " " + vi + " " + Arrays.deepToString(vars[iOri][si][vi]));
                    // System.out.println("");

                }
                
            }
        }
        
        

        return vars;
    }

    public static String[][] prepPrefacExprs() {
        String[][] vars = { {"omega_m", "abs(real(compt.solid.omega))", "mechanical frequency (global var)"},
                            {"xzpfg", "sqrt(hbar_const/(2*meffg*omega_m))", "zero-point displacement (global var)"},
                            {"dmax", "compt.maxNB(abs(compt.solid.disp))", "max displacement (global var)"},
                            {"dsq", "abs(compt.solid.disp)^2", "Squared displacement u^2 (global var)"},
                            {"meffg", "symFac*compt.intdVNB(material.def.rho*dsq)/dmax^2", "Effective mass (global var)"},
                            {"dspin", "sqrt(2)*omega_m/46e9/2/pi", "spin prefactor"}};
        return vars;

    }

    

    public static String[][][] prepSiVCplExprs() {
        // prep strain coupling expressions
        String[][][] vars = new String[4][8][3];
        String varname = "";
        String expr = "";
        String descr = "";

        // loop over orientationss, then sectors
        String[] orientations = {"111", "m111", "m1m11", "1m11"};
        String[] seclbls = SymOps.secLblLUT();
        for (int iOri=0; iOri<orientations.length; iOri++) {
            String ori = orientations[iOri];

            for (int si=0; si<8; si++) {
                String sec = seclbls[si];

                SymbExp[] eVoOriSec = new SymbExp[6];
                for (int vi=0; vi<6; vi++) {
                    eVoOriSec[vi] = new SymbExp("e" + (vi+1) + "SiV" + ori + sec);
                }

                // strain susceptibilities
                SymbExp dg = new SymbExp("dg");
                SymbExp fg = new SymbExp("fg");

                SymbExp dspin = new SymbExp("dspin");
                SymbExp xzpfg = new SymbExp("xzpfg");
                SymbExp dmax = new SymbExp("dmax");
                SymbExp sq = new SymbExp("2");

                // Egx, Egy terms
                SymbExp eXXmeYY = eVoOriSec[0].minus(eVoOriSec[1]).brac("");
                SymbExp eEgx = dg.times(eXXmeYY).plus(fg.times(eVoOriSec[3]));
                SymbExp eEgy = new SymbExp("-2").times(dg).times(eVoOriSec[5]).plus(fg.times(eVoOriSec[4]));
                // eEgx.show();
                // eEgy.show();

                SymbExp sqrtE = eEgx.brac("abs").exp(sq).plus(eEgy.brac("abs").exp(sq)).brac("sqrt");
                SymbExp gSiV = dspin.times(xzpfg).div(dmax).times(sqrtE);
                // LSiV.show();

                varname = "gSiV" + ori + sec;
                expr = gSiV.getString();
                descr = "spin-phonon coupling to SiV<" + ori + "> in sector " + sec;

                vars[iOri][si][0] = varname;
                vars[iOri][si][1] = expr;
                vars[iOri][si][2] = descr;

            }
            // output: 
            // omega_m * xzpf / maxDisp * 
            // sqrt( abs(dg * (e11m11XmYmZm - e21m11XmYmZm) + fg * e41m11XmYmZm) ^ 2 
            //     + abs(-2 * dg * e61m11XmYmZm + fg * e51m11XmYmZm) ^ 2
            //     )

        }

        return vars;

    }

    public static void addVar(Model model, String varN, String[] expr) {
        // add to global var node
        String[] varTags = model.variable().tags();
        boolean varsExists = Arrays.asList(varTags).contains(varN);
        if (!varsExists) {
            model.variable().create(varN);
            model.variable(varN).label("CalcSiV - "+varN);
        }
        model.variable(varN).set(expr[0], expr[1], expr[2]);
        // System.out.println("var: node: " + varN + "name: " + expr[0] + " | expr: " + expr[1]);
        System.out.println("var: node: " + varN + ", name: " + expr[0]);
    }

    public static void addCalcSiVVars(Model model) {
        // add params
        Params.setParam(model, "dg", 1.3E15, "ground state d-strain susceptibility");
        Params.setParam(model, "fg", -250E12, "ground state f-strain susceptibility");

        // add variables
        // - strain tensor in simulation frame
        String[][][] strainTensorExprs = prepStrainTensorExprs();
        for (int si=0; si<8; si++) {
            for (int vi=0; vi<6; vi++) {
                addVar(model, "eSecVo", strainTensorExprs[si][vi]);
            }
        }

        // - elements of rotation matrix about z-axis
        String[][] rotZExprs = prepRotZExprs();
        for (int i=0; i<rotZExprs.length; i++) {
            addVar(model, "rotZ", rotZExprs[i]);
        }

        // - elements of rotation matrix into SiV basis
        String[][][] rSiVExprs = prepSiVExprs();
        for (int oi=0; oi<4; oi++) {
            for (int ci=0; ci<9; ci++) {
                addVar(model, "SiVOri", rSiVExprs[oi][ci]);
            }
        }

        // - rotated strain tensor in SiV basis
        String[][][][] strainRotSiVExprs = prepStrainRotSiVExprs();
        for (int oi=0; oi<4; oi++) {
            for (int si=0; si<8; si++) {
                for (int vi=0; vi<6; vi++) {
                    addVar(model, "eRotSiV", strainRotSiVExprs[oi][si][vi]);
                }
            }
        }

        // - prefactors
        String[][] prefacExprs = prepPrefacExprs();
        for (int i=0; i<prefacExprs.length; i++) {
            addVar(model, "prefac", prefacExprs[i]);
        }

        // - strain coupling rates
        String[][][] lSiVExprs = prepSiVCplExprs();
        for (int oi=0; oi<4; oi++) {
            for (int si=0; si<8; si++) {
                addVar(model, "lSiV", lSiVExprs[oi][si]);
            }
        }


    }

    // add eval group
    public static void addgSiVEval(Model model, String outdir) {
        long startTime1 = System.nanoTime();
        String timeChkptStr = "";
        System.out.println("CalcSiV.addgSiVEval: starting eval...");

        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        String[] orientations = {"111", "m111", "m1m11", "1m11"};

        for (int iOri=0; iOri<orientations.length; iOri++) {
            String ori = orientations[iOri];
            String eg = "gSiV" + ori + "MaxEvalGrp";
            SymbExp gMax = new SymbExp("0");

            startTime1 = System.nanoTime();
            System.out.println("CalcSiV.addgSiVEval: creating eval group for " + ori);

            // startTime0 = System.nanoTime();
            model.result().evaluationGroup().create(eg, "EvaluationGroup");
            model.result().evaluationGroup(eg).label("gSiV"+ori+" MaxVol");
            model.result().evaluationGroup(eg).set("data", "mdsetFull");
            for (int si : secIdxList) {
                String sec = SymOps.secLblLUT()[si];
                String egmax = "gSiVmax" + sec;
                String gSiVorisec = "gSiV" + ori + sec;
                // System.out.println(eg + " " + egmax + " " + gSiVorisec);
                // startTime = System.nanoTime();
                System.out.println("CalcSiV.addgSiVEval: eval group for " + ori + ", sec: " + sec);
                
                model.result().evaluationGroup(eg).create(egmax, "MaxVolume");
                model.result().evaluationGroup(eg).feature(egmax).label("gSiV" + ori + ", sec " + sec);
                model.result().evaluationGroup(eg).feature(egmax).selection().named("sel_NBdom1");
                model.result().evaluationGroup(eg).feature(egmax).setIndex("expr", gSiVorisec, 0);
                model.result().evaluationGroup(eg).feature(egmax).set("includepos", true);
                SymbExp gNew = new SymbExp(egmax);
                gMax = gMax.join(",", gNew).brac("max");

                // timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "eval group for " + ori + ", sec: " + sec, startTime, true);
            }
            // System.out.println(gMax.getString());
            model.result().evaluationGroup(eg).set("type", "general");
            model.result().evaluationGroup(eg).set("generalexpr", gMax.getString());
            model.result().evaluationGroup(eg).set("keepchildnodes", true);
            model.result().evaluationGroup(eg).set("generalheader", "gSiV"+ori+"MaxAllSecs");

            // timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "eval group for " + ori + ", all secs", startTime0, true);

            // startTime0 = System.nanoTime();
            model.result().evaluationGroup(eg).run();
            // timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "eval group for " + ori + ", run", startTime0, true);

            if (!outdir.isEmpty()) {
                // startTime0 = System.nanoTime();
                Utils.createDir(outdir);
                model.result().evaluationGroup(eg).save(outdir+"\\"+eg+".csv");
                // timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "eval group for " + ori + ", save", startTime0, true);
            }
            // System.out.println("added Eval Group: " + eg);
            timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "eval group for " + ori + ", total", startTime1, true);
        }    
    }

    // add eval group for specified orientations
    public static void addgSiVEval(Model model, String[] orientations, String outdir) {
        long startTime1 = System.nanoTime();
        String timeChkptStr = "";
        System.out.println("CalcSiV.addgSiVEval: starting eval...");

        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        // String[] orientations = {"111", "m111", "m1m11", "1m11"};
        String solIn = model.param().get("mecsol");
        int iMax = model.sol(solIn).getSize()[1];

        for (int iOri=0; iOri<orientations.length; iOri++) {
            String ori = orientations[iOri];
            String eg = "gSiV" + ori + "MaxEvalGrp";
            SymbExp gMax = new SymbExp("0");

            startTime1 = System.nanoTime();
            System.out.println("CalcSiV.addgSiVEval: creating eval group for " + ori);

            // startTime0 = System.nanoTime();
            model.result().evaluationGroup().create(eg, "EvaluationGroup");
            model.result().evaluationGroup(eg).label("gSiV"+ori+" MaxVol");
            model.result().evaluationGroup(eg).set("data", "mdsetFull");
            for (int si : secIdxList) {
                String sec = SymOps.secLblLUT()[si];
                String egmax = "gSiVmax" + sec;
                String gSiVorisec = "gSiV" + ori + sec;
                // System.out.println(eg + " " + egmax + " " + gSiVorisec);
                // startTime = System.nanoTime();
                System.out.println("CalcSiV.addgSiVEval: eval group for " + ori + ", sec: " + sec);
                
                model.result().evaluationGroup(eg).create(egmax, "MaxVolume");
                model.result().evaluationGroup(eg).feature(egmax).label("gSiV" + ori + ", sec " + sec);
                model.result().evaluationGroup(eg).feature(egmax).selection().named("sel_NBdom1");
                model.result().evaluationGroup(eg).feature(egmax).setIndex("expr", gSiVorisec, 0);
                model.result().evaluationGroup(eg).feature(egmax).set("includepos", true);
                SymbExp gNew = new SymbExp(egmax);
                gMax = gMax.join(",", gNew).brac("max");

                // timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "eval group for " + ori + ", sec: " + sec, startTime, true);
            }
            // System.out.println(gMax.getString());
            model.result().evaluationGroup(eg).set("type", "general");
            model.result().evaluationGroup(eg).set("generalexpr", gMax.getString());
            model.result().evaluationGroup(eg).set("keepchildnodes", true);
            model.result().evaluationGroup(eg).set("generalheader", "gSiV"+ori+"MaxAllSecs");

            // timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "eval group for " + ori + ", all secs", startTime0, true);

            // startTime0 = System.nanoTime();
            model.result().evaluationGroup(eg).run();
            // timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "eval group for " + ori + ", run", startTime0, true);

            if (!outdir.isEmpty()) {
                // startTime0 = System.nanoTime();
                Utils.createDir(outdir);
                model.result().evaluationGroup(eg).save(outdir+"\\"+eg+".csv");
                // timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "eval group for " + ori + ", save", startTime0, true);
            }
            // System.out.println("added Eval Group: " + eg);
            double[][] arr = model.result().evaluationGroup(eg).getReal();
            for (int i=0; i<iMax; i++) {

                // add as param
                String vName = "gSiV" + ori + "max_mode" + (i+1);
                String vValStr = Double.toString(arr[i][1]);
                String vDesc = "max spin-phonon coupling to SiV<" + ori + "> for mode " + (i+1);
                // addVar(model, "gSiVmax", new String[] {vName, vValStr, vDesc});
                Params.setParam(model, vName, vValStr, vDesc);
            }



            timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "eval group for " + ori + ", total", startTime1, true);
        }    
    }

    public static double[][] getgSiVMax(Model model) {
        String solIn = model.param().get("mecsol");
        String[] orientations = {"111", "m111", "m1m11", "1m11"};
        int iMax = model.sol(solIn).getSize()[1];
        double[][] outarr = new double[4][iMax];

        // store max gSiV for each orientation and mode
        for (int iOri=0; iOri<orientations.length; iOri++) {
            String ori = orientations[iOri];
            String eg = "gSiV" + ori + "MaxEvalGrp";
            double[][] arr = model.result().evaluationGroup(eg).getReal();
            for (int i=0; i<iMax; i++) {
                outarr[iOri][i] = arr[i][1];

                // add as param
                String vName = "gSiV" + ori + "max_mode" + (i+1);
                String vValStr = Double.toString(arr[i][1]);
                String vDesc = "max spin-phonon coupling to SiV<" + ori + "> for mode " + (i+1);
                // addVar(model, "gSiVmax", new String[] {vName, vValStr, vDesc});
                Params.setParam(model, vName, vValStr, vDesc);

                // // debug
                // String vName = "wm_" + ori + "max_mode" + (i+1);
                // String vValStr = Double.toString(arr[i][1]);
                // String vDesc = "max spin-phonon coupling to SiV<" + ori + "> for mode " + (i+1);
                // addVar(model, "gSiVmax", new String[] {vName, vValStr, vDesc});
            }
            
        }
        // double[][] arr = model.result().evaluationGroup("eg1").getReal()[mode_index][col]
        // model.result().evaluationGroup("eg1").getReal()[mode_index][col]
        return outarr;
    }


    // to deprecate
    // public static void addStrainTensorVars(Model model) {
    //     String[][][] vars = prepStrainTensorExprs();
    //     for (int si=0; si<8; si++) {
    //         for (int vi=0; vi<6; vi++) {
    //             addVar(model, "eSecVo", vars[si][vi]);
    //         }
    //     }
    // }

    // to deprecate
    // public static void addRotZVars(Model model) {
    //     String[][] vars = prepRotZExprs();
    //     for (int i=0; i<2; i++) {
    //         addVar(model, "rotZ", vars[i]);
    //     }
    // }

    // to deprecate
    // public static void addSiVOriVars(Model model) {
    //     String[][][] vars = prepStrainTensorExprs();
    //     for (int oi=0; oi<4; oi++) {
    //         for (int ci=0; ci<9; ci++) {
    //             addVar(model, "SiVOri", vars[oi][ci]);
    //         }
    //     }
    // }

    // to deprecate
    // public static void addStrainRotSiVVars(Model model) {
    //     String[][][][] vars = prepStrainRotSiVExprs();
    //     for (int oi=0; oi<4; oi++) {
    //         for (int si=0; si<8; si++) {
    //             for (int vi=0; vi<6; vi++) {
    //                 addVar(model, "eRotSiV", vars[oi][si][vi]);
    //             }
    //         }
    //     }
    // }

    public static void main(String[] args) {
        
        // // testing version of add___Vars methods
        // int cnt = 0;
        // String[][][] vars = prepStrainTensorExprs();
        // for (int si=0; si<8; si++) {
        //     for (int vi=0; vi<6; vi++) {
        //         // addVar(model, "eSecVo", vars[si][vi]);
        //         String varN = "eSecVo";
        //         String[] expr = vars[si][vi];
        //         System.out.println("prepStrainTensorExprs " + varN + " " + cnt);
        //         System.out.println("var: node: " + varN + ", name: " + expr[0] + " | expr: " + expr[1]);
        //         cnt += 1;
        //     }
        // }
    

        // cnt = 0;
        // String[][] vars1 = prepRotZExprs();
        // for (int i=0; i<2; i++) {
        //     // addVar(model, "rotZ", vars[i]);
        //     String varN = "rotZ";
        //     String[] expr = vars1[i];
        //     System.out.println("prepRotZExprs " + varN + " " + cnt);
        //     System.out.println("var: node: " + varN + ", name: " + expr[0] + " | expr: " + expr[1]);
        //     cnt += 1;
        // }
        
    
        // cnt = 0;
        // // public static void addSiVOriVars(Model model) {
        // String[][][] vars2 = prepSiVExprs();
        // for (int oi=0; oi<4; oi++) {
        //     for (int ci=0; ci<9; ci++) {
        //         // addVar(model, "SiVOri", vars[oi][ci]);
        //         String varN = "SiVOri";
        //         String[] expr = vars2[oi][ci];
        //         System.out.println("prepSiVExprs " + varN + " " + cnt);
        //         System.out.println("var: node: " + varN + ", name: " + expr[0] + " | expr: " + expr[1]);
        //         cnt += 1;
        //     }
        // }
        
    
        // cnt = 0;
        // // public static void addStrainRotSiVVars(Model model) {
        // String[][][][] vars3 = prepStrainRotSiVExprs();
        // for (int oi=0; oi<4; oi++) {
        //     for (int si=0; si<8; si++) {
        //         for (int vi=0; vi<6; vi++) {
        //             // addVar(model, "eRotSiV", vars[oi][si][vi]);
        //             String varN = "eRotSiV";
        //             String[] expr = vars3[oi][si][vi];
        //             System.out.println("prepStrainRotSiVExprs " + varN + " " + cnt);
        //             System.out.println("var: node: " + varN + ", name: " + expr[0] + " | expr: " + expr[1]);
        //             cnt += 1;
        //         }
        //     }
        // }
        
        // prepSiVCplExprs();

        // test
        // SymbExp gMax = new SymbExp("0");
        // for (int i=0; i<4; i++) {
        //     SymbExp gNew = new SymbExp("g"+i);
        //     gMax = gMax.join(",", gNew).brac("max");
        // }
        // System.out.println(gMax.getString());

        int xsymInt = 1;
        int ysymInt = 1;
        int zsymInt = 0;
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        String[] orientations = {"111", "m111", "m1m11", "1m11"};

        for (int iOri=0; iOri<orientations.length; iOri++) {
            String ori = orientations[iOri];
            // String eg = "gSiV" + ori + "EvalGrp";
            SymbExp gMax = new SymbExp("0");

            for (int si : secIdxList) {
                String sec = SymOps.secLblLUT()[si];
                
                String gSiVorisec = "gSiV" + ori + sec;
                SymbExp gNew = new SymbExp(gSiVorisec);
                gMax = gMax.join(",", gNew).brac("max");
                System.out.println(gMax.getString());
            }
        }

    }


}
