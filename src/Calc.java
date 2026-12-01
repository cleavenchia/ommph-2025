import java.util.*;

import com.comsol.model.*;

public class Calc {
    public static String[][] prepOVarsWithsol(String solTag, String solnum) {
        // wrap EM variables in withsol()
        SymbExp E1 = new SymbExp("ewfd.Ex").withsol(solTag, solnum);
        SymbExp E2 = new SymbExp("ewfd.Ey").withsol(solTag, solnum);
        SymbExp E3 = new SymbExp("ewfd.Ez").withsol(solTag, solnum);

        SymbExp E1c = new SymbExp("ewfd.Ex").brac("conj").withsol(solTag, solnum);
        SymbExp E2c = new SymbExp("ewfd.Ey").brac("conj").withsol(solTag, solnum);
        SymbExp E3c = new SymbExp("ewfd.Ez").brac("conj").withsol(solTag, solnum);

        SymbExp D1 = new SymbExp("ewfd.Dx").withsol(solTag, solnum);
        SymbExp D2 = new SymbExp("ewfd.Dy").withsol(solTag, solnum);
        SymbExp D3 = new SymbExp("ewfd.Dz").withsol(solTag, solnum);

        SymbExp Enorm = new SymbExp("ewfd.normE").withsol(solTag, solnum);
        SymbExp Enorm2 = new SymbExp("abs(ewfd.normE)^2").withsol(solTag, solnum);
        SymbExp lambdao = new SymbExp("ewfd.lambda0").withsol(solTag, solnum);
        SymbExp oEigFreq = new SymbExp("abs(real(ewfd.omega/2/pi))").withsol(solTag, solnum);

        // derived variables
        SymbExp eE2 = new SymbExp("eps0 * epsr * Enorm2");
        SymbExp inteE2 = eE2.times(new SymbExp("symFac")).brac("intdVAll");
        SymbExp maxeE2 = eE2.brac("maxAll");
        SymbExp Vmodeo = inteE2.div(maxeE2).div(new SymbExp("(lambdao/n)^3"));

        String[][] vars = { {"E1", E1.getString(), "E-field, x-component"},
                            {"E2", E2.getString(), "E-field, y-component"},
                            {"E3", E3.getString(), "E-field, z-component"},
                            {"E1c", E1c.getString(), "E-field, complex conjugate, x-component"},
                            {"E2c", E2c.getString(), "E-field, complex conjugate, y-component"},
                            {"E3c", E3c.getString(), "E-field, complex conjugate, z-component"},
                            {"D1", D1.getString(), "Electric D-field, x-component"},
                            {"D2", D2.getString(), "Electric D-field, y-component"},
                            {"D3", D3.getString(), "Electric D-field, z-component"},
                            {"Dn2", "n^2 - 1", "n_dia^2 - n_air^2"},
                            {"Dn2_1", "1/n^2 - 1", "1/n_dia^2 - 1/n_air^2"},
                            {"Enorm", Enorm.getString(), "normalized E-field"},
                            {"Enorm2", Enorm2.getString(), "squared normalized E-field"},
                            {"lambdao", lambdao.getString(), "optical mode wavelength"},
                            {"oEigFreq", oEigFreq.getString(), "optical mode angular frequency"},
                            {"eps0", "epsilon0_const", "eps0"},
                            {"epsr", "material.def.epsilonr_iso", "epsr = n^2"},
                            {"inteE2", inteE2.getString(), "integral of eps*|E|^2"},
                            {"Vmodeo", Vmodeo.getString(), "optical mode volume"}};
        return vars;

        
    }

    public static String[][] prepOVars() {
        // to eval for all eigs
        SymbExp Enorm2 = new SymbExp("abs(ewfd.normE)^2");
        SymbExp lambdao = new SymbExp("ewfd.lambda0");
        SymbExp oEigFreq = new SymbExp("abs(real(ewfd.omega/2/pi))");

        // derived variables
        SymbExp eE2 = new SymbExp("eps0 * epsr * Enorm2All");
        SymbExp inteE2 = eE2.times(new SymbExp("symFac")).brac("intdVAll");
        SymbExp maxeE2 = eE2.brac("maxAll");
        SymbExp Vmodeo = inteE2.div(maxeE2).div(new SymbExp("(lambdaoAll/n)^3"));

        String[][] vars = { {"Enorm2All", Enorm2.getString(), "squared normalized E-field"},
                            {"lambdaoAll", lambdao.getString(), "optical mode wavelength"},
                            {"oEigFreqAll", oEigFreq.getString(), "optical mode angular frequency"},
                            {"QoAll", "ewfd.Qfactor", "Opticla quality factor"},
                            {"QoHighBool", "ewfd.Qfactor>1e4", "Optical Q > 1e4?"},
                            {"eps0", "epsilon0_const", "eps0"},
                            {"epsr", "material.def.epsilonr_iso", "epsr = n^2"},
                            // {"inteE2All", inteE2.getString(), "integral of eps*|E|^2"},
                            {"VmodeoAll", Vmodeo.getString(), "optical mode volume"}};
        return vars;

        
    }

    public static String[][] prepMVars() {
        String[][] vars = { {"uMaxAbs", "maxNB(abs(solid.disp))", "Max displacement max(abs(u))"},
                            {"uSq", "abs(solid.disp)^2", "Squared displacement u^2"},
                            {"meff", "symFac*intdVNB(material.def.rho*uSq)/uMaxAbs^2", "Effective mass"},
                            {"xzpf", "sqrt(hbar_const/(2*meff*abs(real(solid.omega))))", "Zero-point mechanical displacement"},
                            {"modeLoc", "intdVNB(solid.disp^2*(abs(x)<2*a))/intdVNB(solid.disp^2)", "Mode localization index"},
                            {"modeLocBool", "modeLoc>0.1", "mode localization > 0.1?"}};
        
        return vars;
    }

    public static String[][] prepOMVars() {
        // constants
        SymbExp symFac = new SymbExp("symFac");

        // normalization factors
        SymbExp mNorm = new SymbExp("mNorm");
        SymbExp oNorm = new SymbExp("oNorm");

        // vectors of variables
        // E-field
        SymbMat E = new SymbMat(3,1);
        E.withVector("E1", "E2", "E3");
        
        // E-field, complex conjugate
        SymbMat Ec = new SymbMat(3,1);
        Ec.withVector("E1c", "E2c", "E3c");
        
        // Electric D-field
        SymbMat D = new SymbMat(3,1);
        D.withVector("D1", "D2", "D3");
        
        // normal vector
        SymbMat nvec = new SymbMat(3,1);
        nvec.withVector("nx", "ny", "nz");

        // normal vector
        SymbMat nXYZ = new SymbMat(3,1);
        nXYZ.withVector("nX", "nY", "nZ");
        
        // displacement vector
        SymbMat u = new SymbMat(3,1);
        u.withVector("u", "v", "w");

        // MB: u dot n term
        SymbMat uDotnM = u.vecDot(nXYZ);

        // MB: \Delta\eps * E_//^2
        SymbExp epsEtV = new SymbExp("Dn2 * eps0 " + 
                                    "* ( Enorm2 - abs(nx*E1+ny*E2+nz*E3)^2 )");

        // MB: (\Delta\eps)^-1 * D_perp^2
        SymbExp invepsDnV = new SymbExp("Dn2_1 / eps0 " + 
                                        "* ( abs(nx*D1)^2 + abs(ny*D2)^2 + abs(nz*D3)^2 )");
        
        // prep full MB integral
        // MB terms
        SymbExp oPreMB = new SymbExp("oPreMB");
        SymbExp uDotnN = new SymbExp("uDotn");
        SymbExp epsEtN = new SymbExp("epsEt");
        SymbExp invepsDnN = new SymbExp("invepsDn");

        // MB integral assembly for use in global evaluation node
        SymbExp mTermMB = mNorm.brac("");
        SymbExp oTermMB = oPreMB.div(oNorm).brac("");
        SymbExp omTermMB = epsEtN.minus(invepsDnN).brac("").times(uDotnN.brac("")).brac("intdSMB");
        
        // mTermMB.show();
        // oTermMB.show();
        // omTermMB.show();

        String gMB = symFac.times(mTermMB).times(oTermMB).times(omTermMB).getString();
        // return integrandMB;

        // PE: strain tensor, Voigt notation
        String[][] sv = new String[6][1];
        for (int i=0; i<6; i++) {
            sv[i][0] = "S"+(i+1);
        }
        // eij[0][0] = "solid.eXX";
        // eij[1][0] = "solid.eYY";
        // eij[2][0] = "solid.eZZ";
        // eij[3][0] = "2*solid.eYZ";
        // eij[4][0] = "2*solid.eXZ";
        // eij[5][0] = "2*solid.eXY";
        SymbMat SVo = new SymbMat(sv);

        // PE: PE matrix
        String[][] Pstr = { {"P11", "P12", "P13", "P14", "P15", "P16"}, 
                            {"P12", "P22", "P23", "P24", "P25", "P26"}, 
                            {"P13", "P23", "P33", "P34", "P35", "P36"}, 
                            {"P14", "P24", "P34", "P44", "P45", "P46"}, 
                            {"P15", "P25", "P35", "P45", "P55", "P56"}, 
                            {"P16", "P26", "P36", "P46", "P56", "P66"}};
        SymbMat PV1 = new SymbMat(Pstr);
        SymbMat PVo = PV1.prefix("material.def.");

        SymbMat PSVo = PVo.times(SVo,true);
        // PSVo.show();
        // System.out.println("");

        String[][] PSdat = PSVo.getData();

        // convert PS tensor product to cartesian form
        // do symbolic times here
        String[][] PSstr = {{"PS1", "PS6", "PS5"},
                            {"PS6", "PS2", "PS4"},
                            {"PS5", "PS4", "PS3"}};
        SymbMat PS = new SymbMat(PSstr);
        // PS.show();
        // System.out.println("");

        // SymbMat PSE = PS.times(E.encap("data1"),true);
        SymbMat PSE = PS.times(E,true);
        // PSE.show();
        // System.out.println("");

        // SymbMat EcPSE = Ec.encap("data1").transpose().times(PSE,true);
        SymbMat EcPSE = Ec.transpose().times(PSE,true);
        // EcPSE.show();
        // System.out.println("");

        SymbExp EcPSEStr = new SymbExp(EcPSE.getString());
        SymbExp intEcPSE = EcPSEStr.brac("intdVNB");

        // prep PE integral
        // PE terms
        SymbExp oPrePE = new SymbExp("oPrePE");

        SymbExp oTermPE = oPrePE.div(oNorm).brac("");
        SymbExp mTermPE = mNorm.brac("");

        // oTermPE.show();
        // mTermPE.show();

        String gPE = symFac.times(oTermPE).times(mTermPE).times(intEcPSE).getString();

        // String[][] exprs = {{"gMB", integrandMB, "optomechanical coupling rate integrand, moving boundaries contribution"},
        //                     {"gPE", integrandPE, "optomechanical coupling rate integrand, photoelastic contribution"}};
        

        


        // expression array
        String[][] vars =  {{"S1", "solid.eXX", "Strain tensor, 1st Voigt (xx) component"},
                            {"S2", "solid.eYY", "Strain tensor, 2nd Voigt (yy) component"},
                            {"S3", "solid.eZZ", "Strain tensor, 3rd Voigt (zz) component"},
                            {"S4", "2*solid.eYZ", "Strain tensor, 4th Voigt (yz) component"},
                            {"S5", "2*solid.eXZ", "Strain tensor, 5th Voigt (xz) component"},
                            {"S6", "2*solid.eXY", "Strain tensor, 6th Voigt (xy) component"},
                            {"mNorm", "xzpf/uMaxAbs", "Mech normalization: xzpf/max(abs(u))"},
                            {"oNorm", "inteE2", "Opt normalization: int(epsE2)"},
                            {"oPreMB", "-0.5*oEigFreq", "Opt prefactor for MB: -0.5*omega_o"},
                            {"uDotn", uDotnM.getString(), "Mech term for MB: u dot n"},
                            {"epsEt", epsEtV.getString(), "Opt term for MB: D_n2 * eps0 * E_//^2"},
                            {"invepsDn", invepsDnV.getString(), "Opt term for MB: D_invn2 / eps0 * D_perp^2"},
                            {"oPrePE", "0.5*oEigFreq*eps0*n^4", "Prefactor for PE: 0.5*omega_o*eps_0*n^4"},
                            {"PS1", PSdat[0][0], "1st Voigt (xx-) component of PE-strain tensor product"},
                            {"PS2", PSdat[1][0], "2nd Voigt (yy-) component of PE-strain tensor product"},
                            {"PS3", PSdat[2][0], "3rd Voigt (zz-) component of PE-strain tensor product"},
                            {"PS4", PSdat[3][0], "4th Voigt (yz-) component of PE-strain tensor product"},
                            {"PS5", PSdat[4][0], "5th Voigt (xz-) component of PE-strain tensor product"},
                            {"PS6", PSdat[5][0], "6th Voigt (xy-) component of PE-strain tensor product"},
                            {"gMB", gMB, "optomechanical coupling rate [Hz], moving boundaries contribution"},
                            {"gPE", gPE, "optomechanical coupling rate [Hz], photoelastic contribution"},
                            {"gOM", "gMB + gPE", "total optomechanical coupling rate [Hz]"}};
        
        return vars;

    }

    public static String[][] prepOExprs() {
        String[][] exprs = {{"lambdaoAll", "optical mode wavelength [m]"},
                            {"oEigFreqAll", "optical mode angular frequency [rad]"},
                            {"VmodeoAll", "optical mode volume, normalized"},
                            {"QoAll", "ewfd.Qfactor", "Optical quality factor"},
                            {"QoHighBool", "ewfd.Qfactor>1e4", "Optical Q > 1e4?"},
                            };
        return exprs;
    }

    public static String[][] prepMExprs() {
        String[][] exprs = {{"meff", "Effective mass [kg]"},
                            {"xzpf", "Zero-point mechanical displacement [m]"},
                            {"modeLoc", "Mode localization index"},
                            {"modeLocBool", "mode localization > 0.1?"}};

        return exprs;
    }

    public static String[][] prepOMExprs() {
        String[][] exprs = {{"gMB/1000", "gMB [kHz]"},
                            {"gPE/1000", "gPE [kHz]"},
                            {"gOM/1000", "gOM [kHz]"}};

        return exprs;
    }

    public static void addVars(Model model, String vars, String[][] exprs) {
        
        String cmpt = model.param().get("comptName");
        String[] varTags = model.component(cmpt).variable().tags();
        // String[] solTags = model.sol().tags();
        boolean varsExists = Arrays.asList(varTags).contains(vars);
        if (!varsExists) {
            model.component(cmpt).variable().create(vars);
            model.component(cmpt).variable(vars).label("CalcGOM - "+vars);
        }

        for (int i=0; i<exprs.length; i++) {
            model.component(cmpt).variable(vars).set(exprs[i][0], exprs[i][1], exprs[i][2]);
            System.out.println("var name: " + exprs[i][0] + " | expr: " + exprs[i][1]);
        }


    }

    public static void addEval(Model model, String gev, String dset, String[][] exprs, String outdir) {
        // exprs = string array:
        // exprs[i][0] = expression, exprs[i][1] = description

        String tbl = "tbl" + gev;

        System.out.println("adding eval "+gev);

        model.result().numerical().create(gev, "EvalGlobal");
        model.result().numerical(gev).set("data", dset);
        model.result().numerical(gev).label("Global - " + gev);
        model.result().table().create(tbl, "Table");
        model.result().table(tbl).comments("Global Evaluation "+gev);
        model.result().numerical(gev).set("table", tbl);
        for (int i=0; i<exprs.length; i++) {
            model.result().numerical(gev)
            .setIndex("expr", exprs[i][0], i)
            .setIndex("descr", exprs[i][1], i);
            System.out.println("EvalGlobal: added expr " + exprs[i][0]);
        }
        model.result().numerical(gev).setResult();
        if (!outdir.isEmpty()) {
            Utils.createDir(outdir);
            model.result().table(tbl).save(outdir+"\\"+gev+".csv");
        }
    }

    public static void addMechVars(Model model, String vars) {
        String[][] mVars = prepMVars();
        Calc.addVars(model, vars, mVars);
    }

    public static void addOptVars(Model model, String vars) {
        String[][] oVars = prepOVars();
        Calc.addVars(model, vars, oVars);
    }

    public static void addOptVarsWithsol(Model model, String solTag, String solnum, String vars) {
        String[][] oVars = prepOVarsWithsol(solTag, solnum);
        Calc.addVars(model, vars, oVars);
    }

    public static void addOMVars(Model model, String solTag, String solnum, String vars) {
        addMechVars(model, "mechvars");
        addOptVars(model, "optvars");
        addOptVarsWithsol(model, solTag, solnum, "optvars");
        String[][] omVars = prepOMVars();
        addVars(model, vars, omVars);
    }

    public static void addOptEval(Model model, String dset, String outdir) {
        String[][] oExprs = prepOExprs();
        addEval(model, "optEval", dset, oExprs, outdir);
        
        // find max Q
        double[][] resArr = model.result().numerical("optEval").computeResult()[0];
        // System.out.println(Arrays.deepToString(resArr));
        String[] exprs = model.result().numerical("optEval").getStringArray("expr");
        int qoIdx = Arrays.asList(exprs).indexOf("QoAll");
        // System.out.println(Arrays.deepToString(exprs));
        
        // - collate Q's 
        int qoMaxIdx = -1;
        double qoMax = 0.0;
        double[] qoList = new double[resArr.length];
        for (int i=0; i<resArr.length; i++) {
            qoList[i] = resArr[i][qoIdx];
            if (resArr[i][qoIdx] > qoMax) {
                qoMax = resArr[i][qoIdx];
                qoMaxIdx = i;
            }
        }

        model.result().param().set("oIdx", qoMaxIdx+1, "Optical eigenmode index");
        model.result().param().set("QoMax", qoMax, "Optical Q at eigenmode index");
    }

    public static void addMechEval(Model model, String dset, String outdir) {
        String[][] mExprs = prepMExprs();
        addEval(model, "mechEval", dset, mExprs, outdir);

        // find loc modes
        double[][] resArr = model.result().numerical("mechEval").computeResult()[0];
        // System.out.println(Arrays.deepToString(resArr));
        String[] exprs = model.result().numerical("mechEval").getStringArray("expr");
        int mlIdx = Arrays.asList(exprs).indexOf("modeLocBool");
        // System.out.println(Arrays.deepToString(exprs));
        
        // - collate loc mode idxs 
        // String modeLocIdxs = "";
        SymbExp modeLocIdxs = new SymbExp("");
        // double[] qoList = new double[resArr.length];
        for (int i=0; i<resArr.length; i++) {
            // qoList[i] = resArr[i][qoIdx];
            if (Utils.checkEqual(resArr[i][mlIdx], 1.0, 0.1)) {
                // modeLocIdxs = modeLocIdxs + "_" + (i+1);
                modeLocIdxs = modeLocIdxs.join(",", new SymbExp(""+(i+1)));
            }
        }
        // System.out.println(modeLocIdxs);
        // model.result().param().set("testm", "'"+modeLocIdxs+"'", "loc mode index");

        // System.out.println(modeLocIdxs.getString());
        model.result().param().set("locModeList", "'"+modeLocIdxs.getString()+"'", "loc mode index");
        
        // // check if can return 
        // String modeList = model.result().param().get("locModeList");
        // System.out.println(modeList);
        // modeList = modeList.replace("'", "").replace(" ", "");
        // System.out.println(modeList);
        // String[] modeArr = modeList.split(",");
        // System.out.println(Arrays.deepToString(modeArr));
        // int[] modeIdxs = new int[modeArr.length-1];
        // for (int j=1; j<modeArr.length; j++) {
        //     System.out.println(Integer.parseInt(modeArr[j]));
        //     modeIdxs[j-1] = Integer.parseInt(modeArr[j]);
        // }
        // System.out.println(Arrays.toString(modeIdxs));
    }

    public static void addOMEval(Model model, String odset, String mdset, 
                                    String outdir) {
        // model.result().param().set("oIdx", oIdx, "Optical eigenmode index");
        // model.result().param().set("mIdx", mIdx, "Mechanical eigenmode index");
        addOptEval(model, odset, outdir);
        addMechEval(model, mdset, outdir);

        // run OM eval only if have high-Q optical mode and localized mechanical modes
        String QoMaxStr = model.result().param().get("QoMax");
        Double QoMaxDbl = Double.parseDouble(QoMaxStr);
        Double QoMaxLim = (double) 1e4;
        boolean hasHiQOptModes = QoMaxDbl > QoMaxLim;

        if (!hasHiQOptModes) {
            System.out.println("no high-Q optical modes - skipping OM eval");
        }

        boolean hasLocMecModes = true;
        double[][] resArr = model.result().numerical("mechEval").computeResult()[0];
        String[] exprs = model.result().numerical("mechEval").getStringArray("expr");
        int mlIdx = Arrays.asList(exprs).indexOf("modeLocBool");
        
        // check no. of localized modes 
        // - sum localized mode booleans, if equal 0 means no localized modes
        double modeLocCnt = 0.0;
        for (int i=0; i<resArr.length; i++) {
            modeLocCnt += resArr[i][mlIdx];
        }
        if (Utils.checkEqual(modeLocCnt, 0.0, 0.1)) {
            hasLocMecModes = false;
        }

        if (!hasLocMecModes) {
            System.out.println("no localized mechanical modes - skipping OM eval");
        }

        if (hasHiQOptModes && hasLocMecModes) {
            String[][] omExprs = prepOMExprs();
            addEval(model, "omEval", mdset, omExprs, outdir);
        }


        
    }

    // public static void findMax() {}


    

    

    public static void main(String[] args) {
        String[][] vars0 = prepOVarsWithsol("t", "n");
        for (int i=0; i<vars0.length; i++) {
            System.out.println(vars0[i][0] + ", " + vars0[i][1] + ", " + vars0[i][2]);
        }
        System.out.println("");

        String[][] vars1 = prepMVars();
        for (int i=0; i<vars1.length; i++) {
            System.out.println(vars1[i][0] + ", " + vars1[i][1] + ", " + vars1[i][2]);
        }
        System.out.println("");

        String[][] vars2 = prepOMVars();
        for (int i=0; i<vars2.length; i++) {
            System.out.println(vars2[i][0] + ", " + vars2[i][1] + ", " + vars2[i][2]);
        }
        System.out.println("");
    }
}
