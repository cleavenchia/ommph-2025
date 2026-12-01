/*
 * testband1amph.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Feb 5 2025, 15:21 by COMSOL 6.3.0.290. */
public class testband1amph {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\testcomsoljava");

    model.label("model");

    model.param().set("comptName", "compt", "Component name");
    model.param().set("geomName", "geom", "Geometry name");
    model.param().set("n_dims", 3, "No. of geometry dimensions");
    model.param().set("a", "5.58E-7", "Lattice constant");
    model.param().set("w", "7.63E-7", "Width");
    model.param().set("th", "3.44E-7", "Thickness");
    model.param().set("hx", "1.9E-7", "Hole x-diameter");
    model.param().set("hy", "5.91E-7", "Hole y-diameter");
    model.param().set("stol", "1E-8", "Tolerance for selections");
    model.param().set("xsect", "rect", "Cross-section geometry");
    model.param().set("ysym", 1, "Specify y-symmetry");
    model.param().set("zsym", 1, "Specify z-symmetry");
    model.param().set("rho_d", "3500", "Material density [kg m^-3]");
    model.param().set("D11", "1.1785E12", "Elasticity tensor, Voigt, 11-component [Pa]");
    model.param().set("D12", "2.25E10", "Elasticity tensor, Voigt, 12-component [Pa]");
    model.param().set("D13", "1.25E11", "Elasticity tensor, Voigt, 13-component [Pa]");
    model.param().set("D33", "1.076E12", "Elasticity tensor, Voigt, 33-component [Pa]");
    model.param().set("D44", "5.78E11", "Elasticity tensor, Voigt, 44-component [Pa]");
    model.param().set("D66", "4.755E11", "Elasticity tensor, Voigt, 66-component [Pa]");
    model.param().set("n_kpts", "10", "No. of k-points for band calc");
    model.param().set("shift", "0", "Freq shift [Hz]");
    model.param().set("neigs", "9", "No. of eigenmodes to solve for");
    model.param().set("kx", "0", "Floquet wavevector");

    model.component().create("compt", true);

    model.component("compt").label("compt");

    model.component("compt").geom().create("geom", 3);
    model.component("compt").geom("geom").create("ucwp", "WorkPlane");
    model.component("compt").geom("geom").feature("ucwp").set("quickz", "-th/2");
    model.component("compt").geom("geom").feature("ucwp").geom().create("rect", "Rectangle");
    model.component("compt").geom("geom").feature("ucwp").geom().feature("rect").set("pos", new int[]{0, 0});
    model.component("compt").geom("geom").feature("ucwp").geom().feature("rect")
         .set("size", new String[]{"a", "w/2"});
    model.component("compt").geom("geom").feature("ucwp").geom().create("h0", "Ellipse");
    model.component("compt").geom("geom").feature("ucwp").geom().feature("h0").set("pos", new String[]{"0*a", "0"});
    model.component("compt").geom("geom").feature("ucwp").geom().feature("h0")
         .set("semiaxes", new String[]{"hx/2", "hy/2"});
    model.component("compt").geom("geom").feature("ucwp").geom().create("h1", "Ellipse");
    model.component("compt").geom("geom").feature("ucwp").geom().feature("h1").set("pos", new String[]{"1*a", "0"});
    model.component("compt").geom("geom").feature("ucwp").geom().feature("h1")
         .set("semiaxes", new String[]{"hx/2", "hy/2"});
    model.component("compt").geom("geom").feature("ucwp").geom().create("ucwpComp", "Compose");
    model.component("compt").geom("geom").feature("ucwp").geom().feature("ucwpComp")
         .set("formula", "rect - h0 - h1");
    model.component("compt").geom("geom").feature("ucwp").geom().feature("ucwpComp").selection("input")
         .set("rect", "h0", "h1");
    model.component("compt").geom("geom").create("ucwpExt", "Extrude");
    model.component("compt").geom("geom").feature("ucwpExt").set("distance", "th");
    model.component("compt").geom("geom").feature("ucwpExt").selection("input").set("ucwp");
    model.component("compt").geom("geom").run("ucwpExt");
    model.component("compt").geom("geom").create("symzwp", "WorkPlane");
    model.component("compt").geom("geom").feature("symzwp").set("quickz", "-th/2");
    model.component("compt").geom("geom").feature("symzwp").geom().create("symzrect", "Rectangle");
    model.component("compt").geom("geom").feature("symzwp").geom().feature("symzrect")
         .set("pos", new String[]{"0", "0"});
    model.component("compt").geom("geom").feature("symzwp").geom().feature("symzrect")
         .set("size", new String[]{"a", "w/2"});
    model.component("compt").geom("geom").create("symzwpExt", "Extrude");
    model.component("compt").geom("geom").feature("symzwpExt").set("distance", "th/2");
    model.component("compt").geom("geom").feature("symzwpExt").selection("input").set("symzwp");
    model.component("compt").geom("geom").create("symzComp", "Compose");
    model.component("compt").geom("geom").feature("symzComp").set("formula", "ucwpExt - symzwpExt");
    model.component("compt").geom("geom").run("fin");

    model.component("compt").selection().create("sel_zsym", "Box");
    model.component("compt").selection("sel_zsym").label("Z-symmetry plane");
    model.component("compt").selection("sel_zsym").set("entitydim", 2);
    model.component("compt").selection("sel_zsym").set("xmin", "-stol");
    model.component("compt").selection("sel_zsym").set("xmax", "a+stol");
    model.component("compt").selection("sel_zsym").set("ymin", "-stol");
    model.component("compt").selection("sel_zsym").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_zsym").set("zmin", "-stol");
    model.component("compt").selection("sel_zsym").set("zmax", "stol");
    model.component("compt").selection("sel_zsym").set("condition", "allvertices");
    model.component("compt").selection().create("sel_xsym", "Box");
    model.component("compt").selection("sel_xsym").label("X-symmetry plane");
    model.component("compt").selection("sel_xsym").set("entitydim", 2);
    model.component("compt").selection("sel_xsym").set("xmin", "-stol");
    model.component("compt").selection("sel_xsym").set("xmax", "stol");
    model.component("compt").selection("sel_xsym").set("ymin", "-stol");
    model.component("compt").selection("sel_xsym").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_xsym").set("zmin", "-stol");
    model.component("compt").selection("sel_xsym").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_xsym").set("condition", "allvertices");
    model.component("compt").selection().create("sel_xend", "Box");
    model.component("compt").selection("sel_xend").label("X-end plane");
    model.component("compt").selection("sel_xend").set("entitydim", 2);
    model.component("compt").selection("sel_xend").set("xmin", "a-stol");
    model.component("compt").selection("sel_xend").set("xmax", "a+stol");
    model.component("compt").selection("sel_xend").set("ymin", "-stol");
    model.component("compt").selection("sel_xend").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_xend").set("zmin", "-stol");
    model.component("compt").selection("sel_xend").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_xend").set("condition", "allvertices");
    model.component("compt").selection().create("sel_ysym", "Box");
    model.component("compt").selection("sel_ysym").label("Y-symmetry plane");
    model.component("compt").selection("sel_ysym").set("entitydim", 2);
    model.component("compt").selection("sel_ysym").set("xmin", "-stol");
    model.component("compt").selection("sel_ysym").set("xmax", "a+stol");
    model.component("compt").selection("sel_ysym").set("ymin", "-stol");
    model.component("compt").selection("sel_ysym").set("ymax", "stol");
    model.component("compt").selection("sel_ysym").set("zmin", "-stol");
    model.component("compt").selection("sel_ysym").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_ysym").set("condition", "allvertices");
    model.component("compt").selection().create("sel_pbc", "Union");
    model.component("compt").selection("sel_pbc").label("Periodicity planes");
    model.component("compt").selection("sel_pbc").set("entitydim", 2);
    model.component("compt").selection("sel_pbc").set("input", new String[]{"sel_xend", "sel_xsym"});
    model.component("compt").selection().create("sel_sym", "Union");
    model.component("compt").selection("sel_sym").label("Symmetry planes");
    model.component("compt").selection("sel_sym").set("entitydim", 2);
    model.component("compt").selection("sel_sym").set("input", new String[]{"sel_ysym", "sel_zsym"});
    model.component("compt").selection().create("sel_dom", "Explicit");
    model.component("compt").selection("sel_dom").label("All domains");
    model.component("compt").selection("sel_dom").all();
    model.component("compt").selection().create("sel_bnd", "Adjacent");
    model.component("compt").selection("sel_bnd").label("All boundaries");
    model.component("compt").selection("sel_bnd").set("input", new String[]{"sel_dom"});

    model.component("compt").material().create("diamond", "Common");
    model.component("compt").material("diamond").label("diamond");
    model.component("compt").material("diamond").propertyGroup("def").set("density", "rho_d");
    model.component("compt").material("diamond").propertyGroup()
         .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("DVo", new String[]{"D11", "D12", "D13", "0", "0", "0", "D12", "D11", "D13", "0", 
         "0", "0", "D13", "D13", "D33", "0", "0", "0", "0", "0", 
         "0", "D44", "0", "0", "0", "0", "0", "0", "D44", "0", 
         "0", "0", "0", "0", "0", "D66"});
    model.component("compt").material("diamond").selection().named("sel_dom");

    model.component("compt").physics().create("smech", "SolidMechanics", "geom");
    model.component("compt").physics("smech").feature("lemm1").set("SolidModel", "Anisotropic");
    model.component("compt").physics("smech").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
    model.component("compt").physics("smech").feature("lemm1").set("DVo_mat", "from_mat");
    model.component("compt").physics("smech").feature("lemm1").set("rho_mat", "from_mat");
    model.component("compt").physics("smech").selection().named("sel_dom");
    model.component("compt").physics("smech").create("perBCs", "PeriodicCondition", 2);
    model.component("compt").physics("smech").feature("perBCs").label("Periodic BC");
    model.component("compt").physics("smech").feature("perBCs").set("PeriodicType", "Floquet");
    model.component("compt").physics("smech").feature("perBCs").set("kFloquet", new String[]{"kx", "0", "0"});
    model.component("compt").physics("smech").feature("perBCs").selection().named("sel_pbc");
    model.component("compt").physics("smech").create("symBCs", "SymmetrySolid", 2);
    model.component("compt").physics("smech").feature("symBCs").label("Symmetric BC");
    model.component("compt").physics("smech").feature("symBCs").selection().named("sel_sym");
    model.component("compt").physics("smech").create("asymBCs", "Antisymmetry", 2);
    model.component("compt").physics("smech").feature("asymBCs").label("Anti-symmetric BC");

    model.component("compt").mesh().create("mesh");
    model.component("compt").mesh("mesh").automatic(true);
    model.component("compt").mesh("mesh").autoMeshSize(5);
    model.component("compt").mesh("mesh").run();

    model.study().create("study");
    model.study("study").create("std_param", "Parametric");
    model.study("study").feature("std_param").set("pname", "kx");
    model.study("study").feature("std_param")
         .set("plistarr", "0.0, 563009.436127203, 1126018.872254406, 1689028.3083816092, 2252037.744508812, 2815047.1806360153, 3378056.6167632183, 3941066.0528904214, 4504075.489017624, 5067084.925144828");
    model.study("study").feature("std_param").set("punit", "");
    model.study("study").create("std_eigv", "Eigenfrequency");
    model.study("study").feature("std_eigv").set("neigsactive", true);
    model.study("study").feature("std_eigv").set("neigs", "neigs");
    model.study("study").feature("std_eigv").set("shiftactive", true);
    model.study("study").feature("std_eigv").set("shift", "0-1i*2*pi*shift");

    model.sol().create("solv");
    model.sol("solv").study("study");
    model.sol("solv").attach("study");
    model.sol("solv").create("solv_stdstep", "StudyStep");
    model.sol("solv").feature("solv_stdstep").set("study", "study");
    model.sol("solv").feature("solv_stdstep").set("studystep", "std_eigv");
    model.sol("solv").create("solv_vars", "Variables");
    model.sol("solv").feature("solv_vars").set("control", "std_eigv");
    model.sol("solv").create("solv_eigv", "Eigenvalue");
    model.sol("solv").feature("solv_eigv").set("transform", "eigenfrequency");
    model.sol("solv").feature("solv_eigv").set("control", "std_eigv");
    model.sol("solv").feature("solv_eigv").set("eigref", "0");
    model.sol("solv").feature("solv_eigv").feature("dDef").set("linsolver", "spooles");
    model.sol("solv").feature("solv_eigv").feature("aDef").set("complexfun", "off");
    model.sol().create("psolv");
    model.sol("psolv").study("study");

    model.batch().create("pbatch", "Parametric");
    model.batch("pbatch").create("pbatch_solseq", "Solutionseq");
    model.batch("pbatch").study("study");
    model.batch("pbatch").attach("study");
    model.batch("pbatch").set("pname", "kx");
    model.batch("pbatch")
         .set("plistarr", "0.0, 563009.436127203, 1126018.872254406, 1689028.3083816092, 2252037.744508812, 2815047.1806360153, 3378056.6167632183, 3941066.0528904214, 4504075.489017624, 5067084.925144828");
    model.batch("pbatch").set("punit", "");
    model.batch("pbatch").set("err", true);
    model.batch("pbatch").set("control", "std_param");
    model.batch("pbatch").feature("pbatch_solseq").set("psol", "psolv");
    model.batch("pbatch").feature("pbatch_solseq")
         .set("param", new String[]{"\"k\", \"0.0\"", "\"k\", \"563009.436127203\"", "\"k\", \"1126018.872254406\"", "\"k\", \"1689028.3083816092\"", "\"k\", \"2252037.744508812\"", "\"k\", \"2815047.1806360153\"", "\"k\", \"3378056.6167632183\"", "\"k\", \"3941066.0528904214\"", "\"k\", \"4504075.489017624\"", "\"k\", \"5067084.925144828\""});
    model.batch("pbatch").feature("pbatch_solseq").set("seq", "solv");

    model.sol("solv").runAll();

    model.batch("pbatch").run();

    model.label("testband.mph");

    model.result().dataset("dset1").tag("dset");
    model.result().dataset("dset").set("solution", "solv");
    model.result().dataset("dset2").tag("pdset");
    model.result().dataset("pdset").set("solution", "psolv");
    model.result().dataset().create("pdset_sec", "Sector3D");
    model.result().dataset("pdset_sec").label("M Sol Full Beam XY");
    model.result().dataset("pdset_sec").set("data", "pdset");
    model.result().dataset("pdset_sec").set("method", "twopoint");
    model.result().dataset("pdset_sec").setIndex("genpoints", "0", 0, 0);
    model.result().dataset("pdset_sec").setIndex("genpoints", "0", 0, 1);
    model.result().dataset("pdset_sec").setIndex("genpoints", "0", 0, 2);
    model.result().dataset("pdset_sec").setIndex("genpoints", "0", 1, 0);
    model.result().dataset("pdset_sec").setIndex("genpoints", "0", 1, 1);
    model.result().dataset("pdset_sec").setIndex("genpoints", "1", 1, 2);
    model.result().dataset("pdset_sec").set("sectors", 2);
    model.result().dataset("pdset_sec").set("trans", "rotrefl");
    model.result().dataset("pdset_sec").set("reflaxis", new String[]{"1", "0", "0"});
    model.result().dataset().create("pdset_secZ", "Sector3D");
    model.result().dataset("pdset_secZ").label("M Sol Full Beam XYZ");
    model.result().dataset("pdset_secZ").set("data", "pdset_sec");
    model.result().dataset("pdset_secZ").set("method", "twopoint");
    model.result().dataset("pdset_secZ").setIndex("genpoints", "0", 0, 0);
    model.result().dataset("pdset_secZ").setIndex("genpoints", "0", 0, 1);
    model.result().dataset("pdset_secZ").setIndex("genpoints", "0", 0, 2);
    model.result().dataset("pdset_secZ").setIndex("genpoints", "1", 1, 0);
    model.result().dataset("pdset_secZ").setIndex("genpoints", "0", 1, 1);
    model.result().dataset("pdset_secZ").setIndex("genpoints", "0", 1, 2);
    model.result().dataset("pdset_secZ").set("sectors", 2);
    model.result().dataset("pdset_secZ").set("trans", "rotrefl");
    model.result().dataset("pdset_secZ").set("reflaxis", new String[]{"0", "1", "0"});
    model.result().create("dispplot", "PlotGroup3D");
    model.result("dispplot").set("data", "pdset_secZ");
    model.result("dispplot").set("solrepresentation", "solutioninfo");
    model.result("dispplot").set("titletype", "none");
    model.result("dispplot").create("dispplot_vol", "Volume");
    model.result("dispplot").feature("dispplot_vol").set("rangedataactive", "on");
    model.result("dispplot").feature("dispplot_vol").set("rangecoloractive", "on");
    model.result("dispplot").feature("dispplot_vol").set("data", "parent");
    model.result("dispplot").feature("dispplot_vol").create("dispplot_def", "Deform");
    model.result("dispplot").run();
    model.result().create("strplot", "PlotGroup3D");
    model.result("strplot").set("data", "pdset_secZ");
    model.result("strplot").set("solrepresentation", "solutioninfo");
    model.result("strplot").set("titletype", "none");
    model.result("strplot").create("strplot_slc", "Slice");
    model.result("strplot").feature("strplot_slc").set("planetype", "quick");
    model.result("strplot").feature("strplot_slc").set("quickxmethod", "coord");
    model.result("strplot").feature("strplot_slc").set("quickx", "a/2");
    model.result("strplot").feature("strplot_slc").set("rangedataactive", "on");
    model.result("strplot").feature("strplot_slc").set("rangecoloractive", "on");
    model.result("strplot").feature("strplot_slc").set("data", "parent");
    model.result("strplot").run();
    model.result().numerical().create("maxVol", "MaxVolume");
    model.result().numerical("maxVol").set("data", "pdset");
    model.result().numerical("maxVol").selection().all();

    model.label("testband1.mph");

    model.result().numerical().create("gev1", "EvalGlobal");
    model.result().numerical().create("max1", "MaxVolume");
    model.result().numerical("max1").set("data", "pdset");
    model.result().numerical("max1").setIndex("looplevelinput", "manualindices", 1);
    model.result().numerical("max1").setIndex("looplevelindices", 1, 1);
    model.result().numerical("max1").setIndex("looplevelinput", "manualindices", 0);
    model.result().numerical("max1").setIndex("looplevelindices", 3, 0);
    model.result().numerical("max1").set("tablecols", "inner");
    model.result().numerical("max1").selection().named("sel_dom");
    model.result().numerical("max1").setIndex("expr", "solid.disp", 0);
    model.result().numerical("max1").set("points", "lagrange");
    model.result().table().create("tbl1", "Table");
    model.result().table("tbl1").comments("Volume Maximum 1");
    model.result().numerical("max1").set("table", "tbl1");
    model.result().numerical("max1").setResult();
    model.result().numerical("max1").computeResult();
    model.result("dispplot").run();
    model.result("dispplot").set("looplevel", new int[]{3, 1});
    model.result("dispplot").run();
    model.result("strplot").run();
    model.result("dispplot").run();
    model.result("dispplot").run();
    model.result("dispplot").run();
    model.result("dispplot").feature("dispplot_vol").set("rangecoloractive", false);
    model.result("dispplot").feature("dispplot_vol").set("rangedataactive", false);
    model.result("dispplot").run();

    model.label("testband1a.mph");

    model.result("dispplot").run();
    model.result("dispplot").run();
    model.result().numerical().create("max2", "MaxSurface");
    model.result().numerical().remove("max2");
    model.result().dataset().create("max1", "Maximum");
    model.result().dataset("max1").set("data", "pdset");
    model.result().dataset().remove("max1");
    model.result().dataset().create("cpl1", "CutPlane");
    model.result().dataset("cpl1").set("quickx", "a/2");
    model.result().dataset("cpl1").set("data", "pdset_secZ");
    model.result("strplot").run();
    model.result("strplot").run();
    model.result().dataset().remove("cpl1");
    model.result().dataset().create("cpl1", "CutPlane");
    model.result().dataset("cpl1").set("data", "pdset_secZ");
    model.result().dataset("cpl1").set("planetype", "quick");
    model.result().dataset("cpl1").set("quickplane", "yz");
    model.result().dataset("cpl1").set("quickx", "a/2");
    model.result("strplot").run();
    model.result("strplot").set("data", "cpl1");
    model.result("strplot").set("looplevel", new int[]{3, 1});
    model.result("strplot").run();
    model.result("strplot").feature("strplot_slc").set("expr", "solid.eXX+solid.eYY+solid.eZZ");
    model.result("strplot").run();
    model.result("strplot").run();
    model.result("strplot").feature("strplot_slc").set("rangecoloractive", false);
    model.result("strplot").feature("strplot_slc").set("rangedataactive", false);
    model.result("strplot").run();
    model.result("dispplot").run();
    model.result("strplot").run();
    model.result("strplot").set("data", "pdset_secZ");
    model.result("strplot").run();
    model.result("strplot").run();
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLightClassic");
    model.result().numerical().create("max2", "MaxSurface");
    model.result().numerical().remove("max2");
    model.result().numerical().create("gev2", "EvalGlobal");
    model.result().numerical().remove("gev2");
    model.result().dataset().create("max1", "Maximum");
    model.result().dataset("max1").set("data", "cpl1");
    model.result().numerical().create("gev2", "EvalGlobal");
    model.result().numerical("gev2").set("data", "max1");
    model.result().numerical("gev2").setIndex("looplevelinput", "first", 1);
    model.result().numerical("gev2").setIndex("looplevelinput", "all", 1);
    model.result().numerical("gev2").setIndex("looplevelinput", "first", 0);
    model.result().numerical("gev2").setIndex("looplevelinput", "all", 0);
    model.result().numerical("gev2").set("tablecols", "inner");
    model.result().numerical("gev2").setIndex("expr", "solid.eXX+solid.eYY+solid.eZZ", 0);
    model.result().table().create("tbl2", "Table");
    model.result().table("tbl2").comments("Global Evaluation 2");
    model.result().numerical("gev2").set("table", "tbl2");
    model.result().numerical("gev2").setResult();
    model.result().numerical("gev2").setIndex("expr", "abs(solid.eXX+solid.eYY+solid.eZZ)", 0);
    model.result().table().remove("tbl2");
    model.result().table().create("tbl2", "Table");
    model.result().table("tbl2").comments("Global Evaluation 2");
    model.result().numerical("gev2").set("table", "tbl2");
    model.result().numerical("gev2").setResult();
    model.result("strplot").run();

    model.variable().create("var1");

    model.result("strplot").run();
    model.result("strplot").run();
    model.result("strplot").feature("strplot_slc").set("rangecoloractive", true);
    model.result("strplot").run();
    model.result("strplot").run();
    model.result("strplot").feature("strplot_slc").set("rangecolormin", "-7.21e6");
    model.result("strplot").feature("strplot_slc").set("rangecolormax", "7.21e6");
    model.result("strplot").feature("strplot_slc").set("rangedataactive", true);
    model.result("strplot").feature("strplot_slc").set("rangedatamin", "-7.21e6");
    model.result("strplot").feature("strplot_slc").set("rangedatamax", "7.21e6");

    return model;
  }

  public static void main(String[] args) {
    run();
  }

}
