/*
 * microstructured_optical_fiber.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Sep 2 2025, 00:36 by COMSOL 6.3.0.290. */
public class microstructured_optical_fiber {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\comsolexamples\\pml");

    model.component().create("comp1", true);

    model.component("comp1").geom().create("geom1", 2);

    model.component("comp1").mesh().create("mesh1");

    model.component("comp1").physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", "geom1");

    model.study().create("std1");
    model.study("std1").create("mode", "ModeAnalysis");
    model.study("std1").feature("mode").set("shiftactive", false);
    model.study("std1").feature("mode").set("conrad", "1");
    model.study("std1").feature("mode").set("conradynhm", "1");
    model.study("std1").feature("mode").set("linpsolnum", "auto");
    model.study("std1").feature("mode").set("outputmap", new String[]{});
    model.study("std1").feature("mode").set("ngenAUX", "1");
    model.study("std1").feature("mode").set("goalngenAUX", "1");
    model.study("std1").feature("mode").set("ngenAUX", "1");
    model.study("std1").feature("mode").set("goalngenAUX", "1");
    model.study("std1").feature("mode").setSolveFor("/physics/ewfd", true);

//    To import content from file, use:
//    model.param().loadFile("FILENAME");
    model.param().set("d", "5[um]", "Hole diameter");
    model.param().set("Delta", "6.75[um]", "Hole separation");
    model.param().set("rb", "10[um]", "Radius for calculation domain");
    model.param().set("nbg", "1.45", "Background refractive index");
    model.param().set("nair", "1", "Air refractive index");
    model.param().set("wl", "1.45[um]", "Wavelength");
    model.param().set("neffMax", "1.4454", "Maximum expected effective index,");
    model.param().set("neffMin", "1.429", "Minimum expected effective index,");
    model.param().set("wlr", "wl/sqrt(nbg^2-neffMax^2)", "Wavelength in the radial direction");

    model.component("comp1").geom("geom1").create("c1", "Circle");
    model.component("comp1").geom("geom1").feature("c1").set("r", "rb+wlr");
    model.component("comp1").geom("geom1").feature("c1").setIndex("layername", "Layer 1", 0);
    model.component("comp1").geom("geom1").feature("c1").setIndex("layer", "wlr", 0);
    model.component("comp1").geom("geom1").run("c1");
    model.component("comp1").geom("geom1").create("c2", "Circle");
    model.component("comp1").geom("geom1").feature("c2").set("r", "d/2");
    model.component("comp1").geom("geom1").feature("c2").set("pos", new String[]{"0", "-Delta"});
    model.component("comp1").geom("geom1").selection().create("csel1", "CumulativeSelection");
    model.component("comp1").geom("geom1").selection("csel1").label("Air Holes");
    model.component("comp1").geom("geom1").feature("c2").set("contributeto", "csel1");
    model.component("comp1").geom("geom1").run("c2");
    model.component("comp1").geom("geom1").create("rot1", "Rotate");
    model.component("comp1").geom("geom1").feature("rot1").selection("input").set("c2");
    model.component("comp1").geom("geom1").feature("rot1").set("rot", "range(0,60,300)");
    model.component("comp1").geom("geom1").feature("rot1").set("contributeto", "csel1");
    model.component("comp1").geom("geom1").runPre("fin");

    model.component("comp1").selection().create("adj1", "Adjacent");

    model.component("comp1").geom("geom1").run();

    model.component("comp1").selection("adj1").label("Air Hole Boundaries");
    model.component("comp1").selection("adj1").set("input", new String[]{"geom1_csel1_dom"});

    model.component("comp1").material().create("mat1", "Common");
    model.component("comp1").material("mat1").label("Silica");
    model.component("comp1").material("mat1").propertyGroup().create("RefractiveIndex", "Refractive_index");
    model.component("comp1").material("mat1").propertyGroup("RefractiveIndex").set("n", new String[]{"nbg"});
    model.component("comp1").material("mat1").propertyGroup("RefractiveIndex").set("ki", new String[]{"0"});
    model.component("comp1").material().create("mat2", "Common");
    model.component("comp1").material("mat2").label("Air");
    model.component("comp1").material("mat2").selection().named("geom1_csel1_dom");
    model.component("comp1").material("mat2").propertyGroup().create("RefractiveIndex", "Refractive_index");
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex").set("n", new String[]{"nair"});
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex").set("ki", new String[]{"0"});

    model.component("comp1").coordSystem().create("pml1", "PML");
    model.component("comp1").coordSystem("pml1").selection().set(1, 2, 3, 4);
    model.component("comp1").coordSystem("pml1").set("ScalingType", "Cylindrical");
    model.component("comp1").coordSystem("pml1").set("wavelengthSourceType", "userDefined");
    model.component("comp1").coordSystem("pml1").set("typicalWavelength", "wlr");

    model.study("std1").feature("mode").set("modeFreq", "c_const/wl");
    model.study("std1").feature("mode").set("eigmethod", "region");
    model.study("std1").feature("mode").set("appnreigs", 10);
    model.study("std1").feature("mode").set("eigsr", "neffMin");
    model.study("std1").feature("mode").set("eiglr", "neffMax");
    model.study("std1").feature("mode").set("eigsi", "-3e-5");

    model.component("comp1").mesh("mesh1").autoMeshSize(1);
    model.component("comp1").mesh("mesh1").run();

    model.sol().create("sol1");
    model.sol("sol1").study("std1");
    model.sol("sol1").create("st1", "StudyStep");
    model.sol("sol1").feature("st1").set("study", "std1");
    model.sol("sol1").feature("st1").set("studystep", "mode");
    model.sol("sol1").create("v1", "Variables");
    model.sol("sol1").feature("v1").set("control", "mode");
    model.sol("sol1").create("e1", "Eigenvalue");
    model.sol("sol1").feature("e1").set("neigs", 6);
    model.sol("sol1").feature("e1").set("shift", "1");
    model.sol("sol1").feature("e1").set("control", "mode");
    model.sol("sol1").feature("e1").feature("aDef").set("complexfun", true);
    model.sol("sol1").feature("e1").feature("aDef").set("cachepattern", false);
    model.sol("sol1").feature("e1").create("d1", "Direct");
    model.sol("sol1").feature("e1").feature("d1").set("linsolver", "mumps");
    model.sol("sol1").feature("e1").feature("d1").label("Suggested Direct Solver (ewfd)");
    model.sol("sol1").attach("std1");
    model.sol("sol1").runAll();

    model.result().create("pg1", "PlotGroup2D");
    model.result("pg1").label("Electric Field (ewfd)");
    model.result("pg1").set("frametype", "spatial");
    model.result("pg1").set("data", "dset1");
    model.result("pg1").setIndex("looplevel", 1, 0);
    model.result("pg1").set("defaultPlotID", "ElectromagneticWavesFrequencyDomain/phys1/pdef1/pcond2/pg1");
    model.result("pg1").feature().create("surf1", "Surface");
    model.result("pg1").feature("surf1").set("smooth", "internal");
    model.result("pg1").feature("surf1").set("data", "parent");
    model.result("pg1").run();
    model.result("pg1").set("showlegends", false);
    model.result("pg1").run();

    model.component("comp1").view("view1").set("showgrid", false);

    model.result().numerical().create("gev1", "EvalGlobal");
    model.result().numerical("gev1").set("expr", new String[]{"ewfd.neff"});
    model.result().numerical("gev1").set("descr", new String[]{"Effective mode index"});
    model.result().numerical("gev1").set("unit", new String[]{"1"});
    model.result().table().create("tbl1", "Table");
    model.result().table("tbl1").comments("Global Evaluation 1");
    model.result().numerical("gev1").set("table", "tbl1");
    model.result().numerical("gev1").setResult();

    model.component("comp1").physics("ewfd").selection().set(5, 6, 7, 8, 9, 10, 11);
    model.component("comp1").physics("ewfd").create("sctr1", "Scattering", 1);
    model.component("comp1").physics("ewfd").feature("sctr1").selection().all();
    model.component("comp1").physics("ewfd").feature("sctr1").set("WaveType", "CylindricalWave");
    model.component("comp1").physics("ewfd").feature("sctr1").set("UseReducedWaveNumber", true);

    model.sol("sol1").study("std1");
    model.sol("sol1").feature().remove("e1");
    model.sol("sol1").feature().remove("v1");
    model.sol("sol1").feature().remove("st1");
    model.sol("sol1").create("st1", "StudyStep");
    model.sol("sol1").feature("st1").set("study", "std1");
    model.sol("sol1").feature("st1").set("studystep", "mode");
    model.sol("sol1").create("v1", "Variables");
    model.sol("sol1").feature("v1").set("control", "mode");
    model.sol("sol1").create("e1", "Eigenvalue");
    model.sol("sol1").feature("e1").set("neigs", 6);
    model.sol("sol1").feature("e1").set("shift", "1");
    model.sol("sol1").feature("e1").set("eigref", "0.5*(neffMin-3.0E-5*i+neffMax)");
    model.sol("sol1").feature("e1").set("control", "mode");
    model.sol("sol1").feature("e1").feature("aDef").set("complexfun", true);
    model.sol("sol1").feature("e1").feature("aDef").set("cachepattern", false);
    model.sol("sol1").feature("e1").create("d1", "Direct");
    model.sol("sol1").feature("e1").feature("d1").set("linsolver", "mumps");
    model.sol("sol1").feature("e1").feature("d1").label("Suggested Direct Solver (ewfd)");
    model.sol("sol1").attach("std1");
    model.sol("sol1").runAll();

    model.result("pg1").run();
    model.result().numerical("gev1").set("table", "tbl1");
    model.result().numerical("gev1").appendResult();
    model.result("pg1").run();
    model.result("pg1").feature("surf1").set("expr", "sqrt(abs(ewfd.Ex)^2+abs(ewfd.Ey)^2)");
    model.result("pg1").feature().duplicate("surf2", "surf1");
    model.result("pg1").run();
    model.result("pg1").feature("surf2").set("expr", "10*abs(ewfd.Ez)");
    model.result("pg1").feature("surf2").set("inheritplot", "surf1");
    model.result("pg1").feature("surf2").create("trn1", "Translation");
    model.result("pg1").run();
    model.result("pg1").feature("surf2").feature("trn1").set("trans", new String[]{"0", "-2.1*rb"});
    model.result("pg1").feature("surf2").feature("trn1").set("applytodatasetedges", false);
    model.result("pg1").run();
    model.result("pg1").feature().duplicate("surf3", "surf1");
    model.result("pg1").feature().duplicate("surf4", "surf2");
    model.result("pg1").run();
    model.result("pg1").feature("surf3").set("expr", "sqrt(abs(ewfd.Hx)^2+abs(ewfd.Hy)^2)");
    model.result("pg1").feature("surf3").create("trn1", "Translation");
    model.result("pg1").run();
    model.result("pg1").feature("surf3").feature("trn1").set("trans", new String[]{"2.1*rb", "0"});
    model.result("pg1").feature("surf3").feature("trn1").set("applytodatasetedges", false);
    model.result("pg1").run();
    model.result("pg1").feature("surf4").set("expr", "10*abs(ewfd.Hz)");
    model.result("pg1").feature("surf4").set("inheritplot", "surf3");
    model.result("pg1").run();
    model.result("pg1").feature("surf4").feature("trn1").set("trans", new String[]{"2.1*rb", "-2.1*rb"});
    model.result("pg1").run();
    model.result("pg1").set("titletype", "manual");
    model.result("pg1").set("title", "Tangential and longitudinal electric and magnetic fields");
    model.result("pg1").create("arws1", "ArrowSurface");
    model.result("pg1").feature("arws1").set("color", "white");
    model.result("pg1").feature("arws1").create("trn1", "Translation");
    model.result("pg1").run();
    model.result("pg1").feature("arws1").feature("trn1").set("trans", new String[]{"2.1*rb", "0"});
    model.result("pg1").feature("arws1").feature("trn1").set("applytodatasetedges", false);
    model.result("pg1").run();
    model.result("pg1").feature().duplicate("arws2", "arws1");
    model.result("pg1").run();
    model.result("pg1").feature("arws2").set("expr", new String[]{"ewfd.Ex", "ewfd.Ey"});
    model.result("pg1").feature("arws2").set("descr", "Electric field");
    model.result("pg1").run();
    model.result("pg1").feature("arws2").feature().remove("trn1");
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").set("phasetype", "manual");
    model.result("pg1").set("phase", 45);
    model.result("pg1").set("edges", false);
    model.result("pg1").create("line1", "Line");
    model.result("pg1").feature("line1").set("coloring", "uniform");
    model.result("pg1").feature("line1").set("color", "black");
    model.result("pg1").feature("line1").create("sel1", "Selection");
    model.result("pg1").feature("line1").feature("sel1").selection().named("adj1");
    model.result("pg1").run();
    model.result("pg1").feature().duplicate("line2", "line1");
    model.result("pg1").run();
    model.result("pg1").feature("line2").create("trn1", "Translation");
    model.result("pg1").run();
    model.result("pg1").feature("line2").feature("trn1").set("trans", new String[]{"2.1*rb", "0"});
    model.result("pg1").run();
    model.result("pg1").feature().duplicate("line3", "line1");
    model.result("pg1").feature().duplicate("line4", "line2");
    model.result("pg1").run();
    model.result("pg1").feature("line3").create("trn1", "Translation");
    model.result("pg1").run();
    model.result("pg1").feature("line3").feature("trn1").set("trans", new String[]{"0", "-2.1*rb"});
    model.result("pg1").run();
    model.result("pg1").feature("line4").feature("trn1").set("trans", new String[]{"2.1*rb", "-2.1*rb"});
    model.result("pg1").run();
    model.result("pg1").create("ann1", "Annotation");
    model.result("pg1").feature("ann1").set("text", "Electric fields");
    model.result("pg1").feature("ann1").set("posyexpr", "1.2*rb");
    model.result("pg1").feature("ann1").set("showpoint", false);
    model.result("pg1").feature("ann1").set("anchorpoint", "center");
    model.result("pg1").feature().duplicate("ann2", "ann1");
    model.result("pg1").run();
    model.result("pg1").feature("ann2").set("text", "Magnetic fields");
    model.result("pg1").feature("ann2").set("posxexpr", "2.1*rb");
    model.result("pg1").run();
    model.result("pg1").feature().duplicate("ann3", "ann1");
    model.result("pg1").run();
    model.result("pg1").feature("ann3").set("text", "Tangential");
    model.result("pg1").feature("ann3").set("posxexpr", "-1.1*rb");
    model.result("pg1").feature("ann3").set("posyexpr", 0);
    model.result("pg1").feature("ann3").set("anchorpoint", "middleright");
    model.result("pg1").feature().duplicate("ann4", "ann3");
    model.result("pg1").run();
    model.result("pg1").feature("ann4").set("text", "Longitudinal");
    model.result("pg1").feature("ann4").set("posyexpr", "-2.1*rb");
    model.result("pg1").run();
    model.result("pg1").set("paramindicator", "Effective mode index=eval(ewfd.neff)");
    model.result("pg1").stepLast(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();

    model.title("Leaky Modes in a Microstructured Optical Fiber");

    model
         .description("This model use a mode analysis study to find the complex effective indices of a microstructured optical fiber (MOF), consisting of air holes in a silica host. As the effective index is smaller than the refractive index of the silica background material, the modes are leaky.\n\nThe model demonstrates both the use of a perfectly matched layer (PML) and the use of the Scattering boundary condition to truncate the simulation domain.\n\nThe real and imaginary parts of the effective index compare well to values from a published paper.");

    model.label("microstructured_optical_fiber.mph");

    model.result("pg1").run();

    return model;
  }

  public static void main(String[] args) {
    run();
  }

}
