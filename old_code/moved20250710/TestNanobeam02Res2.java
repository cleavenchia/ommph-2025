// import org.apache.calcite.rel.core.Calc;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestNanobeam02Res2 {
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            
            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testnanobeam02Res.mph");
            
            // copy
            // model.component().copy("compt2", "compt1");
            // setup model: init param, geometry, then compy compt

            // create general extrusion for NB and all_dom
            // String geName = "sec";

            String[] geNameList = new String[] {"geXpYp", "geXmYp", "geXmYm", "geXpYm"};
            String[][] dstmapList = new String[][] {{"x", "y", "z"},
                                                    {"-x", "y", "z"},
                                                    {"-x", "-y", "z"},
                                                    {"x", "-y", "z"}};

            for (int i=0; i<geNameList.length; i++) {
                String cmpt = "compt";
                String geName = geNameList[i];
                String geAName = geName + "All";
                model.component(cmpt).cpl().create(geName, "GeneralExtrusion");
                model.component(cmpt).cpl(geName).selection().named("sel_NBdom");
                model.component(cmpt).cpl(geName).label(geName);
                model.component(cmpt).cpl(geName)
                .set("opname", geName)
                .set("dstmap", dstmapList[i]);

                model.component(cmpt).cpl().create(geAName, "GeneralExtrusion");
                model.component(cmpt).cpl(geAName).selection().named("sel_dom");
                model.component(cmpt).cpl(geAName).label(geAName);
                model.component(cmpt).cpl(geAName)
                .set("opname", geAName)
                .set("dstmap", dstmapList[i]);
            }
            // model.sol("sol1").updateSolution();
            System.out.println("created general extrusion oprs");
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam02Res1.mph");

            

            model.component().copy("compt1", "compt");
            System.out.println("copied compt --> compt1");

            model.component("compt1").geom("geom1").create("mir1", "Mirror");
            model.component("compt1").geom("geom1").feature("mir1").set("keep", true);
            model.component("compt1").geom("geom1").feature("mir1").set("axis", new int[]{1, 0, 0});
            model.component("compt1").geom("geom1").feature("mir1").set("propagatesel", false);
            model.component("compt1").geom("geom1").feature("mir1").selection("input").set("trisymBeamHoles");
            System.out.println("created compt1/geom1/mir1");

            model.component("compt1").geom("geom1").create("mir2", "Mirror");
            model.component("compt1").geom("geom1").feature("mir2").set("keep", true);
            model.component("compt1").geom("geom1").feature("mir2").set("axis", new int[]{0, 1, 0});
            model.component("compt1").geom("geom1").feature("mir2").set("propagatesel", false);
            model.component("compt1").geom("geom1").feature("mir2").selection("input").set("mir1", "trisymBeamHoles");
            System.out.println("created compt1/geom1/mir2");

            model.component("compt1").geom("geom1").run();
            model.component("compt1").geom("geom1").run("fin");
            System.out.println("finalized compt1/geom1");

            // model.component("compt1").selection().create("sel_dom1", "Explicit");
            model.component("compt1").selection("sel_dom1").label("All domains1");
            model.component("compt1").selection("sel_dom1").all();
            System.out.println("sel_dom1");

            // model.component("compt1").selection().create("sel_NBdom1", "Box");
            model.component("compt1").selection("sel_NBdom1").label("Nanobeam domain1");
            model.component("compt1").selection("sel_NBdom1").set("xmin", "-beamLen-stol");
            model.component("compt1").selection("sel_NBdom1").set("xmax", "beamLen+stol");
            model.component("compt1").selection("sel_NBdom1").set("ymin", "-w/2-stol");
            model.component("compt1").selection("sel_NBdom1").set("ymax", "w/2+stol");
            model.component("compt1").selection("sel_NBdom1").set("zmin", "-th/2-stol");
            model.component("compt1").selection("sel_NBdom1").set("zmax", "th/2+stol");
            model.component("compt1").selection("sel_NBdom1").set("condition", "allvertices");
            System.out.println("sel_NBdom1");

            // model.component("compt1").selection().create("sel_CylDom1", "Difference");
            model.component("compt1").selection("sel_CylDom1").label("PML Cylinder domain (excluding nanobeam)1");
            model.component("compt1").selection("sel_CylDom1").set("add", new String[]{"sel_dom1"});
            model.component("compt1").selection("sel_CylDom1").set("subtract", new String[]{"sel_NBdom1"});
            System.out.println("sel_CylDom1");


            model.component("compt1").view().create("view9", "geom1");
            model.component("compt1").view("view9").hideEntities().create("hide1");
            model.component("compt1").view("view9").hideEntities("hide1").named("sel_CylDom1");
            System.out.println("created new view with hide");
            // xy-view
            model.component("compt1").view("view9").camera().set("projection", "orthographic");
            model.component("compt1").view("view9").camera().set("orthoscale", 1.667222022661008E-5);
            model.component("compt1").view("view9").camera().set("zoomanglefull", 12.294098854064941);
            model.component("compt1").view("view9").camera().set("position", new double[]{0, 0, 7.740136061329395E-5});
            model.component("compt1").view("view9").camera().set("up", new double[]{0, 1, 4.371138828673793E-8});
            model.component("compt1").view("view9").camera().set("viewoffset", new double[]{0, -0.03157894655277854});

            // yz-view
            model.component("compt").view().duplicate("view10", "view9");
            model.component("compt1").view("view10").camera().set("projection", "orthographic");
            model.component("compt1").view("view10").camera().set("orthoscale", 2.8741840196744306E-6);
            model.component("compt1").view("view10").camera().set("zoomanglefull", 2.1273488998413086);
            model.component("compt1").view("view10").camera().set("position", new double[]{7.740136061329395E-5, 0, 0});
            model.component("compt1").view("view10").camera().set("up", new double[]{4.371138828673793E-8, 0, 1});
            model.component("compt1").view("view10").camera().set("viewoffset", new double[]{0, -0.031578892120405246});

            
            model.component("compt1").view("view9").set("locked", true);
            model.component("compt1").view("view10").set("locked", true);



            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam02Res2.mph");

            // disable physics in new compt1
            // model.study("std1").feature("eig").setSolveFor("/physics/solid2", false);
            // model.study("std1").feature("eig").setSolveFor("/physics/ewfd2", false);
            // model.study("std1").feature("eig2").setSolveFor("/physics/solid2", false);
            // model.study("std1").feature("eig2").setSolveFor("/physics/ewfd2", false);
            model.component("compt1").physics().remove("solid2");
            model.component("compt1").physics().remove("ewfd2");
            model.component("compt1").mesh("mesh1").autoMeshSize(4);
            model.component("compt1").mesh("mesh1").run();
            model.sol("sol1").updateSolution();
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam02Res3.mph");

            model.result().dataset().create("dset3", "Solution");
            model.result().dataset("dset3").label("Study 1/Solution 1/compt1");
            // model.result().dataset("dset4").set("solution", "sol1");
            model.result().dataset("dset3").set("comp", "compt1");
            // model.result().dataset("dset3").set("frametype", "spatial");
            model.result().dataset("dset3").set("frametype", "material");

            model.result().dataset().create("dset4", "Solution");
            model.result().dataset("dset4").label("Study 1/Solution Store 1/compt1");
            model.result().dataset("dset4").set("solution", "sol2");
            model.result().dataset("dset4").set("comp", "compt1");
            model.result().dataset("dset4").set("frametype", "material");

            System.out.println("created new dset3, dset4");
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam02Res4.mph");

            String pg = "pg11";
            model.result().create(pg, "PlotGroup3D");
            model.result(pg).set("data", "dset3");
            model.result(pg).create("mslc2", "Multislice");
            model.result(pg).create("mslc1", "Multislice");
            model.result(pg).create("mslc3", "Multislice");
            model.result(pg).create("mslc4", "Multislice");
            model.result(pg).create("mslc5", "Multislice");
            model.result(pg).feature("mslc2").set("data", "dset1");
            model.result(pg).feature("mslc2").set("expr", "u/compt.maxNB(u)");
            model.result(pg).feature("mslc1").set("expr", "compt.geXpYp(u)/compt.maxNB(u)");
            model.result(pg).feature("mslc3").set("expr", "compt.geXmYp(u)/compt.maxNB(u)");
            model.result(pg).feature("mslc4").set("expr", "compt.geXmYm(u)/compt.maxNB(u)");
            model.result(pg).feature("mslc5").set("expr", "compt.geXpYm(u)/compt.maxNB(u)");
            model.result(pg).label("Multislice u");
            model.result(pg).set("looplevel", new int[]{16});
            model.result(pg).set("titletype", "manual");
            model.result(pg)
                .set("title", "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
            model.result(pg).set("paramindicator", "Eigenfrequency=6.1045E9 Hz");
            model.result(pg).set("showlegends", false);
            model.result(pg).feature("mslc2").label("Slc Sector Orig");
            model.result(pg).feature("mslc2").set("looplevel", new int[]{16});
            model.result(pg).feature("mslc2")
                .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
            model.result(pg).feature("mslc2").set("titletype", "none");
            model.result(pg).feature("mslc2").set("multiplanexmethod", "coord");
            model.result(pg).feature("mslc2").set("xcoord", "a/2*(1-maxdef)");
            model.result(pg).feature("mslc2").set("multiplaneymethod", "coord");
            model.result(pg).feature("mslc2").set("ycoord", 0);
            model.result(pg).feature("mslc2").set("multiplanezmethod", "coord");
            model.result(pg).feature("mslc2").set("zcoord", "th/2");
            model.result(pg).feature("mslc2").set("rangecoloractive", true);
            model.result(pg).feature("mslc2").set("rangecolormin", -1);
            model.result(pg).feature("mslc2").set("rangecolormax", 1);
            model.result(pg).feature("mslc2").set("colortable", "WaveLightClassic");
            model.result(pg).feature("mslc2").set("resolution", "normal");

            model.result(pg).feature("mslc1").label("Slc Sector Xp Yp");
            model.result(pg).feature("mslc1").set("titletype", "none");
            model.result(pg).feature("mslc1").set("multiplanexmethod", "coord");
            model.result(pg).feature("mslc1").set("xcoord", "a/2*(1-maxdef)");
            model.result(pg).feature("mslc1").set("multiplaneymethod", "coord");
            model.result(pg).feature("mslc1").set("ycoord", 0);
            model.result(pg).feature("mslc1").set("multiplanezmethod", "coord");
            model.result(pg).feature("mslc1").set("zcoord", "th/2");
            model.result(pg).feature("mslc1").set("rangecoloractive", true);
            model.result(pg).feature("mslc1").set("rangecolormin", -1);
            model.result(pg).feature("mslc1").set("rangecolormax", 1);
            model.result(pg).feature("mslc1").set("colortable", "WaveLightClassic");
            model.result(pg).feature("mslc1").set("resolution", "normal");

            model.result(pg).feature("mslc3").label("Slc Sector Xm Yp");
            model.result(pg).feature("mslc3").set("titletype", "none");
            model.result(pg).feature("mslc3").set("multiplanexmethod", "coord");
            model.result(pg).feature("mslc3").set("xcoord", "-a/2*(1-maxdef)");
            model.result(pg).feature("mslc3").set("multiplaneymethod", "coord");
            model.result(pg).feature("mslc3").set("ycoord", 0);
            model.result(pg).feature("mslc3").set("multiplanezmethod", "coord");
            model.result(pg).feature("mslc3").set("zcoord", "th/2");
            model.result(pg).feature("mslc3").set("rangecoloractive", true);
            model.result(pg).feature("mslc3").set("rangecolormin", -1);
            model.result(pg).feature("mslc3").set("rangecolormax", 1);
            model.result(pg).feature("mslc3").set("colortable", "WaveLightClassic");
            model.result(pg).feature("mslc3").set("resolution", "normal");

            model.result(pg).feature("mslc4").label("Slc Sector Xm Ym");
            model.result(pg).feature("mslc4").set("titletype", "none");
            model.result(pg).feature("mslc4").set("multiplanexmethod", "coord");
            model.result(pg).feature("mslc4").set("xcoord", "-a/2*(1-maxdef)");
            model.result(pg).feature("mslc4").set("multiplaneymethod", "coord");
            model.result(pg).feature("mslc4").set("ycoord", 0);
            model.result(pg).feature("mslc4").set("multiplanezmethod", "coord");
            model.result(pg).feature("mslc4").set("zcoord", "th/2");
            model.result(pg).feature("mslc4").set("rangecoloractive", true);
            model.result(pg).feature("mslc4").set("rangecolormin", -1);
            model.result(pg).feature("mslc4").set("rangecolormax", 1);
            model.result(pg).feature("mslc4").set("colortable", "WaveLightClassic");
            model.result(pg).feature("mslc4").set("resolution", "normal");
            
            
            model.result(pg).feature("mslc5").label("Slc Sector Xp Ym");
            model.result(pg).feature("mslc5").set("titletype", "none");
            model.result(pg).feature("mslc5").set("multiplanexmethod", "coord");
            model.result(pg).feature("mslc5").set("xcoord", "a/2*(1-maxdef)");
            model.result(pg).feature("mslc5").set("multiplaneymethod", "coord");
            model.result(pg).feature("mslc5").set("ycoord", 0);
            model.result(pg).feature("mslc5").set("multiplanezmethod", "coord");
            model.result(pg).feature("mslc5").set("zcoord", "th/2");
            model.result(pg).feature("mslc5").set("rangecoloractive", true);
            model.result(pg).feature("mslc5").set("rangecolormin", -1);
            model.result(pg).feature("mslc5").set("rangecolormax", 1);
            model.result(pg).feature("mslc5").set("colortable", "WaveLightClassic");
            model.result(pg).feature("mslc5").set("resolution", "normal");
            
            model.result(pg).set("view", "view10");

            System.out.println("plotted" + pg);
            
            // E-field plots
            pg = "pg12";
            model.result().create(pg, "PlotGroup3D");
            model.result(pg).set("data", "dset4");
            model.result(pg).label("Multislice Ey");
            model.result(pg).set("looplevel", new int[]{2});
            model.result(pg).set("view", "view1");
            model.result(pg).set("titletype", "manual");
            model.result(pg).set("title", "Ey/max(Ey), max(Ey) = eval(compt.maxAll(ewfd.Ey)), max(normE) = eval(compt.maxAll(ewfd.normE))");
            model.result(pg).set("paramindicator", "Freq = eval(compt.ewfd.omega/2/pi/1E12) THz");
            model.result(pg).set("showlegends", false);

            model.result(pg).create("mslc2", "Multislice");
            model.result(pg).feature("mslc2").label("Slc Sector Orig");
            model.result(pg).feature("mslc2").set("expr", "ewfd.Ey/compt.maxAll(ewfd.Ey)");
            model.result(pg).feature("mslc2").set("data", "dset2");
            model.result(pg).feature("mslc2").set("looplevel", new int[]{2});
            model.result(pg).feature("mslc2")
                .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
            model.result(pg).feature("mslc2").set("titletype", "none");
            model.result(pg).feature("mslc2").set("multiplanexmethod", "coord");
            model.result(pg).feature("mslc2").set("xcoord", "a/2*(1-maxdef)");
            model.result(pg).feature("mslc2").set("multiplaneymethod", "coord");
            model.result(pg).feature("mslc2").set("ycoord", 0);
            model.result(pg).feature("mslc2").set("multiplanezmethod", "coord");
            model.result(pg).feature("mslc2").set("zcoord", "th/2");
            model.result(pg).feature("mslc2").set("rangecoloractive", true);
            model.result(pg).feature("mslc2").set("rangecolormin", -1);
            model.result(pg).feature("mslc2").set("rangecolormax", 1);
            model.result(pg).feature("mslc2").set("colortable", "WaveLightClassic");
            model.result(pg).feature("mslc2").set("resolution", "normal");

            model.result(pg).create("mslc1", "Multislice");
            model.result(pg).feature("mslc1").set("expr", "compt.geXpYpAll(ewfd.Ey)/compt.maxAll(ewfd.Ey)");
            model.result(pg).feature("mslc1").label("Slc Sector Xp Yp");
            model.result(pg).feature("mslc1").set("titletype", "none");
            model.result(pg).feature("mslc1").set("multiplanexmethod", "coord");
            model.result(pg).feature("mslc1").set("xcoord", "a/2*(1-maxdef)");
            model.result(pg).feature("mslc1").set("multiplaneymethod", "coord");
            model.result(pg).feature("mslc1").set("ycoord", 0);
            model.result(pg).feature("mslc1").set("multiplanezmethod", "coord");
            model.result(pg).feature("mslc1").set("zcoord", "th/2");
            model.result(pg).feature("mslc1").set("rangecoloractive", true);
            model.result(pg).feature("mslc1").set("rangecolormin", -1);
            model.result(pg).feature("mslc1").set("rangecolormax", 1);
            model.result(pg).feature("mslc1").set("colortable", "WaveLightClassic");
            model.result(pg).feature("mslc1").set("resolution", "normal");

            model.result(pg).create("mslc3", "Multislice");
            model.result(pg).feature("mslc3").set("expr", "-compt.geXmYpAll(ewfd.Ey)/compt.maxAll(ewfd.Ey)");
            model.result(pg).feature("mslc3").label("Slc Sector Xm Yp");
            model.result(pg).feature("mslc3").set("titletype", "none");
            model.result(pg).feature("mslc3").set("multiplanexmethod", "coord");
            model.result(pg).feature("mslc3").set("xcoord", "-a/2*(1-maxdef)");
            model.result(pg).feature("mslc3").set("multiplaneymethod", "coord");
            model.result(pg).feature("mslc3").set("ycoord", 0);
            model.result(pg).feature("mslc3").set("multiplanezmethod", "coord");
            model.result(pg).feature("mslc3").set("zcoord", "th/2");
            model.result(pg).feature("mslc3").set("rangecoloractive", true);
            model.result(pg).feature("mslc3").set("rangecolormin", -1);
            model.result(pg).feature("mslc3").set("rangecolormax", 1);
            model.result(pg).feature("mslc3").set("colortable", "WaveLightClassic");
            model.result(pg).feature("mslc3").set("resolution", "normal");

            model.result(pg).create("mslc4", "Multislice");
            model.result(pg).feature("mslc4").set("expr", "-compt.geXmYmAll(ewfd.Ey)/compt.maxAll(ewfd.Ey)");
            model.result(pg).feature("mslc4").label("Slc Sector Xm Ym");
            model.result(pg).feature("mslc4").set("titletype", "none");
            model.result(pg).feature("mslc4").set("multiplanexmethod", "coord");
            model.result(pg).feature("mslc4").set("xcoord", "-a/2*(1-maxdef)");
            model.result(pg).feature("mslc4").set("multiplaneymethod", "coord");
            model.result(pg).feature("mslc4").set("ycoord", 0);
            model.result(pg).feature("mslc4").set("multiplanezmethod", "coord");
            model.result(pg).feature("mslc4").set("zcoord", "th/2");
            model.result(pg).feature("mslc4").set("rangecoloractive", true);
            model.result(pg).feature("mslc4").set("rangecolormin", -1);
            model.result(pg).feature("mslc4").set("rangecolormax", 1);
            model.result(pg).feature("mslc4").set("colortable", "WaveLightClassic");
            model.result(pg).feature("mslc4").set("resolution", "normal");

            model.result(pg).create("mslc5", "Multislice");
            model.result(pg).feature("mslc5").set("expr", "compt.geXpYmAll(ewfd.Ey)/compt.maxAll(ewfd.Ey)");
            model.result(pg).feature("mslc5").label("Slc Sector Xp Ym");
            model.result(pg).feature("mslc5").set("titletype", "none");
            model.result(pg).feature("mslc5").set("multiplanexmethod", "coord");
            model.result(pg).feature("mslc5").set("xcoord", "a/2*(1-maxdef)");
            model.result(pg).feature("mslc5").set("multiplaneymethod", "coord");
            model.result(pg).feature("mslc5").set("ycoord", 0);
            model.result(pg).feature("mslc5").set("multiplanezmethod", "coord");
            model.result(pg).feature("mslc5").set("zcoord", "th/2");
            model.result(pg).feature("mslc5").set("rangecoloractive", true);
            model.result(pg).feature("mslc5").set("rangecolormin", -1);
            model.result(pg).feature("mslc5").set("rangecolormax", 1);
            model.result(pg).feature("mslc5").set("colortable", "WaveLightClassic");
            model.result(pg).feature("mslc5").set("resolution", "normal");

            System.out.println("plotted" + pg);

            // deform plot
            model.result().create("pg13", "PlotGroup3D");
            model.result("pg13").run();
            model.result("pg13").set("data", "mir2");
            model.result("pg13").set("looplevel", new int[]{16});
            model.result("pg13").create("vol1", "Volume");
            model.result("pg13").feature("vol1").set("expr", "solid.disp/compt.maxNB(solid.disp)");
            model.result("pg13").feature("vol1").create("def1", "Deform");
            model.result().create("pg13", "PlotGroup3D");
            
            model.result("pg13").feature("vol1").set("colortable", "Rainbow");
            model.result("pg13").feature("vol1").feature("def1").set("expr", new String[]{"u", "v", "w"});

            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam02Res6.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
    }
}
