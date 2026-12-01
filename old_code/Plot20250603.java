import java.util.*;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class Plot20250603 {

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

    // TODO: test with E-field to see if below works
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

    // TODO: test with E-field to see if below works
    // covariant vector - same as (u,v,w) - should transform in same way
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

    

    // version using mirror dataset
    public static void dispDeformation(Model model, String outdir) {
        String dset = model.result().param().get("mirdsetname");
        // System.out.println(dset);
        String[] views = {"Pers", "XY", "YZ"};

        String pg = "dispDef";
        String exprIn = "solid.disp";

        String mecsol = model.param().get("mecsol");
        double[] wms = Results.getEigFreqs(model, mecsol);

        // plot title - use symbolic exps
        SymbExp exprS = new SymbExp(exprIn);
        SymbExp exprCMax = exprS.brac("compt.maxNB");
        SymbExp exprMax = exprS.brac("max");
        SymbExp exprTtl = exprS.div(exprMax);
        SymbExp evalExprCMax = exprCMax.brac("eval");
        SymbExp evalDispCMax = new SymbExp("solid.disp").brac("compt.maxNB").brac("eval");

        // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
        String titleStr = exprTtl.getString() + ", "
                            + exprMax.getString() + "="
                            + evalExprCMax.getString();
        // System.out.println(titleStr);

        // create plot group, 
        // for each sector: create volume plot and deformation nodes
        model.result().create(pg, "PlotGroup3D");
        model.result(pg).label(pg);
        model.result(pg).set("data", dset);
        // System.out.println("created pg " + pg);

        String vol = "vol";
        String def = "def";
        model.result(pg).create(vol, "Volume");
        model.result(pg).feature(vol).label("Volume");
        model.result(pg).feature(vol).create(def, "Deform");
        // System.out.println("created vol " + vol + " with def " + def);
        

        // create image node for export
        imgDefaultSettings(model, "img"+pg, pg);

        // int iMax = model.result(pg).getStepCount(0);

        // int iMax = model.sol(mecsol).getSize()[1];
        // for (int i=1; i<=iMax; i++) {
        
        // 20250516: changed to plot for localized modes
        for (int i : getModeIdxsToPlot(model)) {
            // System.out.println("plot mode "+i);

            model.result(pg).set("looplevel", i);
            model.result(pg).set("titletype", "manual");
            model.result(pg)
                .set("title", titleStr);
            model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
            model.result(pg).set("showlegends", true);
            model.result(pg).set("legendpos", "right");
            model.result(pg).set("edges", false);

            // System.out.println(vol + " " + dispSecList[si]);
            model.result(pg).feature(vol).set("expr", exprS.div(exprCMax).getString());
            model.result(pg).feature(vol).set("colortable", "Rainbow");
            model.result(pg).feature(vol).set("rangecoloractive", true);
            model.result(pg).feature(vol).set("rangecolormin", 0);
            model.result(pg).feature(vol).set("rangecolormax", 1);
            model.result(pg).feature(vol).set("resolution", "normal");
            model.result(pg).feature(vol).feature(def).set("expr", new String[]{"u", "v", "w"});

            // TODO: replace index i with actual frequency
            Utils.createDir(outdir);
            for (String vw : views) {
                String fnameStr = String.format("disp_wm%.2fGHz_%s.png",
                                                wms[i-1]*1E-9, vw);
                // String fnameStr = "disp_" + i + "_" + vw + ".png";
                model.result(pg).set("view", "viewNB" + vw);
                model.result(pg).run();

                model.result().export("img"+pg)
                    .set("legend3d", true)
                    .set("grid", false)
                    .set("pngfilename", outdir + "\\" + fnameStr);
                model.result().export("img"+pg).run();
                System.out.println("export: "+ outdir + "\\" + fnameStr);
            } 

        }
        
    }

    public static void dispSurfSlc(Model model, String outdir) {
        String dset = "mdsetFull";

        String xsectStr = model.param().get("xsect");
        String cpdset = "mdsetcpXY";
        model.result().dataset(cpdset).set("quickz", "th/2");
        if (xsectStr.equals("rect")){
            model.result().dataset(cpdset).set("quickz", "0");
        }

        String[] views = {"XY", "YZ"};

        String mecsol = model.param().get("mecsol");
        double[] wms = Results.getEigFreqs(model, mecsol);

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
            String pg = "disp" + exprIn + "SurfSlc";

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
            // System.out.println(titleStr);

            // create pg and slices
            model.result().create(pg, "PlotGroup3D");
            model.result(pg).label(pg);
            model.result(pg).set("data", dset);
            // System.out.println("created pg " + pg);

            String mslc = "";
            for (String vw : views) {
                String ln = "line" + vw;
                model.result(pg).create(ln, "Line");

                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                
                    mslc = "surf" + vw + "_" + sec;
                    model.result(pg).create(mslc, "Surface");
                    model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
                    // System.out.println("created surface " + vw + "" + mslc);

                    
                }
            }

            // create image node for export
            imgDefaultSettings(model, "img"+pg, pg);

            // loop over indices
            // only do set methods here
            // int iMax = model.result(pg).getStepCount(0);

            // int iMax = model.sol(mecsol).getSize()[1];
            // for (int i=1; i<=iMax; i++) {
            
            // 20250516: changed to plot for localized modes
            for (int i : getModeIdxsToPlot(model)) {
                // System.out.println("plot mode "+i);

                // set eigenmode index to plot:
                model.result(pg).set("looplevel", i);
                model.result(pg).set("titletype", "manual");
                model.result(pg)
                    .set("title", titleStr);
                model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
                model.result(pg).set("showlegends", false);
                model.result(pg).set("applyselectiontodatasetedges", false);
                model.result(pg).set("edges", false);
                
                // loop over sectors
                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                    String exprStr = uvwSecList[si][di];

                    for (String vw : views) {
                        mslc = "surf" + vw + "_" + sec;
                        String sdset = "mdsetcp" + vw;

                        // System.out.println(mslc + " " + exprStr);
                        model.result(pg).feature(mslc).set("data", sdset);
                        model.result(pg).feature(mslc).set("looplevel", i);
                        model.result(pg).feature(mslc).set("expr", exprStr);
                        model.result(pg).feature(mslc).set("titletype", "none");
                        
                        model.result(pg).feature(mslc).set("rangecoloractive", true);
                        model.result(pg).feature(mslc).set("rangecolormin", -1);
                        model.result(pg).feature(mslc).set("rangecolormax", 1);
                        model.result(pg).feature(mslc).set("colortable", "WaveLightClassic");
                        model.result(pg).feature(mslc).set("resolution", "normal");

                        String ln = "line" + vw;
                        model.result(pg).feature(ln).set("data", sdset);
                        model.result(pg).feature(ln).set("solutionparams", "parent");
                        model.result(pg).feature(ln).set("expr", "1");
                        model.result(pg).feature(ln).set("coloring", "uniform");
                        model.result(pg).feature(ln).set("color", "black");
                        model.result(pg).feature(ln).set("linetype", "line");
                        model.result(pg).feature(ln).active(false);
                    }
                    
                    
                    
                }

                // TODO: replace index i with actual frequency
                Utils.createDir(outdir);
                for (String vw : views) {
                    String fnameStr = String.format("%s_wm%.2fGHz_%s.png",
                                                exprIn, wms[i-1]*1E-9, vw);
                    // String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                    String ln = "line" + vw;
                    model.result(pg).set("view", "viewNB" + vw);
                    model.result(pg).feature(ln).active(true);
                    model.result(pg).run();

                    model.result().export("img"+pg)
                        .set("grid", false)
                        .set("pngfilename", outdir + "\\" + fnameStr);
                    model.result().export("img"+pg).run();
                    System.out.println("export: "+ outdir + "\\" + fnameStr);

                    model.result(pg).feature(ln).active(false);
                    model.result(pg).run();
                }  

            }


        }
    }

    public static void strainSurfSlc(Model model, String outdir) {
        String dset = "mdsetFull";

        String xsectStr = model.param().get("xsect");
        String cpdset = "mdsetcpXY";
        model.result().dataset(cpdset).set("quickz", "th/2");
        if (xsectStr.equals("rect")){
            model.result().dataset(cpdset).set("quickz", "0");
        }
        
        String[] views = {"XY", "YZ"};

        
        String mecsol = model.param().get("mecsol");
        double[] wms = Results.getEigFreqs(model, mecsol);

        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        String[] strainComps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        String[][] eSecList = prepStrainCompSecExprs(true);

        for (int ei=0; ei<strainComps.length; ei++) {
            String exprIn = strainComps[ei];
            String pg = "strain" + exprIn + "SurfSlc";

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
            // System.out.println(titleStr);

            // create pg and slices
            model.result().create(pg, "PlotGroup3D");
            model.result(pg).label(pg);
            model.result(pg).set("data", dset);
            // System.out.println("created pg " + pg);

            String mslc = "";
            for (String vw : views) {
                String ln = "line" + vw;
                model.result(pg).create(ln, "Line");

                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                
                    mslc = "surf" + vw + "_" + sec;
                    model.result(pg).create(mslc, "Surface");
                    model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
                    // System.out.println("created surface " + vw + "" + mslc);

                    
                }
            }

            // create image node for export
            imgDefaultSettings(model, "img"+pg, pg);

            // loop over indices
            // only do set methods here
            // int iMax = model.result(pg).getStepCount(0);

            // int iMax = model.sol(mecsol).getSize()[1];
            // for (int i=1; i<=iMax; i++) {
            
            // 20250516: changed to plot for localized modes
            for (int i : getModeIdxsToPlot(model)) {
                // System.out.println("plot mode "+i);
                
                // set eigenmode index to plot:
                model.result(pg).set("looplevel", i);
                model.result(pg).set("titletype", "manual");
                model.result(pg)
                    .set("title", titleStr);
                model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
                model.result(pg).set("showlegends", false);
                model.result(pg).set("applyselectiontodatasetedges", false);
                model.result(pg).set("edges", false);
                
                // loop over sectors
                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                    String exprStr = eSecList[si][ei];

                    for (String vw : views) {
                        mslc = "surf" + vw + "_" + sec;
                        String sdset = "mdsetcp" + vw;

                        // System.out.println(mslc + " " + exprStr);
                        model.result(pg).feature(mslc).set("data", sdset);
                        model.result(pg).feature(mslc).set("looplevel", i);
                        model.result(pg).feature(mslc).set("expr", exprStr);
                        model.result(pg).feature(mslc).set("titletype", "none");
                        
                        model.result(pg).feature(mslc).set("rangecoloractive", true);
                        model.result(pg).feature(mslc).set("rangecolormin", -1);
                        model.result(pg).feature(mslc).set("rangecolormax", 1);
                        model.result(pg).feature(mslc).set("colortable", "WaveLightClassic");
                        model.result(pg).feature(mslc).set("resolution", "normal");

                        String ln = "line" + vw;
                        model.result(pg).feature(ln).set("data", sdset);
                        model.result(pg).feature(ln).set("solutionparams", "parent");
                        model.result(pg).feature(ln).set("expr", "1");
                        model.result(pg).feature(ln).set("coloring", "uniform");
                        model.result(pg).feature(ln).set("color", "black");
                        model.result(pg).feature(ln).set("linetype", "line");
                        model.result(pg).feature(ln).active(false);
                    }
                }

                // TODO: replace index i with actual frequency
                Utils.createDir(outdir);
                for (String vw : views) {
                    String fnameStr = String.format("%s_wm%.2fGHz_%s.png",
                                                exprIn, wms[i-1]*1E-9, vw);
                    // String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                    // String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                    String ln = "line" + vw;
                    model.result(pg).set("view", "viewNB" + vw);
                    model.result(pg).feature(ln).active(true);
                    model.result(pg).run();

                    model.result().export("img"+pg)
                        .set("grid", false)
                        .set("pngfilename", outdir + "\\" + fnameStr);
                    model.result().export("img"+pg).run();
                    System.out.println("export: "+ outdir + "\\" + fnameStr);

                    model.result(pg).feature(ln).active(false);
                    model.result(pg).run();
                }  
            }



        }

    }

    public static void enormSurfSlc(Model model, String outdir) {
        String dset = "odsetFull";
        
        String xsectStr = model.param().get("xsect");
        String cpdset = "odsetcpXY";
        model.result().dataset(cpdset).set("quickz", "th/2");
        if (xsectStr.equals("rect")){
            model.result().dataset(cpdset).set("quickz", "0");
        }
        
        String[] views = {"XY", "YZ"};
        
        String optsol = model.param().get("optsol");
        double[] wos = Results.getEigFreqs(model, optsol);
        
        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        
        String[] eNormSecList = prepEnormSecExprs(true);

    
        String exprIn = "normE";
        String pg = "o" + exprIn + "SurfSlc";

        // use symbolic exps
        SymbExp exprS = new SymbExp("ewfd."+exprIn);
        SymbExp exprCMax = exprS.brac("compt.maxAll");
        SymbExp exprMax = exprS.brac("max");
        SymbExp exprTtl = exprS.div(exprMax);
        SymbExp evalExprCMax = exprCMax.brac("eval");
        // SymbExp evalDispCMax = new SymbExp("solid.disp").brac("compt.maxAll").brac("eval");

        // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
        String titleStr = exprTtl.getString() + ", "
                            + exprMax.getString() + "="
                            + evalExprCMax.getString() 
                            // + ", max(disp) = " 
                            // + evalDispCMax.getString()
                            ;
        // System.out.println(titleStr);
        
        // create pg and slices
        model.result().create(pg, "PlotGroup3D");
        model.result(pg).label(pg);
        model.result(pg).set("data", dset);
        // System.out.println("created pg " + pg);
        
        String mslc = "";
        for (String vw : views) {
            String ln = "line" + vw;
            model.result(pg).create(ln, "Line");

            for (int si : secIdxList) {
                String sec = SymOps.secLblLUT()[si];
            
                mslc = "surf" + vw + "_" + sec;
                model.result(pg).create(mslc, "Surface");
                model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
                // System.out.println("created surface " + vw + "" + mslc);
                
                
            }
        }

        // create image node for export
        imgDefaultSettings(model, "img"+pg, pg);
        
        // loop over indices
        // only do set methods here
        // int iMax = model.result(pg).getStepCount(0);
        int iMax = model.sol(optsol).getSize()[1];
        System.out.println(Arrays.toString(model.sol(optsol).getSize()));
        System.out.println(iMax);
        for (int i=1; i<=iMax; i++) {
            // System.out.println("plot mode "+i);
            
            // set eigenmode index to plot:
            model.result(pg).set("looplevel", i);
            model.result(pg).set("titletype", "manual");
            model.result(pg)
                .set("title", titleStr);
            model.result(pg).set("paramindicator", "Freq = eval(compt.ewfd.omega/2/pi/1E12) THz");
            model.result(pg).set("showlegends", false);            
            model.result(pg).set("applyselectiontodatasetedges", false);
            model.result(pg).set("edges", false);
            
            // loop over sectors
            for (int si : secIdxList) {
                String sec = SymOps.secLblLUT()[si];
                String exprStr = eNormSecList[si];

                for (String vw : views) {
                    mslc = "surf" + vw + "_" + sec;
                    String sdset = "odsetcp" + vw;

                    // System.out.println(mslc + " " + exprStr);
                    model.result(pg).feature(mslc).set("data", sdset);
                    // model.result(pg).feature(mslc).set("looplevel", i);
                    model.result(pg).feature(mslc).set("solutionparams", "parent");
                    model.result(pg).feature(mslc).set("expr", exprStr);
                    model.result(pg).feature(mslc).set("titletype", "none");
                    
                    model.result(pg).feature(mslc).set("rangecoloractive", true);
                    model.result(pg).feature(mslc).set("rangecolormin", 0);
                    model.result(pg).feature(mslc).set("rangecolormax", 1);
                    model.result(pg).feature(mslc).set("colortable", "Rainbow");
                    model.result(pg).feature(mslc).set("resolution", "normal");

                    String ln = "line" + vw;
                    model.result(pg).feature(ln).set("data", sdset);
                    model.result(pg).feature(ln).set("solutionparams", "parent");
                    model.result(pg).feature(ln).set("expr", "1");
                    model.result(pg).feature(ln).set("coloring", "uniform");
                    model.result(pg).feature(ln).set("color", "black");
                    model.result(pg).feature(ln).set("linetype", "line");
                    model.result(pg).feature(ln).active(false);
                    
                }
            }

            // TODO: replace index i with actual frequency
            Utils.createDir(outdir);
            for (String vw : views) {
                String fnameStr = String.format("%s_wo%.2fTHz_%s.png",
                                                exprIn, wos[i-1]*1E-12, vw);
                    // String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                // String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                String ln = "line" + vw;
                model.result(pg).set("view", "viewAll" + vw);
                model.result(pg).feature(ln).active(true);
                model.result(pg).run();

                model.result().export("img"+pg)
                    .set("grid", false)
                    .set("pngfilename", outdir + "\\" + fnameStr);
                model.result().export("img"+pg).run();
                System.out.println("export: "+ outdir + "\\" + fnameStr);

                model.result(pg).feature(ln).active(false);
                model.result(pg).run();
            }  
        }



        

    }

    public static void exyzSurfSlc(Model model, String outdir) {
        String dset = "odsetFull";

        String xsectStr = model.param().get("xsect");
        String cpdset = "mdsetcpXY";
        model.result().dataset(cpdset).set("quickz", "th/2");
        if (xsectStr.equals("rect")){
            model.result().dataset(cpdset).set("quickz", "0");
        }

        String[] views = {"XY", "YZ"};

        String optsol = model.param().get("optsol");
        double[] wos = Results.getEigFreqs(model, optsol);

        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        String[] eComps = new String[] {"Ex", "Ey", "Ez"};

        // String[] dispSecList = prepDispSecExprs(true);
        String[][] uvwSecList = prepECompSecExprs(true);
        
        for (int di=0; di<eComps.length; di++) {
            String exprIn = eComps[di];
            // String[] sgnFlip = SymOps.dispSgnFlipLUT()[di];
            String pg = "o" + exprIn + "SurfSlc";

            // use symbolic exps
            SymbExp exprS = new SymbExp(exprIn);
            SymbExp exprCMax = exprS.brac("compt.maxAll");  // compt.maxAll(exprIn)
            SymbExp exprMax = exprS.brac("max");            // max(exprIn)
            SymbExp exprTtl = exprS.div(exprMax);              // exprIn/max(exprIn)
            SymbExp evalExprCMax = exprCMax.brac("eval");   // eval(compt.maxAll(exprIn))
            SymbExp evalDispCMax = new SymbExp("ewfd.normE").brac("compt.maxAll").brac("eval");

            // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
            String titleStr = exprTtl.getString() + ", "
                                + exprMax.getString() + "="
                                + evalExprCMax.getString() + ", "
                                + "max(normE) = " 
                                + evalDispCMax.getString();
            // System.out.println(titleStr);

            // create pg and slices
            model.result().create(pg, "PlotGroup3D");
            model.result(pg).label(pg);
            model.result(pg).set("data", dset);
            // System.out.println("created pg " + pg);

            String mslc = "";
            for (String vw : views) {
                String ln = "line" + vw;
                model.result(pg).create(ln, "Line");

                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                
                    mslc = "surf" + vw + "_" + sec;
                    model.result(pg).create(mslc, "Surface");
                    model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
                    // System.out.println("created surface " + vw + "" + mslc);

                    
                }
            }

            // create image node for export
            imgDefaultSettings(model, "img"+pg, pg);

            // loop over indices
            // only do set methods here
            // int iMax = model.result(pg).getStepCount(0);
            int iMax = model.sol(optsol).getSize()[1];
            for (int i=1; i<=iMax; i++) {
                // System.out.println("plot mode "+i);

                // set eigenmode index to plot:
                model.result(pg).set("looplevel", i);
                model.result(pg).set("titletype", "manual");
                model.result(pg)
                    .set("title", titleStr);
                model.result(pg).set("paramindicator", "Freq = eval(compt.ewfd.omega/2/pi/1E12) THz");
                model.result(pg).set("showlegends", false);
                model.result(pg).set("applyselectiontodatasetedges", false);
                model.result(pg).set("edges", false);
                
                // loop over sectors
                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                    String exprStr = uvwSecList[si][di];

                    for (String vw : views) {
                        mslc = "surf" + vw + "_" + sec;
                        String sdset = "odsetcp" + vw;

                        // System.out.println(mslc + " " + exprStr);
                        model.result(pg).feature(mslc).set("data", sdset);
                        model.result(pg).feature(mslc).set("looplevel", i);
                        model.result(pg).feature(mslc).set("expr", exprStr);
                        model.result(pg).feature(mslc).set("titletype", "none");
                        
                        model.result(pg).feature(mslc).set("rangecoloractive", true);
                        model.result(pg).feature(mslc).set("rangecolormin", -1);
                        model.result(pg).feature(mslc).set("rangecolormax", 1);
                        model.result(pg).feature(mslc).set("colortable", "WaveLightClassic");
                        model.result(pg).feature(mslc).set("resolution", "extrafine");

                        String ln = "line" + vw;
                        model.result(pg).feature(ln).set("data", sdset);
                        model.result(pg).feature(ln).set("solutionparams", "parent");
                        model.result(pg).feature(ln).set("expr", "1");
                        model.result(pg).feature(ln).set("coloring", "uniform");
                        model.result(pg).feature(ln).set("color", "black");
                        model.result(pg).feature(ln).set("linetype", "line");
                        model.result(pg).feature(ln).active(false);
                    }
                    
                    
                    
                }

                // TODO: replace index i with actual frequency
                Utils.createDir(outdir);
                for (String vw : views) {
                    String fnameStr = String.format("%s_wo%.2fTHz_%s.png",
                                                exprIn, wos[i-1]*1E-12, vw);
                    // String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                    String ln = "line" + vw;
                    model.result(pg).set("view", "viewAll" + vw);
                    model.result(pg).feature(ln).active(true);
                    model.result(pg).run();

                    model.result().export("img"+pg)
                        .set("grid", false)
                        .set("pngfilename", outdir + "\\" + fnameStr);
                    model.result().export("img"+pg).run();
                    System.out.println("export: "+ outdir + "\\" + fnameStr);

                    model.result(pg).feature(ln).active(false);
                    model.result(pg).run();
                }  

            }


        }
    }


    public static void gSiVSurfSlc(Model model, String outdir) {
        String dset = "mdsetFull";

        String xsectStr = model.param().get("xsect");
        String cpdset = "mdsetcpXY";
        model.result().dataset(cpdset).set("quickz", "th/2");
        if (xsectStr.equals("rect")){
            model.result().dataset(cpdset).set("quickz", "th/2-100e-9");
        }
        // test
        // System.out.println("cpdset set quickz");

        String[] views = {"XY", "YZ"};
        String[] orientations = {"111", "m111", "m1m11", "1m11"};

        String mecsol = model.param().get("mecsol");
        double[] wms = Results.getEigFreqs(model, mecsol);

        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        double[][] gMaxOriModes = CalcSiV.getgSiVMax(model);

        // test
        // System.out.println(Arrays.deepToString(gMaxOriModes));

        // String[] strainComps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        // String[][] eSecList = prepStrainCompSecExprs(true);
        for (int iOri=0; iOri<orientations.length; iOri++) {
            String ori = orientations[iOri];
        
            String exprIn = "gSiV";
            String pg = exprIn + ori + "SurfSlc";

            // use symbolic exps
            SymbExp exprS = new SymbExp(exprIn);
            SymbExp exprCMax = exprS.brac("compt.maxNB");
            SymbExp exprMax = exprS.brac("max");
            SymbExp exprTtl = exprS;//.div(exprMax);
            SymbExp evalExprCMax = exprCMax.brac("eval");
            SymbExp evalDispCMax = new SymbExp("solid.disp").brac("compt.maxNB").brac("eval");

            // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
            

            // create pg and slices
            model.result().create(pg, "PlotGroup3D");
            model.result(pg).label(exprIn + ori + ", Surface");
            model.result(pg).set("data", dset);
            // System.out.println("created pg " + pg);

            String mslc = "";
            for (String vw : views) {
                String ln = "line" + vw;
                model.result(pg).create(ln, "Line");
                // test
                // System.out.println("created " + ln);

                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                
                    mslc = "surf" + vw + "_" + sec;
                    model.result(pg).create(mslc, "Surface");
                    model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
                    // System.out.println("created surface " + vw + "" + mslc);
                }
            }

            // create image node for export
            imgDefaultSettings(model, "img"+pg, pg);

            // loop over indices
            // only do set methods here
            /// int iMax = model.result(pg).getStepCount(0);

            // int iMax = model.sol(mecsol).getSize()[1];
            // for (int i=1; i<=iMax; i++) {
            
            // 20250516: changed to plot for localized modes
            for (int i : getModeIdxsToPlot(model)) {
            // for (int i=16; i<=16; i++) {
                // System.out.println("plot mode "+i);
                String titleStr = "gSiV <" + ori + ">"
                                + ", max(gSiV <" + ori + ">)"
                                + "=" + String.format("%.3f", gMaxOriModes[iOri][i-1]/1e6)
                                + " MHz"
                                // + evalExprCMax.getString() 
                                // + ", "
                                // + "max(disp) = " 
                                // + evalDispCMax.getString()
                                ;
                // System.out.println(titleStr);
                
                // set eigenmode index to plot:
                model.result(pg).set("looplevel", i);
                model.result(pg).set("titletype", "manual");
                model.result(pg)
                    .set("title", titleStr);
                model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
                model.result(pg).set("showlegends", false);
                model.result(pg).set("applyselectiontodatasetedges", false);
                model.result(pg).set("edges", false);
                
                // loop over sectors
                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                    // String exprStr = eSecList[si][ei];
                    String exprStr = exprIn + ori + sec;

                    for (String vw : views) {
                        mslc = "surf" + vw + "_" + sec;
                        String sdset = "mdsetcp" + vw;

                        // System.out.println(mslc + " " + exprStr);
                        model.result(pg).feature(mslc).set("data", sdset);
                        // model.result(pg).feature(mslc).set("looplevel", i);
                        model.result(pg).feature(mslc).set("solutionparams", "parent");
                        model.result(pg).feature(mslc).set("expr", exprStr);
                        model.result(pg).feature(mslc).set("titletype", "none");
                        
                        model.result(pg).feature(mslc).set("rangecoloractive", true);
                        model.result(pg).feature(mslc).set("rangecolormin", 0);
                        
                        model.result(pg).feature(mslc).set("rangecolormax", gMaxOriModes[iOri][i-1]);
                        model.result(pg).feature(mslc).set("colortable", "ThermalClassic");
                        model.result(pg).feature(mslc).set("resolution", "extrafine");

                        String ln = "line" + vw;
                        model.result(pg).feature(ln).set("data", sdset);
                        model.result(pg).feature(ln).set("solutionparams", "parent");
                        model.result(pg).feature(ln).set("expr", "1");
                        model.result(pg).feature(ln).set("coloring", "uniform");
                        model.result(pg).feature(ln).set("color", "black");
                        model.result(pg).feature(ln).set("linetype", "line");
                        model.result(pg).feature(ln).active(false);
                    }
                }

                // TODO: replace index i with actual frequency
                Utils.createDir(outdir);
                for (String vw : views) {
                    String fnameStr = String.format("%s%s_wm%.2fGHz_%s.png",
                                                exprIn, ori, wms[i-1]*1E-9, vw);
                    // String fnameStr = exprIn + ori + "_" + i + "_" + vw + ".png";
                    String ln = "line" + vw;
                    model.result(pg).set("view", "viewNB" + vw);
                    model.result(pg).feature(ln).active(true);
                    model.result(pg).run();

                    model.result().export("img"+pg)
                        .set("grid", false)
                        .set("pngfilename", outdir + "\\" + fnameStr);
                    model.result().export("img"+pg).run();
                    System.out.println("export: "+ outdir + "\\" + fnameStr);

                    model.result(pg).feature(ln).active(false);
                    model.result(pg).run();
                }  
            }
        }



        

    }

    // overloaded method
    public static void gSiVSurfSlc(Model model, String[] orientations, String outdir) {
        String dset = "mdsetFull";

        String xsectStr = model.param().get("xsect");
        String cpdset = "mdsetcpXY";
        model.result().dataset(cpdset).set("quickz", "th/2");
        if (xsectStr.equals("rect")){
            model.result().dataset(cpdset).set("quickz", "th/2-100e-9");
        }
        // test
        // System.out.println("cpdset set quickz");

        String[] views = {"XY", "YZ"};
        // String[] orientations = {"111", "m111", "m1m11", "1m11"};

        // check if orientations are specified correctly
        String errmsg = "";
        for (String ors : orientations) {
            boolean strIs111 = ors.equals("111");
            boolean strIsm111 = ors.equals("m111");
            boolean strIsm1m11 = ors.equals("m1m11");
            boolean strIs1m11 = ors.equals("1m11");
            if (!strIs111 && !strIsm111 && !strIsm1m11 && !strIs1m11) {
                errmsg += String.format("%s, ", ors);
            }
        }
        if (!errmsg.isBlank()) {
            errmsg = "Specified orientation(s): " + errmsg + " should be one of {111, m111, m1m11, 1m11}";
            throw new RuntimeException(errmsg);
        }

        String mecsol = model.param().get("mecsol");
        double[] wms = Results.getEigFreqs(model, mecsol);

        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        double[][] gMaxOriModes = CalcSiV.getgSiVMax(model);

        // test
        // System.out.println(Arrays.deepToString(gMaxOriModes));

        // String[] strainComps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        // String[][] eSecList = prepStrainCompSecExprs(true);
        for (int iOri=0; iOri<orientations.length; iOri++) {
            String ori = orientations[iOri];
        
            String exprIn = "gSiV";
            String pg = exprIn + ori + "SurfSlc";

            // use symbolic exps
            SymbExp exprS = new SymbExp(exprIn);
            SymbExp exprCMax = exprS.brac("compt.maxNB");
            SymbExp exprMax = exprS.brac("max");
            SymbExp exprTtl = exprS;//.div(exprMax);
            SymbExp evalExprCMax = exprCMax.brac("eval");
            SymbExp evalDispCMax = new SymbExp("solid.disp").brac("compt.maxNB").brac("eval");

            // "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
            

            // create pg and slices
            model.result().create(pg, "PlotGroup3D");
            model.result(pg).label(exprIn + ori + ", Surface");
            model.result(pg).set("data", dset);
            // System.out.println("created pg " + pg);

            String mslc = "";
            for (String vw : views) {
                String ln = "line" + vw;
                model.result(pg).create(ln, "Line");
                // test
                // System.out.println("created " + ln);

                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                
                    mslc = "surf" + vw + "_" + sec;
                    model.result(pg).create(mslc, "Surface");
                    model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
                    // System.out.println("created surface " + vw + "" + mslc);
                }
            }

            // create image node for export
            imgDefaultSettings(model, "img"+pg, pg);

            // loop over indices
            // only do set methods here
            // int iMax = model.result(pg).getStepCount(0);

            // int iMax = model.sol(mecsol).getSize()[1];
            // for (int i=1; i<=iMax; i++) {
            
            // 20250516: changed to plot for localized modes
            for (int i : getModeIdxsToPlot(model)) {
            // for (int i=16; i<=16; i++) {
                // System.out.println("plot mode "+i);
                String titleStr = "gSiV <" + ori + ">"
                                + ", max(gSiV <" + ori + ">)"
                                + "=" + String.format("%.3f", gMaxOriModes[iOri][i-1]/1e6)
                                + " MHz"
                                // + evalExprCMax.getString() 
                                // + ", "
                                // + "max(disp) = " 
                                // + evalDispCMax.getString()
                                ;
                // System.out.println(titleStr);
                
                // set eigenmode index to plot:
                model.result(pg).set("looplevel", i);
                model.result(pg).set("titletype", "manual");
                model.result(pg)
                    .set("title", titleStr);
                model.result(pg).set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
                model.result(pg).set("showlegends", false);
                model.result(pg).set("applyselectiontodatasetedges", false);
                model.result(pg).set("edges", false);
                
                // loop over sectors
                for (int si : secIdxList) {
                    String sec = SymOps.secLblLUT()[si];
                    // String exprStr = eSecList[si][ei];
                    String exprStr = exprIn + ori + sec;

                    for (String vw : views) {
                        mslc = "surf" + vw + "_" + sec;
                        String sdset = "mdsetcp" + vw;

                        // System.out.println(mslc + " " + exprStr);
                        model.result(pg).feature(mslc).set("data", sdset);
                        // model.result(pg).feature(mslc).set("looplevel", i);
                        model.result(pg).feature(mslc).set("solutionparams", "parent");
                        model.result(pg).feature(mslc).set("expr", exprStr);
                        model.result(pg).feature(mslc).set("titletype", "none");
                        
                        model.result(pg).feature(mslc).set("rangecoloractive", true);
                        model.result(pg).feature(mslc).set("rangecolormin", 0);
                        
                        model.result(pg).feature(mslc).set("rangecolormax", gMaxOriModes[iOri][i-1]);
                        model.result(pg).feature(mslc).set("colortable", "ThermalClassic");
                        model.result(pg).feature(mslc).set("resolution", "extrafine");

                        String ln = "line" + vw;
                        model.result(pg).feature(ln).set("data", sdset);
                        model.result(pg).feature(ln).set("solutionparams", "parent");
                        model.result(pg).feature(ln).set("expr", "1");
                        model.result(pg).feature(ln).set("coloring", "uniform");
                        model.result(pg).feature(ln).set("color", "black");
                        model.result(pg).feature(ln).set("linetype", "line");
                        model.result(pg).feature(ln).active(false);
                    }
                }

                // TODO: replace index i with actual frequency
                Utils.createDir(outdir);
                for (String vw : views) {
                    String fnameStr = String.format("%s%s_wm%.2fGHz_%s.png",
                                                exprIn, ori, wms[i-1]*1E-9, vw);
                    // String fnameStr = exprIn + ori + "_" + i + "_" + vw + ".png";
                    String ln = "line" + vw;
                    model.result(pg).set("view", "viewNB" + vw);
                    model.result(pg).feature(ln).active(true);
                    model.result(pg).run();

                    model.result().export("img"+pg)
                        .set("grid", false)
                        .set("pngfilename", outdir + "\\" + fnameStr);
                    model.result().export("img"+pg).run();
                    System.out.println("export: "+ outdir + "\\" + fnameStr);

                    model.result(pg).feature(ln).active(false);
                    model.result(pg).run();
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

    public static int[] getModeIdxsToPlot(Model model) {
        
        String modeList = model.result().param().get("locModeList");
        // System.out.println(modeList);
        modeList = modeList.replace("'", "").replace(" ", "");
        // System.out.println(modeList);
        String[] modeArr = modeList.split(",");
        int[] mplotIdxs = new int[modeArr.length-1];
        // System.out.println(Arrays.deepToString(modeArr));
        for (int j=1; j<modeArr.length; j++) {
            // System.out.println(Integer.parseInt(modeArr[j]));
            mplotIdxs[j-1] = Integer.parseInt(modeArr[j]);
        }
        return mplotIdxs;
    }



}
