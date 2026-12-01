import java.util.*;

import com.comsol.model.*;

public class Plot {
    // to get no. of levels, use
    // model.result("pg1").getStepLevels();
    // returns 1 for normal dsets, 2 for param sweep

    // model.result("pg2").stepLast(n), stepFirst(n);
    // n = 0 for inner (eigs), n = 1 for outer (params)

    // model.result("dispplot").set("looplevel", new int[]{j+1, i+1});
    // (int j = 0; j < neigsInt; j++)
    // (int i = 0; i <= n_kptsInt; i = i+n_kptsInt)

    // export geom, mesh as image
    public static void saveImg(Model model, String sourceType, String sourceObj, String fileName) {
        // sourceType = "geometry", "mesh"
        // sourceObj = tag of geometry/mesh to save
        String imgTag = "img" + sourceObj;
        String imgLabel = "Image - " + sourceObj;
        imgDefaultSettings(model, imgTag, sourceType, sourceObj);
        model.result().export(imgTag).label(imgLabel);
        String outfName = String.format("%s_%s.png", fileName, sourceObj);
        model.result().export(imgTag)
            .set("grid", false)
            .set("pngfilename", outfName);
        model.result().export(imgTag).run();
        System.out.println("export: "+ outfName);
    }

    // init surface plot groups
    public static void initSurfPltGrp(Model model, String physType, String exprIn) {
        String physics = "";
        String vwDom = "";
        if (physType.equals("o")) {
            physics = "ewfd";
            vwDom = "All";
        } else if (physType.equals("m")) {
            physics = "solid";
            vwDom = "NB";
        } 
        
        String dset = physType + "dsetFull";
        HashMap<String, Integer> comptIdx = getComptIdxs();
        boolean isCompt = comptIdx.get(exprIn) > 0;
        
        // String xsectStr = model.param().get("xsect");
        String cpdset = physType + "dsetcpXY";
        model.result().dataset(cpdset).set("quickz", "th/2");
        // if (xsectStr.equals("rect")){
        //     model.result().dataset(cpdset).set("quickz", "0");
        // }
        
        String[] views = {"YZ", "XY"};
        
        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);
        
        // System.out.println("sec");
        String[] exprSecList = prepSecExprs(true, physics, exprIn);
        // System.out.println(Arrays.toString(exprSecList));
        
        // create plot group
        String pg = physType + exprIn + "SurfSlc";
        model.result().create(pg, "PlotGroup3D");
        model.result(pg).label(pg);
        model.result(pg).set("data", dset);
        
        // create surface plots for sectors
        String mslc = "";
        for (String vw : views) {
            String ln = "line" + vw;
            model.result(pg).create(ln, "Line");

            for (int si : secIdxList) {
                String sec = SymOps.secLblLUT()[si];
            
                mslc = "surf" + vw + "_" + sec;
                model.result(pg).create(mslc, "Surface");
                model.result(pg).feature(mslc).label("Surf" + vw + ", sector " + sec);
            }
        }

        // create image node for export
        imgDefaultSettings(model, "img"+pg, pg);

        // set default plot group settings
        model.result(pg).set("titletype", "manual");
        model.result(pg).set("title", "");
        model.result(pg).set("paramindicator", "");
        model.result(pg).set("showlegends", false);            
        model.result(pg).set("applyselectiontodatasetedges", false);
        model.result(pg).set("edges", false);
        
        // loop over sectors
        for (int si : secIdxList) {
            String sec = SymOps.secLblLUT()[si];
            String exprStr = exprSecList[si];

            for (String vw : views) {
                mslc = "surf" + vw + "_" + sec;
                String sdset = physType + "dsetcp" + vw;

                model.result(pg).feature(mslc).set("data", sdset);
                model.result(pg).feature(mslc).set("solutionparams", "parent");
                model.result(pg).feature(mslc).set("expr", exprStr);
                model.result(pg).feature(mslc).set("titletype", "none");
                
                model.result(pg).feature(mslc).set("rangecoloractive", true);

                if (isCompt) {
                    model.result(pg).feature(mslc).set("rangecolormin", -1);
                    model.result(pg).feature(mslc).set("rangecolormax", 1);
                    model.result(pg).feature(mslc).set("colortable", "WaveLightClassic");
                    // model.result(pg).feature(mslc).set("resolution", "extrafine");
                    model.result(pg).feature(mslc).set("resolution", "normal");
                } else {
                    model.result(pg).feature(mslc).set("rangecolormin", 0);
                    model.result(pg).feature(mslc).set("rangecolormax", 1);
                    model.result(pg).feature(mslc).set("colortable", "Rainbow");
                    model.result(pg).feature(mslc).set("resolution", "normal");
                }
                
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
        
        
        for (String vw : views) {
            String ln = "line" + vw;
            model.result(pg).set("view", "view" + vwDom + vw);
            model.result(pg).feature(ln).active(true);

            model.result(pg).feature(ln).active(false);
            model.result(pg).run();
        }  

        System.out.println("initSurfPltGrp: init plot group "+pg+" for physType "+physType+", expr: "+exprIn);

    }

    

    // init def plot groups
    public static void initDefPltGrp(Model model) {
        String dset = model.result().param().get("mirdsetname");
        // System.out.println(dset);
        String[] views = {"Pers", "XY", "YZ"};
        String pg = "dispDef";
        String exprIn = "solid.disp";
        
        model.result().create(pg, "PlotGroup3D");
        model.result(pg).label(pg);
        model.result(pg).set("data", dset);
        // System.out.println("1");

        String vol = "vol";
        String def = "def";
        model.result(pg).create(vol, "Volume");
        model.result(pg).feature(vol).label("Volume");
        model.result(pg).feature(vol).create(def, "Deform");
        // System.out.println("created vol " + vol + " with def " + def);
        

        // create image node for export
        imgDefaultSettings(model, "img"+pg, pg);
        model.result().export("img"+pg).set("legend3d", true);
        // System.out.println("2");

        // set default plot group settings
        model.result(pg).set("titletype", "manual");
        model.result(pg).set("title", "");
        model.result(pg).set("paramindicator", "");
        model.result(pg).set("showlegends", true);
        model.result(pg).set("legendpos", "right");
        model.result(pg).set("edges", false);
        // System.out.println("3");

        // model.result(pg).set("applyselectiontodatasetedges", false);
        model.result(pg).feature(vol).set("expr", exprIn+"/compt.maxNB("+exprIn+")");
        model.result(pg).feature(vol).set("colortable", "Rainbow");
        // model.result(pg).feature(vol).set("colortable", "Prism");
        model.result(pg).feature(vol).set("rangecoloractive", true);
        model.result(pg).feature(vol).set("rangecolormin", 0);
        model.result(pg).feature(vol).set("rangecolormax", 1);
        model.result(pg).feature(vol).set("resolution", "normal");
        // System.out.println("5");
        
        for (String vw : views) {
            // String ln = "line" + vw;
            model.result(pg).set("view", "viewNB" + vw);
            // model.result(pg).feature(ln).active(true);

            // model.result(pg).feature(ln).active(false);
            model.result(pg).run();
            // System.out.println(vw + " done");
        }  
        System.out.println("initDefPltGrp: init plot group "+pg);

    }

    // def plots, M bands
    public static void saveDefPlotsMBands(Model model, String outdir) {
        String pg = "dispDef";
        String exprIn = "disp";

        String[] views = {"Pers", "XY", "YZ"};

        // prefixes: none if plotting u,v,w; "solid." if plotting eIJ
        String phys = "solid.";
        HashMap<String, String> comptType = getComptTypes();
        HashMap<String, Integer> comptIdx = getComptIdxs();
        if (comptType.get(exprIn).equals("disp") && comptIdx.get(exprIn)>0) {
            phys = "";
        }

        // for deformation: use base dset
        String soln = model.param().get("mecsol");

        // get solution info
        SolutionInfo info1 = model.sol(soln).getSolutioninfo();
        // System.out.println("info1");
        // if bands, get and loop over list of outer sol nums
        int[] outerSolnum = info1.getOuterSolnum();
        // System.out.println("outersolnum");

        // ix --> ki
        int[] kGXidxs = new int[]{outerSolnum[0], outerSolnum[outerSolnum.length-1]};
        String[] kGXlbls = new String[]{"G", "X"};
        // int ki = outerSolnum[outerSolnum.length-1];
        for (int j=0; j<kGXidxs.length; j++) {
            int ki = kGXidxs[j];
            String kptStr = kGXlbls[j];
            // System.out.println(ki);
            // get sub-solution corresponding to outer sol num
            String subsol = info1.getSol(ki);
            // System.out.println(subsol);

            // get sub-solution info
            SolutionInfo infoi = model.sol(subsol).getSolutioninfo();
            
            // get parameter value (i.e. kx) corresponding to sub-solution
            // and eigenvalues for sub-solution
            // double[] paramvals = model.sol(subsol).getParamVals();
            double[][] valsi = infoi.getValsImag(0, null);
            // get no. of eigenvalues in sub-solution
            int neigsi = valsi[0].length;

            // loop over eigenvalues and plot, save
            for (int ei=1; ei<=neigsi; ei++) {
                // set loop level
                model.result(pg).set("looplevel", new int[]{ei, ki});
                
                // set title
                double vfi = valsi[0][ei-1]*-0.5/Math.PI;

                System.out.println("saveDefPlotsMBands: eig no. " + ei + ", ki=" + ki + ", freq/GHz=" + vfi*1E-9);

                // format title based on what is plot (Ex, Ey, Ez, normE)
                String exprTtlStr = String.format("%s/max(%s)", phys+exprIn, phys+exprIn);
                String evalComptMaxStr = "";
                if (comptIdx.get(exprIn)>0) {
                    evalComptMaxStr = String.format("max(%s) = eval(compt.maxNB(%s)), ", exprIn, phys+exprIn);
                } 
                String evalGlobMaxStr = "max(disp) = eval(compt.maxNB(solid.disp))";
                

                // String titleFmt = "ewfd.normE/max(ewfd.normE), max(ewfd.normE) = eval(compt.maxAll(ewfd.normE))";
                String titleStr = String.format("%s, %s%s", exprTtlStr, evalComptMaxStr, evalGlobMaxStr);
                String paramStr = String.format("kx = %s, freq = eval(compt.solid.omega/2/pi/1E9) GHz", kptStr);
                

                model.result(pg).set("paramindicator", paramStr);
                model.result(pg).set("title", titleStr);
                // run
                model.result(pg).run();
                //save img
                Utils.createDir(outdir);
                for (String vw : views) {
                    String fnameStr = String.format("%s_%s_wm%.2fGHz_%s.png",
                                                    exprIn, kptStr, vfi*1E-9, vw);
                        // String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                    // String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                    // String ln = "line" + vw;
                    model.result(pg).set("view", "viewNB" + vw);
                    // model.result(pg).feature(ln).active(true);
                    model.result(pg).run();

                    model.result().export("img"+pg)
                        .set("grid", false)
                        .set("pngfilename", outdir + "\\" + fnameStr);
                    model.result().export("img"+pg).run();
                    System.out.println("export: "+ outdir + "\\" + fnameStr);

                    // model.result(pg).feature(ln).active(false);
                    model.result(pg).run();
                }  

            }
        }
        System.out.println("saveDefPlotsMBands: save complete");
    }

    // def plots, M nanobeam
    public static void saveDefPlotsMNB(Model model, String outdir) {
        String pg = "dispDef";
        String exprIn = "disp";

        String[] views = {"Pers", "XY", "YZ"};

        // prefixes: none if plotting u,v,w; "solid." if plotting eIJ
        String phys = "solid.";
        HashMap<String, String> comptType = getComptTypes();
        HashMap<String, Integer> comptIdx = getComptIdxs();
        if (comptType.get(exprIn).equals("disp") && comptIdx.get(exprIn)>0) {
            phys = "";
        }

        // for deformation: use base dset
        String soln = model.param().get("mecsol");

        // get solution info
        SolutionInfo info1 = model.sol(soln).getSolutioninfo();
        // System.out.println("info1");
        
        // get eigenvalues
        double[][] valsi = info1.getValsImag(0, null);

        // get no. of eigenvalues in sub-solution
        int neigsi = valsi[0].length;

        // TEST
        int[] mplotIdxs = new int[0];
        if (Params.doesResultParamExists(model, "locModeList")) {
            mplotIdxs = getModeIdxsToPlot(model);
            System.out.println("saveDefPlotsMNB: plotting for localized modes only");
        } else {
            mplotIdxs = new int[neigsi];
            for (int mi=1; mi<=neigsi; mi++) {
                mplotIdxs[mi-1] = mi;
            }
            System.out.println("saveDefPlotsMNB: plotting for all modes");
        }


        // loop over eigenvalues and plot, save
        // for (int ei=1; ei<=neigsi; ei++) {
        for (int ei : mplotIdxs) {
            // set loop level
            model.result(pg).set("looplevel", ei);
            
            // set title
            double vfi = valsi[0][ei-1]*-0.5/Math.PI;

            System.out.println("saveDefPlotsMBands: eig no. " + ei + ", freq/GHz=" + vfi*1E-9);

            // format title based on what is plot
            String exprTtlStr = String.format("%s/max(%s)", phys+exprIn, phys+exprIn);
            String evalComptMaxStr = "";
            if (comptIdx.get(exprIn)>0) {
                evalComptMaxStr = String.format("max(%s) = eval(compt.maxNB(%s)), ", exprIn, phys+exprIn);
            } 
            String evalGlobMaxStr = "max(disp) = eval(compt.maxNB(solid.disp))";
            

            // String titleFmt = "ewfd.normE/max(ewfd.normE), max(ewfd.normE) = eval(compt.maxAll(ewfd.normE))";
            String titleStr = String.format("%s, %s%s", exprTtlStr, evalComptMaxStr, evalGlobMaxStr);
            String paramStr = "freq = eval(compt.solid.omega/2/pi/1E9) GHz";
            

            model.result(pg).set("paramindicator", paramStr);
            model.result(pg).set("title", titleStr);
            // run
            model.result(pg).run();
            //save img
            Utils.createDir(outdir);
            for (String vw : views) {
                String fnameStr = String.format("%s_wm%.2fGHz_%s.png",
                                                exprIn, vfi*1E-9, vw);
                    // String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                // String fnameStr = exprIn + "_" + i + "_" + vw + ".png";
                // String ln = "line" + vw;
                model.result(pg).set("view", "viewNB" + vw);
                // model.result(pg).feature(ln).active(true);
                model.result(pg).run();

                model.result().export("img"+pg)
                    .set("grid", false)
                    .set("pngfilename", outdir + "\\" + fnameStr);
                model.result().export("img"+pg).run();
                System.out.println("export: "+ outdir + "\\" + fnameStr);

                // model.result(pg).feature(ln).active(false);
                model.result(pg).run();
            }  

        }
        System.out.println("saveDefPlotsMNB: save complete");
    }

    

    // run for following cases:
    //  1. bands (has outer and inner indices):
    //      A. get k-pts (outer indices) to plot over
    //          (for E-field: X-point)
    //          (for mech: G-, X-points)
    //      - for each outer idx, loop over inner idx
    //  2. nanobeam (only inner index)
    //      - loop over inner idx

    // E bands
    public static void saveSurfPlotsEBands(Model model, String exprIn, String outdir) {
        String pg = "o" + exprIn + "SurfSlc";

        String[] views = {"YZ", "XY"};

        int nLvls = model.result(pg).getStepLevels();
        // System.out.println("nLvls = " + nLvls);
        if (nLvls != 2) {
            String errmsg = "Use save function for nanobeam: this function is for bands (2 step levels), current plot group step level(s) = " + nLvls;
            throw new RuntimeException(errmsg);
        }

        // get dset from plot group
        String dset = model.result(pg).getString("data");

        // get solution object from dset
        String soln = model.result().dataset(dset).getString("solution");

        // get solution info
        SolutionInfo info1 = model.sol(soln).getSolutioninfo();

        // if bands, get and loop over list of outer sol nums
        int[] outerSolnum = info1.getOuterSolnum();

        // ix --> ki
        int ki = outerSolnum[outerSolnum.length-1];
        String kptStr = "X";

        // get sub-solution corresponding to outer sol num
        String subsol = info1.getSol(ki);

        // get sub-solution info
        SolutionInfo infoi = model.sol(subsol).getSolutioninfo();

        // get parameter value (i.e. kx) corresponding to sub-solution
        // and eigenvalues for sub-solution
        // double[] paramvals = model.sol(subsol).getParamVals();
        double[][] valsi = infoi.getValsImag(0, null);
        // get no. of eigenvalues in sub-solution
        int neigsi = valsi[0].length;

        // loop over eigenvalues and plot, save
        for (int ei=1; ei<=neigsi; ei++) {
            // set loop level
            model.result(pg).set("looplevel", new int[]{ei, ki});
            

            // set title
            double vfi = valsi[0][ei-1]*-0.5/Math.PI;

            System.out.println("saveSurfPlotsEBands: eig no. " + ei + ", ki=" + ki + ", freq/THz=" + vfi*1E-12);

            // format title based on what is plot (Ex, Ey, Ez, normE)
            String exprTtlStr = String.format("ewfd.%s/max(ewfd.%s)", exprIn, exprIn);
            String evalComptMaxStr = "";
            if (exprIn.equals("Ex") || exprIn.equals("Ey") || exprIn.equals("Ez")) {
                evalComptMaxStr = String.format("max(%s) = eval(compt.maxAll(ewfd.%s)), ", exprIn, exprIn);
            } 
            String evalGlobMaxStr = "max(|E|) = eval(compt.maxAll(ewfd.normE))";


            // String titleFmt = "ewfd.normE/max(ewfd.normE), max(ewfd.normE) = eval(compt.maxAll(ewfd.normE))";
            String titleStr = String.format("%s, %s%s", exprTtlStr, evalComptMaxStr, evalGlobMaxStr);
            String paramStr = "kx = X, freq = eval(compt.ewfd.omega/2/pi/1E12) THz";
            

            model.result(pg).set("paramindicator", paramStr);
            model.result(pg).set("title", titleStr);
            // run
            model.result(pg).run();
            //save img
            Utils.createDir(outdir);
            for (String vw : views) {
                String fnameStr = String.format("%s_%s_wo%.2fTHz_%s.png",
                                                exprIn, kptStr, vfi*1E-12, vw);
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
        System.out.println("saveSurfPlotsEBands: save complete");
    }

    // E single
    public static void saveSurfPlotsENB(Model model, String exprIn, String outdir) {
        String pg = "o" + exprIn + "SurfSlc";

        String[] views = {"YZ", "XY"};

        int nLvls = model.result(pg).getStepLevels();
        System.out.println("nLvls = " + nLvls);
        if (nLvls != 1) {
            String errmsg = "Use save function for bands: this function is for nanobeam (1 step level), current plot group step level(s) = " + nLvls;
            throw new RuntimeException(errmsg);
        }

        // get dset from plot group
        String dset = model.result(pg).getString("data");
        // System.out.println("dset = " + dset);

        // get solution object from dset
        String soln = model.result().dataset(dset).getString("solution");
        // System.out.println("soln = " + soln);

        // get solution info
        SolutionInfo info1 = model.sol(soln).getSolutioninfo();

        // get eigenvalues
        double[][] valsi = info1.getValsImag(0, null);

        // get no. of eigenvalues in sub-solution
        int neigsi = valsi[0].length;

        // TEST
        int[] mplotIdxs = new int[0];
        if (Params.doesResultParamExists(model, "oIdx")) {
            mplotIdxs = new int[1];
            double oIdx = model.result().param().evaluate("oIdx");
            mplotIdxs[0] = (int) oIdx;
            System.out.println("saveSurfPlotsENB: plotting for high-Q modes only");
        } else {
            mplotIdxs = new int[neigsi];
            for (int mi=1; mi<=neigsi; mi++) {
                mplotIdxs[mi-1] = mi;
            }
            System.out.println("saveSurfPlotsENB: plotting for all modes");
        }


        // loop over eigenvalues and plot, save
        // for (int ei=1; ei<=neigsi; ei++) {
        for (int ei : mplotIdxs) {
            // set loop level
            model.result(pg).set("looplevel", ei);

            // set title
            double vfi = valsi[0][ei-1]*-0.5/Math.PI;

            System.out.println("saveSurfPlotsENB: eig no. " + ei + ", freq/THz=" + vfi*1E-12);

            // format title based on what is plot (Ex, Ey, Ez, normE)
            String exprTtlStr = String.format("ewfd.%s/max(ewfd.%s)", exprIn, exprIn);
            String evalComptMaxStr = "";
            if (exprIn.equals("Ex") || exprIn.equals("Ey") || exprIn.equals("Ez")) {
                evalComptMaxStr = String.format("max(%s) = eval(compt.maxAll(ewfd.%s)), ", exprIn, exprIn);
            } 
            String evalGlobMaxStr = "max(|E|) = eval(compt.maxAll(ewfd.normE))";


            // String titleFmt = "ewfd.normE/max(ewfd.normE), max(ewfd.normE) = eval(compt.maxAll(ewfd.normE))";
            String titleStr = String.format("%s, %s%s", exprTtlStr, evalComptMaxStr, evalGlobMaxStr);
            String paramStr = "freq = eval(compt.ewfd.omega/2/pi/1E12) THz";

            model.result(pg).set("paramindicator", paramStr);
            model.result(pg).set("title", titleStr);
            // run
            model.result(pg).run();
            //save img
            Utils.createDir(outdir);
            for (String vw : views) {
                String fnameStr = String.format("%s_wo%.2fTHz_%s.png",
                                                exprIn, vfi*1E-12, vw);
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
        System.out.println("saveSurfPlotsENB: save complete");
    }

    

    // M bands
    public static void saveSurfPlotsMBands(Model model, String exprIn, String outdir) {
        String pg = "m" + exprIn + "SurfSlc";

        String[] views = {"YZ", "XY"};

        // prefixes: none if plotting u,v,w; "solid." if plotting eIJ
        String phys = "solid.";
        HashMap<String, String> comptType = getComptTypes();
        HashMap<String, Integer> comptIdx = getComptIdxs();
        if (comptType.get(exprIn).equals("disp") && comptIdx.get(exprIn)>0) {
            phys = "";
        }

        int nLvls = model.result(pg).getStepLevels();
        System.out.println("nLvls = " + nLvls);
        if (nLvls != 2) {
            String errmsg = "Use save function for nanobeam: this function is for bands (2 step levels), current plot group step level(s) = " + nLvls;
            throw new RuntimeException(errmsg);
        }

        // get dset from plot group
        String dset = model.result(pg).getString("data");

        // get solution object from dset
        String soln = model.result().dataset(dset).getString("solution");

        // get solution info
        SolutionInfo info1 = model.sol(soln).getSolutioninfo();

        // if bands, get and loop over list of outer sol nums
        int[] outerSolnum = info1.getOuterSolnum();

        // ix --> ki
        int[] kGXidxs = new int[]{outerSolnum[0], outerSolnum[outerSolnum.length-1]};
        String[] kGXlbls = new String[]{"G", "X"};
        // int ki = outerSolnum[outerSolnum.length-1];
        for (int j=0; j<kGXidxs.length; j++) {
            int ki = kGXidxs[j];
            String kptStr = kGXlbls[j];

            // get sub-solution corresponding to outer sol num
            String subsol = info1.getSol(ki);

            // get sub-solution info
            SolutionInfo infoi = model.sol(subsol).getSolutioninfo();

            // get parameter value (i.e. kx) corresponding to sub-solution
            // and eigenvalues for sub-solution
            // double[] paramvals = model.sol(subsol).getParamVals();
            double[][] valsi = infoi.getValsImag(0, null);
            // get no. of eigenvalues in sub-solution
            int neigsi = valsi[0].length;

            // loop over eigenvalues and plot, save
            for (int ei=1; ei<=neigsi; ei++) {
                // set loop level
                model.result(pg).set("looplevel", new int[]{ei, ki});
                

                // set title
                double vfi = valsi[0][ei-1]*-0.5/Math.PI;

                System.out.println("saveSurfPlotsMBands: eig no. " + ei + ", ki=" + ki + ", freq/GHz=" + vfi*1E-9);

                // format title based on what is plot (Ex, Ey, Ez, normE)
                String exprTtlStr = String.format("%s/max(%s)", phys+exprIn, phys+exprIn);
                String evalComptMaxStr = "";
                if (comptIdx.get(exprIn)>0) {
                    evalComptMaxStr = String.format("max(%s) = eval(compt.maxNB(%s)), ", exprIn, phys+exprIn);
                } 
                String evalGlobMaxStr = "max(disp) = eval(compt.maxNB(solid.disp))";


                // String titleFmt = "ewfd.normE/max(ewfd.normE), max(ewfd.normE) = eval(compt.maxAll(ewfd.normE))";
                String titleStr = String.format("%s, %s%s", exprTtlStr, evalComptMaxStr, evalGlobMaxStr);
                String paramStr = String.format("kx = %s, freq = eval(compt.solid.omega/2/pi/1E9) GHz", kptStr);
                

                model.result(pg).set("paramindicator", paramStr);
                model.result(pg).set("title", titleStr);
                // run
                model.result(pg).run();
                //save img
                Utils.createDir(outdir);
                for (String vw : views) {
                    String fnameStr = String.format("%s_%s_wm%.2fGHz_%s.png",
                                                    exprIn, kptStr, vfi*1E-9, vw);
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
        System.out.println("saveSurfPlotsMBands: save complete");
    }

    // M single
    public static void saveSurfPlotsMNB(Model model, String exprIn, String outdir) {
        String pg = "m" + exprIn + "SurfSlc";

        String[] views = {"YZ", "XY"};

        int nLvls = model.result(pg).getStepLevels();
        System.out.println("nLvls = " + nLvls);
        if (nLvls != 1) {
            String errmsg = "Use save function for bands: this function is for nanobeam (1 step level), current plot group step level(s) = " + nLvls;
            throw new RuntimeException(errmsg);
        }

        // get dset from plot group
        String dset = model.result(pg).getString("data");
        System.out.println("dset = " + dset);

        // get solution object from dset
        String soln = model.result().dataset(dset).getString("solution");
        System.out.println("soln = " + soln);

        // get solution info
        SolutionInfo info1 = model.sol(soln).getSolutioninfo();

        // get eigenvalues
        double[][] valsi = info1.getValsImag(0, null);

        // get no. of eigenvalues in sub-solution
        int neigsi = valsi[0].length;

        // TEST
        int[] mplotIdxs = new int[0];
        if (Params.doesResultParamExists(model, "locModeList")) {
            mplotIdxs = getModeIdxsToPlot(model);
            System.out.println("saveSurfPlotsMNB: plotting for localized modes only");
        } else {
            mplotIdxs = new int[neigsi];
            for (int mi=1; mi<=neigsi; mi++) {
                mplotIdxs[mi-1] = mi;
            }
            System.out.println("saveSurfPlotsMNB: plotting for all modes");
        }


        // loop over eigenvalues and plot, save
        // for (int ei=1; ei<=neigsi; ei++) {
        for (int ei : mplotIdxs) {
            // set loop level
            model.result(pg).set("looplevel", ei);

            // set title
            double vfi = valsi[0][ei-1]*-0.5/Math.PI;

            System.out.println("saveSurfPlotsMNB: eig no. " + ei + ", freq/GHz=" + vfi*1E-9);

            // format title based on what is plot (Ex, Ey, Ez, normE)
            String exprTtlStr = String.format("%s/max(%s)", exprIn, exprIn);
            String evalComptMaxStr = "";
            if (exprIn.equals("u") || exprIn.equals("v") || exprIn.equals("w")) {
                evalComptMaxStr = String.format("max(%s) = eval(compt.maxNB(%s)), ", exprIn, exprIn);
            } 
            String evalGlobMaxStr = "max(disp) = eval(compt.maxNB(solid.disp))";


            // String titleFmt = "ewfd.normE/max(ewfd.normE), max(ewfd.normE) = eval(compt.maxAll(ewfd.normE))";
            String titleStr = String.format("%s, %s%s", exprTtlStr, evalComptMaxStr, evalGlobMaxStr);
            String paramStr = "freq = eval(compt.solid.omega/2/pi/1E9) GHz";

            model.result(pg).set("paramindicator", paramStr);
            model.result(pg).set("title", titleStr);
            // run
            model.result(pg).run();
            //save img
            Utils.createDir(outdir);
            for (String vw : views) {
                String fnameStr = String.format("%s_wm%.2fGHz_%s.png",
                                                    exprIn, vfi*1E-9, vw);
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
        System.out.println("saveSurfPlotsMNB: save complete");
    }

    

    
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

        // generate sector labels and signs
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        // int zsymInt = 0;    // plot only +z sectors
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);

        // double[][] gMaxOriModes = CalcSiV.getgSiVMax(model);

        // test
        // System.out.println(Arrays.deepToString(gMaxOriModes));

        // String[] strainComps = new String[] {"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        // String[][] eSecList = prepStrainCompSecExprs(true);
        for (int iOri=0; iOri<orientations.length; iOri++) {
            String ori = orientations[iOri];
        
            String exprIn = "gSiV";
            String pg = exprIn + ori + "SurfSlc";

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

            // follow savePlots_Single 
            // get dset from plot group
            String pgdset = model.result(pg).getString("data");
            // System.out.println("pgdset = " + pgdset);

            // get solution object from pgdset
            String soln = model.result().dataset(pgdset).getString("solution");
            // System.out.println("soln = " + soln);

            // get solution info
            SolutionInfo info1 = model.sol(soln).getSolutioninfo();

            // get eigenvalues
            double[][] valsi = info1.getValsImag(0, null);

            // get no. of eigenvalues in sub-solution
            int neigsi = valsi[0].length;

            // TEST
            int[] mplotIdxs = new int[0];
            if (Params.doesResultParamExists(model, "locModeList")) {
                mplotIdxs = getModeIdxsToPlot(model);
                System.out.println("gSiVSurfSlc: plotting for localized modes only");
            } else {
                mplotIdxs = new int[neigsi];
                for (int mi=1; mi<=neigsi; mi++) {
                    mplotIdxs[mi-1] = mi;
                }
                System.out.println("gSiVSurfSlc: plotting for all modes");
            }

            // create image node for export
            imgDefaultSettings(model, "img"+pg, pg);

            // loop over indices
            // only do set methods here
            // int iMax = model.result(pg).getStepCount(0);

            // int iMax = model.sol(mecsol).getSize()[1];
            // for (int i=1; i<=iMax; i++) {
            
            // 20250516: changed to plot for localized modes
            // for (int i : getModeIdxsToPlot(model)) {
            for (int ei : mplotIdxs) {
            // for (int i=16; i<=16; i++) {
                // System.out.println("plot mode "+i);
                // String titleStr = "gSiV <" + ori + ">"
                //                 + ", max(gSiV <" + ori + ">)"
                //                 + "=" + String.format("%.3f", gMaxOriModes[iOri][ei-1]/1e6)
                //                 + " MHz" ;
                String titleStr = "gSiV <" + ori + ">"
                                + ", max(gSiV <" + ori + ">)"
                                + "=eval(gSiV" + ori + "max_mode" + ei + ")"
                                + " MHz" ;
                double vfi = valsi[0][ei-1]*-0.5/Math.PI;

                System.out.println("eig no. " + ei + ", eigfreq/GHz =  " + vfi*1E-9);
                System.out.println("gSiVSurfSlc: eig no. " + ei + ", freq/GHz=" + vfi*1E-9);
                
                // set eigenmode index to plot:
                model.result(pg).set("looplevel", ei);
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
                        
                        // model.result(pg).feature(mslc).set("rangecolormax", gMaxOriModes[iOri][ei-1]);
                        model.result(pg).feature(mslc).set("rangecolormax", "gSiV" + ori + "max_mode" + ei);
                        model.result(pg).feature(mslc).set("colortable", "ThermalClassic");
                        // model.result(pg).feature(mslc).set("colortable", "AuroraAustralis");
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

                
                Utils.createDir(outdir);
                for (String vw : views) {
                    // String fnameStr = String.format("%s%s_wm%.2fGHz_%s.png",
                    //                             exprIn, ori, wms[i-1]*1E-9, vw);
                    String fnameStr = String.format("%s%s_wm%.2fGHz_%s.png",
                                                exprIn, ori, vfi*1E-9, vw);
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
        System.out.println("gSiVSurfSlc: save complete");
    }
    

    
    // ==============================
    // helper functions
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

    // added 20260326
    // overloaded method for exporting geometry and mesh graphics to images (non-plot group)
    public static void imgDefaultSettings(Model model, String imgName, String sourceType, String sourceObj) {
        // model.view("view4").set("showgrid", false);
        model.result().export().create(imgName, "Image");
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
        .set("sourcetype", sourceType)
        .set("sourceobject", sourceObj);
        
    }

    public static int[] getModeIdxsToPlot(Model model) {
        int[] mplotIdxs = new int[0];
        if (Params.doesResultParamExists(model, "locModeList")) {
            String modeList = model.result().param().get("locModeList");
            // System.out.println(modeList);
            modeList = modeList.replace("'", "").replace(" ", "");
            // System.out.println(modeList);
            String[] modeArr = modeList.split(",");
            mplotIdxs = new int[modeArr.length-1];
            // System.out.println(Arrays.deepToString(modeArr));
            for (int j=1; j<modeArr.length; j++) {
                // System.out.println(Integer.parseInt(modeArr[j]));
                mplotIdxs[j-1] = Integer.parseInt(modeArr[j]);
            }
        }
        return mplotIdxs;
    }

    

    // ==============================
    // abstracted expression generators
    public static HashMap<String, Integer> getComptIdxs() {
        HashMap<String, Integer> comptIdx = new HashMap<>();
        comptIdx.put("u", 1);
        comptIdx.put("v", 2);
        comptIdx.put("w", 3);
        comptIdx.put("disp", 0);
        comptIdx.put("Ex", 1);
        comptIdx.put("Ey", 2);
        comptIdx.put("Ez", 3);
        comptIdx.put("normE", 0);
        comptIdx.put("eXX", 1);
        comptIdx.put("eYY", 2);
        comptIdx.put("eZZ", 3);
        comptIdx.put("eYZ", 4);
        comptIdx.put("eXZ", 5);
        comptIdx.put("eXY", 6);
        return comptIdx;
    }

    public static HashMap<String, String> getComptTypes() {
        HashMap<String, String> comptType = new HashMap<>();
        comptType.put("u", "disp");
        comptType.put("v", "disp");
        comptType.put("w", "disp");
        comptType.put("disp", "disp");
        comptType.put("Ex", "E");
        comptType.put("Ey", "E");
        comptType.put("Ez", "E");
        comptType.put("normE", "E");
        comptType.put("eXX", "strain");
        comptType.put("eYY", "strain");
        comptType.put("eZZ", "strain");
        comptType.put("eYZ", "strain");
        comptType.put("eXZ", "strain");
        comptType.put("eXY", "strain");
        return comptType;
    }

    public static HashMap<String, String> getComptPhys() {
        HashMap<String, String> comptType = new HashMap<>();
        comptType.put("u", "");
        comptType.put("v", "");
        comptType.put("w", "");
        comptType.put("disp", "solid");
        comptType.put("Ex", "ewfd");
        comptType.put("Ey", "ewfd");
        comptType.put("Ez", "ewfd");
        comptType.put("normE", "ewfd");
        comptType.put("eXX", "solid");
        comptType.put("eYY", "solid");
        comptType.put("eZZ", "solid");
        comptType.put("eYZ", "solid");
        comptType.put("eXZ", "solid");
        comptType.put("eXY", "solid");
        return comptType;
    }

    public static String[] prepSecExprs(boolean normalized, String physics, String expr) {
        // return list where list[si] = expression for sector si
        // physics = ewfd or solid

        String[] exprs = new String[8];

        // String exprIn = "";
        String phys = physics + ".";
        String geDom = "";
        String maxDom = "NB";
        if (   expr.equals("u") 
            || expr.equals("v") 
            || expr.equals("w")) {
            phys = "";
        }

        if (   expr.equals("Ex") 
            || expr.equals("Ey") 
            || expr.equals("Ez")
            || expr.equals("normE")) {
            // phys = "ewfd";
            geDom = "All";
            maxDom = "All";
        }

        HashMap<String, Integer> comptIdx = getComptIdxs();
        HashMap<String, String> comptType = getComptTypes();

        boolean isDisp = comptType.get(expr).equals("disp");
        boolean isE = comptType.get(expr).equals("E");
        boolean isStrain = comptType.get(expr).equals("strain");
        
        String exprIn = phys + expr;
        int idx = comptIdx.get(expr);
        for (int si=0; si<8; si++) {
            String sec = SymOps.secLblLUT()[si];
            
            SymbExp exprge = new SymbExp(exprIn).brac("compt.ge"+sec+geDom);
            SymbExp exprpge = exprge;
            if ((isE || isDisp) && idx != 0) {
                // System.out.println(idx);
                SymbExp prefac = new SymbExp(SymOps.vecSecPre(comptType.get(expr), idx)[si]);
                exprpge = prefac.times(exprge);
            } else if (isStrain) {
                SymbExp prefac = new SymbExp(SymOps.eVoSecPre(idx)[si]);
                exprpge = prefac.times(exprge);
            }


            if (normalized) {
                SymbExp exprcmax = new SymbExp(exprIn).brac("compt.max"+maxDom);
                exprpge = exprpge.div(exprcmax);
            }
            exprs[si] = exprpge.getString();
        }

        return exprs;
    }

    // wrapper functions
    // - deformation
    public static void saveDefPlots(Model model, String simType, String outdir) {
        System.out.println("saveDefPlots: simType="+simType);
        boolean isBands = simType.equals("UC") || simType.equals("bands");
        initDefPltGrp(model);
        if (isBands){
            saveDefPlotsMBands(model, outdir);
        } else {
            saveDefPlotsMNB(model, outdir);
        }
    }
    
    // - surface plots (disp compts, E compts, strain)
    public static void saveSurfPlots(Model model, String physType, String exprIn, String simType, String outdir) {
        System.out.println("saveSurfPlots: physType="+physType+", exprIn="+exprIn+", simType="+simType);
        boolean isBands = simType.equals("UC") || simType.equals("bands");
        initSurfPltGrp(model, physType, exprIn);
        if (isBands) {
            if (physType.equals("o")) {
                saveSurfPlotsEBands(model, exprIn, outdir);
            } else if (physType.equals("m")) {
                saveSurfPlotsMBands(model, exprIn, outdir);
            } 
        } else {
            if (physType.equals("o")) {
                saveSurfPlotsENB(model, exprIn, outdir);
            } else if (physType.equals("m")) {
                saveSurfPlotsMNB(model, exprIn, outdir);
            } 
        }
    }

    // - surface plots (disp compts, E compts, strain)
    // - overloaded to plot for multiple expressions with same physics
    public static void saveSurfPlots(Model model, String physType, String[] exprInList, String simType, String outdir) {
        System.out.println("saveSurfPlots: physType="+physType+", exprInList={"+Arrays.toString(exprInList)+"}, simType="+simType);
        boolean isBands = simType.equals("UC") || simType.equals("bands");

        for (String exprIn : exprInList) {
            initSurfPltGrp(model, physType, exprIn);
            if (isBands) {
                if (physType.equals("o")) {
                    saveSurfPlotsEBands(model, exprIn, outdir);
                } else if (physType.equals("m")) {
                    saveSurfPlotsMBands(model, exprIn, outdir);
                } 
            } else {
                if (physType.equals("o")) {
                    saveSurfPlotsENB(model, exprIn, outdir);
                } else if (physType.equals("m")) {
                    saveSurfPlotsMNB(model, exprIn, outdir);
                } 
            }
        }
    }
    

    public static void main(String[] args) {
        // test hashmaps
        HashMap<String, Integer> comptIdx = getComptIdxs();
        HashMap<String, String> comptType = getComptTypes();
        HashMap<String, String> comptPhys = getComptPhys();

        System.out.println("\nHashMap<String, Integer> comptIdx = getComptIdxs();");
        for (String i : comptIdx.keySet()) {
            String iFmt = String.format("%8s", i);
            // System.out.println("key: " + iFmt + " value: " + comptIdx.get(i));
            System.out.print(iFmt);
        }
        System.out.print("\n");
        for (String i : comptIdx.keySet()) {
            String iFmt = String.format("%8s", comptIdx.get(i));
            System.out.print(iFmt);
        }
        System.out.print("\n");

        System.out.println("\nHashMap<String, String> comptType = getComptTypes();");
        for (String i : comptType.keySet()) {
            String iFmt = String.format("%8s", i);
            // System.out.println("key: " + iFmt + " value: " + comptIdx.get(i));
            System.out.print(iFmt);
        }
        System.out.print("\n");
        for (String i : comptType.keySet()) {
            String iFmt = String.format("%8s", comptType.get(i));
            System.out.print(iFmt);
        }
        System.out.print("\n");

        System.out.println("\nHashMap<String, String> comptPhys = getComptPhys();");
        for (String i : comptPhys.keySet()) {
            String iFmt = String.format("%8s", i);
            // System.out.println("key: " + iFmt + " value: " + comptIdx.get(i));
            System.out.print(iFmt);
        }
        System.out.print("\n");
        for (String i : comptPhys.keySet()) {
            String iFmt = String.format("%8s", comptPhys.get(i));
            System.out.print(iFmt);
        }
        System.out.print("\n");

        // test expression generator
        boolean[] isNorm = {true, false};
        for (boolean b : isNorm) {
            for (String expr : comptPhys.keySet()) {
                String physics = comptPhys.get(expr);
                System.out.println("\nphysics: "+physics+", expr: "+expr+", norm: "+b+", in sectors - ");
                String[] psx = prepSecExprs(b, physics, expr);
                for (String sx : psx) {
                    System.out.println(sx);
                }
            }
        }
        
    }


}
