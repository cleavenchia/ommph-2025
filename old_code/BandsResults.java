import java.util.*;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class BandsResults {
    public static void datasets(Model model) {
        // String ysymStr = model.param().get("ysym");
        // String zsymStr = model.param().get("zsym");
        // // (resolved) convert pow to int - see and test Integer ysymFac = Math.pow(2, Math.abs(Integer.parseInt(ysymStr)));
        // Integer ysymInt = Integer.parseInt(ysymStr);
        // Integer zsymInt = Integer.parseInt(zsymStr);
        // Integer ysymFac = (int) Math.pow(2, Math.abs(ysymInt));
        // Integer zsymFac = (int) Math.pow(2, Math.abs(zsymInt));

        // String neigsStr = model.param().get("neigs");
        // String n_kptsStr = model.param().get("n_kpts");
        // Integer neigsInt = Integer.parseInt(neigsStr);
        // Integer n_kptsInt = Integer.parseInt(n_kptsStr);

        // 20250225: use new methods in Utils, Params
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int ysymfac = Utils.getSymFacInt(model, "ysym");
        int zsymfac = Utils.getSymFacInt(model, "zsym");
        


        // rename default generated datasets
        model.result().dataset("dset1").tag("dset");
        model.result().dataset("dset").set("solution", "solv");
        model.result().dataset("dset2").tag("pdset");
        model.result().dataset("pdset").set("solution", "psolv");

        // create sector datasets
        // - symmetry about y
        
        String secString = "pdset_sec";
        model.result().dataset().create(secString, "Sector3D");
        model.result().dataset(secString).label("M Sol Full Beam XY");
        model.result().dataset(secString)
            .set("data", "pdset")
            .set("method", "twopoint")
            .setIndex("genpoints", "0", 0, 0).setIndex("genpoints", "0", 0, 1)
            .setIndex("genpoints", "0", 0, 2).setIndex("genpoints", "0", 1, 0)
            .setIndex("genpoints", "0", 1, 1).setIndex("genpoints", "1", 1, 2)
            .set("sectors", ysymfac)
            .set("trans", "rotrefl")
            .set("reflaxis", new String[]{"1", "0", "0"});
        
        // pdset_plot = pdset_sec if only y sym (and no z sym, e.g. if tri x-sect)
        if (ysymInt == -1) {
            model.result().dataset(secString)
                .set("rotinv", "on")
                .set("reflinv", "on");
        }
        // String secPlotStr = secString;

        // - symmetry about z
        if (Math.abs(zsymInt) == 1) {
            String secZString = "pdset_secZ";
            model.result().dataset().create(secZString, "Sector3D");
            model.result().dataset(secZString).label("M Sol Full Beam XYZ");
            model.result().dataset(secZString)
                .set("data", secString)
                .set("method", "twopoint")
                .setIndex("genpoints", "0", 0, 0).setIndex("genpoints", "0", 0, 1)
                .setIndex("genpoints", "0", 0, 2).setIndex("genpoints", "1", 1, 0)
                .setIndex("genpoints", "0", 1, 1).setIndex("genpoints", "0", 1, 2)
                .set("sectors", zsymfac)
                .set("trans", "rotrefl")
                .set("reflaxis", new String[]{"0", "1", "0"});

            if (zsymInt == -1) {
                model.result().dataset(secZString)
                    .set("rotinv", "on")
                    .set("reflinv", "on");
            }
            // secPlotStr = secZString;
        }
        System.out.println("datasets: done");
        
        // view settings - 3D perspective
        model.view().create("view4", 3);
        model.view("view4").set("renderwireframe", false);
        model.view("view4").set("showgrid", false);
        model.view("view4").camera().set("orthoscale", 2.1402654510893626E-6);
        model.view("view4").camera().set("zoomanglefull", 22.910139083862305);
        model.view("view4").camera()
        .set("position", new double[]{-2.438085175526794E-6, -3.622780468504061E-6, 2.717085180847789E-6});
        model.view("view4").camera().set("target", new double[]{2.790000053209951E-7, 2.2737367544323206E-13, 0});
        model.view("view4").camera().set("up", new double[]{0.3086974620819092, 0.4115966856479645, 0.8574932217597961});
        model.view("view4").camera().set("rotationpoint", new double[]{2.790000053209951E-7, 0, 0});
        model.view("view4").camera().set("viewoffset", new double[]{-0.037036944180727005, -0.0315791445343118});

        // view settings - 3D YZ view
        model.view().create("view6", 3);
        model.view("view6").set("renderwireframe", false);
        model.view("view6").set("showgrid", false);
        model.view("view6").camera().set("projection", "orthographic");
        model.view("view6").camera().set("orthoscale", 9.423667393093638E-7);
        model.view("view6").camera().set("zoomanglefull", 10.197004318237305);
        model.view("view6").camera().set("position", new double[]{5.5600648920517415E-6, 0, 0});
        model.view("view6").camera().set("target", new double[]{2.7900023269467056E-7, 0, 0});
        model.view("view6").camera().set("up", new double[]{4.371138828673793E-8, 0, 1});
        model.view("view6").camera().set("rotationpoint", new double[]{2.790000053209951E-7, 0, 0});
        model.view("view6").camera().set("viewoffset", new double[]{-0.03703703731298447, -0.03157894421564905});

        System.out.println("views added");
        
    }

    public static void saveFreqs(Model model, String outdir) {
        // table and export
        model.result().numerical().create("gev2", "EvalGlobal");
        model.result().numerical("gev2").set("data", "pdset");
        model.result().numerical("gev2").setIndex("looplevelinput", "all", 1);
        model.result().numerical("gev2").setIndex("looplevelinput", "all", 0);
        model.result().numerical("gev2").set("tablecols", "inner");
        model.result().numerical("gev2").setIndex("expr", "real(freq)", 0);
        model.result().table().create("tbl2", "Table");
        model.result().table("tbl2").comments("Global Evaluation 2");
        model.result().numerical("gev2").set("table", "tbl2");
        model.result().numerical("gev2").setResult();
        model.result().table("tbl2").save(outdir+"\\freqs_real.csv");

        model.result().numerical().create("gev3", "EvalGlobal");
        model.result().numerical("gev3").set("data", "pdset");
        model.result().numerical("gev3").setIndex("looplevelinput", "all", 1);
        model.result().numerical("gev3").setIndex("looplevelinput", "all", 0);
        model.result().numerical("gev3").set("tablecols", "inner");
        model.result().numerical("gev3").setIndex("expr", "imag(freq)", 0);
        model.result().table().create("tbl3", "Table");
        model.result().table("tbl3").comments("Global Evaluation 3");
        model.result().numerical("gev3").set("table", "tbl3");
        model.result().numerical("gev3").setResult();
        model.result().table("tbl3").save(outdir+"\\freqs_imag.csv");

        System.out.println("freqs_real, freqs_imag exported to folder: "+outdir);
    }

    public static void savePlots(Model model, String outdir) {
        // TODO: add code to determine if plot groups created
        // if created, skip creating and start setting
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int neigsInt = Params.getParamEvalInt(model, "neigs");
        int n_kptsInt = Params.getParamEvalInt(model, "n_kpts");
        
        String secPlotStr = "";
        if (Math.abs(zsymInt) == 1) {
            secPlotStr = "pdset_secZ";
        } else {
            secPlotStr = "pdset_sec";
        }

        // displacement
        model.result().create("dispplot", "PlotGroup3D");
        model.result("dispplot")
            .set("data", secPlotStr)
            .set("solrepresentation", "solutioninfo")
            .set("titletype", "none");
        model.result("dispplot").create("dispplot_vol", "Volume");
        model.result("dispplot").feature("dispplot_vol")
            .set("rangedataactive", "on")
            .set("rangecoloractive", "on")
            .set("data", "parent");
        model.result("dispplot").feature("dispplot_vol").create("dispplot_def", "Deform");
        model.result("dispplot").run();

        // strain
        model.result().create("strplot", "PlotGroup3D");
        model.result("strplot")
            .set("data", secPlotStr)
            .set("solrepresentation", "solutioninfo")
            .set("titletype", "none");
        model.result("strplot").create("strplot_slc", "Slice");
        model.result("strplot").feature("strplot_slc")
            .set("planetype", "quick")
            .set("quickxmethod", "coord")
            .set("quickx", "a/2")
            .set("rangedataactive", "on")
            .set("rangecoloractive", "on")
            .set("data", "parent")
            .set("colortable", "WaveLightClassic");
        model.result("strplot").run();

        

        imgDefaultSettings(model, "imgDisp", "dispplot");
        imgDefaultSettings(model, "imgStrain", "strplot");

        // generate plots at gamma and x-points
        // loop over kx (outer index) and freq (inner index)
        // normalize expr
        //
        // for full range
        for (int i = 0; i <= n_kptsInt; i = i+n_kptsInt) {
        //
        // for testing
        // for (int i = 0; i < 1; i = i+n_kptsInt) {
            // String k-point (Gamma or X) to append to filename
            String kStr = "";
            if (i == 0) {
                kStr = "G";
            } else if (i == n_kptsInt) {
                kStr = "X";
            }

            // get eigenvalue arrays
            int i1 = i + 1;
            String solname = "sol" + i1;
            // double[] pvr = model.sol(solname).getPVals();
            double[] pvi = model.sol(solname).getPValsImag();

            for (int j = 0; j < neigsInt; j++) {
                // get eigenvalues to append to filename
                double fGHz = pvi[j]/Math.PI/-2.0E9;
                String fGHzStr = String.format("%.3f", fGHz);
                String kfFnameStr = kStr + "_f" + fGHzStr + "GHz.png";
                String kfTitleStr = "k = " + kStr + ", f = " + fGHzStr + " GHz, ";
                String imgDispOutPath = outdir + "\\disp_" + kfFnameStr;
                String imgStrainOutPath = outdir + "\\strain_" + kfFnameStr;

                // System.out.println("i=" + i + ", j=" + j + ", dispmax = " + dispmax[i][j] + ", strTmax = " + strTmax[i][j]);
                // looplevel indices start from 1, not 0
                model.result("dispplot").set("looplevel", new int[]{j+1, i+1});
                // model.result("dispplot").set("titletype", "custom");
                // model.result("dispplot").set("unitintitle", false);
                // model.result("dispplot").set("typeintitle", false);
                // model.result("dispplot").set("descriptionintitle", false);
                // model.result("dispplot").set("solutionintitle", true);
                // model.result("dispplot").set("expressionintitle", true);
                // model.result("dispplot").set("titleparamindicator", true);
                model.result("dispplot").set("titletype", "manual");
                model.result("dispplot").set("title", kfTitleStr + "solid.disp, normalized");
                model.result("dispplot").set("paramindicator", "");
                System.out.println("dispplot setting view4");
                model.result("dispplot").set("view", "view4");
                // model.result("dispplot").feature("dispplot_vol").set("expr", "solid.disp/"+dispmax[i][j]);
                model.result("dispplot").feature("dispplot_vol").set("expr", "solid.disp/maxNB(solid.disp)");
                model.result("dispplot").feature("dispplot_vol").set("rangecoloractive", true);
                model.result("dispplot").feature("dispplot_vol").set("rangecolormin", 0);
                model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 1);
                model.result("dispplot").feature("dispplot_vol").set("rangedataactive", true);
                model.result("dispplot").feature("dispplot_vol").set("rangedatamin", 0);
                model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 1);
                model.result("dispplot").run();

                model.result().export("imgDisp")
                    .set("grid", false)
                    .set("pngfilename", imgDispOutPath);
                model.result().export("imgDisp").run();
                System.out.println("export: "+imgDispOutPath);
                // .set("pngfilename", "D:\\chiac\\testcomsoljava\\disp_k"+i+"_j"+j+".png");
        
                
                model.result("strplot").set("looplevel", new int[]{j+1, i+1});
                // model.result("strplot").feature("strplot_slc").set("expr", "(solid.eXX+solid.eYY+solid.eZZ)/"+strTmax[i][j]);
                model.result("strplot").set("edges", true);
                model.result("strplot").set("titletype", "manual");
                model.result("strplot").set("title", kfTitleStr + "(solid.eXX+solid.eYY+solid.eZZ), normalized");
                model.result("strplot").set("paramindicator", "");
                System.out.println("strplot setting view6");
                model.result("strplot").set("view", "view6");
                model.result("strplot").feature("strplot_slc").set("expr", "(solid.eXX+solid.eYY+solid.eZZ)/maxNB(abs(solid.eXX+solid.eYY+solid.eZZ))");
                model.result("strplot").feature("strplot_slc").set("rangecoloractive", true);
                model.result("strplot").feature("strplot_slc").set("rangecolormin", "-1");
                model.result("strplot").feature("strplot_slc").set("rangecolormax", "1");
                model.result("strplot").feature("strplot_slc").set("rangedataactive", true);
                model.result("strplot").feature("strplot_slc").set("rangedatamin", "-1");
                model.result("strplot").feature("strplot_slc").set("rangedatamax", "1");
                model.result("strplot").run();

                model.result().export("imgStrain")
                    .set("grid", false)
                    .set("pngfilename", imgStrainOutPath);
                model.result().export("imgStrain").run();
                System.out.println("export: "+imgStrainOutPath);

                // // don't show data edges
                // model.result("strplot").set("edges", false);
                // // don't show grid
                // model.view("view4").set("showgrid", false);
            }
        }
    }

    public static void imgDefaultSettings(Model model, String imgName, String plotGroupName) {
        // model.view("view4").set("showgrid", false);
        model.result().export().create(imgName, plotGroupName, "Image");
        model.result().export(imgName)
            .set("unit", "px").set("height", "600").set("width", "800")
            .set("antialias", "on").set("colortheme", "globaltheme")
            .set("logo1d", "on").set("logo2d", "on").set("logo3d", false)
            .set("title3d", "on").set("legend3d", "on")
            .set("axisorientation", "on").set("grid", false)
            .set("target", "file").set("imagetype", "png")
            .set("size", "manualweb").set("addsuffix", "off")
            .set("resolution", 150).set("zoomextents", true)
            .set("lockratio", false).set("sourceobject", plotGroupName)
            .set("options3d", true).set("fontsize", 6)
            .set("background", "transparent");
        
    }
}
