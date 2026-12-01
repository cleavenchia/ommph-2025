public class OldCodeBank {
    // transfer all old code here

    private static void oldCodePlot_setMPltGrp_20250717() {
        // // init disp/strain plot groups
        // public static void setMPltGrp(Model model, String exprIn) {
        //     String dset = "mdsetFull";
        //     String mecsol = model.param().get("mecsol");
            
        //     String xsectStr = model.param().get("xsect");
        //     String cpdset = "mdsetcpXY";
        //     model.result().dataset(cpdset).set("quickz", "th/2");
        //     if (xsectStr.equals("rect")){
        //         model.result().dataset(cpdset).set("quickz", "0");
        //     }
            
        //     String[] views = {"YZ", "XY"};

        //     HashMap<String, Integer> comptIdx = getComptIdxs();
            
        //     // generate sector labels and signs
        //     int xsymInt = Params.getParamEvalInt(model, "xsym");
        //     int ysymInt = Params.getParamEvalInt(model, "ysym");
        //     int zsymInt = Params.getParamEvalInt(model, "zsym");
        //     int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);
            
        //     System.out.println(Arrays.toString(secIdxList));
        //     String[] exprSecList = prepSecExprs(true, "solid", exprIn);
        //     System.out.println(Arrays.toString(exprSecList));
            
        //     // create plot group
        //     String pg = "m" + exprIn + "SurfSlc";
        //     model.result().create(pg, "PlotGroup3D");
        //     model.result(pg).label(pg);
        //     model.result(pg).set("data", dset);
            
        //     // create surface plots for sectors
        //     String mslc = "";
        //     for (String vw : views) {
        //         String ln = "line" + vw;
        //         model.result(pg).create(ln, "Line");

        //         for (int si : secIdxList) {
        //             String sec = SymOps.secLblLUT()[si];
                
        //             mslc = "surf" + vw + "_" + sec;
        //             model.result(pg).create(mslc, "Surface");
        //             model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
        //         }
        //     }

        //     // create image node for export
        //     imgDefaultSettings(model, "img"+pg, pg);

        //     // set default plot group settings
        //     model.result(pg).set("titletype", "manual");
        //     model.result(pg).set("title", "");
        //     model.result(pg).set("paramindicator", "");
        //     model.result(pg).set("showlegends", false);            
        //     model.result(pg).set("applyselectiontodatasetedges", false);
        //     model.result(pg).set("edges", false);
            
        //     // loop over sectors
        //     for (int si : secIdxList) {
        //         String sec = SymOps.secLblLUT()[si];
        //         String exprStr = exprSecList[si];
        //         // System.out.println(exprStr);
        //         for (String vw : views) {
        //             mslc = "surf" + vw + "_" + sec;
        //             String sdset = "mdsetcp" + vw;

        //             model.result(pg).feature(mslc).set("data", sdset);
        //             model.result(pg).feature(mslc).set("solutionparams", "parent");
        //             model.result(pg).feature(mslc).set("expr", exprStr);
        //             model.result(pg).feature(mslc).set("titletype", "none");
                    
        //             model.result(pg).feature(mslc).set("rangecoloractive", true);

        //             if (exprIn.equals("disp")) {
        //                 model.result(pg).feature(mslc).set("rangecolormin", 0);
        //                 model.result(pg).feature(mslc).set("rangecolormax", 1);
        //                 model.result(pg).feature(mslc).set("colortable", "Rainbow");
        //                 model.result(pg).feature(mslc).set("resolution", "normal");
        //             } else if (comptIdx.get(exprIn)>0) {
        //                 model.result(pg).feature(mslc).set("rangecolormin", -1);
        //                 model.result(pg).feature(mslc).set("rangecolormax", 1);
        //                 model.result(pg).feature(mslc).set("colortable", "WaveLightClassic");
        //                 // model.result(pg).feature(mslc).set("resolution", "extrafine");
        //                 model.result(pg).feature(mslc).set("resolution", "normal");
        //             }
                    
        //             String ln = "line" + vw;
        //             model.result(pg).feature(ln).set("data", sdset);
        //             model.result(pg).feature(ln).set("solutionparams", "parent");
        //             model.result(pg).feature(ln).set("expr", "1");
        //             model.result(pg).feature(ln).set("coloring", "uniform");
        //             model.result(pg).feature(ln).set("color", "black");
        //             model.result(pg).feature(ln).set("linetype", "line");
        //             model.result(pg).feature(ln).active(false);
                    
        //         }
        //     }
            
            
        //     for (String vw : views) {
        //         String ln = "line" + vw;
        //         model.result(pg).set("view", "viewNB" + vw);
        //         model.result(pg).feature(ln).active(true);
        //         model.result(pg).feature(ln).active(false);
        //         model.result(pg).run();
        //     }  
            
        // }
    }
    private static void oldCodePlot_setEPltGrp_20250717() {
        // // init E-field plot groups
        // public static void setEPltGrp(Model model, String exprIn) {
        //     String dset = "odsetFull";
        //     String optsol = model.param().get("optsol");
            
        //     String xsectStr = model.param().get("xsect");
        //     String cpdset = "odsetcpXY";
        //     model.result().dataset(cpdset).set("quickz", "th/2");
        //     if (xsectStr.equals("rect")){
        //         model.result().dataset(cpdset).set("quickz", "0");
        //     }
            
        //     String[] views = {"YZ", "XY"};
            
        //     // generate sector labels and signs
        //     int xsymInt = Params.getParamEvalInt(model, "xsym");
        //     int ysymInt = Params.getParamEvalInt(model, "ysym");
        //     int zsymInt = Params.getParamEvalInt(model, "zsym");
        //     int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);
            
        //     System.out.println("sec");
        //     String[] exprSecList = prepSecExprs(true, "ewfd", exprIn);
        //     System.out.println(Arrays.toString(exprSecList));
            
        //     // create plot group
        //     String pg = "o" + exprIn + "SurfSlc";
        //     model.result().create(pg, "PlotGroup3D");
        //     model.result(pg).label(pg);
        //     model.result(pg).set("data", dset);
            
        //     // create surface plots for sectors
        //     String mslc = "";
        //     for (String vw : views) {
        //         String ln = "line" + vw;
        //         model.result(pg).create(ln, "Line");

        //         for (int si : secIdxList) {
        //             String sec = SymOps.secLblLUT()[si];
                
        //             mslc = "surf" + vw + "_" + sec;
        //             model.result(pg).create(mslc, "Surface");
        //             model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
        //         }
        //     }

        //     // create image node for export
        //     imgDefaultSettings(model, "img"+pg, pg);

        //     // set default plot group settings
        //     model.result(pg).set("titletype", "manual");
        //     model.result(pg).set("title", "");
        //     model.result(pg).set("paramindicator", "");
        //     model.result(pg).set("showlegends", false);            
        //     model.result(pg).set("applyselectiontodatasetedges", false);
        //     model.result(pg).set("edges", false);
            
        //     // loop over sectors
        //     for (int si : secIdxList) {
        //         String sec = SymOps.secLblLUT()[si];
        //         String exprStr = exprSecList[si];

        //         for (String vw : views) {
        //             mslc = "surf" + vw + "_" + sec;
        //             String sdset = "odsetcp" + vw;

        //             model.result(pg).feature(mslc).set("data", sdset);
        //             model.result(pg).feature(mslc).set("solutionparams", "parent");
        //             model.result(pg).feature(mslc).set("expr", exprStr);
        //             model.result(pg).feature(mslc).set("titletype", "none");
                    
        //             model.result(pg).feature(mslc).set("rangecoloractive", true);

        //             if (exprIn.equals("normE")) {
        //                 model.result(pg).feature(mslc).set("rangecolormin", 0);
        //                 model.result(pg).feature(mslc).set("rangecolormax", 1);
        //                 model.result(pg).feature(mslc).set("colortable", "Rainbow");
        //                 model.result(pg).feature(mslc).set("resolution", "normal");
        //             } else if (exprIn.equals("Ex") || exprIn.equals("Ey") || exprIn.equals("Ez")) {
        //                 model.result(pg).feature(mslc).set("rangecolormin", -1);
        //                 model.result(pg).feature(mslc).set("rangecolormax", 1);
        //                 model.result(pg).feature(mslc).set("colortable", "WaveLightClassic");
        //                 // model.result(pg).feature(mslc).set("resolution", "extrafine");
        //                 model.result(pg).feature(mslc).set("resolution", "normal");
        //             }
                    
        //             String ln = "line" + vw;
        //             model.result(pg).feature(ln).set("data", sdset);
        //             model.result(pg).feature(ln).set("solutionparams", "parent");
        //             model.result(pg).feature(ln).set("expr", "1");
        //             model.result(pg).feature(ln).set("coloring", "uniform");
        //             model.result(pg).feature(ln).set("color", "black");
        //             model.result(pg).feature(ln).set("linetype", "line");
        //             model.result(pg).feature(ln).active(false);
                    
        //         }
        //     }
            
            
        //     for (String vw : views) {
        //         String ln = "line" + vw;
        //         model.result(pg).set("view", "viewAll" + vw);
        //         model.result(pg).feature(ln).active(true);

        //         model.result(pg).feature(ln).active(false);
        //         model.result(pg).run();
        //     }  

        // }
    }

    
    private static void oldCodeSymOps_olderImplementation_20250717() {
        // // original implementation below - to deprecate:
        // // added 20250409
        // public static int[] secIndArrSize(int xsymInt, int ysymInt, int zsymInt) {
        //     // returns array {Nr, Nc}, with Nr rows and Nc columns
        //     // Nr = no. of allowed sectors
        //     // Nc = 1/2/3 = no. of specified symmetries
        //     // int xsymInt = Params.getParamEvalInt(model, "xsym");
        //     // int ysymInt = Params.getParamEvalInt(model, "ysym");
        //     // int zsymInt = Params.getParamEvalInt(model, "zsym");

        //     // get total no. of columns needed
        //     int Nc = xsymInt + ysymInt + zsymInt;
        //     int Nr = (int) Math.pow(2, Nc);

        //     return new int[] {Nr, Nc};

        // }

        // // added 20250409
        // public static String[] getSymSecLbls(int xsymInt, int ysymInt, int zsymInt) {
        //     // get list of symmetry labels, e.g. XpYp, XmYp, ...
        //     // where m/p = +/-
        //     // int xsymInt = Params.getParamEvalInt(model, "xsym");
        //     // int ysymInt = Params.getParamEvalInt(model, "ysym");
        //     // int zsymInt = Params.getParamEvalInt(model, "zsym");

        //     // get total no. of sectors 
        //     int Nc = xsymInt + ysymInt + zsymInt;
        //     int Nsec = (int) Math.pow(2, Nc);
        //     String[] symSecLblList = new String[Nsec];
        //     String[] lbls = new String[] {"p", "m"};
        //     int cnt = 0;

        //     for (int i=0; i<=xsymInt; i++) {
        //         for (int j=0; j<=ysymInt; j++) {
        //             for (int k=0; k<=zsymInt; k++) {
        //                 symSecLblList[cnt] = "X" + lbls[i] + "Y" + lbls[j] + "Z" + lbls[k];
        //                 // System.out.println(symSecLblList[cnt]);
        //                 cnt += 1;
        //             }
        //         }
        //     }

        //     return symSecLblList;
        // }

        // public static String convPMtoSgnStr(String s) {
        //     // convert "p"/"m" to "+"/"-" (string)
        //     String sOut = "";
        //     if (s.equals("p")) {
        //         sOut = " ";
        //     } else if (s.equals("m")) {
        //         sOut = "-";
        //     }
        //     return sOut;
        // }

        // // overload with char arg
        // public static String convPMtoSgnStr(char c) {
        //     // convert "p"/"m" to "+"/"-" (string)
        //     String sOut = "";
        //     String s = String.valueOf(c);
        //     if (s.equals("p")) {
        //         sOut = "+";
        //     } else if (s.equals("m")) {
        //         sOut = "-";
        //     }
        //     return sOut;
        // }

        // public static int convPMtoSgnInt(String s, boolean signed) {
        //     // convert "p"/"m" to +/- 1 (if signed == true) or 1/0 (if signed == false)
        //     int sOut = 0;
        //     if (s.equals("p")) {
        //         sOut = 1;
        //     } else if (s.equals("m")) {
        //         sOut = 0;
        //     }

        //     if (signed) {
        //         sOut = 2*sOut - 1;
        //     }
        //     return sOut;
        // }

        /* cut and pasted from main: */

        // // displacement in sectors
        // String[] uvw = {"u", "v", "w"};
        // // String[] uvw = {"", "", ""};
        // String[][] outArr = uvwSecPre(uvw);
        // System.out.println("uvwSecPre");
        // for (int i=0; i<8; i++) {
        //     System.out.println( outArr[i][0] + "    " + 
        //                         outArr[i][1] + "    " + 
        //                         outArr[i][2]);
        //     System.out.println("");
        // }

        // // strain in sectors
        // String[] eVo = {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        // // String[] eVo = {"", "", "", "", "", ""};
        // String[][] eoutArr = eVoSecPre(eVo);
        // System.out.println("eVoSecPre");
        // for (int i=0; i<8; i++) {
        //     String outStr = "";
        //     for (int j=0; j<6; j++) {
        //         outStr += eoutArr[i][j] + "    ";
        //     }
        //     System.out.println(outStr);
        //     System.out.println("");
        // }

        // // E-fieled in sectors
        // String[] exyz = {"Ex", "Ey", "Ez"};
        // // String[] uvw = {"", "", ""};
        // String[][] outArr1 = oExyzSecPre(exyz);
        // System.out.println("oExyzSecPre");
        // for (int i=0; i<8; i++) {
        //     System.out.println( outArr1[i][0] + "    " + 
        //                         outArr1[i][1] + "    " + 
        //                         outArr1[i][2]);
        //     System.out.println("");
        // }
        
        // System.out.println(Arrays.toString(secIndArrSize(xsymInt, ysymInt, zsymInt)));
        // System.out.println(Arrays.toString(getSymSecLbls(xsymInt, ysymInt, zsymInt)));

        // String[] symSecLblList = getSymSecLbls(xsymInt, ysymInt, zsymInt);
        // for (int li=0; li<symSecLblList.length; li++) {
        //     String symSecLbl = symSecLblList[li];
        //     // String outStr =  symSecLbl + " ";
        //     for (int n=1; n<symSecLbl.length(); n += 2) {
        //         // outStr = outStr + n + " ";
        //         char xSgnC = symSecLbl.charAt(n);
        //         String xSgn = String.valueOf(xSgnC);
        //         String outStr =  symSecLbl + " " + n + " " + xSgn + " ";

        //         outStr = outStr + convPMtoSgnStr(xSgn) + " " + convPMtoSgnStr(xSgnC) 
        //                 + " " + convPMtoSgnInt(xSgn, true) 
        //                 + " " + convPMtoSgnInt(xSgn, false);
        //         System.out.println(outStr);
        //     }
        //     // char xSgnC = symSecLblList[li].charAt(1);
        //     // String xSgn = String.valueOf(xSgnC);
        //     // System.out.println(xSgn + " " + xSgn.equals("p"));
        // }

        // // test new LUT
        // String[][] outArr = symSecDispLUT();
        // for (int i=0; i<outArr.length; i++) {
        //     System.out.println(Arrays.toString(outArr[i]));
        // }
        // System.out.println("");

        // // test new LUT
        // String[][] outArr2 = symSecStrainLUT();
        // for (int i=0; i<outArr.length; i++) {
        //     System.out.println(Arrays.toString(outArr2[i]));
        // }
    }

    private static void oldCodeSymOps_secStrainSgnLUT_20250717() {
        // public static String[][] secStrainSgnLUT(){
        //     // create LUT to get sign flips when mirroring strain components
        //     // array[i] = sign flips in sector ifor eXX, eYY, eZZ, eYZ, eXZ, eXY (Voigt ordering)
        //     return new String[][] { { "",  "",  "",  "",  "",  ""},
        //                             { "",  "",  "", "-", "-",  ""},
        //                             { "",  "",  "", "-",  "", "-"},
        //                             { "",  "",  "",  "", "-", "-"},
        //                             { "",  "",  "",  "", "-", "-"},
        //                             { "",  "",  "", "-",  "", "-"},
        //                             { "",  "",  "", "-", "-",  ""},
        //                             { "",  "",  "",  "",  "",  ""}};
        // }
    }

    private static void oldCodeSymOps_dispSgnFlipLUT_20250717() {
        // public static String[][] dispSgnFlipLUT() {
        //     // create LUT to get sign flips when mirroring displacement components
        //     // e.g. u(-x) = -p*u(x), p = mecBCx = +/-1
        //     //      u(-y) =  q*u(y), q = mecBCy = +/-1
        //     // LUT[i], i=1,2,3 gives sign flips for u, v, w
        //     // LUT[0][j], j=1,2,3 gives sign flips for u in x, y, z directions
        //     return new String[][] { {"-", "", ""},
        //                             {"", "-", ""},
        //                             {"", "", "-"}};
        // }
    }

    private static void oldCodeSymOps_getSgnStrFromSecLbl_20250717() {
        // public static String[] getSgnStrFromSecLbl(String lbl) {
        //     // get sector signs {"+", "-", "+"} from sector labels XpYmZp
        //     String[] dirns = {"X", "Y", "Z"};
        //     String[] secSgnList = new String[3];
        //     for (int i=0; i<dirns.length; i++) {
        //         int idx = lbl.indexOf(dirns[i]);
        //         char c = lbl.charAt(idx+1);
        //         String sgn = convPMtoSgnStr(c);
        //         secSgnList[i] = sgn;
        //     }
        //     return secSgnList;

        // }
    }

    private static void oldCodeSymOps_convSymIdxToBin_20250717() {
        // public static int convSymIdxToBin(int xsymIdx, int ysymIdx, int zsymIdx) {
        //     return xsymIdx*4 + ysymIdx*2 + zsymIdx*1;
        // }
    }

    private static void oldCodeSymOps_symSecStrainLUT_20250717() {
        // public static String[][] symSecStrainLUT(){
        //     // create LUT to get prefactor for strain for specified symmetry sector
        //     // indexed by [si][vi] 
        //     // where si = 0,...,7 are sector indices corresponding to XpYpZp,...,XmYmZm
        //     // and vi = 0,...,5 corresponds to Voigt compts of strain (eXX, eYY, eZZ, eYZ, eXZ, eXY)
    
        //     // target output:
        //     // sec            eXX         eYY         eZZ        eYZ        eXZ        eXY
        //     // ---------------------------------------------------------------------------
        //     // XpYpZp         (1)         (1)         (1)        (1)        (1)        (1)
        //     // XpYpZm          pz          pz          pz        -pz        -pz         pz
        //     // XpYmZp       py          py          py        -py         py        -py   
        //     // XpYmZm       py*pz       py*pz       py*pz      py*pz     -py*pz     -py*pz
        //     // XmYpZp    px*         px*         px*        px*       -px*       -px*     
        //     // XmYpZm    px*   pz    px*   pz    px*   pz  -px*   pz   px*   pz  -px*   pz
        //     // XmYmZp    px*py       px*py       px*py     -px*py     -px*py      px*py   
        //     // XmYmZm    px*py*pz    px*py*pz    px*py*pz   px*py*pz   px*py*pz   px*py*pz
        //     // ---------------------------------------------------------------------------
        //     int Nsec = 8;
        //     int Nvo = 6;
        //     String[][] outArr = new String[Nsec][Nvo];
        //     String[][] sgns = { {  "",  "",  ""},
        //                         { "-", "-",  ""},
        //                         { "-",  "", "-"},
        //                         {  "", "-", "-"},
        //                         {  "", "-", "-"},
        //                         { "-",  "", "-"},
        //                         { "-", "-",  ""},
        //                         {  "",  "",  ""}};
    
        //     // loop over sector
        //     for (int si=0; si<Nsec; si++) {
        //         // convert XYZ p/m to ijk 0/1
        //         int i = si/4;
        //         int j = (si%4) / 2;
        //         int k = (si%4) % 2;
    
        //         // get cartesian indices from voigt
        //         int[][] cartIJs = new int[6][2];
        //         for (int vi=0; vi<Nvo; vi++) {
        //             int[] cartIJ = TensorOps.getCart2DFrVo1D(vi+1);
        //             cartIJs[vi] = cartIJ;
        //         }
    
                
        //         // loop over voigt indices
        //         // static components (XX, YY, ZZ)
        //         for (int vi=0; vi<Nvo; vi++) {
        //             String fac = "";
        //             if (i==1) {fac = fac + "px*";} else {fac = fac + "1*";} 
        //             if (j==1) {fac = fac + "py*";} else {fac = fac + "1*";} 
        //             if (k==1) {fac = fac + "pz";}  else {fac = fac + "1";} 
        //             if (vi < 3) {
        //                 outArr[si][vi] = fac;
        //             } else {
        //                 outArr[si][vi] = sgns[si][vi-3] + fac;
        //             }
        //         }
    
        //         // // shear components (YZ, XZ, XY)
        //         // for (int vi=3; vi<Nvo; vi++) {
        //         //     String fac = "";
        //         //     if (i==1) {fac = fac + "px*";} else {fac = fac + "1*";} 
        //         //     if (j==1) {fac = fac + "py*";} else {fac = fac + "1*";} 
        //         //     if (k==1) {fac = fac + "pz";}  else {fac = fac + "1";}
                    
        //         // }
        //     }
        //     // System.out.println("done");
        //     return outArr;
    
        // }
    }

    private static void oldCodeSymOps_symSecDispLUT_20250717() {
        // // to deprecate in favor of uvwSecExprs
        // public static String[][] symSecDispLUT(){
        //     // create LUT to get prefactor for displacement for specified symmetry sector
        //     // indexed by [si][di] 
        //     // where si = 0,...,7 are sector indices corresponding to XpYpZp,...,XmYmZm
        //     // and di = 0,1,2 corresponds to u, v, w-compts of displacement
        //     // return new String[][] { {"", "", ""},                               // XpYpZp
        //     //                         {       "pz",        "pz",       "-pz"},    // XpYpZm
        //     //                         {    "py"   ,    "-py",        "py"   },    // XpYmZp
        //     //                         {    "py*pz",    "-py*pz",    "-py*pz"},    // XpYmZm
        //     //                         {"-px"      ,  "px",        "px"      },    // XmYpZp
        //     //                         {"-px*pz"   ,  "px*pz"   , "-px*pz"   },    // XmYpZm
        //     //                         {"-px*py"   , "-px*py"   , " px*py"   },    // XmYmZp
        //     //                         {"-px*py*pz", "-px*py*pz", "-px*py*pz"}};   // XmYmZm

        //     // [done] automate in future
        //     int Nsec = 8;
        //     int Ndim = 3;
        //     String[][] outArr = new String[Nsec][Ndim];
        //     // sign change factors: [i][j] corresponds to parity change of disp compt j 
        //     // due to coord flip in direction i
        //     String[][] factors = {  {"-px",  "px",  "px"},
        //                             { "py", "-py",  "py"},
        //                             { "pz",  "pz", "-pz"}};
            
        //     // loop over sector
        //     for (int si=0; si<Nsec; si++) {
        //         // convert XYZ p/m to ijk 0/1
        //         int i = si/4;
        //         int j = (si%4) / 2;
        //         int k = (si%4) % 2;
                
        //         // loop over u, v, w
        //         for (int di=0; di<Ndim; di++) {
        //             String fac = "";
        //             if (i==1) {fac = fac + factors[0][di] + "*";} else {fac = fac + "1*";} 
        //             if (j==1) {fac = fac + factors[1][di] + "*";} else {fac = fac + "1*";} 
        //             if (k==1) {fac = fac + factors[2][di];}       else {fac = fac + "1";} 
        //             // System.out.println(""+si+i+j+k+" "+di+" "+fac);
        //             outArr[si][di] = fac;
        //         }
        //     }

        //     return outArr;

        // }
    }
    private static void oldCodeSymOps_oExyzSecPre_20250717() {
        // // 20250407: to deprecate in favor of vecSecPre
        // public static String[][] oExyzSecPre(String[] uvw) {
        //     // generate displacement in XlYlZl sector
        //     // if l = m, (u,v,w) --> sym*parity*(u,v,w)
        //     int Nsec = 8;
        //     int Ncomps = 3;
        //     String[][] outArr = new String[Nsec][Ncomps];

        //     // init disp vector
        //     // String[] uvw = {"u", "v", "w"};
        //     SymbMat uvec = new SymbMat(3, 1);
        //     // uvec.withVector(uvw);

        //     // init parity ops
        //     SymbMat px1 = parity("x", "ox");
        //     SymbMat py1 = parity("y", "oy");
        //     SymbMat pz1 = parity("z", "oz");

            
        //     for (int si=0; si<Nsec; si++) {
        //         // convert XYZ p/m to ijk 0/1
        //         int i = si/4;
        //         int j = (si%4) / 2;
        //         int k = (si%4) % 2;

        //         // System.out.println(""+i+j+k);
        //         // uvec = new SymbMat(3, 1);
        //         uvec.withVector(uvw);

        //         // if sector sign label is m, apply parity with sym
        //         if (i==1) {uvec = px1.times(uvec, true);}
        //         if (j==1) {uvec = py1.times(uvec, true);}
        //         if (k==1) {uvec = pz1.times(uvec, true);}

        //         // remove brackets
        //         for (int di=0; di<Ncomps; di++) {
        //             String outStr = formatBracNeg(uvec.getData()[di][0]);
        //             outStr = getPrefac(outStr);
        //             outArr[si][di] = outStr;                
        //         }
        //     }

        //     return outArr;
        // }
    }
    private static void oldCodeSymOps_eVoSecPre_20250717() {
        // public static String[][] eVoSecPre(String[] eVo) {
        //     // generate strain in XlYlZl sector
        //     // if l = m, (u,v,w) --> sym*parity*(u,v,w) and (x,y,z) --> parity*(x,y,z)
        //     // effective rotation: {eij} --> sym*parity*{eij}*parity
        //     // then reshape 3x3 {eij} tensor to 6x1 {eVo} Voigt vector
        //     int Nsec = 8;
        //     int Ncomps = 6;
        //     String[][] outArr = new String[Nsec][Ncomps];
    
        //     // init strain tensor in cartesian
        //     String[][] eStr = { {eVo[0], eVo[5], eVo[4]},
        //                         {eVo[5], eVo[1], eVo[3]},
        //                         {eVo[4], eVo[3], eVo[2]}};
        //     // String[][] eStr = { { "eXX",  "eXY",  "eXZ"},
        //     //                     { "eXY",  "eYY",  "eYZ"},
        //     //                     { "eXZ",  "eYZ",  "eZZ"}};
    
        //     // init parity ops
        //     SymbMat px1 = parity("x", "px");
        //     SymbMat py1 = parity("y", "py");
        //     SymbMat pz1 = parity("z", "pz");
    
        //     SymbMat px0 = parity("x", "");
        //     SymbMat py0 = parity("y", "");
        //     SymbMat pz0 = parity("z", "");
    
        //     for (int si=0; si<Nsec; si++) {
        //         // convert XYZ p/m to ijk 0/1
        //         int i = si/4;
        //         int j = (si%4) / 2;
        //         int k = (si%4) % 2;
    
        //         SymbMat eMat = new SymbMat(eStr);
    
        //         // if sector sign label is m, apply parity with sym
        //         if (i==1) {eMat = px1.times(eMat, true).times(px0, true);}
        //         if (j==1) {eMat = py1.times(eMat, true).times(py0, true);}
        //         if (k==1) {eMat = pz1.times(eMat, true).times(pz0, true);}
    
        //         // format
        //         for (int vi=0; vi<Ncomps; vi++) {
        //             // get voigt component
        //             int[] ij = TensorOps.getCart2DFrVo1D(vi+1);
        //             int ie = ij[0] - 1;
        //             int je = ij[1] - 1;
        //             String outStr = formatBracNeg(eMat.getData()[ie][je]);
        //             outStr = getPrefac(outStr);
        //             outArr[si][vi] = outStr;                
        //         }
        //     }
    
    
    
        //     return outArr;
        // }
    }
    private static void oldCodeSymOps_uvwSecPre_20250717() {
        // // 20250407: to deprecate in favor of vecSecPre
        // public static String[][] uvwSecPre(String[] uvw) {
        //     // generate displacement in XlYlZl sector
        //     // if l = m, (u,v,w) --> sym*parity*(u,v,w)
        //     int Nsec = 8;
        //     int Ncomps = 3;
        //     String[][] outArr = new String[Nsec][Ncomps];

        //     // init disp vector
        //     // String[] uvw = {"u", "v", "w"};
        //     SymbMat uvec = new SymbMat(3, 1);
        //     // uvec.withVector(uvw);

        //     // init parity ops
        //     SymbMat px1 = parity("x", "px");
        //     SymbMat py1 = parity("y", "py");
        //     SymbMat pz1 = parity("z", "pz");

            
        //     for (int si=0; si<Nsec; si++) {
        //         // convert XYZ p/m to ijk 0/1
        //         int i = si/4;
        //         int j = (si%4) / 2;
        //         int k = (si%4) % 2;

        //         // System.out.println(""+i+j+k);
        //         // uvec = new SymbMat(3, 1);
        //         uvec.withVector(uvw);

        //         // if sector sign label is m, apply parity with sym
        //         if (i==1) {uvec = px1.times(uvec, true);}
        //         if (j==1) {uvec = py1.times(uvec, true);}
        //         if (k==1) {uvec = pz1.times(uvec, true);}

        //         // remove brackets
        //         for (int di=0; di<Ncomps; di++) {
        //             String outStr = formatBracNeg(uvec.getData()[di][0]);
        //             outStr = getPrefac(outStr);
        //             outArr[si][di] = outStr;                
        //         }
        //     }

        //     return outArr;
        // }
    }
    private static void oldCodePlot_gSiVSurfSlc1_20250717() {
        // // backup; to deprecate
        // public static void gSiVSurfSlc1(Model model, String[] orientations, String outdir) {
        //     String dset = "mdsetFull";

        //     String xsectStr = model.param().get("xsect");
        //     String cpdset = "mdsetcpXY";
        //     model.result().dataset(cpdset).set("quickz", "th/2");
        //     if (xsectStr.equals("rect")){
        //         model.result().dataset(cpdset).set("quickz", "th/2-100e-9");
        //     }
        //     // test
        //     // System.out.println("cpdset set quickz");

        //     String[] views = {"XY", "YZ"};
        //     // String[] orientations = {"111", "m111", "m1m11", "1m11"};

        //     // check if orientations are specified correctly
        //     String errmsg = "";
        //     for (String ors : orientations) {
        //         boolean strIs111 = ors.equals("111");
        //         boolean strIsm111 = ors.equals("m111");
        //         boolean strIsm1m11 = ors.equals("m1m11");
        //         boolean strIs1m11 = ors.equals("1m11");
        //         if (!strIs111 && !strIsm111 && !strIsm1m11 && !strIs1m11) {
        //             errmsg += String.format("%s, ", ors);
        //         }
        //     }
        //     if (!errmsg.isBlank()) {
        //         errmsg = "Specified orientation(s): " + errmsg + " should be one of {111, m111, m1m11, 1m11}";
        //         throw new RuntimeException(errmsg);
        //     }

        //     String mecsol = model.param().get("mecsol");
        //     double[] wms = Results.getEigFreqs(model, mecsol);

        //     // generate sector labels and signs
        //     int xsymInt = Params.getParamEvalInt(model, "xsym");
        //     int ysymInt = Params.getParamEvalInt(model, "ysym");
        //     int zsymInt = Params.getParamEvalInt(model, "zsym");
        //     int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        //     double[][] gMaxOriModes = CalcSiV.getgSiVMax(model);

        //     // test
        //     // System.out.println(Arrays.deepToString(gMaxOriModes));

        //     // String[] strainComps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        //     // String[][] eSecList = prepStrainCompSecExprs(true);
        //     for (int iOri=0; iOri<orientations.length; iOri++) {
        //         String ori = orientations[iOri];
            
        //         String exprIn = "gSiV";
        //         String pg = exprIn + ori + "SurfSlc";

        //         // use symbolic exps
        //         SymbExp exprS = new SymbExp(exprIn);
        //         SymbExp exprCMax = exprS.brac("compt.maxNB");
        //         SymbExp exprMax = exprS.brac("max");
        //         SymbExp exprTtl = exprS;//.div(exprMax);
        //         SymbExp evalExprCMax = exprCMax.brac("eval");
        //         SymbExp evalDispCMax = new SymbExp("solid.disp").brac("compt.maxNB").brac("eval");

        //         // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
                

        //         // create pg and slices
        //         model.result().create(pg, "PlotGroup3D");
        //         model.result(pg).label(exprIn + ori + ", Surface");
        //         model.result(pg).set("data", dset);
        //         // System.out.println("created pg " + pg);

        //         String mslc = "";
        //         for (String vw : views) {
        //             String ln = "line" + vw;
        //             model.result(pg).create(ln, "Line");
        //             // test
        //             // System.out.println("created " + ln);

        //             for (int si : secIdxList) {
        //                 String sec = SymOps.secLblLUT()[si];
                    
        //                 mslc = "surf" + vw + "_" + sec;
        //                 model.result(pg).create(mslc, "Surface");
        //                 model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
        //                 // System.out.println("created surface " + vw + "" + mslc);
        //             }
        //         }

        //         // create image node for export
        //         imgDefaultSettings(model, "img"+pg, pg);

        //         // loop over indices
        //         // only do set methods here
        //         // int iMax = model.result(pg).getStepCount(0);

        //         // int iMax = model.sol(mecsol).getSize()[1];
        //         // for (int i=1; i<=iMax; i++) {
                
        //         // 20250516: changed to plot for localized modes
        //         for (int i : getModeIdxsToPlot(model)) {
        //         // for (int i=16; i<=16; i++) {
        //             // System.out.println("plot mode "+i);
        //             String titleStr = "gSiV <" + ori + ">"
        //                             + ", max(gSiV <" + ori + ">)"
        //                             + "=" + String.format("%.3f", gMaxOriModes[iOri][i-1]/1e6)
        //                             + " MHz"
        //                             // + evalExprCMax.getString() 
        //                             // + ", "
        //                             // + "max(disp) = " 
        //                             // + evalDispCMax.getString()
        //                             ;
        //             // System.out.println(titleStr);
                    
        //             // set eigenmode index to plot:
        //             model.result(pg).set("looplevel", i);
        //             model.result(pg).set("titletype", "manual");
        //             model.result(pg)
        //                 .set("title", titleStr);
        //             model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
        //             model.result(pg).set("showlegends", false);
        //             model.result(pg).set("applyselectiontodatasetedges", false);
        //             model.result(pg).set("edges", false);
                    
        //             // loop over sectors
        //             for (int si : secIdxList) {
        //                 String sec = SymOps.secLblLUT()[si];
        //                 // String exprStr = eSecList[si][ei];
        //                 String exprStr = exprIn + ori + sec;

        //                 for (String vw : views) {
        //                     mslc = "surf" + vw + "_" + sec;
        //                     String sdset = "mdsetcp" + vw;

        //                     // System.out.println(mslc + " " + exprStr);
        //                     model.result(pg).feature(mslc).set("data", sdset);
        //                     // model.result(pg).feature(mslc).set("looplevel", i);
        //                     model.result(pg).feature(mslc).set("solutionparams", "parent");
        //                     model.result(pg).feature(mslc).set("expr", exprStr);
        //                     model.result(pg).feature(mslc).set("titletype", "none");
                            
        //                     model.result(pg).feature(mslc).set("rangecoloractive", true);
        //                     model.result(pg).feature(mslc).set("rangecolormin", 0);
                            
        //                     model.result(pg).feature(mslc).set("rangecolormax", gMaxOriModes[iOri][i-1]);
        //                     model.result(pg).feature(mslc).set("colortable", "ThermalClassic");
        //                     model.result(pg).feature(mslc).set("resolution", "extrafine");

        //                     String ln = "line" + vw;
        //                     model.result(pg).feature(ln).set("data", sdset);
        //                     model.result(pg).feature(ln).set("solutionparams", "parent");
        //                     model.result(pg).feature(ln).set("expr", "1");
        //                     model.result(pg).feature(ln).set("coloring", "uniform");
        //                     model.result(pg).feature(ln).set("color", "black");
        //                     model.result(pg).feature(ln).set("linetype", "line");
        //                     model.result(pg).feature(ln).active(false);
        //                 }
        //             }

        //             // TODO: replace index i with actual frequency
        //             Utils.createDir(outdir);
        //             for (String vw : views) {
        //                 String fnameStr = String.format("%s%s_wm%.2fGHz_%s.png",
        //                                             exprIn, ori, wms[i-1]*1E-9, vw);
        //                 // String fnameStr = exprIn + ori + "_" + i + "_" + vw + ".png";
        //                 String ln = "line" + vw;
        //                 model.result(pg).set("view", "viewNB" + vw);
        //                 model.result(pg).feature(ln).active(true);
        //                 model.result(pg).run();

        //                 model.result().export("img"+pg)
        //                     .set("grid", false)
        //                     .set("pngfilename", outdir + "\\" + fnameStr);
        //                 model.result().export("img"+pg).run();
        //                 System.out.println("export: "+ outdir + "\\" + fnameStr);

        //                 model.result(pg).feature(ln).active(false);
        //                 model.result(pg).run();
        //             }  
        //         }
        //     }



            

        // }
    }
    private static void oldCodePlot_gSiVSurfSlc_20250717() {
        // // to deprecate
        // public static void gSiVSurfSlc(Model model, String outdir) {
        //     String dset = "mdsetFull";

        //     String xsectStr = model.param().get("xsect");
        //     String cpdset = "mdsetcpXY";
        //     model.result().dataset(cpdset).set("quickz", "th/2");
        //     if (xsectStr.equals("rect")){
        //         model.result().dataset(cpdset).set("quickz", "th/2-100e-9");
        //     }
        //     // test
        //     // System.out.println("cpdset set quickz");

        //     String[] views = {"XY", "YZ"};
        //     String[] orientations = {"111", "m111", "m1m11", "1m11"};

        //     String mecsol = model.param().get("mecsol");
        //     double[] wms = Results.getEigFreqs(model, mecsol);

        //     // generate sector labels and signs
        //     int xsymInt = Params.getParamEvalInt(model, "xsym");
        //     int ysymInt = Params.getParamEvalInt(model, "ysym");
        //     int zsymInt = Params.getParamEvalInt(model, "zsym");
        //     int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        //     double[][] gMaxOriModes = CalcSiV.getgSiVMax(model);

        //     // test
        //     // System.out.println(Arrays.deepToString(gMaxOriModes));

        //     // String[] strainComps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        //     // String[][] eSecList = prepStrainCompSecExprs(true);
        //     for (int iOri=0; iOri<orientations.length; iOri++) {
        //         String ori = orientations[iOri];
            
        //         String exprIn = "gSiV";
        //         String pg = exprIn + ori + "SurfSlc";

        //         // use symbolic exps
        //         SymbExp exprS = new SymbExp(exprIn);
        //         SymbExp exprCMax = exprS.brac("compt.maxNB");
        //         SymbExp exprMax = exprS.brac("max");
        //         SymbExp exprTtl = exprS;//.div(exprMax);
        //         SymbExp evalExprCMax = exprCMax.brac("eval");
        //         SymbExp evalDispCMax = new SymbExp("solid.disp").brac("compt.maxNB").brac("eval");

        //         // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
                

        //         // create pg and slices
        //         model.result().create(pg, "PlotGroup3D");
        //         model.result(pg).label(exprIn + ori + ", Surface");
        //         model.result(pg).set("data", dset);
        //         // System.out.println("created pg " + pg);

        //         String mslc = "";
        //         for (String vw : views) {
        //             String ln = "line" + vw;
        //             model.result(pg).create(ln, "Line");
        //             // test
        //             // System.out.println("created " + ln);

        //             for (int si : secIdxList) {
        //                 String sec = SymOps.secLblLUT()[si];
                    
        //                 mslc = "surf" + vw + "_" + sec;
        //                 model.result(pg).create(mslc, "Surface");
        //                 model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
        //                 // System.out.println("created surface " + vw + "" + mslc);
        //             }
        //         }

        //         // create image node for export
        //         imgDefaultSettings(model, "img"+pg, pg);

        //         // loop over indices
        //         // only do set methods here
        //         /// int iMax = model.result(pg).getStepCount(0);

        //         // int iMax = model.sol(mecsol).getSize()[1];
        //         // for (int i=1; i<=iMax; i++) {
                
        //         // 20250516: changed to plot for localized modes
        //         for (int i : getModeIdxsToPlot(model)) {
        //         // for (int i=16; i<=16; i++) {
        //             // System.out.println("plot mode "+i);
        //             String titleStr = "gSiV <" + ori + ">"
        //                             + ", max(gSiV <" + ori + ">)"
        //                             + "=" + String.format("%.3f", gMaxOriModes[iOri][i-1]/1e6)
        //                             + " MHz"
        //                             // + evalExprCMax.getString() 
        //                             // + ", "
        //                             // + "max(disp) = " 
        //                             // + evalDispCMax.getString()
        //                             ;
        //             // System.out.println(titleStr);
                    
        //             // set eigenmode index to plot:
        //             model.result(pg).set("looplevel", i);
        //             model.result(pg).set("titletype", "manual");
        //             model.result(pg)
        //                 .set("title", titleStr);
        //             model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
        //             model.result(pg).set("showlegends", false);
        //             model.result(pg).set("applyselectiontodatasetedges", false);
        //             model.result(pg).set("edges", false);
                    
        //             // loop over sectors
        //             for (int si : secIdxList) {
        //                 String sec = SymOps.secLblLUT()[si];
        //                 // String exprStr = eSecList[si][ei];
        //                 String exprStr = exprIn + ori + sec;

        //                 for (String vw : views) {
        //                     mslc = "surf" + vw + "_" + sec;
        //                     String sdset = "mdsetcp" + vw;

        //                     // System.out.println(mslc + " " + exprStr);
        //                     model.result(pg).feature(mslc).set("data", sdset);
        //                     // model.result(pg).feature(mslc).set("looplevel", i);
        //                     model.result(pg).feature(mslc).set("solutionparams", "parent");
        //                     model.result(pg).feature(mslc).set("expr", exprStr);
        //                     model.result(pg).feature(mslc).set("titletype", "none");
                            
        //                     model.result(pg).feature(mslc).set("rangecoloractive", true);
        //                     model.result(pg).feature(mslc).set("rangecolormin", 0);
                            
        //                     model.result(pg).feature(mslc).set("rangecolormax", gMaxOriModes[iOri][i-1]);
        //                     model.result(pg).feature(mslc).set("colortable", "ThermalClassic");
        //                     model.result(pg).feature(mslc).set("resolution", "extrafine");

        //                     String ln = "line" + vw;
        //                     model.result(pg).feature(ln).set("data", sdset);
        //                     model.result(pg).feature(ln).set("solutionparams", "parent");
        //                     model.result(pg).feature(ln).set("expr", "1");
        //                     model.result(pg).feature(ln).set("coloring", "uniform");
        //                     model.result(pg).feature(ln).set("color", "black");
        //                     model.result(pg).feature(ln).set("linetype", "line");
        //                     model.result(pg).feature(ln).active(false);
        //                 }
        //             }

        //             // TODO: replace index i with actual frequency
        //             Utils.createDir(outdir);
        //             for (String vw : views) {
        //                 String fnameStr = String.format("%s%s_wm%.2fGHz_%s.png",
        //                                             exprIn, ori, wms[i-1]*1E-9, vw);
        //                 // String fnameStr = exprIn + ori + "_" + i + "_" + vw + ".png";
        //                 String ln = "line" + vw;
        //                 model.result(pg).set("view", "viewNB" + vw);
        //                 model.result(pg).feature(ln).active(true);
        //                 model.result(pg).run();

        //                 model.result().export("img"+pg)
        //                     .set("grid", false)
        //                     .set("pngfilename", outdir + "\\" + fnameStr);
        //                 model.result().export("img"+pg).run();
        //                 System.out.println("export: "+ outdir + "\\" + fnameStr);

        //                 model.result(pg).feature(ln).active(false);
        //                 model.result(pg).run();
        //             }  
        //         }
        //     }



            

        // }
    }

    private static void oldCodePlot_prepECompSecExprs_20250717() {
        // // to deprecate
        // // covariant vector - same as (u,v,w) - should transform in same way
        // public static String[][] prepECompSecExprs(boolean normalized) {
        //     // return list where list[si][di] = displacement plot expression for sector si, disp compt di
        //     String[][] exprs = new String[8][3];
        //     String[] dcomps = new String[] {"Ex", "Ey", "Ez"};
        //     for (int si=0; si<8; si++) {
        //         // String fac = SymOps.symSecDispLUT()[si];
        //         String sec = SymOps.secLblLUT()[si];

        //         for (int di=0; di<3; di++) {
        //             SymbExp exprge = new SymbExp("ewfd."+dcomps[di]).brac("compt.ge"+sec+"All");
        //             SymbExp prefac = new SymbExp(SymOps.oExyzSecPre(dcomps)[si][di]);
        //             SymbExp exprpge = prefac.times(exprge);
        //             if (normalized) {
        //                 SymbExp exprcmax = new SymbExp("ewfd."+dcomps[di]).brac("abs").brac("compt.maxAll");
        //                 exprpge = exprpge.div(exprcmax);
        //             }
        //             exprs[si][di] = exprpge.getString();
        //         }
                
        //     }

        //     return exprs;
        // }
    }

    private static void oldCodePlot_prepEnormSecExprs_20250717() {
        // // to deprecate
        // public static String[] prepEnormSecExprs(boolean normalized) {
        //     // return list where list[si] = displacement plot expression for sector si
        //     String[] exprs = new String[8];
        //     String exprIn = "ewfd.normE";
        //     for (int si=0; si<8; si++) {
        //         // String fac = SymOps.symSecDispLUT()[si];
        //         String sec = SymOps.secLblLUT()[si];
        //         SymbExp exprge = new SymbExp(exprIn).brac("compt.ge"+sec+"All");
        //         if (normalized) {
        //             SymbExp exprcmax = new SymbExp(exprIn).brac("compt.maxAll");
        //             exprge = exprge.div(exprcmax);
        //         }
        //         exprs[si] = exprge.getString();
        //     }

        //     return exprs;
        // }
    }

    private static void oldCodePlot_prepStrainCompSecExprs_20250717() {
        // // to deprecate
        // public static String[][] prepStrainCompSecExprs(boolean normalized) {
        //     // return list where list[si][vi] = strain plot expression for sector si, strain compt vi
        //     String[][] exprs = new String[8][6];
        //     String[] ecomps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        //     for (int si=0; si<8; si++) {
        //         // String fac = SymOps.symSecDispLUT()[si];
        //         String sec = SymOps.secLblLUT()[si];

        //         for (int vi=0; vi<6; vi++) {
        //             SymbExp exprge = new SymbExp("solid."+ecomps[vi]).brac("compt.ge"+sec);
        //             SymbExp prefac = new SymbExp(SymOps.eVoSecPre(ecomps)[si][vi]);
        //             SymbExp exprpge = prefac.times(exprge);
        //             if (normalized) {
        //                 SymbExp exprcmax = new SymbExp("solid."+ecomps[vi]).brac("abs").brac("compt.maxNB");
        //                 exprpge = exprpge.div(exprcmax);
        //             }
        //             exprs[si][vi] = exprpge.getString();
        //         }

        //     }

        //     return exprs;
        // }
    }

    private static void oldCodePlot_prepDispCompSecExprs_20250717() {
        // // to deprecate
        // public static String[][] prepDispCompSecExprs(boolean normalized) {
        //     // return list where list[si][di] = displacement plot expression for sector si, disp compt di
        //     String[][] exprs = new String[8][3];
        //     String[] dcomps = new String[] {"u", "v", "w"};
        //     for (int si=0; si<8; si++) {
        //         // String fac = SymOps.symSecDispLUT()[si];
        //         String sec = SymOps.secLblLUT()[si];

        //         for (int di=0; di<3; di++) {
        //             SymbExp exprge = new SymbExp(dcomps[di]).brac("compt.ge"+sec);
        //             SymbExp prefac = new SymbExp(SymOps.uvwSecPre(dcomps)[si][di]);
        //             SymbExp exprpge = prefac.times(exprge);
        //             if (normalized) {
        //                 SymbExp exprcmax = new SymbExp(dcomps[di]).brac("abs").brac("compt.maxNB");
        //                 exprpge = exprpge.div(exprcmax);
        //             }
        //             exprs[si][di] = exprpge.getString();
        //         }
        //     }

        //     return exprs;
        // }
    }
    private static void oldCodePlot_prepDispSecExprs_20250717() {
        // // to deprecate
        // public static String[] prepDispSecExprs(boolean normalized) {
        //     // return list where list[si] = displacement plot expression for sector si
        //     String[] exprs = new String[8];
        //     String exprIn = "solid.disp";
        //     for (int si=0; si<8; si++) {
        //         // String fac = SymOps.symSecDispLUT()[si];
        //         String sec = SymOps.secLblLUT()[si];
        //         SymbExp exprge = new SymbExp(exprIn).brac("compt.ge"+sec);
        //         if (normalized) {
        //             SymbExp exprcmax = new SymbExp(exprIn).brac("compt.maxNB");
        //             exprge = exprge.div(exprcmax);
        //         }
        //         exprs[si] = exprge.getString();
        //     }

        //     return exprs;
        // }
    }

    private static void oldCodeResults_getEigFreqs_20250717(){
        // public static double[] getEigFreqs(Model model, String soltag) {
        //     System.out.println("getting eigfreqs");
        //     System.out.println(soltag); // debug
        //     System.out.println(Arrays.toString(model.sol().tags()));    // debug
        //     // System.out.println(Arrays.deepToString(model.sol(soltag).getPValsImag()));
        //     double[] pv = model.sol(soltag).getPValsImag();
        //     double[] ef = new double[pv.length];
        //     for (int i=0; i<pv.length; i++) {
        //         ef[i] = -0.5*pv[i]/Math.PI;
        //     }
        //     return ef;
        // }
    }
    private static void oldCodeStudy_paramSweep_20250717() {
        // public static void paramSweep(Model model) {
        //     // TODO: functions to generate param list
        //     // k_arr = np.arange(n_kpts)/n_kpts*np.pi/a
    
        //     // k_listarr = ', '.join(str(x) for x in k_arr)
        //     // k_param = [f'"kx", "{x}"' for x in k_arr]
        //     // k_paramstr = ', '.join(kp for kp in k_param)
        //     System.out.println("paramsweep init");
        //     // get params
        //     String aStr = model.param().get("a");
        //     String n_kptsStr = model.param().get("n_kpts");
        //     Double a = Double.parseDouble(aStr);
        //     Integer n_kpts = Integer.parseInt(n_kptsStr);
        //     String plistarrStr = genPlistarr(a, n_kpts);
        //     String[] paramStrArr = genParamStrArr(a, n_kpts);
    
        //     model.study().create("study");
        //     model.study("study").create("std_param", "Parametric");
        //     model.study("study").feature("std_param")
        //         .set("pname", "kx")
        //         .set("plistarr", plistarrStr)
        //         .set("punit", "");
            
        //     model.study("study").create("std_eigv", "Eigenfrequency");
        //     model.study("study").feature("std_eigv")
        //         .set("neigsactive", true)
        //         .set("neigs", "neigs")
        //         .set("shiftactive", true)
        //         .set("eigunit", "Hz")
        //         .set("shift", "mechFreq");
        //     System.out.println("study created");
    
        //     model.sol().create("solv");
        //     model.sol("solv").study("study");
        //     model.sol("solv").attach("study");
        //     model.sol("solv").create("solv_stdstep", "StudyStep");
        //     model.sol("solv").feature("solv_stdstep")
        //         .set("study", "study")
        //         .set("studystep", "std_eigv");
        //     model.sol("solv").create("solv_vars", "Variables");
        //     model.sol("solv").feature("solv_vars").set("control", "std_eigv");
        //     model.sol("solv").create("solv_eigv", "Eigenvalue");
        //     model.sol("solv").feature("solv_eigv")
        //         .set("transform", "eigenfrequency")
        //         .set("control", "std_eigv")
        //         .set("eigref", "mechFreq");
        //     model.sol("solv").feature("solv_eigv").feature("dDef").set("linsolver", "spooles");
        //     model.sol("solv").feature("solv_eigv").feature("aDef").set("complexfun", "off");
        //     model.sol().create("psolv");
        //     model.sol("psolv").study("study");
        //     System.out.println("solver created");
    
        //     model.batch().create("pbatch", "Parametric");
        //     model.batch("pbatch").create("pbatch_solseq", "Solutionseq");
        //     model.batch("pbatch").study("study");
        //     model.batch("pbatch").attach("study");
        //     model.batch("pbatch")
        //         .set("pname", "kx")
        //         .set("plistarr", plistarrStr)
        //         .set("punit", "")
        //         .set("err", true)
        //         .set("control", "std_param");
        //     model.batch("pbatch").feature("pbatch_solseq")
        //         .set("psol", "psolv")
        //         .set("param", paramStrArr)
        //         .set("seq", "solv");
        //     System.out.println("batch created");
                
        //     // model.sol("solv").runAll();
        //     // System.out.println("solver run");
    
        //     // model.batch("pbatch").run();
        //     // System.out.println("pbatch run");
        // }
    }

    private static void oldCodeStudy_mstudy_20250717() {
        // public static void mstudy(Model model) {
        //     // port over from matlab
        //     model.study().create("mstudy");
        //     model.study("mstudy").label("Mechanical Eigenmode Study");
        //     model.study("mstudy").create("mstd_eigv","Eigenfrequency");
        //     model.study("mstudy").feature("mstd_eigv")
        //         .set("eigsolver", "arpack")
        //         .set("eigmethod", "manual")    
        //         .set("neigsactive",true)
        //         .set("neigs","neigs")
        //         .set("shiftactive",true)
        //         .set("shift","mechFreq")
        //         .set("eigwhich", "lm")
        //         .set("eigunit", "Hz")
        //         .set("useadvanceddisable","on")
        //         .set("disabledphysics","ewfd");
    
        //     model.sol().create("msolv");
        //     model.sol("msolv").study("mstudy");
        //     model.sol("msolv").attach("mstudy");
        //     model.sol("msolv").label("Mechanical Eigenmode Solver");
        //     model.sol("msolv").create("msolv_stdstep", "StudyStep");
        //     model.sol("msolv").feature("msolv_stdstep")
        //         .set("study","mstudy")
        //         .set("studystep","mstd_eigv");
        //     model.sol("msolv").create("msolv_vars", "Variables");
        //     model.sol("msolv").feature("msolv_vars").set("control","mstd_eigv");
        //     model.sol("msolv").create("msolv_eigv", "Eigenvalue");
        //     model.sol("msolv").feature("msolv_eigv")
        //         .set("control","mstd_eigv")
        //         .set("eigref","mechFreq");
        //     model.sol("msolv").feature("msolv_eigv").feature("dDef").set("linsolver", "mumps");
        //     model.sol("msolv").feature("msolv_eigv").feature("aDef").set("complexfun", "off");
    
        //     model.result().dataset().create("mdset", "Solution");
        //     model.result().dataset("mdset").set("solution", "msolv");
        //     model.result().dataset("mdset").label("Mechanical Solution");
    
        //     ModelUtil.showProgress(null);
        //     model.sol("msolv").runAll();
        //     ModelUtil.showProgress(false);
        //     System.out.println("mech solver run");
        // }
    }
    private static void oldCodeStudy_omstudy_oIterSol_20250717() {
        // public static void omstudy_oIterSol(Model model) {
        //     // create studies
        //     model.study().create("std1");
        //     // model.study("std1").setStoreCompleteHistory(true);
        //     model.study("std1").create("eig", "Eigenfrequency");
        //     model.study("std1").feature("eig").label("Eigenfrequency (opt)");
        //     model.study("std1").feature("eig").set("neigsactive", true);
        //     model.study("std1").feature("eig").set("neigs", "neigsE");
        //     model.study("std1").feature("eig").set("eigunit", "Hz");
        //     model.study("std1").feature("eig").set("shift", "c_const/optWvl[m]");
        //     model.study("std1").feature("eig").setSolveFor("/physics/smech", false);
        //     // model.study("std1").feature("eig").setIndex("filtereigexpression", "compt.ewfd.Qfactor>1e4", 0);
        //     // model.study("std1").feature("eig").setIndex("filtereigdescription", "", 0);
        //     System.out.println("Study: added eig for ewfd");
    
        //     model.study("std1").create("eig2", "Eigenfrequency");
        //     model.study("std1").feature("eig2").label("Eigenfrequency (mec)");
        //     model.study("std1").feature("eig2").set("neigsactive", true);
        //     model.study("std1").feature("eig2").set("neigs", "neigs");
        //     model.study("std1").feature("eig2").set("eigunit", "Hz");
        //     model.study("std1").feature("eig2").set("shift", "mechFreq");
        //     model.study("std1").feature("eig2").setSolveFor("/physics/ewfd", false);
        //     // model.study("std1").feature("eig2").setIndex("filtereigexpression", "compt.intdVNB(compt.solid.disp^2*(abs(x)<2*a))/compt.intdVNB(compt.solid.disp^2)>0.1", 0);
        //     // model.study("std1").feature("eig2").setIndex("filtereigdescription", "", 0);
        //     System.out.println("Study: added eig2 for smech");
    
        //     model.sol().create("sol1");
        //     System.out.println(Arrays.toString(model.sol().tags()));
        //     System.out.println(Arrays.toString(model.result().dataset().tags()));
        //     model.sol("sol1").create("st1", "StudyStep");
        //     model.sol("sol1").feature("st1").set("study", "std1");
        //     model.sol("sol1").feature("st1").set("studystep", "eig");
        //     model.sol("sol1").create("v1", "Variables");
        //     model.sol("sol1").feature("v1").set("control", "eig");
        //     model.sol("sol1").create("e1", "Eigenvalue");
        //     model.sol("sol1").feature("e1").set("eigref", "c_const/optWvl[m]");
        //     model.sol("sol1").feature("e1").set("control", "eig");
        //     model.sol("sol1").feature("e1").feature("aDef").set("complexfun", true);
        //     model.sol("sol1").feature("e1").feature("aDef").set("cachepattern", false);
        //     model.sol("sol1").feature("e1").create("d1", "Direct");
        //     model.sol("sol1").feature("e1").feature("d1").set("linsolver", "mumps");
        //     model.sol("sol1").feature("e1").feature("d1").label("Suggested Direct Solver (ewfd)");
        //     model.sol("sol1").feature("e1").create("i1", "Iterative");
        //     model.sol("sol1").feature("e1").feature("i1").set("linsolver", "bicgstab");
        //     model.sol("sol1").feature("e1").feature("i1").set("prefuntype", "left");
        //     model.sol("sol1").feature("e1").feature("i1").label("Suggested Iterative Solver (ewfd)");
        //     model.sol("sol1").feature("e1").feature("i1").create("mg1", "Multigrid");
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").create("sv1", "SORVector");
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
        //     .set("prefun", "sorvec");
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1").set("iter", 2);
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1").set("relax", 1);
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
        //     .set("sorvecdof", new String[]{"compt_E"});
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").create("sv1", "SORVector");
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
        //     .set("prefun", "soruvec");
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1").set("iter", 2);
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1").set("relax", 1);
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
        //     .set("sorvecdof", new String[]{"compt_E"});
        //     model.sol("sol1").feature("e1").feature("i1").active(true);
        //     model.sol("sol1").feature("e1").feature("i1").feature("mg1").set("geomuse", new String[]{"geom"});
    
    
        //     // model.sol("sol1").study("std1");
        //     // model.sol("sol1").create("st1", "StudyStep");
        //     // model.sol("sol1").feature("st1").set("study", "std1");
        //     // model.sol("sol1").feature("st1").set("studystep", "eig");
        //     // model.sol("sol1").create("v1", "Variables");
        //     // model.sol("sol1").feature("v1").set("control", "eig");
        //     // model.sol("sol1").create("e1", "Eigenvalue");
        //     // model.sol("sol1").feature("e1").set("eigref", "c_const/optWvl[m]");
        //     // model.sol("sol1").feature("e1").set("control", "eig");
        //     // model.sol("sol1").feature("e1").feature("aDef").set("complexfun", true);
        //     // model.sol("sol1").feature("e1").feature("aDef").set("cachepattern", false);
        //     // // model.sol("sol1").feature("e1").create("d1", "Direct");
        //     // // model.sol("sol1").feature("e1").feature("d1").set("linsolver", "mumps");
        //     // // model.sol("sol1").feature("e1").feature("d1").label("Suggested Direct Solver (ewfd)");
        //     // // model.sol("sol1").feature("e1").create("i1", "Iterative");
        //     // // model.sol("sol1").feature("e1").feature("i1").set("linsolver", "bicgstab");
        //     // // model.sol("sol1").feature("e1").feature("i1").set("prefuntype", "left");
        //     // // model.sol("sol1").feature("e1").feature("i1").label("Suggested Iterative Solver (ewfd)");
        //     // // model.sol("sol1").feature("e1").feature("i1").create("mg1", "Multigrid");
        //     // // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").create("sv1", "SORVector");
        //     // // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
        //     // //     .set("prefun", "sorvec");
        //     // // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1").set("iter", 2);
        //     // // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1").set("relax", 1);
        //     // // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
        //     // //     .set("sorvecdof", new String[]{"compt_E"});
        //     // // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").create("sv1", "SORVector");
        //     // // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
        //     // //     .set("prefun", "soruvec");
        //     // // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1").set("iter", 2);
        //     // // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1").set("relax", 1);
        //     // // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
        //     // //     .set("sorvecdof", new String[]{"compt_E"});
        //     // // model.sol("sol1").feature("e1").feature("d1").active(true);
        //     // model.sol("sol1").feature("e1").feature("dDef").active(true);
        //     // model.sol("sol1").feature("e1").feature("dDef").set("linsolver", "pardiso");
    
        //     model.sol("sol1").create("su1", "StoreSolution");
        //     System.out.println("Study: added study step 1 for eig ewfd, solution store 1 --> sol2");
        //     System.out.println(Arrays.toString(model.sol().tags()));
        //     System.out.println(Arrays.toString(model.result().dataset().tags()));
        //     model.sol("sol2").tag("osol");
        //     System.out.println(Arrays.toString(model.sol().tags()));
        //     String[] dsettags = model.result().dataset().tags();
        //     for (String dt : dsettags) {
        //         String solType = model.result().dataset(dt).getType();
        //         if (solType.equals("Solution")) {
        //             String soln = model.result().dataset(dt).getString("solution");
        //             model.result().dataset(dt).tag(soln+"_dset");
        //             System.out.println(dt + "-->" + soln+"_dset");
        //             System.out.println(Arrays.toString(model.result().dataset().tags()));
        //         }
        //     }
            
            
        //     System.out.println(Arrays.toString(model.sol().tags()));
        //     System.out.println(Arrays.toString(model.result().dataset().tags()));
    
        //     model.sol("sol1").create("st2", "StudyStep");
        //     model.sol("sol1").feature("st2").set("study", "std1");
        //     model.sol("sol1").feature("st2").set("studystep", "eig2");
        //     model.sol("sol1").create("v2", "Variables");
        //     // model.sol("sol1").feature("v2").set("initmethod", "sol");
        //     // model.sol("sol1").feature("v2").set("initsol", "sol1");
        //     // model.sol("sol1").feature("v2").set("notsolmethod", "sol");
        //     // model.sol("sol1").feature("v2").set("notsol", "sol1");
        //     // model.sol("sol1").feature("v2").set("control", "eig2");
        //     model.sol("sol1").create("e2", "Eigenvalue");
        //     // model.sol("sol1").feature("e2").set("eigvfunscale", "maximum");
        //     // model.sol("sol1").feature("e2").set("eigvfunscaleparam", "9.639999999999999E-12");
        //     // model.sol("sol1").feature("e2").set("control", "eig2");
        //     // model.sol("sol1").feature("e2").set("linpmethod", "sol");
        //     // model.sol("sol1").feature("e2").set("linpsol", "sol1");
        //     model.sol("sol1").feature("e2").set("eigref", "mechFreq");
        //     model.sol("sol1").feature("e2").set("control", "eig2");
        //     model.sol("sol1").feature("e2").feature("aDef").set("cachepattern", true);
        //     // model.sol("sol1").feature("e2").set("linpsolnum", "auto");
        //     // model.sol("sol1").feature("e2").set("linpsolvertype", "solnum");
        //     // model.sol("sol1").feature("v2").set("notsolnum", "auto");
        //     // model.sol("sol1").feature("v2").set("notsolvertype", "solnum");
        //     // model.sol("sol1").feature("v2").set("solnum", "auto");
        //     // model.sol("sol1").feature("v2").set("solvertype", "solnum");
        //     model.sol("sol1").attach("std1");
        //     System.out.println("Study: added study step 2 for eig2 smech --> sol1");
        //     System.out.println(Arrays.toString(model.sol().tags()));
        //     System.out.println(Arrays.toString(model.result().dataset().tags()));
    
        //     ModelUtil.showProgress(null);
        //     model.sol("sol1").runAll();
        //     ModelUtil.showProgress(false);
        //     System.out.println("solver run");
        //     System.out.println(Arrays.toString(model.sol().tags()));
        //     System.out.println(Arrays.toString(model.result().dataset().tags()));
            
        // }
    
        // public static void ostudy(Model model) {
        //     // port over from matlab
        //     model.study().create("ostudy");
        //     model.study("ostudy").label("Optical Eigenmode Study");
        //     model.study("ostudy").create("ostd_eigv","Eigenfrequency");
        //     model.study("ostudy").feature("ostd_eigv")
        //         .set("eigsolver", "arpack")
        //         .set("eigmethod", "manual")    
        //         .set("neigsactive",true)
        //         .set("neigs","neigsE")
        //         .set("shiftactive",true)
        //         .set("shift","c_const/optWvl[m]")
        //         .set("eigwhich", "lm")
        //         .set("eigunit", "Hz")
        //         .set("useadvanceddisable","on")
        //         .set("disabledphysics","smech");
    
        //     model.sol().create("osolv");
        //     model.sol("osolv").study("ostudy");
        //     model.sol("osolv").attach("ostudy");
        //     model.sol("osolv").label("Optical Eigenmode Solver");
        //     model.sol("osolv").create("osolv_stdstep", "StudyStep");
        //     model.sol("osolv").feature("osolv_stdstep")
        //         .set("study","ostudy")
        //         .set("studystep","ostd_eigv");
        //     model.sol("osolv").create("osolv_vars", "Variables");
        //     model.sol("osolv").feature("osolv_vars").set("control","ostd_eigv");
        //     model.sol("osolv").create("osolv_eigv", "Eigenvalue");
        //     model.sol("osolv").feature("osolv_eigv")
        //         .set("control","ostd_eigv")
        //         .set("eigref","c_const/optWvl[m]");
        //     model.sol("osolv").feature("osolv_eigv").feature("dDef").set("linsolver", "pardiso");
        //     model.sol("osolv").feature("osolv_eigv").feature("aDef").set("complexfun", "on");
    
        //     model.result().dataset().create("odset", "Solution");
        //     model.result().dataset("odset").set("solution", "osolv");
        //     model.result().dataset("odset").label("Optical Solution");
        //     System.out.println("opt solver created");
    
        //     ModelUtil.showProgress(null);
        //     model.sol("osolv").runAll();
        //     ModelUtil.showProgress(false);
        //     System.out.println("opt solver run");
        // }
    }

    private static void oldCodeStudy_omstudy_20250717() {
        // public static void omstudy(Model model) {
        //     // create studies
        //     model.study().create("std1");
        //     // model.study("std1").setStoreCompleteHistory(true);
        //     model.study("std1").create("eig", "Eigenfrequency");
        //     model.study("std1").feature("eig").label("Eigenfrequency (opt)");
        //     model.study("std1").feature("eig").set("neigsactive", true);
        //     model.study("std1").feature("eig").set("neigs", "neigsE");
        //     model.study("std1").feature("eig").set("eigunit", "Hz");
        //     model.study("std1").feature("eig").set("shift", "c_const/optWvl[m]");
        //     model.study("std1").feature("eig").setSolveFor("/physics/smech", false);
        //     // only v6.3
        //     // model.study("std1").feature("eig").setIndex("filtereigexpression", "compt.ewfd.Qfactor>1e4", 0);
        //     // model.study("std1").feature("eig").setIndex("filtereigdescription", "", 0);
        //     System.out.println("Study: added eig for ewfd");
    
        //     model.study("std1").create("eig2", "Eigenfrequency");
        //     model.study("std1").feature("eig2").label("Eigenfrequency (mec)");
        //     model.study("std1").feature("eig2").set("neigsactive", true);
        //     model.study("std1").feature("eig2").set("neigs", "neigs");
        //     model.study("std1").feature("eig2").set("eigunit", "Hz");
        //     model.study("std1").feature("eig2").set("shift", "mechFreq");
        //     model.study("std1").feature("eig2").setSolveFor("/physics/ewfd", false);
        //     // model.study("std1").feature("eig2").setIndex("filtereigexpression", "compt.intdVNB(compt.solid.disp^2*(abs(x)<2*a))/compt.intdVNB(compt.solid.disp^2)>0.1", 0);
        //     // model.study("std1").feature("eig2").setIndex("filtereigdescription", "", 0);
        //     System.out.println("Study: added eig2 for smech");
    
        //     model.sol().create("sol1");
        //     model.sol("sol1").study("std1");
        //     model.sol("sol1").create("st1", "StudyStep");
        //     model.sol("sol1").feature("st1").set("study", "std1");
        //     model.sol("sol1").feature("st1").set("studystep", "eig");
        //     model.sol("sol1").create("v1", "Variables");
        //     model.sol("sol1").feature("v1").set("control", "eig");
        //     model.sol("sol1").create("e1", "Eigenvalue");
        //     model.sol("sol1").feature("e1").set("eigref", "c_const/optWvl[m]");
        //     model.sol("sol1").feature("e1").set("control", "eig");
        //     model.sol("sol1").feature("e1").feature("aDef").set("complexfun", true);
        //     model.sol("sol1").feature("e1").feature("aDef").set("cachepattern", false);
        //     // model.sol("sol1").feature("e1").create("d1", "Direct");
        //     // model.sol("sol1").feature("e1").feature("d1").set("linsolver", "mumps");
        //     // model.sol("sol1").feature("e1").feature("d1").label("Suggested Direct Solver (ewfd)");
        //     // model.sol("sol1").feature("e1").create("i1", "Iterative");
        //     // model.sol("sol1").feature("e1").feature("i1").set("linsolver", "bicgstab");
        //     // model.sol("sol1").feature("e1").feature("i1").set("prefuntype", "left");
        //     // model.sol("sol1").feature("e1").feature("i1").label("Suggested Iterative Solver (ewfd)");
        //     // model.sol("sol1").feature("e1").feature("i1").create("mg1", "Multigrid");
        //     // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").create("sv1", "SORVector");
        //     // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
        //     //     .set("prefun", "sorvec");
        //     // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1").set("iter", 2);
        //     // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1").set("relax", 1);
        //     // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
        //     //     .set("sorvecdof", new String[]{"compt_E"});
        //     // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").create("sv1", "SORVector");
        //     // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
        //     //     .set("prefun", "soruvec");
        //     // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1").set("iter", 2);
        //     // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1").set("relax", 1);
        //     // model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
        //     //     .set("sorvecdof", new String[]{"compt_E"});
        //     // model.sol("sol1").feature("e1").feature("d1").active(true);
        //     model.sol("sol1").feature("e1").feature("dDef").active(true);
        //     model.sol("sol1").feature("e1").feature("dDef").set("linsolver", "pardiso");
    
        //     model.sol("sol1").create("su1", "StoreSolution");
        //     System.out.println("Study: added study step 1 for eig ewfd, solution store 1 --> sol2");
    
        //     model.sol("sol1").create("st2", "StudyStep");
        //     model.sol("sol1").feature("st2").set("study", "std1");
        //     model.sol("sol1").feature("st2").set("studystep", "eig2");
        //     model.sol("sol1").create("v2", "Variables");
        //     // model.sol("sol1").feature("v2").set("initmethod", "sol");
        //     // model.sol("sol1").feature("v2").set("initsol", "sol1");
        //     // model.sol("sol1").feature("v2").set("notsolmethod", "sol");
        //     // model.sol("sol1").feature("v2").set("notsol", "sol1");
        //     // model.sol("sol1").feature("v2").set("control", "eig2");
        //     model.sol("sol1").create("e2", "Eigenvalue");
        //     // model.sol("sol1").feature("e2").set("eigvfunscale", "maximum");
        //     // model.sol("sol1").feature("e2").set("eigvfunscaleparam", "9.639999999999999E-12");
        //     // model.sol("sol1").feature("e2").set("control", "eig2");
        //     // model.sol("sol1").feature("e2").set("linpmethod", "sol");
        //     // model.sol("sol1").feature("e2").set("linpsol", "sol1");
        //     model.sol("sol1").feature("e2").set("eigref", "mechFreq");
        //     model.sol("sol1").feature("e2").set("control", "eig2");
        //     model.sol("sol1").feature("e2").feature("aDef").set("cachepattern", true);
        //     // model.sol("sol1").feature("e2").set("linpsolnum", "auto");
        //     // model.sol("sol1").feature("e2").set("linpsolvertype", "solnum");
        //     // model.sol("sol1").feature("v2").set("notsolnum", "auto");
        //     // model.sol("sol1").feature("v2").set("notsolvertype", "solnum");
        //     // model.sol("sol1").feature("v2").set("solnum", "auto");
        //     // model.sol("sol1").feature("v2").set("solvertype", "solnum");
        //     model.sol("sol1").attach("std1");
        //     System.out.println("Study: added study step 2 for eig2 smech --> sol1");
    
        //     // ModelUtil.showProgress(null);
        //     // model.sol("sol1").runAll();
        //     // ModelUtil.showProgress(false);
        //     System.out.println("solver run");
            
        // }
    }


    private static void oldCodeFullCompt_addMesh_20250717() {
        // public static void addMesh(Model model, Integer meshSizeInteger) {
        //     String cmpt = "compt1";
        //     model.component(cmpt).mesh().create("mesh1");
        //     model.component(cmpt).mesh("mesh1").automatic(true);
        //     model.component(cmpt).mesh("mesh1").autoMeshSize(meshSizeInteger);
        //     ModelUtil.showProgress(null);
        //     model.component(cmpt).mesh("mesh1").run();
        //     ModelUtil.showProgress(false);
        //     System.out.println("fullCompt addMesh: done");
    
        // }
    }

    private static void oldCodeFullCompt_createViews0_20250717() {
        // public static void createViews0(Model model) {
        //     // TODO: figure out ehere is best place to call this in main test script
        //     String cmpt1 = "compt1";
        //     String geom1 = "geom1";
        //     String view = "view";
            
        //     // nanobeam
        //     // perspective
        //     view = "viewNBPers";
        //     model.component(cmpt1).view().create(view, geom1);
        //     model.component(cmpt1).view(view).label(view);
        //     model.component(cmpt1).view(view).hideEntities().create("hide1");
        //     model.component(cmpt1).view(view).hideEntities("hide1").named("sel_CylDom1");
        //     model.component(cmpt1).view(view).camera().set("orthoscale", 1.5142487427510787E-5);
        //     model.component(cmpt1).view(view).camera().set("zoomanglefull", 11.173565864562988);
        //     model.component(cmpt1).view(view).camera()
        //         .set("position", new double[]{-3.982266935054213E-5, -5.3096893680049106E-5, 3.982266935054213E-5});
        //     model.component(cmpt1).view(view).camera()
        //         .set("up", new double[]{0.3086974024772644, 0.4115965962409973, 0.8574929237365723});
        //     model.component(cmpt1).view(view).camera()
        //         .set("viewoffset", new double[]{0.020316308364272118, 0.02666290474871358});
        //     model.component(cmpt1).view(view).set("locked", true);
    
        //     // xy-view
        //     view = "viewNBXY";
        //     model.component(cmpt1).view().create(view, geom1);
        //     model.component(cmpt1).view(view).label(view);
        //     model.component(cmpt1).view(view).hideEntities().create("hide1");
        //     model.component(cmpt1).view(view).hideEntities("hide1").named("sel_CylDom1");
        //     model.component(cmpt1).view(view).camera().set("projection", "orthographic");
        //     model.component(cmpt1).view(view).camera().set("orthoscale", 1.667222022661008E-5);
        //     model.component(cmpt1).view(view).camera().set("zoomanglefull", 12.294098854064941);
        //     model.component(cmpt1).view(view).camera().set("position", new double[]{0, 0, 7.740136061329395E-5});
        //     model.component(cmpt1).view(view).camera().set("up", new double[]{0, 1, 4.371138828673793E-8});
        //     model.component(cmpt1).view(view).camera().set("viewoffset", new double[]{0, -0.03157894655277854});
        //     model.component(cmpt1).view(view).set("locked", true);
    
        //     // yz-view
        //     view = "viewNBYZ";
        //     model.component(cmpt1).view().create(view, geom1);
        //     model.component(cmpt1).view(view).label(view);
        //     model.component(cmpt1).view(view).hideEntities().create("hide1");
        //     model.component(cmpt1).view(view).hideEntities("hide1").named("sel_CylDom1");
        //     model.component(cmpt1).view(view).camera().set("projection", "orthographic");
        //     model.component(cmpt1).view(view).camera().set("orthoscale", 2.8741840196744306E-6);
        //     model.component(cmpt1).view(view).camera().set("zoomanglefull", 2.1273488998413086);
        //     model.component(cmpt1).view(view).camera().set("position", new double[]{7.740136061329395E-5, 0, 0});
        //     model.component(cmpt1).view(view).camera().set("up", new double[]{4.371138828673793E-8, 0, 1});
        //     model.component(cmpt1).view(view).camera().set("viewoffset", new double[]{0, -0.031578892120405246});
        //     model.component(cmpt1).view(view).set("locked", true);
    
        //     // nanobeam + cyl
        //     // perspective
        //     view = "viewAllPers";
        //     model.component(cmpt1).view().create(view, geom1);
        //     model.component(cmpt1).view(view).label(view);
        //     model.component(cmpt1).view(view).camera().set("orthoscale", 2.8267897505429573E-5);
        //     model.component(cmpt1).view(view).camera().set("zoomanglefull", 18.334400177001953);
        //     model.component(cmpt1).view(view).camera()
        //     .set("position", new double[]{-4.5061231503495947E-5, -6.008164200466126E-5, 4.5061231503495947E-5});
        //     model.component(cmpt1).view(view).camera()
        //     .set("up", new double[]{0.3086974024772644, 0.4115965962409973, 0.8574929237365723});
        //     model.component(cmpt1).view(view).camera()
        //     .set("viewoffset", new double[]{0.00626472570002079, 0.02564857597206975});
        //     model.component(cmpt1).view(view).set("locked", true);
    
        //     // xy-view
        //     view = "viewAllXY";
        //     model.component(cmpt1).view().create(view, geom1);
        //     model.component(cmpt1).view(view).label(view);
        //     model.component(cmpt1).view(view).camera().set("projection", "orthographic");
        //     model.component(cmpt1).view(view).camera().set("orthoscale", 1.7526896044728346E-5);
        //     model.component(cmpt1).view(view).camera().set("zoomanglefull", 11.427816390991211);
        //     model.component(cmpt1).view(view).camera().set("position", new double[]{0, 0, 8.758329204283655E-5});
        //     model.component(cmpt1).view(view).camera().set("up", new double[]{0, 1, 4.371138828673793E-8});
        //     model.component(cmpt1).view(view).set("locked", true);
    
    
        //     // yz-view
        //     view = "viewAllYZ";
        //     model.component(cmpt1).view().create(view, geom1);
        //     model.component(cmpt1).view(view).label(view);
        //     model.component(cmpt1).view(view).camera().set("projection", "orthographic");
        //     model.component(cmpt1).view(view).camera().set("orthoscale", 1.5630144844180904E-5);
        //     model.component(cmpt1).view(view).camera().set("zoomanglefull", 10.198016166687012);
        //     model.component(cmpt1).view(view).camera().set("position", new double[]{8.758329204283655E-5, 0, 0});
        //     model.component(cmpt1).view(view).camera().set("up", new double[]{4.371138828673793E-8, 0, 1});
        //     model.component(cmpt1).view(view).set("locked", true);
    
        // }
    }
    private static void oldCodeFullCompt_createGenExtOprs0_20250717() {
        // public static void createGenExtOprs0(Model model) {
        //     // create genetal extrusion operators for full geom
        //     // TODO: add code to extend to Z sym
    
        //     String cmpt = "compt";
        //     // String[] geNameList = new String[] {"geXpYp", "geXmYp", "geXmYm", "geXpYm"};
        //     // String[][] dstmapList = new String[][] {{"x", "y", "z"},
        //     //                                         {"-x", "y", "z"},
        //     //                                         {"-x", "-y", "z"},
        //     //                                         {"x", "-y", "z"}};
        //     int xsymInt = Params.getParamEvalInt(model, "xsym");
        //     int ysymInt = Params.getParamEvalInt(model, "ysym");
        //     int zsymInt = Params.getParamEvalInt(model, "zsym");
        //     int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);
        //     System.out.println(Arrays.toString(secIdxList));
    
        //     for (int si : secIdxList) {
        //         String sec = SymOps.secLblLUT()[si];
        //         String[] sgn = SymOps.secSgnStrLUT()[si];
        //         String[] dstMap = new String[] {sgn[0]+"x", sgn[1]+"y", sgn[2]+"z"};
        //         String geName = "genext"+sec;
        //         String geOpName = "ge"+sec;
        //         String geAName = geName + "All";
        //         String geAOpName = geOpName  + "All";
    
        //         System.out.println(sec + " " + Arrays.toString(dstMap));
    
        //         model.component(cmpt).cpl().create(geName, "GeneralExtrusion");
        //         model.component(cmpt).cpl(geName).selection().named("sel_NBdom");
        //         model.component(cmpt).cpl(geName).label("General Extrusion, NB " + sec);
        //         model.component(cmpt).cpl(geName)
        //         .set("opname", geOpName)
        //         .set("dstmap", dstMap);
    
        //         model.component(cmpt).cpl().create(geAName, "GeneralExtrusion");
        //         model.component(cmpt).cpl(geAName).selection().named("sel_dom");
        //         model.component(cmpt).cpl(geAName).label("General Extrusion, All " + sec);
        //         model.component(cmpt).cpl(geAName)
        //         .set("opname", geAOpName)
        //         .set("dstmap", dstMap);
    
                
        //     }
        //     // model.sol("sol1").updateSolution();
        //     System.out.println("created general extrusion oprs");
        // }
    }
    private static void oldCodeFullCompt_selectDoms0_20250717() {
        // public static void selectDoms0(Model model) {
        //     // create selections for full compt
        //     // TODO: add code to check if compt1 exists
    
        //     String cmpt1 = "compt1";
    
        //     model.component(cmpt1).selection().create("sel_dom1", "Explicit");
        //     model.component(cmpt1).selection("sel_dom1").label("All domains (full geometry)");
        //     model.component(cmpt1).selection("sel_dom1").all();
        //     System.out.println("sel_dom1");
    
        //     model.component(cmpt1).selection().create("sel_NBdom1", "Box");
        //     model.component(cmpt1).selection("sel_NBdom1").label("Nanobeam domain (full geometry)");
        //     model.component(cmpt1).selection("sel_NBdom1").set("xmin", "-beamLen-stol");
        //     model.component(cmpt1).selection("sel_NBdom1").set("xmax", "beamLen+stol");
        //     model.component(cmpt1).selection("sel_NBdom1").set("ymin", "-w/2-stol");
        //     model.component(cmpt1).selection("sel_NBdom1").set("ymax", "w/2+stol");
        //     model.component(cmpt1).selection("sel_NBdom1").set("zmin", "-th/2-stol");
        //     model.component(cmpt1).selection("sel_NBdom1").set("zmax", "th/2+stol");
        //     model.component(cmpt1).selection("sel_NBdom1").set("condition", "allvertices");
        //     System.out.println("sel_NBdom1");
    
        //     model.component(cmpt1).selection().create("sel_CylDom1", "Difference");
        //     model.component(cmpt1).selection("sel_CylDom1").label("PML Cylinder domain (excluding nanobeam)  (full geometry)");
        //     model.component(cmpt1).selection("sel_CylDom1").set("add", new String[]{"sel_dom1"});
        //     model.component(cmpt1).selection("sel_CylDom1").set("subtract", new String[]{"sel_NBdom1"});
        //     System.out.println("sel_CylDom1");
        // }
    }

    private static void oldCodeFullCompt_composePMLCyl_20250717() {
        // public static void composePMLCyl(Model model, String inputBeamTag, String outputBeamTag) {
        //     // check if wavelength present as parameter
        //     if (Params.doesParamExists(model, "optWvl")) {
        //         // String cmpt = model.param().get("comptName");
        //         // String geom = model.param().get("geomName");
        //         String cmpt = "compt1";
        //         String geom = "geom1";
    
        //         model.component(cmpt).geom(geom).create("cylWP", "WorkPlane");
        //         model.component(cmpt).geom(geom).feature("cylWP").set("quickplane", "xz");
        //         model.component(cmpt).geom(geom).feature("cylWP").geom().create("cylPl", "Rectangle");
        //         model.component(cmpt).geom(geom).feature("cylWP").geom().feature("cylPl")
        //             .set("size", new String[]{"beamLen*2", "rPMLCyl"})  // added 20250414
        //             .set("pos", new String[]{"-beamLen", "0"});         // added 20250414
        //             // .set("size", new String[]{"beamLen", "rPMLCyl"})
        //             // .set("pos", new int[]{0, 0});
                
        //         model.component(cmpt).geom(geom).create("PMLCyl", "Revolve");
        //         // model.component(cmpt).geom(geom).feature("PMLCyl").set("angle1", -180);
        //         // model.component(cmpt).geom(geom).feature("PMLCyl").set("angle2", 0);
        //         model.component(cmpt).geom(geom).feature("PMLCyl").set("angtype", "full");
        //         model.component(cmpt).geom(geom).feature("PMLCyl").set("axis", new int[]{1, 0});
        //         model.component(cmpt).geom(geom).feature("PMLCyl").set("origfaces", false);
        //         model.component(cmpt).geom(geom).feature("PMLCyl").selection("input").set("cylWP");
        //         model.component(cmpt).geom(geom).run("PMLCyl");
        //         model.component(cmpt).geom(geom).create(outputBeamTag, "Compose");
        //         model.component(cmpt).geom(geom).feature(outputBeamTag).set("formula", inputBeamTag + " + PMLCyl");
        //         model.component(cmpt).geom(geom).feature(outputBeamTag)
        //             .selection("input").set(new String[]{inputBeamTag, "PMLCyl"});
        //     }
        // }
    }

    private static void oldCodeFullCompt_composeTriXSect_20250717() {
        // public static void composeTriXSect(Model model, String inputBeamTag, String outputBeamTag) {
        //     // compose with triangular cross section
        //     // String cmpt = model.param().get("comptName");
        //     // String geom = model.param().get("geomName");
        //     String cmpt = "compt1";
        //     String geom = "geom1";
        //     String triWP = "triWP";
    
        //     // create tri x-sect in wp
        //     model.component(cmpt).geom(geom).create(triWP, "WorkPlane");
        //     model.component(cmpt).geom(geom).feature(triWP)
        //         .set("planetype", "coordinates")
        //         .set("genpoints", new double[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 1}});
    
        //     // added 20250414
        //     model.component(cmpt).geom(geom).feature(triWP)
        //         .setIndex("genpoints", "-beamLen", 0, 0)
        //         .setIndex("genpoints", "-beamLen", 1, 0)
        //         .setIndex("genpoints", "-beamLen", 2, 0);
    
        //     model.component(cmpt).geom(geom).feature(triWP)
        //         .geom().feature().create("tripoly", "Polygon");
        //     model.component(cmpt).geom(geom).feature(triWP)
        //         .geom().feature("tripoly")
        //         .set("type", "solid")
        //         .set("x", new String[]{"0", "-w/2", "w/2"})
        //         .set("y", new String[]{"-th/2", "th/2", "th/2"});
        //     model.component(cmpt).geom(geom).run(triWP);
    
        //     // extrude tri x-sect
        //     model.component(cmpt).geom(geom).create("triWPExt", "Extrude");
        //     model.component(cmpt).geom(geom).feature("triWPExt")
        //         .set("distance", "beamLen*2"); // added 20250414: factor of 2
        //     model.component(cmpt).geom(geom).feature("triWPExt")
        //         .selection("input").set(triWP);
        //     model.component(cmpt).geom(geom).run("triWPExt");
    
        //     // compose tri x-sect with (rect - holes)
        //     model.component(cmpt).geom(geom).create(outputBeamTag, "Compose");
        //     model.component(cmpt).geom(geom).feature(outputBeamTag)
        //         .set("formula", "triWPExt * " + inputBeamTag);
        //     model.component(cmpt).geom(geom).feature(outputBeamTag)
        //         .selection("input").set(new String[]{"triWPExt", inputBeamTag});
        //     // to check if above selection works
        //     model.component(cmpt).geom(geom).run(outputBeamTag);
            
        // }
    }

    private static void oldCodeFullCompt_createFullGeom0_20250717() {
        // // added 20250414
        // // create second component with full geometry for  plotting and postprocessing
        // // create full geom from scratch
        // public static void createFullGeom0(Model model) {
        //     String cmpt = "compt1";
        //     String geom = "geom1";

        //     model.component().create(cmpt, true);
        //     model.component(cmpt).label(cmpt+", Full Geom");

        //     Integer N_DIMS = Integer.parseInt(model.param().get("n_dims"));
        //     int ntot = Params.getParamEvalInt(model, "ntot");
        //     Integer xsym = Params.getParamEvalInt(model, "xsym");
            
        //     /* geometry - create */
        //     model.component(cmpt).geom().create(geom, N_DIMS);
        //     System.out.println("create geom");

        //     /* geometry - workplane */
        //     String beamWP = "beamWP";
        //     model.component(cmpt).geom(geom).create(beamWP, "WorkPlane");
        //     model.component(cmpt).geom(geom).feature(beamWP).set("quickz", "-th/2");
        //     System.out.println("create "+beamWP);

        //     /* geometry - workplane - rect */
        //     model.component(cmpt).geom(geom).feature(beamWP).geom()
        //         .create("rect", "Rectangle");
        //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("rect")
        //         .set("pos", new String[]{"-beamLen", "-w/2"})
        //         .set("size", new String[]{"beamLen*2", "w"});
        //     // need to define beamLen in params

        //     // list for input for compose formula
        //     List<String> compInputList = new ArrayList<>();
        //     compInputList.add("rect");
            
        //     /* geometry - workplane - elliptical holes */
        //     // string for compose formula
        //     String allHolesStr = "";
            
        //     for (Integer i = 0; i < ntot; i++) {
        //         // Strings for input in pos, semiaxes, input formula
        //         String iStr = Integer.toString(i);
        //         String hStr = "h" + iStr;       // h0, h1, ...
        //         String xStr = hStr + "x";       // h0x, h1x, ...
        //         String yStr = hStr + "y";       // h0y, h1y, ...
        //         String hxStr = hStr + "hx/2";   // h0hx/2, h1hx/2, ...
        //         String hyStr = hStr + "hy/2";   // h0hy/2, h1hy/2, ...
                
        //         model.component(cmpt).geom(geom).feature(beamWP).geom()
        //             .create(hStr, "Ellipse");
        //         model.component(cmpt).geom(geom).feature(beamWP).geom().feature(hStr)
        //             .set("pos", new String[]{xStr, yStr})
        //             .set("semiaxes", new String[]{hxStr, hyStr});

        //         // modify compose formula, update list of input selection
        //         allHolesStr = allHolesStr + " - " + hStr;
        //         compInputList.add(hStr);

        //         // mirror holes
        //         if (i>0) {
        //             String hmStr = "hm" + i;       // h0, h1, ...
        //             xStr = "-" + hStr + "x";       // h0x, h1x, ...
        //             yStr = hStr + "y";       // h0y, h1y, ...
        //             hxStr = hStr + "hx/2";   // h0hx/2, h1hx/2, ...
        //             hyStr = hStr + "hy/2";   // h0hy/2, h1hy/2, ...
        //             model.component(cmpt).geom(geom).feature(beamWP).geom()
        //                 .create(hmStr, "Ellipse");
        //             model.component(cmpt).geom(geom).feature(beamWP).geom().feature(hmStr)
        //                 .set("pos", new String[]{xStr, yStr})
        //                 .set("semiaxes", new String[]{hxStr, hyStr});
                    
        //             // modify compose formula, update list of input selection
        //             allHolesStr = allHolesStr + " - " + hmStr;
        //             compInputList.add(hmStr);
        //         }
        //     }

        //     /* geometry - workplane - compose (rect - holes) */
        //     model.component(cmpt).geom(geom).feature(beamWP).geom()
        //         .create("beamWPComp", "Compose");
        //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("beamWPComp")
        //         .set("formula", "rect" + allHolesStr);
            
        //     // convert list to array for input selection
        //     String[] compInputArr = compInputList.toArray(new String[0]);
        //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("beamWPComp")
        //         .selection("input").set(compInputArr);

            
        //     // if (Math.abs(xsym) == 1) {
        //     //     System.out.println("fullcompt - running for xsym");
        //     //     // select edges and vertices on x=0 symmetry plane to ignore
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().create("boxsel1", "BoxSelection");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("boxsel1").set("entitydim", 1);
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("boxsel1").set("xmin", "-stol");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("boxsel1").set("xmax", "stol");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("boxsel1").set("ymin", "-w/2-stol");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("boxsel1").set("ymax", "w/2+stol");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("boxsel1").set("condition", "inside");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("boxsel1")
        //     //         .set("condition", "allvertices");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().run("boxsel1");

        //     //     // mirror plane geometry
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().create("mir1", "Mirror");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("mir1").selection("input")
        //     //         .set("beamWPComp");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("mir1").set("keep", true);
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("mir1").set("pos", new int[]{0, 0});
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("mir1").set("axis", new int[]{1, 0});
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("mir1").set("propagatesel", false);
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().run("mir1");

        //     //     // form union
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().create("fin", "FormAssembly");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("fin").set("action", "union");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().run("fin");

        //     //     // ignore edges and corresponding vertices
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().create("ige1", "IgnoreEdges");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("ige1").selection("input")
        //     //         .named("boxsel1");
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().feature("ige1").set("ignorevtx", true);
        //     //     model.component(cmpt).geom(geom).feature(beamWP).geom().run("ige1");

                

        //     // }

        //     /* geometry - workplane - extrude (rect - holes) */
        //     String rectBeamHoles = "rectBeamHoles";
        //     model.component(cmpt).geom(geom).create(rectBeamHoles, "Extrude");
        //     model.component(cmpt).geom(geom).feature(rectBeamHoles)
        //         .set("distance", "th");
        //     model.component(cmpt).geom(geom).feature(rectBeamHoles)
        //         .selection("input").set(beamWP);
        //     model.component(cmpt).geom(geom).run(rectBeamHoles);
        //     String fullBeamTag = rectBeamHoles;

        //     /* geometry - if tri x-sect, compose with tri prism */
        //     String xsectStr = model.param().get("xsect");
        //     if (xsectStr.equals("tri")){
        //         String triBeamHoles = "triBeamHoles";
        //         composeTriXSect(model, rectBeamHoles, triBeamHoles);
        //         fullBeamTag = triBeamHoles;
        //     }

        //     // 20250306: add cyl
        //     String fullBeamCylTag = "fullBeamCyl";
        //     composePMLCyl(model, fullBeamTag, fullBeamCylTag);
        //     fullBeamTag = fullBeamCylTag;

        //     // no composesym for full beam


        // }
    }

    private static void oldcodePlotDispDef20250507() {
        // renamed from dispDef --> dispDeformation
        // // version using general extrusion
        // public static void dispDeformation(Model model, String outdir) {
        //     String dset = "mdsetFull";
        //     String[] views = {"Pers", "XY", "YZ"};

        //     // generate sector labels and signs
        //     int xsymInt = Params.getParamEvalInt(model, "xsym");
        //     int ysymInt = Params.getParamEvalInt(model, "ysym");
        //     int zsymInt = Params.getParamEvalInt(model, "zsym");
        //     int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

            

        //     String pg = "dispDef";
        //     String exprIn = "solid.disp";
            
        //     String[] dispSecList = prepDispSecExprs(true);
        //     String[][] uvwSecList = prepDispCompSecExprs(false);

        //     // plot title - use symbolic exps
        //     SymbExp exprS = new SymbExp(exprIn);
        //     SymbExp exprCMax = exprS.brac("compt.maxNB");
        //     SymbExp exprMax = exprS.brac("max");
        //     SymbExp exprTtl = exprS.div(exprMax);
        //     SymbExp evalExprCMax = exprCMax.brac("eval");
        //     SymbExp evalDispCMax = new SymbExp("solid.disp").brac("compt.maxNB").brac("eval");

        //     // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
        //     String titleStr = exprTtl.getString() + ", "
        //                         + exprMax.getString() + "="
        //                         + evalExprCMax.getString() + ", "
        //                         + "max(disp) = " 
        //                         + evalDispCMax.getString();
        //     System.out.println(titleStr);

        //     // create plot group, 
        //     // for each sector: create volume plot and deformation nodes
        //     model.result().create(pg, "PlotGroup3D");
        //     model.result(pg).label(pg);
        //     model.result(pg).set("data", dset);
        //     System.out.println("created pg " + pg);

        //     String vol = "vol";
        //     String def = "def";
        //     for (int si : secIdxList) {
        //         String sec = SymOps.secLblLUT()[si];
        //         vol = "vol" + sec;
        //         def = "def" + sec;
        //         model.result(pg).create(vol, "Volume");
        //         model.result(pg).feature(vol).label("Volume, sector " + sec);
        //         model.result(pg).feature(vol).create(def, "Deform");
        //         System.out.println("created vol " + vol + " with def " + def);
        //     }

        //     // create image node for export
        //     imgDefaultSettings(model, "img"+pg, pg);

        //     // loop over indices
        //     // only do set methods here
        //     // int iMax = model.result(pg).getStepCount(0);
        //     int iMax = model.sol("sol1").getSize()[1];
        //     for (int i=1; i<=iMax; i++) {
        //         System.out.println("plot mode "+i);

        //         model.result(pg).set("looplevel", i);
        //         model.result(pg).set("titletype", "manual");
        //         model.result(pg)
        //             .set("title", titleStr);
        //         model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
        //         model.result(pg).set("showlegends", false);

        //         // loop over sectors
        //         for (int si : secIdxList) {
        //             String sec = SymOps.secLblLUT()[si];
        //             vol = "vol" + sec;
        //             def = "def" + sec;

        //             System.out.println(vol + " " + dispSecList[si]);
        //             model.result(pg).feature(vol).set("expr", dispSecList[si]);
        //             model.result(pg).feature(vol).set("colortable", "Rainbow");
        //             model.result(pg).feature(vol).feature(def).set("expr", uvwSecList[si]);
                    
        //         }

        //         // TODO: replace index i with actual frequency
        //         Utils.createDir(outdir);
        //         for (String vw : views) {
        //             String fnameStr = "disp_" + i + "_" + vw + ".png";
        //             model.result(pg).set("view", "viewNB" + vw);
        //             model.result(pg).run();

        //             model.result().export("img"+pg)
        //                 .set("grid", false)
        //                 .set("pngfilename", outdir + "\\" + fnameStr);
        //             model.result().export("img"+pg).run();
        //             System.out.println("export: "+ outdir + "\\" + fnameStr);
        //         } 
        //     }
            
        // }
    }
    private static void oldcodeResultMirDset20250507() {
        // public static void prepMirDsetMec(Model model) {
        //     String dset = "";

        //     // mirror dset, mech
        //     dset = "dset1";
        //     int mecBCx = Params.getParamEvalInt(model, "mecBCx");
        //     int mecBCy = Params.getParamEvalInt(model, "mecBCy");
        //     int mecBCz = Params.getParamEvalInt(model, "mecBCz");

        //     String mir = "";
        //     Boolean mirxExists = (Math.abs(mecBCx) == 1);
        //     Boolean miryExists = (Math.abs(mecBCy) == 1);
        //     Boolean mirzExists = (Math.abs(mecBCz) == 1);
            
        //     // x-sym
        //     if (mirxExists) {
        //         mir = "mirx";
        //         model.result().dataset().create(mir, "Mirror3D");
        //         model.result().dataset(mir).label("Mirror dataset, X-symmetry");
        //         model.result().dataset(mir).set("data", dset);
        //         model.result().dataset(mir).set("quickplane", "yz");
        //         model.result().dataset(mir).set("quickx", 0);
        //         if (mecBCx == 1) {
        //             model.result().dataset(mir).set("vectortrans", "symmetric");
        //         } else if (mecBCx == -1) {
        //             model.result().dataset(mir).set("vectortrans", "antisymmetric");
        //         }
        //         model.result().dataset(mir).selection().geom("geom", 3);
        //         model.result().dataset(mir).selection().named("sel_NBdom");
        //         // model.result().param().set("mirdsetname", "'" + mir + "'");
        //         model.result().param().set("mirdsetname", mir);
        //         // mirxExists = true;
        //     }

        //     if (miryExists) {
        //         mir = "miry";
        //         model.result().dataset().create(mir, "Mirror3D");
        //         model.result().dataset(mir).label("Mirror dataset, Y-symmetry");
        //         if (mirxExists) {
        //             model.result().dataset(mir).set("data", "mirx");
        //         } else {
        //             model.result().dataset(mir).set("data", dset);
        //         }
        //         model.result().dataset(mir).set("quickplane", "xz");
        //         model.result().dataset(mir).set("quicky", 0);
        //         if (mecBCy == 1) {
        //             model.result().dataset(mir).set("vectortrans", "symmetric");
        //         } else if (mecBCy == -1) {
        //             model.result().dataset(mir).set("vectortrans", "antisymmetric");
        //         }
        //         model.result().dataset(mir).selection().geom("geom", 3);
        //         model.result().dataset(mir).selection().named("sel_NBdom");
        //         // model.result().param().set("mirdsetname", "'" + mir + "'");
        //         model.result().param().set("mirdsetname", mir);
        //     }

        //     if (mirzExists) {
        //         mir = "mirz";
        //         model.result().dataset().create(mir, "Mirror3D");
        //         model.result().dataset(mir).label("Mirror dataset, Z-symmetry");
        //         if (miryExists) {
        //             model.result().dataset(mir).set("data", "miry");
        //         } else if (mirxExists && !miryExists) {
        //             model.result().dataset(mir).set("data", "mirx");
        //         } else {
        //             model.result().dataset(mir).set("data", dset);
        //         }
        //         model.result().dataset(mir).set("quickplane", "xy");
        //         model.result().dataset(mir).set("quickz", 0);
        //         if (mecBCz == 1) {
        //             model.result().dataset(mir).set("vectortrans", "symmetric");
        //         } else if (mecBCz == -1) {
        //             model.result().dataset(mir).set("vectortrans", "antisymmetric");
        //         }
        //         model.result().dataset(mir).selection().geom("geom", 3);
        //         model.result().dataset(mir).selection().named("sel_NBdom");
        //         // model.result().param().set("mirdsetname", "'" + mir + "'");
        //         model.result().param().set("mirdsetname", mir);
        //     }
        // }
    }

    private static void oldcodeFullCompt20250507() {
        // added 20250408
        // create second component with full geometry for  plotting and postprocessing
        /* workflow:
        * - duplicate component
        * - mirror geometry depending on x/y/z-sym
        * - generate new selections
        */
        // public static void createFullGeom0(Model model) {
        //     String cmpt = model.param().get("comptName");
        //     String geom = model.param().get("geomName");

        //     // TODO: final (sym) beam tag - to abstract into new param
        //     String finSymTag = "trisymBeamHoles";

        //     // by default: copied entities will be suffixed by 1
        //     String cmpt1 = cmpt + "1";
        //     String geom1 = geom + "1";

        //     // copy component
        //     model.component().copy(cmpt1, cmpt);

        //     // create full geom with mirror
        //     int xsymInt = Params.getParamEvalInt(model, "xsym");
        //     int ysymInt = Params.getParamEvalInt(model, "ysym");
        //     int zsymInt = Params.getParamEvalInt(model, "zsym");
        //     String mir = "mirx";
        //     Boolean mirxExists = (Math.abs(xsymInt) == 1);
        //     Boolean miryExists = (Math.abs(ysymInt) == 1);
        //     Boolean mirzExists = (Math.abs(zsymInt) == 1);

        //     if (mirxExists) {
        //         mir = "mirx";
        //         model.component(cmpt1).geom(geom1).create(mir, "Mirror");
        //         model.component(cmpt1).geom(geom1).feature(mir)
        //         .set("keep", true)
        //         .set("axis", new int[]{1, 0, 0})
        //         .set("propagatesel", false);
        //         model.component(cmpt1).geom(geom1).feature(mir)
        //         .selection("input").set(finSymTag);
                
        //     }

        //     if (miryExists) {
        //         mir = "miry";
        //         model.component(cmpt1).geom(geom1).create(mir, "Mirror");
        //         model.component(cmpt1).geom(geom1).feature(mir)
        //         .set("keep", true)
        //         .set("axis", new int[]{0, 1, 0})
        //         .set("propagatesel", false);
        //         if (mirxExists) {
        //             // if mirror x already created, use mirror x and original domain
        //             model.component(cmpt1).geom(geom1).feature(mir)
        //             .selection("input").set(finSymTag, "mirx");
                    
        //         } else {
        //             // use original domain
        //             model.component(cmpt1).geom(geom1).feature(mir)
        //             .selection("input").set(finSymTag);
        //         }
                
                
        //     }

        //     if (mirzExists) {
        //         mir = "mirz";
        //         model.component(cmpt1).geom(geom1).create(mir, "Mirror");
        //         model.component(cmpt1).geom(geom1).feature(mir)
        //         .set("keep", true)
        //         .set("axis", new int[]{0, 0, 1})
        //         .set("propagatesel", false);
        //         if (mirxExists) {
        //             // if mirror x already created, use mirror x and original domain
        //             model.component(cmpt1).geom(geom1).feature(mir)
        //             .selection("input").set(finSymTag, "mirx");
        //         } else if (miryExists) {
        //             // if mirror y already created, use mirror y and original domain
        //             model.component(cmpt1).geom(geom1).feature(mir)
        //             .selection("input").set(finSymTag, "miry");
        //         } else if (mirxExists && miryExists) {
        //             // if mirror x&y already created, use mirror x&y and original domain
        //             model.component(cmpt1).geom(geom1).feature(mir)
        //             .selection("input").set(finSymTag, "mirx", "miry");
        //         } else {
        //             // use original domain
        //             model.component(cmpt1).geom(geom1).feature(mir)
        //             .selection("input").set(finSymTag);
        //         }
                
                
        //     }

        //     //.set("mir1", "mir2", "trisymBeamHoles");
        //     model.component(cmpt1).geom(geom1).run();
        //     model.component(cmpt1).geom(geom1).run("fin");
        // }
    }
    private static void oldcodeDefinitions20250507() {
        // ==== old code =====

        // below: all subsumed into genMecBCSelections
        // added 20250306
        // selection for periodic BC X-bnds 
        // public static void selectPBCXBnds (Model model) {
        //     int mecBCx = Params.getParamEvalInt(model, "mecBCx");
        //     if (mecBCx == 9) {
        //         String[] selTags = new String[]{"sel_xend", "sel_xsym"};
        //         unionSelection(model, "sel_PBCx", selTags, "Periodic BC x-planes");
        //     }
        // }

        // // added 20250306
        // // selection for symmetric BC bnds 
        // public static void selectSymBCBnds (Model model) {
        //     int mecBCx = Params.getParamEvalInt(model, "mecBCx");
        //     int mecBCy = Params.getParamEvalInt(model, "mecBCy");
        //     int mecBCz = Params.getParamEvalInt(model, "mecBCz");

        //     String selTagsStr = "";
        //     if (mecBCx == 1) {selTagsStr = selTagsStr + "sel_xsym, ";}
        //     if (mecBCy == 1) {selTagsStr = selTagsStr + "sel_ysym, ";}
        //     if (mecBCz == 1) {selTagsStr = selTagsStr + "sel_zsym, ";}

        //     if (!selTagsStr.isEmpty()) {
        //         String[] selTags = selTagsStr.split(", ");
        //         unionSelection(model, "sel_symBC", selTags, "Symmetry BC planes");
        //     }
        // }

        // // added 20250306
        // // selection for antisymmetric BC bnds 
        // // TODO: change symInt to mecBC_
        // public static void selectAntisymBCBnds (Model model) {
        //     int mecBCx = Params.getParamEvalInt(model, "mecBCx");
        //     int mecBCy = Params.getParamEvalInt(model, "mecBCy");
        //     int mecBCz = Params.getParamEvalInt(model, "mecBCz");

        //     String selTagsStr = "";
        //     if (mecBCx == -1) {selTagsStr = selTagsStr + "sel_xsym, ";}
        //     if (mecBCy == -1) {selTagsStr = selTagsStr + "sel_ysym, ";}
        //     if (mecBCz == -1) {selTagsStr = selTagsStr + "sel_zsym, ";}

        //     if (!selTagsStr.isEmpty()) {
        //         String[] selTags = selTagsStr.split(", ");
        //         unionSelection(model, "sel_antisymBC", selTags, "Antisymmetry BC planes");
        //     }
        // }

        // // added 20250307
        // // selection for fixed BCs
        // public static void selectFixedBCBnds (Model model) {
        //     int mecBCx = Params.getParamEvalInt(model, "mecBCx");
            
        //     String selTagsStr = "";
        //     // if xsym == 0, +/-1 (not PBC), apply fixed at x-end face
        //     if (mecBCx == 0 || Math.abs(mecBCx) == 1) {selTagsStr = selTagsStr + "sel_xend, ";}
        //     // if xsym = 0, apply fixed at x-sym face
        //     if (mecBCx == 0) {selTagsStr = selTagsStr + "sel_xsym, ";}

        //     if (!selTagsStr.isEmpty()) {
        //         String[] selTags = selTagsStr.split(", ");
        //         unionSelection(model, "sel_fixedBC", selTags, "Fixed BC planes");
        //     }
        // }

        

        // model.component("compt").selection().create("adj1", "Adjacent");
        // model.component("compt").selection().move("adj1", 11);
        // model.component("compt").selection("adj1").set("input", new String[]{"dif1"});
        // model.component("compt").selection("adj1").label("Cyl bnd without beam");
        
        // model.component("compt").selection().create("box1", "Box");
        // model.component("compt").selection("box1").set("entitydim", 2);
        // model.component("compt").selection("box1").set("inputent", "selections");
        // model.component("compt").selection("box1").set("input", new String[]{"adj1"});
        // model.component("compt").selection("box1").label("x-sym cyl plane");
        // model.component("compt").selection("box1").set("xmin", "-stol");
        // model.component("compt").selection("box1").set("xmax", "stol");
        // model.component("compt").selection("box1").set("ymin", "-w/2-stol");
        // model.component("compt").selection("box1").set("ymax", "w/2+stol");
        // model.component("compt").selection("box1").set("zmin", "-th");
        // model.component("compt").selection("box1").set("ymin", "-rPMLCyl-stol");
        // model.component("compt").selection("box1").set("ymax", "rPMLCyl+stol");
        // model.component("compt").selection("box1").set("zmin", "-rPMLCyl-stol");
        // model.component("compt").selection("box1").set("zmax", "rPMLCyl+stol");
        // model.component("compt").selection("box1").set("condition", "allvertices");
        // model.component("compt").selection().create("box2", "Box");
        // model.component("compt").selection("box2").label("x-end cyl plane");
        // model.component("compt").selection("box2").set("entitydim", 2);
        // model.component("compt").selection("box2").set("inputent", "selections");
        // model.component("compt").selection("box2").set("input", new String[]{"adj1"});
        // model.component("compt").selection("box2").set("xmin", "-stol");
        // model.component("compt").selection("box2").set("xmin", "beamLen-stol");
        // model.component("compt").selection("box2").set("xmax", "beamLen+stol");
        // model.component("compt").selection("box2").set("ymin", "-rPMLCyl-stol");
        // model.component("compt").selection("box2").set("ymax", "rPMLCyl+stol");
        // model.component("compt").selection("box2").set("zmin", "-rPMLCyl-stol");
        // model.component("compt").selection("box2").set("zmax", "rPMLCyl+stol");
        // model.component("compt").selection("box2").set("condition", "allvertices");
        // model.component("compt").selection().create("box3", "Box");
        // model.component("compt").selection("box3").label("y-sym cyl plane");
        // model.component("compt").selection("box3").set("inputent", "selections");
        // model.component("compt").selection("box3").set("entitydim", 2);
        // model.component("compt").selection("box3").set("inputent", "all");
        // model.component("compt").selection("box3").set("inputent", "selections");
        // model.component("compt").selection("box3").set("input", new String[]{"adj1"});
        // model.component("compt").selection("box3").set("ymin", "-stol");
        // model.component("compt").selection("box3").set("ymax", "stol");
        // model.component("compt").selection("box3").set("condition", "allvertices");
        // model.component("compt").selection().create("box4", "Box");
        // model.component("compt").selection("box4").label("z-sym cyl plane");
        // model.component("compt").selection("box4").set("entitydim", 2);
        // model.component("compt").selection("box4").set("inputent", "selections");
        // model.component("compt").selection("box4").set("input", new String[]{"adj1"});
        // model.component("compt").selection("box4").set("zmin", "-stol");
        // model.component("compt").selection("box4").set("zmax", "stol");
        // model.component("compt").selection("box4").set("condition", "allvertices");

        // model.component("compt").selection().create("dif2", "Difference");
        // model.component("compt").selection("dif2").label("cyl curved plane");
        // model.component("compt").selection("dif2").set("entitydim", 2);
        // model.component("compt").selection("dif2").set("add", new String[]{"adj1"});
        // model.component("compt").selection("dif2").set("subtract", new String[]{"box1", "box2", "box3", "box4"});
        // model.component("compt").selection("dif2")
        //     .set("subtract", new String[]{"box1", "box2", "box3", "box4", "sel_NBbnd"});

    }
    private static void oldcodeParams20250507(){
        // added 20250305
        // TODO: subsume under param checks
        // public static void setGeom_xyzsymBC(Model model, int xsym, int ysym, int zsym) {
        //     setParam(model, "xsym", xsym, "BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
        //     setParam(model, "ysym", ysym, "BC at y-symmetry plane: 1/-1 for even/odd, 0 for none");
        //     setParam(model, "zsym", zsym, "BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
        // }

        /* old code */
        // public static void addParamDefaultsForMechBands(Model model) {
        //     /* set default parameters */
        //     // names
        //     model.param().set("comptName", "compt", "Component name");
        //     model.param().set("geomName", "geom", "Geometry name");
        //     model.param().set("n_dims", 3, "No. of geometry dimensions");


        //     // geometry
        //     model.param().set("a", "5.58E-7", "Lattice constant");
        //     model.param().set("w", "7.63E-7", "Width");
        //     model.param().set("th", "3.44E-7", "Thickness");
        //     model.param().set("theta", "35", "Apex half-angle (for tri x-sect)");
        //     model.param().set("hx", "1.9E-7", "Hole x-diameter");
        //     model.param().set("hy", "5.91E-7", "Hole y-diameter");
        //     model.param().set("stol", "1E-8", "Tolerance for selections");
        //     model.param().set("xsect", "rect", "Cross-section geometry");
        //     model.param().set("ysym", 1, "Specify y-symmetry");
        //     model.param().set("zsym", 1, "Specify z-symmetry");

        //     // material
        //     model.param().set("rho_d", "3500", "Material density [kg m^-3]");
        //     model.param().set("D11", "1.1785E12", "Elasticity tensor, Voigt, 11-component [Pa]");
        //     model.param().set("D12", "2.25E10", "Elasticity tensor, Voigt, 12-component [Pa]");
        //     model.param().set("D13", "1.25E11", "Elasticity tensor, Voigt, 13-component [Pa]");
        //     model.param().set("D33", "1.076E12", "Elasticity tensor, Voigt, 33-component [Pa]");
        //     model.param().set("D44", "5.78E11", "Elasticity tensor, Voigt, 44-component [Pa]");
        //     model.param().set("D66", "4.755E11", "Elasticity tensor, Voigt, 66-component [Pa]");

        //     //solver
        //     model.param().set("n_kpts", "10", "No. of k-points (excluding gamma-point)");
        //     model.param().set("shift", "0", "Freq shift [Hz]");
        //     model.param().set("neigs", "9", "No. of eigenmodes to solve for");
        //     model.param().set("kx", "0", "Floquet wavevector");
            
        //     // perform checks
        //     // checkParams(model);
        //     System.out.println("addParamDefaultsForMechBands: done");
        // }

        // public static void addParamDefaultsForMechBands(Model model) {
        //     /* set default parameters */
        //     // names
        //     setDefaultModelParams(model);

        //     // geometry
        //     setGeom_a_w_hx_hy(model, 5.58E-7, 7.63E-7, 1.90E-7, 5.91E-7);
        //     setGeom_th(model, 3.44E-7);
        //     setGeom_xyzsymBC(model, 9, 1, 1);

        //     // material
        //     setDiamondMaterialParams(model, 45);

        //     //solver
        //     setSmeBands_nkpts(model, 10);
        //     setSme_neigs_freq(model, 9, 0);
            
        //     // perform checks
        //     // checkParams(model);
        //     System.out.println("addParamDefaultsForMechBands: done");
        // }
    }
}
