/*
 * Bands_eveny_evenz_exp.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Jan 18 2025, 13:17 by COMSOL 6.3.0.290. */
public class Bands_eveny_evenz_exp {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\ommphpy\\old_models");

    model.param().set("kx", "0");

    model.component().create("ucell");

    model.component("ucell").label("Unit cell FEM simulation");

    model.component("ucell").geom().create("ucell", 3);
    model.component("ucell").geom("ucell").label("Unit Cell");
    model.component("ucell").geom("ucell").feature().create("ucellWP", "WorkPlane");
    model.component("ucell").geom("ucell").feature("ucellWP").set("planetype", "quick");
    model.component("ucell").geom("ucell").feature("ucellWP").set("quickplane", "xy");
    model.component("ucell").geom("ucell").feature("ucellWP").set("quickz", -1.72E-7);
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature().create("ucellplane", "Rectangle");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane").set("type", "solid");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane").set("base", "corner");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane")
         .set("pos", new double[]{0, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane")
         .set("size", new double[]{5.58E-7, 3.815E-7});
    model.component("ucell").geom("ucell").run("ucellWP");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature().create("hole_1", "Ellipse");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_1")
         .set("pos", new double[]{0, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_1")
         .set("semiaxes", new double[]{9.5E-8, 2.955E-7});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature().create("hole_2", "Ellipse");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_2")
         .set("pos", new double[]{5.58E-7, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_2")
         .set("semiaxes", new double[]{9.5E-8, 2.955E-7});
    model.component("ucell").geom("ucell").run("ucellWP");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature().create("ucellComp", "Compose");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellComp").selection("input")
         .set(new String[]{"ucellplane", "hole_1", "hole_2"});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellComp")
         .set("formula", "ucellplane - hole_1 - hole_2");
    model.component("ucell").geom("ucell").run("ucellWP");
    model.component("ucell").geom("ucell").feature().create("ucellHoles", "Extrude");
    model.component("ucell").geom("ucell").feature("ucellHoles").set("distance", 3.44E-7);
    model.component("ucell").geom("ucell").run("ucellHoles");
    model.component("ucell").geom("ucell").run();
    model.component("ucell").geom("ucell").feature().create("symZWP", "WorkPlane");
    model.component("ucell").geom("ucell").feature("symZWP").set("planetype", "quick");
    model.component("ucell").geom("ucell").feature("symZWP").set("quickplane", "xy");
    model.component("ucell").geom("ucell").feature("symZWP").set("quickz", -1.72E-7);
    model.component("ucell").geom("ucell").feature("symZWP").geom().feature().create("symZPlane", "Rectangle");
    model.component("ucell").geom("ucell").feature("symZWP").geom().feature("symZPlane").set("type", "solid");
    model.component("ucell").geom("ucell").feature("symZWP").geom().feature("symZPlane").set("base", "corner");
    model.component("ucell").geom("ucell").feature("symZWP").geom().feature("symZPlane")
         .set("pos", new double[]{0, 0});
    model.component("ucell").geom("ucell").feature("symZWP").geom().feature("symZPlane")
         .set("size", new double[]{5.58E-7, 3.815E-7});
    model.component("ucell").geom("ucell").run("symZWP");
    model.component("ucell").geom("ucell").feature().create("symZPlaneExt", "Extrude");
    model.component("ucell").geom("ucell").feature("symZPlaneExt").set("distance", 1.72E-7);
    model.component("ucell").geom("ucell").feature().create("symZComp", "Compose");
    model.component("ucell").geom("ucell").feature("symZComp").selection("input").set(new String[]{"symZPlaneExt"});
    model.component("ucell").geom("ucell").feature("symZComp").set("formula", "ucellHoles - symZPlaneExt");
    model.component("ucell").geom("ucell").run();
    model.component("ucell").geom("ucell").create("ZsymSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("ZsymSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("ZsymSel").set("xmax", 5.68E-7);
    model.component("ucell").geom("ucell").feature("ZsymSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("ZsymSel").set("ymax", 3.9150000000000003E-7);
    model.component("ucell").geom("ucell").feature("ZsymSel").set("zmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("ZsymSel").set("zmax", 1.0E-8);
    model.component("ucell").geom("ucell").feature("ZsymSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("ZsymSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").run("ZsymSel");
    model.component("ucell").geom("ucell").create("XsymSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("XsymSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XsymSel").set("xmax", 1.0E-8);
    model.component("ucell").geom("ucell").feature("XsymSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XsymSel").set("ymax", 3.9150000000000003E-7);
    model.component("ucell").geom("ucell").feature("XsymSel").set("zmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XsymSel").set("zmax", 1.8200000000000002E-7);
    model.component("ucell").geom("ucell").feature("XsymSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("XsymSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").run("XsymSel");
    model.component("ucell").geom("ucell").create("XendSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("XendSel").set("xmin", 5.48E-7);
    model.component("ucell").geom("ucell").feature("XendSel").set("xmax", 5.68E-7);
    model.component("ucell").geom("ucell").feature("XendSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XendSel").set("ymax", 3.9150000000000003E-7);
    model.component("ucell").geom("ucell").feature("XendSel").set("zmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XendSel").set("zmax", 1.8200000000000002E-7);
    model.component("ucell").geom("ucell").feature("XendSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("XendSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").run("XendSel");
    model.component("ucell").geom("ucell").create("YsymSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("YsymSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("YsymSel").set("xmax", 5.68E-7);
    model.component("ucell").geom("ucell").feature("YsymSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("YsymSel").set("ymax", 1.0E-8);
    model.component("ucell").geom("ucell").feature("YsymSel").set("zmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("YsymSel").set("zmax", 1.8200000000000002E-7);
    model.component("ucell").geom("ucell").feature("YsymSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("YsymSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").run("YsymSel");
    model.component("ucell").geom("ucell").run();

    model.component("ucell").material().create("diamond");
    model.component("ucell").material("diamond").label("diamond");
    model.component("ucell").material("diamond").propertyGroup("def").set("density", 3500);
    model.component("ucell").material("diamond").propertyGroup()
         .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
    model.component("ucell").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("DVo", new double[]{1.1785E12, 2.25E10, 1.1785E12, 1.25E11, 1.25E11, 1.076E12, 0, 0, 0, 5.78E11, 0, 0, 0, 0, 5.78E11, 0, 0, 0, 0, 0, 4.755E11});
    model.component("ucell").material("diamond").selection().geom("ucell", 3);
    model.component("ucell").material("diamond").selection().set(new int[]{1});

    model.component("ucell").physics().create("smech", "SolidMechanics", "ucell");
    model.component("ucell").physics("smech").feature("lemm1").set("SolidModel", "Anisotropic");
    model.component("ucell").physics("smech").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
    model.component("ucell").physics("smech").feature("lemm1").set("DVo_mat", "from_mat");
    model.component("ucell").physics("smech").feature("lemm1").set("rho_mat", "from_mat");
    model.component("ucell").physics("smech").selection().set(new int[]{1});
    model.component("ucell").physics("smech").create("perBCs", "PeriodicCondition", 2);
    model.component("ucell").physics("smech").feature("perBCs").label("Periodic BC");
    model.component("ucell").physics("smech").feature("perBCs").set("PeriodicType", "Floquet");
    model.component("ucell").physics("smech").feature("perBCs").selection().set(new int[]{1, 8});
    model.component("ucell").physics("smech").feature("perBCs").create("perBC_dest", "DestinationDomains", 2);
    model.component("ucell").physics("smech").feature("perBCs").feature("perBC_dest").selection().set(new int[]{8});
    model.component("ucell").physics("smech").feature("perBCs").set("kFloquet", new String[]{"kx", "0", "0"});
    model.component("ucell").physics("smech").create("symBCs", "SymmetrySolid", 2);
    model.component("ucell").physics("smech").feature("symBCs").label("Symmetric BC");
    model.component("ucell").physics("smech").feature("symBCs").selection().set(new int[]{6, 3});
    model.component("ucell").physics("smech").create("asymBCs", "Antisymmetry", 2);
    model.component("ucell").physics("smech").feature("asymBCs").label("Anti-symmetric BC");

    model.study().create("study");
    model.study("study").create("std_param", "Parametric");
    model.study("study").feature("std_param").set("pname", "kx");
    model.study("study").feature("std_param")
         .set("plistarr", "0, 625566.0401, 1251132.0803, 1876698.1204, 2502264.1606, 3127830.2007, 3753396.2408, 4378962.281, 5004528.3211, 5630094.3613");
    model.study("study").feature("std_param").set("punit", null);
    model.study("study").create("std_eigv", "Eigenfrequency");
    model.study("study").feature("std_eigv").set("neigsactive", true);
    model.study("study").feature("std_eigv").set("neigs", 9);
    model.study("study").feature("std_eigv").set("shiftactive", true);
    model.study("study").feature("std_eigv").set("shift", "0");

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
         .set("plistarr", "0, 625566.0401, 1251132.0803, 1876698.1204, 2502264.1606, 3127830.2007, 3753396.2408, 4378962.281, 5004528.3211, 5630094.3613");
    model.batch("pbatch").set("punit", null);
    model.batch("pbatch").set("err", true);
    model.batch("pbatch").set("control", "std_param");
    model.batch("pbatch").feature("pbatch_solseq").set("psol", "psolv");
    model.batch("pbatch").feature("pbatch_solseq")
         .set("param", new String[]{"\"k\", \"0\"", "\"k\", \"625566.0401\"", "\"k\", \"1251132.0803\"", "\"k\", \"1876698.1204\"", "\"k\", \"2502264.1606\"", "\"k\", \"3127830.2007\"", "\"k\", \"3753396.2408\"", "\"k\", \"4378962.281\"", "\"k\", \"5004528.3211\"", "\"k\", \"5630094.3613\""});
    model.batch("pbatch").feature("pbatch_solseq").set("seq", "solv");

    model.component("ucell").mesh().create("mesh");
    model.component("ucell").mesh("mesh").autoMeshSize(5);
    model.component("ucell").mesh("mesh").run();

    model.sol("solv").feature("solv_stdstep").xmeshInfo();
    model.sol("solv").feature("solv_stdstep").clearXmesh();
    model.sol("solv").runAll();

    model.batch("pbatch").run();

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
    model.result("dispplot").feature("dispplot_vol").create("dispplot_def", "Deform");
    model.result("dispplot").feature("dispplot_vol").set("data", "parent");
    model.result("dispplot").run();
    model.result().create("strplot", "PlotGroup3D");
    model.result("strplot").set("data", "pdset_secZ");
    model.result("strplot").set("solrepresentation", "solutioninfo");
    model.result("strplot").set("titletype", "none");
    model.result("strplot").create("strplot_slc", "Slice");
    model.result("strplot").feature("strplot_slc").set("planetype", "quick");
    model.result("strplot").feature("strplot_slc").set("quickxmethod", "coord");
    model.result("strplot").feature("strplot_slc").set("quickx", 2.79E-7);
    model.result("strplot").feature("strplot_slc").set("rangedataactive", "on");
    model.result("strplot").feature("strplot_slc").set("rangecoloractive", "on");
    model.result("strplot").feature("strplot_slc").set("data", "parent");
    model.result("strplot").run();

    model.sol("solv").getPVals();
    model.sol("solv").getPValsImag();
    model.sol("sol1").getPVals();
    model.sol("sol1").getPValsImag();
    model.sol("sol2").getPVals();
    model.sol("sol2").getPValsImag();
    model.sol("sol3").getPVals();
    model.sol("sol3").getPValsImag();
    model.sol("sol4").getPVals();
    model.sol("sol4").getPValsImag();
    model.sol("sol5").getPVals();
    model.sol("sol5").getPValsImag();
    model.sol("sol6").getPVals();
    model.sol("sol6").getPValsImag();
    model.sol("sol7").getPVals();
    model.sol("sol7").getPValsImag();
    model.sol("sol8").getPVals();
    model.sol("sol8").getPValsImag();
    model.sol("sol9").getPVals();
    model.sol("sol9").getPValsImag();
    model.sol("sol10").getPVals();
    model.sol("sol10").getPValsImag();
    model.sol("sol1").getPVals();
    model.sol("sol1").getPValsImag();
    model.sol("sol2").getPVals();
    model.sol("sol2").getPValsImag();
    model.sol("sol3").getPVals();
    model.sol("sol3").getPValsImag();
    model.sol("sol4").getPVals();
    model.sol("sol4").getPValsImag();
    model.sol("sol5").getPVals();
    model.sol("sol5").getPValsImag();
    model.sol("sol6").getPVals();
    model.sol("sol6").getPValsImag();
    model.sol("sol7").getPVals();
    model.sol("sol7").getPValsImag();
    model.sol("sol8").getPVals();
    model.sol("sol8").getPValsImag();
    model.sol("sol9").getPVals();
    model.sol("sol9").getPValsImag();
    model.sol("sol10").getPVals();
    model.sol("sol10").getPValsImag();

    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"1", "1"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 1.7320508075688934);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 1.7320508075688934);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"1", "1"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -7.620188106486548E-7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 7.620188106486548E-7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -7.620188106486548E-7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 7.620188106486548E-7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 2);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "2");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"2", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"2", "1"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 2.4533203231304035);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 2.4533203231304035);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 2);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "2");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"2", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"2", "1"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -2.8988152183578E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 2.8988152183578E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -2.8988152183578E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 2.8988152183578E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");

    return model;
  }

  public static Model run2(Model model) {
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 3);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "3");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"3", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"3", "1"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 2.8190059925722775);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 2.8190059925722775);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 3);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "3");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"3", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"3", "1"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -8998649.475411754);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 8998649.475411754);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -8998649.475411754);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 8998649.475411754);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 4);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"4", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"4", "1"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 3.6519090215965386);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 3.6519090215965386);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 4);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"4", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"4", "1"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -3.0149963361394174E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 3.0149963361394174E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -3.0149963361394174E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 3.0149963361394174E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 5);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "5");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"5", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"5", "1"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 3.2613185539721345);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 3.2613185539721345);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 5);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "5");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"5", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"5", "1"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -2.4516700378680613E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 2.4516700378680613E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -2.4516700378680613E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 2.4516700378680613E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 6);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "6");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"6", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"6", "1"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 6.174841018826103);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 6.174841018826103);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 6);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "6");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"6", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"6", "1"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -4.130422390656182E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 4.130422390656182E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -4.130422390656182E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 4.130422390656182E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 7);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "7");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"7", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"7", "1"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 6.580403447965563);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 6.580403447965563);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 7);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "7");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");

    return model;
  }

  public static Model run3(Model model) {
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"7", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"7", "1"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -4.7753127196694136E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 4.7753127196694136E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -4.7753127196694136E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 4.7753127196694136E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 8);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "8");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"8", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"8", "1"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 3.066873007062131);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 3.066873007062131);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 8);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "8");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"8", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"8", "1"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -3.406011752974513E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 3.406011752974513E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -3.406011752974513E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 3.406011752974513E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 9);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "9");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"9", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"9", "1"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 4.486914832740912);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 4.486914832740912);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol1").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 9);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "9");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"9", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"9", "1"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -4.122033629847491E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 4.122033629847491E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -4.122033629847491E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 4.122033629847491E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"1", "10"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 2.500785497718142);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 2.500785497718142);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"1", "10"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -1.933644657726299E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 1.933644657726299E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -1.933644657726299E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 1.933644657726299E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 2);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "2");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"2", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"2", "10"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 2.716529029907254);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 2.716529029907254);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 2);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "2");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"2", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"2", "10"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -3.1334065842199925E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 3.1334065842199925E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -3.1334065842199925E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 3.1334065842199925E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 3);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "3");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"3", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"3", "10"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 2.771821914886457);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 2.771821914886457);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");

    return model;
  }

  public static Model run4(Model model) {
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 3);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "3");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"3", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"3", "10"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -1.579845107185251E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 1.579845107185251E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -1.579845107185251E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 1.579845107185251E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 4);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"4", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"4", "10"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 3.305920473675522);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 3.305920473675522);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 4);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"4", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"4", "10"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -5.7107940296774685E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 5.7107940296774685E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -5.7107940296774685E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 5.7107940296774685E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 5);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "5");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"5", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"5", "10"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 3.665649302329352);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 3.665649302329352);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 5);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "5");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"5", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"5", "10"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -3.508816794457517E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 3.508816794457517E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -3.508816794457517E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 3.508816794457517E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 6);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "6");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"6", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"6", "10"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 4.0536324843385785);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 4.0536324843385785);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 6);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "6");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"6", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"6", "10"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -4.5036883434668355E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 4.5036883434668355E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -4.5036883434668355E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 4.5036883434668355E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 7);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "7");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"7", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"7", "10"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 5.2910326706525295);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 5.2910326706525295);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 7);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "7");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"7", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"7", "10"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -3.799240402668514E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 3.799240402668514E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -3.799240402668514E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 3.799240402668514E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 8);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "8");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"8", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"8", "10"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");

    return model;
  }

  public static Model run5(Model model) {
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 5.271591769395167);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 5.271591769395167);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 8);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "8");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"8", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"8", "10"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -4.942739211897951E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 4.942739211897951E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -4.942739211897951E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 4.942739211897951E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 9);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "9");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"9", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("dispplot").set("looplevel", new String[]{"9", "10"});
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangedatamax", 7.461143791732531);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", 7.461143791732531);
    model.result("dispplot").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol10").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 9);
    model.result().numerical("num1").set("outersolnum", 10);
    model.result().dataset("pdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("solnumindices", "9");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"9", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("looplevel", new String[]{"9", "10"});
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -5.048838859691339E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 5.048838859691339E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -5.048838859691339E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 5.048838859691339E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
    model.result("strplot").run();

    model.label("Bands_eveny_evenz.mph");

    model.component("ucell").geom("ucell").feature("ucellWP").geom().run("ucellComp");
    model.component("ucell").geom("ucell").feature("symZWP").geom().run("symZPlane");

    model.result().table().create("tbl1", "Table");
    model.result().table("tbl1").set("storetable", "inmodel");
    model.result().export().create("data1", "Data");
    model.result("dispplot").run();
    model.result("strplot").run();
    model.result("dispplot").run();
    model.result("dispplot").set("plotarrayenable", false);
    model.result("dispplot").run();
    model.result().numerical().create("gev1", "EvalGlobal");
    model.result().numerical("gev1").setIndex("expr", "solid.freq", 0);
    model.result().numerical("gev1").set("table", "tbl1");
    model.result().numerical("gev1").setResult();
    model.result().numerical("gev1").setIndex("expr", "solid.omega", 0);
    model.result().numerical("gev1").set("table", "tbl1");
    model.result().numerical("gev1").appendResult();
    model.result().table().remove("tbl1");
    model.result().numerical("gev1").setIndex("looplevelinput", "manual", 0);
    model.result().numerical("gev1").setIndex("expr", "solid.omegakx", 0);
    model.result().numerical("gev1").setIndex("expr", "kx", 0);
    model.result().numerical("gev1").setIndex("looplevel", new int[]{1}, 0);
    model.result().numerical("gev1").setIndex("looplevelinput", "all", 0);
    model.result().numerical("gev1").set("data", "pdset");
    model.result().numerical("gev1").setIndex("expr", "", 0);
    model.result().numerical("gev1").setIndex("expr", "solid.omega", 0);
    model.result().numerical("gev1").set("tablecols", "inner");
    model.result().table().create("tbl1", "Table");
    model.result().table("tbl1").comments("Global Evaluation 1");
    model.result().numerical("gev1").set("table", "tbl1");
    model.result().numerical("gev1").setResult();
    model.result().numerical("gev1").set("tablecols", "outer");
    model.result().table().create("tbl2", "Table");
    model.result().table("tbl2").comments("Global Evaluation 1");
    model.result().numerical("gev1").set("table", "tbl2");
    model.result().numerical("gev1").setResult();
    model.result().table().remove("tbl1");
    model.result().table().remove("tbl2");
    model.result().numerical("gev1").setIndex("expr", "solid.omegasolid.freq", 0);
    model.result().numerical("gev1").set("expr", new String[]{});
    model.result().numerical("gev1").set("descr", new String[]{});
    model.result().numerical("gev1").setIndex("expr", "solid.freq", 0);
    model.result().table().create("tbl1", "Table");
    model.result().table("tbl1").comments("Global Evaluation 1");
    model.result().numerical("gev1").set("table", "tbl1");
    model.result().numerical("gev1").setResult();
    model.result("dispplot").run();
    model.result("dispplot").run();
    model.result("dispplot").set("looplevel", new int[]{2, 1});
    model.result("dispplot").run();
    model.result("dispplot").set("looplevel", new int[]{3, 1});
    model.result("dispplot").run();
    model.result("dispplot").set("titletype", "auto");
    model.result("dispplot").set("showlegendsmaxmin", false);
    model.result("dispplot").run();
    model.result("dispplot").set("showlegendsmaxmin", false);
    model.result("dispplot").set("showlegendstitle", false);
    model.result("dispplot").set("showlegendsunit", false);
    model.result().export().create("img1", "Image");
    model.result().export("img1").set("size", "current");
    model.result().export("img1").set("unit", "px");
    model.result().export("img1").set("height", "600");
    model.result().export("img1").set("width", "800");
    model.result().export("img1").set("lockratio", "off");
    model.result().export("img1").set("resolution", "96");
    model.result().export("img1").set("antialias", "on");
    model.result().export("img1").set("zoomextents", "off");
    model.result().export("img1").set("fontsize", "9");
    model.result().export("img1").set("colortheme", "globaltheme");
    model.result().export("img1").set("customcolor", new double[]{1, 1, 1});
    model.result().export("img1").set("background", "color");
    model.result().export("img1").set("gltfincludelines", "on");
    model.result().export("img1").set("title1d", "on");
    model.result().export("img1").set("legend1d", "on");
    model.result().export("img1").set("logo1d", "on");
    model.result().export("img1").set("options1d", "on");
    model.result().export("img1").set("title2d", "on");
    model.result().export("img1").set("legend2d", "on");
    model.result().export("img1").set("logo2d", "on");
    model.result().export("img1").set("options2d", "off");
    model.result().export("img1").set("title3d", "on");
    model.result().export("img1").set("legend3d", "on");
    model.result().export("img1").set("logo3d", "on");
    model.result().export("img1").set("options3d", "off");
    model.result().export("img1").set("axisorientation", "on");
    model.result().export("img1").set("grid", "on");
    model.result().export("img1").set("axes1d", "on");
    model.result().export("img1").set("axes2d", "on");
    model.result().export("img1").set("showgrid", "on");
    model.result().export("img1").set("target", "file");
    model.result().export("img1").set("qualitylevel", "92");
    model.result().export("img1").set("qualityactive", "off");
    model.result().export("img1").set("imagetype", "png");
    model.result().export("img1").set("lockview", "off");
    model.result().export("img1").set("pngfilename", "test1");
    model.result().export("img1").set("zoomextents", true);
    model.result().export("img1").set("size", "manualprint");
    model.result().export("img1").set("unit", "mm");
    model.result().export("img1").set("lockratio", "off");
    model.result().export("img1").set("width", "120");
    model.result().export("img1").set("height", "90");
    model.result().export("img1").set("resolution", "300");
    model.result().export("img1").set("zoomextents", "off");
    model.result().export("img1").set("antialias", "on");
    model.result().export("img1").set("options1d", "on");
    model.result().export("img1").set("options2d", "off");
    model.result().export("img1").set("options3d", "off");
    model.result().export("img1").set("title1d", "on");
    model.result().export("img1").set("title2d", "on");
    model.result().export("img1").set("title3d", "on");
    model.result().export("img1").set("legend1d", "on");
    model.result().export("img1").set("legend2d", "on");
    model.result().export("img1").set("legend3d", "on");
    model.result().export("img1").set("axes1d", "on");
    model.result().export("img1").set("axes2d", "on");
    model.result().export("img1").set("logo1d", "on");
    model.result().export("img1").set("logo2d", "on");
    model.result().export("img1").set("logo3d", "on");
    model.result().export("img1").set("showgrid", "on");
    model.result().export("img1").set("axisorientation", "on");
    model.result().export("img1").set("grid", "on");
    model.result().export("img1").set("fontsize", "9");
    model.result().export("img1").set("colortheme", "globaltheme");
    model.result().export("img1").set("background", "color");
    model.result().export("img1").set("gltfincludelines", "on");
    model.result().export("img1").set("qualitylevel", "92");
    model.result().export("img1").set("qualityactive", "off");
    model.result().export("img1").set("imagetype", "png");
    model.result().export("img1").set("target", "file");
    model.result().export("img1").set("addsuffix", "off");
    model.result().export("img1").set("lockview", "off");
    model.result().export("img1").set("customcolor", new double[]{1, 1, 1});
    model.result().export("img1").run();
    model.result().export("img1").set("pngfilename", "D:\\chiac\\ommphpy\\old_models\\test1.png");
    model.result().export("img1").set("background", "transparent");
    model.result().export("img1").set("zoomextents", true);
    model.result().export("img1").run();
    model.result().export("img1").run();
    model.result().export("img1").run();
    model.result().export("img1").set("sourceobject", "dispplot");
    model.result().export("img1").run();
    model.result().export("img1").set("options3d", true);
    model.result().export("img1").run();
    model.result().export().create("tbl1", "Table");
    model.result().export("tbl1").set("filename", "D:\\chiac\\ommphpy\\old_models\\testtable1.txt");
    model.result().export("tbl1").run();
    model.result().export("tbl1").set("filename", "D:\\chiac\\ommphpy\\old_models\\testtable1.csv");
    model.result().export("tbl1").run();
    model.result().numerical().create("gev2", "EvalGlobal");
    model.result().numerical("gev2").set("data", "pdset");
    model.result().numerical().remove("gev2");
    model.result().numerical().create("max1", "MaxVolume");
    model.result().numerical("max1").setIndex("looplevelinput", "manualindices", 0);
    model.result().numerical("max1").set("data", "pdset");
    model.result().numerical("max1").setIndex("looplevelinput", "manual", 1);
    model.result().numerical("max1").setIndex("looplevel", new int[]{1}, 1);
    model.result().numerical("max1").setIndex("looplevelinput", "manualindices", 0);
    model.result().numerical("max1").setIndex("looplevelindices", 3, 0);
    model.result().numerical("max1").selection().all();
    model.result().numerical("max1").set("expr", new String[]{"solid.disp"});
    model.result().numerical("max1").set("descr", new String[]{"Total displacement"});
    model.result().numerical("max1").set("unit", new String[]{"m"});
    model.result().table().create("tbl2", "Table");
    model.result().table("tbl2").comments("Volume Maximum 1");
    model.result().numerical("max1").set("table", "tbl2");
    model.result().numerical("max1").setResult();
    model.result("dispplot").run();
    model.result("dispplot").run();
    model.result("dispplot").run();
    model.result("dispplot").feature("dispplot_vol").set("rangedataactive", false);
    model.result("dispplot").feature("dispplot_vol").set("rangecoloractive", false);
    model.result("dispplot").run();

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    model = run3(model);
    model = run4(model);
    run5(model);
  }

}
