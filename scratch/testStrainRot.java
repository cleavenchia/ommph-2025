import java.util.*;


public class testStrainRot {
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
                SymbExp prefac = new SymbExp(SymOps.eVoSecPre(ecomps)[si][vi]);
                SymbExp exprpge = prefac.times(exprge);
                
                // exprs[si][vi] = exprpge.getString();

                // var name
                int vo = vi + 1;
                vars[si][vi][0] = "e" + vo + sec;
                vars[si][vi][1] = exprpge.getString();

                
                vars[si][vi][2] = "";
                System.out.println("" + si + " " + vi + " " + Arrays.toString(vars[si][vi]));
                // cnt += 1;
            }

        }


        // String[][] vars = {{}};

        return vars;
    }

    public static String[][] prepRotZExprs() {
        String[][] vars = { {"cr", "cos(rxtal)", "cr"},
                            {"sr", "sin(rxtal)", "sr"}};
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

                    System.out.println("" + iOri + " " + iAxdi + " " + Arrays.toString(vars[iOri][iAxdi]));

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
            System.out.println("" + si + " " + sec);
            System.out.println(Arrays.deepToString(eVoSecs[si]));
            System.out.println("");
            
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
            System.out.println(""+ iOri + " " + ori);
            System.out.println(Arrays.deepToString(RSiVOris[iOri]));
            System.out.println("");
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
                    descr = "";

                    // vars[jCnt][0] = varname;
                    // vars[jCnt][1] = expr;
                    // vars[jCnt][2] = descr;
                    vars[iOri][si][vi][0] = varname;
                    vars[iOri][si][vi][1] = expr;
                    vars[iOri][si][vi][2] = descr;

                    // System.out.println("" + si + " " + sec);
                    // System.out.println(jCnt);
                    System.out.println("" + iOri + " " + si + " " + vi + " " + Arrays.deepToString(vars[iOri][si][vi]));
                    // System.out.println(Arrays.deepToString(vars[iOri][si][vi]));
                    System.out.println("");

                }
                
            }
        }
        
        

        return vars;
    }

    // outputs:
    // (   (      (SiV111xi*cr + SiV111xj*sr)*e1XpYpZp 
    //         +   (SiV111xi*-sr + SiV111xj*cr)*e6XpYpZp 
    //         +   (SiV111xk)*e5XpYpZp
    //     ) * (SiV111xi*cr + SiV111xj*sr) 
    //     + 
    //     (       (SiV111xi*cr + SiV111xj*sr)*e6XpYpZp + 
    //             (SiV111xi*-sr + SiV111xj*cr)*e2XpYpZp + 
    //             (SiV111xk)*e4XpYpZp
    //     ) * (SiV111xi*-sr + SiV111xj*cr) 
    //     + 
    //     (       (SiV111xi*cr + SiV111xj*sr)*e5XpYpZp 
    //         +   (SiV111xi*-sr + SiV111xj*cr)*e4XpYpZp + 
    //             (SiV111xk)*e3XpYpZp
    //     ) * (SiV111xk)
    // )

    // (   (       (xSx*cr + xSy*sr)*eXX 
    //         +   (xSx*-sr + xSy*cr)*eXY 
    //         +   (xSz)*eXZ
    //     ) * (xSx*cr + xSy*sr) 
    //     + 
    //     (       (xSx*cr + xSy*sr)*eXY 
    //         +   (xSx*-sr + xSy*cr)*eYY 
    //         +   (xSz)*eYZ
    //     ) * (xSx*-sr + xSy*cr) 
    //     + 
    //     (       (xSx*cr + xSy*sr)*eXZ 
    //         +   (xSx*-sr + xSy*cr)*eYZ 
    //         + (xSz)*eZZ
    //     ) * (xSz)
    // )

    // public static void prepStrainSiVExprs(){
    //     // get rotated strain expressions
    //     String[][] RZstr = {{"cr", "-sr", "0"},
    //                         {"sr", "cr", "0"},
    //                         {"0", "0", "1"}};
    //     SymbMat RZ = new SymbMat(RZstr);

    //     // String[][] vars = new String[48][3];

    // }
    public static void main(String[] args) {
        long startTime = System.nanoTime();
        // 20250415 ported over from SymbMat.main
        // test for SiV rotation
        // rotation about z (to undo rxtal)
        String[][] RZstr = {{"cr", "-sr", "0"},
                            {"sr", "cr", "0"},
                            {"0", "0", "1"}};
        SymbMat RZ = new SymbMat(RZstr);

        // rotation from geom xyz to SiV basis
        // iSj = iSiV_j = jth component of SiV i-axis
        String[][] RSstr = {{"xSx", "xSy", "xSz"},
                            {"ySx", "ySy", "ySz"},
                            {"zSx", "zSy", "zSz"}};
        SymbMat RS = new SymbMat(RSstr);

        // strain tensor in sim basis
        String[][] eSstr = {{"eXX", "eXY", "eXZ"},
                            {"eXY", "eYY", "eYZ"},
                            {"eXZ", "eYZ", "eZZ"}};
        SymbMat eS = new SymbMat(eSstr);

        // RTot = RS*RZ
        // eSiV = RTot*eS*RTot.transpose
        // SymbMat A.times(B) = A*B
        SymbMat RTot = RS.times(RZ, true);
        SymbMat eSiV = RTot.times(eS, true).times(RTot.transpose(), false);
        // eSiV.show();
        String[][] eSiVDat = eSiV.getData();
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i <= j) {
                    System.out.println("eSiV_"+i+j);
                    System.out.println(eSiVDat[i-1][j-1]);
                }
            }
        }
        System.out.println("");

        prepStrainTensorExprs();

        prepSiVExprs();

        prepStrainRotSiVExprs();
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        System.out.println(duration);       // in ns
        System.out.println(duration*1E-3);  // in us
        System.out.println(duration*1E-6);  // in ms
        System.out.println(duration*1E-9);  // in s
        
        // convert to min
        double durMin = (double) Math.floor(duration*1E-9/60.0);
        double durSec = (double) (duration*1E-9)%60;
        System.out.println(String.format("%.0f mins %.2f sec", durMin, durSec));
    }
    

    // String[][] eStr = { { "eXX",  "eXY",  "eXZ"},
    //                     { "eXY",  "eYY",  "eYZ"},
    //                     { "eXZ",  "eYZ",  "eZZ"}};
    // SymbMat eMat = new SymbMat(eStr);

    // String[][] rRxt = { { "eXX",  "eXY",  "eXZ"},
    //                     { "eXY",  "eYY",  "eYZ"},
    //                     { "eXZ",  "eYZ",  "eZZ"}};
    // SymbMat eMat = new SymbMat(eStr);
}
