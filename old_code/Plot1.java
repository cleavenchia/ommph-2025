import java.util.*;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class Plot1 {
    public static void prepFullGeomOMDsets(Model model) {
        // mech sol dset, full geom
        String dset = "mdsetFull";
        model.result().dataset().create(dset, "Solution");
        model.result().dataset(dset).label("Mech sol dset, full geom");
        model.result().dataset(dset).set("solution", "sol1");
        model.result().dataset(dset).set("comp", "compt1");
        model.result().dataset(dset).set("frametype", "material");
        System.out.println("mdsetFull");

        // mech sol dset, full geom, cut plane at top
        String cpdset = "mdsetcpXY";
        model.result().dataset().create(cpdset, "CutPlane");
        model.result().dataset(cpdset).label("Mech sol dset, full geom, top cut");
        model.result().dataset(cpdset).set("data", dset);
        model.result().dataset(cpdset).set("quickplane", "xy");
        model.result().dataset(cpdset).set("quickz", "th/2");

        cpdset = "mdsetcpYZ";
        model.result().dataset().create(cpdset, "CutPlane");
        model.result().dataset(cpdset).set("data", dset);
        model.result().dataset(cpdset).label("Mech sol dset, full geom, cross-section cut");
        // -  create planes at +/- x0, in between center two holes
        model.result().dataset(cpdset).set("quickx", "-a/2*(1-maxdef)");
        model.result().dataset(cpdset).set("genparaactive", true);
        model.result().dataset(cpdset).set("genparadist", "a*(1-maxdef)");

        // opt sol dset, full geom
        dset = "odsetFull";
        model.result().dataset().create(dset, "Solution");
        model.result().dataset(dset).label("Opt sol dset, full geom");
        model.result().dataset(dset).set("solution", "sol2");
        model.result().dataset(dset).set("comp", "compt1");
        model.result().dataset(dset).set("frametype", "material");
        System.out.println("odsetFull");

        // opt sol dset, full geom, cut plane at top
        cpdset = "odsetcpXY";
        model.result().dataset().create(cpdset, "CutPlane");
        model.result().dataset(cpdset).label("Opt sol dset, full geom, top cut");
        model.result().dataset(cpdset).set("data", dset);
        model.result().dataset(cpdset).set("quickplane", "xy");
        model.result().dataset(cpdset).set("quickz", "th/2");

        cpdset = "odsetcpYZ";
        model.result().dataset().create(cpdset, "CutPlane");
        model.result().dataset(cpdset).set("data", dset);
        model.result().dataset(cpdset).label("Opt sol dset, full geom, cross-section cut");
        // -  create planes at +/- x0, in between center two holes
        model.result().dataset(cpdset).set("quickx", "-a/2*(1-maxdef)");
        model.result().dataset(cpdset).set("genparaactive", true);
        model.result().dataset(cpdset).set("genparadist", "a*(1-maxdef)");
        

        // add result params for parity operators
        // - convert to 1 if no sym present
        // mech
        model.result().param().set("px", "(mecBCx==0)*1 + (abs(mecBCx)==1)*mecBCx");
        model.result().param().set("py", "(mecBCy==0)*1 + (abs(mecBCy)==1)*mecBCy");
        model.result().param().set("pz", "(mecBCz==0)*1 + (abs(mecBCz)==1)*mecBCz");

        // opt
        model.result().param().set("ox", "(optBCx==0)*1 + (abs(optBCx)==1)*optBCx");
        model.result().param().set("oy", "(optBCy==0)*1 + (abs(optBCy)==1)*optBCy");
        model.result().param().set("oz", "(optBCz==0)*1 + (abs(optBCz)==1)*optBCz");

    }

    // 

    public static String[] prepDispSecExprs(boolean normalized) {
        // return list where list[si] = displacement plot expression for sector si
        String[] exprs = new String[8];
        String exprIn = "solid.disp";
        for (int si=0; si<8; si++) {
            // String fac = SymOps.symSecDispLUT()[si];
            String sec = SymOps.secLblLUT()[si];
            SymbExp exprge = new SymbExp(exprIn).brac("compt.ge"+sec);
            if (normalized) {
                SymbExp exprcmax = new SymbExp(exprIn).brac("compt.maxNB");
                exprge = exprge.div(exprcmax);
            }
            exprs[si] = exprge.getString();
        }

        return exprs;
    }

    public static String[][] prepDispCompSecExprs(boolean normalized) {
        // return list where list[si][di] = displacement plot expression for sector si, disp compt di
        String[][] exprs = new String[8][3];
        String[] dcomps = new String[] {"u", "v", "w"};
        for (int si=0; si<8; si++) {
            // String fac = SymOps.symSecDispLUT()[si];
            String sec = SymOps.secLblLUT()[si];

            for (int di=0; di<3; di++) {
                SymbExp exprge = new SymbExp(dcomps[di]).brac("compt.ge"+sec);
                SymbExp prefac = new SymbExp(SymOps.uvwSecPre(dcomps)[si][di]);
                SymbExp exprpge = prefac.times(exprge);
                if (normalized) {
                    SymbExp exprcmax = new SymbExp(dcomps[di]).brac("abs").brac("compt.maxNB");
                    exprpge = exprpge.div(exprcmax);
                }
                exprs[si][di] = exprpge.getString();
            }

            
            
            
        }

        return exprs;
    }

    public static String[][] prepStrainCompSecExprs(boolean normalized) {
        // return list where list[si][vi] = strain plot expression for sector si, strain compt vi
        String[][] exprs = new String[8][6];
        String[] ecomps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        for (int si=0; si<8; si++) {
            // String fac = SymOps.symSecDispLUT()[si];
            String sec = SymOps.secLblLUT()[si];

            for (int vi=0; vi<6; vi++) {
                SymbExp exprge = new SymbExp("solid."+ecomps[vi]).brac("compt.ge"+sec);
                SymbExp prefac = new SymbExp(SymOps.eVoSecPre(ecomps)[si][vi]);
                SymbExp exprpge = prefac.times(exprge);
                if (normalized) {
                    SymbExp exprcmax = new SymbExp("solid."+ecomps[vi]).brac("abs").brac("compt.maxNB");
                    exprpge = exprpge.div(exprcmax);
                }
                exprs[si][vi] = exprpge.getString();
            }

        }

        return exprs;
    }

    // TODO: try with E-field to see if below works
    public static String[] prepEnormSecExprs(boolean normalized) {
        // return list where list[si] = displacement plot expression for sector si
        String[] exprs = new String[8];
        String exprIn = "ewfd.normE";
        for (int si=0; si<8; si++) {
            // String fac = SymOps.symSecDispLUT()[si];
            String sec = SymOps.secLblLUT()[si];
            SymbExp exprge = new SymbExp(exprIn).brac("compt.ge"+sec+"All");
            if (normalized) {
                SymbExp exprcmax = new SymbExp(exprIn).brac("compt.maxAll");
                exprge = exprge.div(exprcmax);
            }
            exprs[si] = exprge.getString();
        }

        return exprs;
    }

    public static String[][] prepECompSecExprs(boolean normalized) {
        // return list where list[si][di] = displacement plot expression for sector si, disp compt di
        String[][] exprs = new String[8][3];
        String[] dcomps = new String[] {"Ex", "Ey", "Ez"};
        for (int si=0; si<8; si++) {
            // String fac = SymOps.symSecDispLUT()[si];
            String sec = SymOps.secLblLUT()[si];

            for (int di=0; di<3; di++) {
                SymbExp exprge = new SymbExp("ewfd."+dcomps[di]).brac("compt.ge"+sec+"All");
                SymbExp prefac = new SymbExp(SymOps.oExyzSecPre(dcomps)[si][di]);
                SymbExp exprpge = prefac.times(exprge);
                if (normalized) {
                    SymbExp exprcmax = new SymbExp("ewfd."+dcomps[di]).brac("abs").brac("compt.maxAll");
                    exprpge = exprpge.div(exprcmax);
                }
                exprs[si][di] = exprpge.getString();
            }
            
        }

        return exprs;
    }

    public static void dispDef(Model model, String outdir) {
        String dset = "mdsetFull";
        String[] views = {"Pers", "XY", "YZ"};

        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        
        String[] dispComps = new String[] {"u", "v", "w"};

        String pg = "dispDef";

        String exprIn = "solid.disp";
        
        String[] dispSecList = prepDispSecExprs(true);
        String[][] uvwSecList = prepDispCompSecExprs(false);
        

        // use symbolic exps
        SymbExp exprS = new SymbExp(exprIn);
        SymbExp exprCMax = exprS.brac("compt.maxNB");
        SymbExp exprMax = exprS.brac("max");
        SymbExp exprTtl = exprS.div(exprMax);
        SymbExp evalExprCMax = exprCMax.brac("eval");
        SymbExp evalDispCMax = new SymbExp("solid.disp").brac("compt.maxNB").brac("eval");

        // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
        String titleStr = exprTtl.getString() + ", "
                            + exprMax.getString() + "="
                            + evalExprCMax.getString() + ", "
                            + "max(disp) = " 
                            + evalDispCMax.getString();
        System.out.println(titleStr);

        // create pg and slices
        model.result().create(pg, "PlotGroup3D");
        model.result(pg).label(pg);
        model.result(pg).set("data", dset);
        System.out.println("created pg " + pg);

        String vol = "vol";
        String def = "def";
        for (int si : secIdxList) {
            String sec = SymOps.secLblLUT()[si];
            vol = "vol" + sec;
            def = "def" + sec;
            model.result(pg).create(vol, "Volume");
            model.result(pg).feature(vol).label("Volume, sector " + sec);
            model.result(pg).feature(vol).create(def, "Deform");
            System.out.println("created vol " + vol + " with def " + def);
        }

        // create image node for export
        imgDefaultSettings(model, "img"+pg, pg);

        // loop over indices
        // only do set methods here
        int iMax = model.result(pg).getStepCount(0);
        for (int i=1; i<=iMax; i++) {
            System.out.println("plot mode "+i);

            model.result(pg).set("looplevel", i);
            model.result(pg).set("titletype", "manual");
            model.result(pg)
                .set("title", titleStr);
            model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
            model.result(pg).set("showlegends", false);

            // loop over sectors
            for (int si : secIdxList) {
                String sec = SymOps.secLblLUT()[si];
                vol = "vol" + sec;
                def = "def" + sec;

                System.out.println(vol + " " + dispSecList[si]);
                model.result(pg).feature(vol).set("expr", dispSecList[si]);
                model.result(pg).feature(vol).set("colortable", "Rainbow");
                model.result(pg).feature(vol).feature(def).set("expr", uvwSecList[si]);
                
            }

            // TODO: replace index i with actual frequency
            Utils.createDir(outdir);
            for (String vw : views) {
                String fnameStr = "disp_" + i + "_" + vw + ".png";
                model.result(pg).set("view", "viewNB" + vw);
                model.result(pg).run();

                model.result().export("img"+pg)
                    .set("grid", false)
                    .set("pngfilename", outdir + "\\" + fnameStr);
                model.result().export("img"+pg).run();
                System.out.println("export: "+ outdir + "\\" + fnameStr);
            } 

        
            
            
            
        }
        // String[] sgnFlip = SymOps.dispSgnFlipLUT()[di];
    }

    public static void dispMultiSlice(Model model, String outdir) {
        String dset = "mdsetFull";
        
        String[] views = {"XY", "YZ"};

        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        String[] dispComps = new String[] {"u", "v", "w"};

        // String[] dispSecList = prepDispSecExprs(true);
        String[][] uvwSecList = prepDispCompSecExprs(true);
        
        for (int di=0; di<dispComps.length; di++) {
            String exprIn = dispComps[di];
            // String[] sgnFlip = SymOps.dispSgnFlipLUT()[di];
            String pg = "disp" + exprIn + "MSlc";

            // use symbolic exps
            SymbExp exprS = new SymbExp(exprIn);
            SymbExp exprCMax = exprS.brac("compt.maxNB");
            SymbExp exprMax = exprS.brac("max");
            SymbExp exprTtl = exprS.div(exprMax);
            SymbExp evalExprCMax = exprCMax.brac("eval");
            SymbExp evalDispCMax = new SymbExp("solid.disp").brac("compt.maxNB").brac("eval");

            // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
            String titleStr = exprTtl.getString() + ", "
                                + exprMax.getString() + "="
                                + evalExprCMax.getString() + ", "
                                + "max(disp) = " 
                                + evalDispCMax.getString();
            System.out.println(titleStr);

            // create pg and slices
            model.result().create(pg, "PlotGroup3D");
            model.result(pg).label(pg);
            model.result(pg).set("data", dset);
            System.out.println("created pg " + pg);

            String mslc = "mslc";
            for (int si : secIdxList) {
                String sec = SymOps.secLblLUT()[si];
                mslc = "mslc" + sec;
                model.result(pg).create(mslc, "Multislice");
                model.result(pg).feature(mslc).label("MSlc, sector " + sec);
                System.out.println("created mslc " + mslc);
            }

            // create image node for export
            imgDefaultSettings(model, "img"+pg, pg);

            // loop over indices
            // only do set methods here
            int iMax = model.result(pg).getStepCount(0);
            for (int i=1; i<=iMax; i++) {
                System.out.println("plot mode "+i);
                
                // set eigenmode index to plot:
                model.result(pg).set("looplevel", i);
                model.result(pg).set("titletype", "manual");
                model.result(pg)
                    .set("title", titleStr);
                model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
                model.result(pg).set("showlegends", false);
                
                // loop over sectors
                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                    String[] sgn = SymOps.secSgnStrLUT()[si];
                    mslc = "mslc" + sec;
                    
                    // SymbExp reflSgn = new SymbExp(sgn[di]+"1");
                    // SymbExp exprG = exprS.brac("compt.ge"+sec);
                    // SymbExp exprPlt = reflSgn.times(px).times(py).times(pz).times(exprG).div(exprCMax);
                    // String exprStr = exprPlt.getString();
                    String exprStr = uvwSecList[si][di];
                    
                    // String exprStr = "compt.geXpYp(u)/compt.maxNB(u)";
                    System.out.println(mslc + " " + exprStr);
                    model.result(pg).feature(mslc).set("expr", exprStr);
                    model.result(pg).feature(mslc).set("titletype", "none");
                    model.result(pg).feature(mslc).set("multiplanexmethod", "coord");
                    model.result(pg).feature(mslc).set("xcoord", sgn[0] +"a/2*(1-maxdef)");
                    model.result(pg).feature(mslc).set("multiplaneymethod", "coord");
                    model.result(pg).feature(mslc).set("ycoord", 0);
                    model.result(pg).feature(mslc).set("multiplanezmethod", "coord");
                    model.result(pg).feature(mslc).set("zcoord", "th/2");
                    model.result(pg).feature(mslc).set("rangecoloractive", true);
                    model.result(pg).feature(mslc).set("rangecolormin", -1);
                    model.result(pg).feature(mslc).set("rangecolormax", 1);
                    model.result(pg).feature(mslc).set("colortable", "WaveLightClassic");
                    model.result(pg).feature(mslc).set("resolution", "normal");
                    
                }

                // TODO: replace index i with actual frequency
                Utils.createDir(outdir);
                for (String vw : views) {
                    String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                    model.result(pg).set("view", "viewNB" + vw);
                    model.result(pg).run();

                    model.result().export("img"+pg)
                        .set("grid", false)
                        .set("pngfilename", outdir + "\\" + fnameStr);
                    model.result().export("img"+pg).run();
                    System.out.println("export: "+ outdir + "\\" + fnameStr);
                }           

            }
        }
    }

    public static void strainMultiSlice(Model model, String outdir) {
        String dset = "mdsetFull";
        
        String[] views = {"XY", "YZ"};

        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        

        String[] strainComps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        String[][] strainSgnFlip = SymOps.secStrainSgnLUT();
        String[][] eSecList = prepStrainCompSecExprs(true);

        // int di = 0;
        for (int ei=0; ei<strainComps.length; ei++) {
            String exprIn = strainComps[ei];
            // String[] sgnFlip = SymOps.dispSgnFlipLUT()[ei];
            String pg = "strain" + exprIn + "MSlc";

            // use symbolic exps
            SymbExp exprS = new SymbExp("solid."+exprIn);
            SymbExp exprCMax = exprS.brac("compt.maxNB");
            SymbExp exprMax = exprS.brac("max");
            SymbExp exprTtl = exprS.div(exprMax);
            SymbExp evalExprCMax = exprCMax.brac("eval");
            SymbExp evalDispCMax = new SymbExp("solid.disp").brac("compt.maxNB").brac("eval");

            // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
            String titleStr = exprTtl.getString() + ", "
                                + exprMax.getString() + "="
                                + evalExprCMax.getString() + ", "
                                + "max(disp) = " 
                                + evalDispCMax.getString();
            System.out.println(titleStr);

            // create pg and slices
            model.result().create(pg, "PlotGroup3D");
            model.result(pg).label(pg);
            model.result(pg).set("data", dset);
            System.out.println("created pg " + pg);

            String mslc = "mslc";
            for (int si : secIdxList) {
                String sec = SymOps.secLblLUT()[si];
                mslc = "mslc" + sec;
                model.result(pg).create(mslc, "Multislice");
                model.result(pg).feature(mslc).label("MSlc, sector " + sec);
                System.out.println("created mslc " + mslc);
            }

            // create image node for export
            imgDefaultSettings(model, "img"+pg, pg);

            // loop over indices
            // only do set methods here
            int iMax = model.result(pg).getStepCount(0);
            for (int i=1; i<=iMax; i++) {
                System.out.println("plot mode "+i);
                
                // set eigenmode index to plot:
                model.result(pg).set("looplevel", i);
                model.result(pg).set("titletype", "manual");
                model.result(pg)
                    .set("title", titleStr);
                model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
                model.result(pg).set("showlegends", false);
                
                // loop over sectors
                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                    String[] sgn = SymOps.secSgnStrLUT()[si];
                    // String esgn = strainSgnFlip[si][ei];
                    mslc = "mslc" + sec;
                    
                    // SymbExp reflSgn = new SymbExp(esgn+"1");
                    // SymbExp exprG = exprS.brac("compt.ge"+sec);
                    // SymbExp exprPlt = reflSgn.times(px).times(py).times(pz).times(exprG).div(exprCMax);
                    // String exprStr = exprPlt.getString();
                    String exprStr = eSecList[si][ei];
                    
                    // String exprStr = "compt.geXpYp(u)/compt.maxNB(u)";
                    System.out.println(mslc + " " + exprStr);
                    model.result(pg).feature(mslc).set("expr", exprStr);
                    model.result(pg).feature(mslc).set("titletype", "none");
                    model.result(pg).feature(mslc).set("multiplanexmethod", "coord");
                    model.result(pg).feature(mslc).set("xcoord", sgn[0] +"a/2*(1-maxdef)");
                    model.result(pg).feature(mslc).set("multiplaneymethod", "coord");
                    model.result(pg).feature(mslc).set("ycoord", 0);
                    model.result(pg).feature(mslc).set("multiplanezmethod", "coord");
                    model.result(pg).feature(mslc).set("zcoord", "th/2");
                    model.result(pg).feature(mslc).set("rangecoloractive", true);
                    model.result(pg).feature(mslc).set("rangecolormin", -1);
                    model.result(pg).feature(mslc).set("rangecolormax", 1);
                    model.result(pg).feature(mslc).set("colortable", "WaveLightClassic");
                    model.result(pg).feature(mslc).set("resolution", "normal");
                    
                }

                // TODO: replace index i with actual frequency
                Utils.createDir(outdir);
                for (String vw : views) {
                    String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                    model.result(pg).set("view", "viewNB" + vw);
                    model.result(pg).run();

                    model.result().export("img"+pg)
                        .set("grid", false)
                        .set("pngfilename", outdir + "\\" + fnameStr);
                    model.result().export("img"+pg).run();
                    System.out.println("export: "+ outdir + "\\" + fnameStr);
                }           

            }
        }
    }

    public static void imgDefaultSettings(Model model, String imgName, String plotGroupName) {
        // model.view("view4").set("showgrid", false);
        model.result().export().create(imgName, plotGroupName, "Image");
        // for options 3D, needed to disable each and every setting before enabling desired settings.
        model.result().export(imgName)
        .set("size", "manualweb")
        .set("unit", "px").set("height", "600").set("width", "800")
        .set("lockratio", "off")
        .set("resolution", 150)
        .set("antialias", "on")
        .set("zoomextents", "on")
        .set("fontsize", 6)
        .set("colortheme", "globaltheme")
        .set("background", "transparent")
        .set("options1d", "off")
        .set("options2d", "off")
        .set("options3d", "off")
        .set("options3d", "on")
        .set("title3d", false)
        .set("legend3d", false)
        .set("grid", false)
        .set("axisorientation", false)
        .set("logo3d", false)
        .set("title3d", true)
        .set("axisorientation", true)
        .set("legend3d", false)
        .set("target", "file").set("imagetype", "png")
        .set("addsuffix", "off")
        .set("sourceobject", plotGroupName);
        
    }

    // to deprecate
    // public static String[][] prepDispCompSecExprs0(boolean normalized) {
    //     // return list where list[si][di] = displacement plot expression for sector si, disp compt di
    //     String[][] exprs = new String[8][3];
    //     String[] dcomps = new String[] {"u", "v", "w"};
    //     for (int si=0; si<8; si++) {
    //         // String fac = SymOps.symSecDispLUT()[si];
    //         String sec = SymOps.secLblLUT()[si];

    //         for (int di=0; di<3; di++) {
    //             SymbExp exprge = new SymbExp(dcomps[di]).brac("compt.ge"+sec);
    //             SymbExp prefac = new SymbExp(SymOps.symSecDispLUT()[si][di]);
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

    // // to deprecate
    // public static String[][] prepStrainCompSecExprs0(boolean normalized) {
    //     // return list where list[si][vi] = strain plot expression for sector si, strain compt vi
    //     String[][] exprs = new String[8][6];
    //     String[] ecomps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
    //     for (int si=0; si<8; si++) {
    //         // String fac = SymOps.symSecDispLUT()[si];
    //         String sec = SymOps.secLblLUT()[si];

    //         for (int vi=0; vi<6; vi++) {
    //             SymbExp exprge = new SymbExp("solid."+ecomps[vi]).brac("compt.ge"+sec);
    //             SymbExp prefac = new SymbExp(SymOps.symSecStrainLUT()[si][vi]);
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

    

    public static void main(String[] args) {
        // test prep disp sec exprs
        for (int si=0; si<8; si++) {
            System.out.println("disp, si="+si+" "+SymOps.secLblLUT()[si]);
            System.out.println(prepDispSecExprs(true)[si]);
            for (int di=0; di<3; di++) {
                System.out.println(prepDispCompSecExprs(true)[si][di]);
            }
            System.out.println("");
            System.out.println("strain, si="+si+" "+SymOps.secLblLUT()[si]);
            for (int vi=0; vi<6; vi++) {
                System.out.println(prepStrainCompSecExprs(true)[si][vi]);
            }
            System.out.println("");
        }
    }
}
