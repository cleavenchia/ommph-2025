/*
 * Bands_TE_wvo.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Feb 26 2025, 16:47 by COMSOL 6.3.0.290. */
public class Bands_TE_wvo {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\oldcomsolmodels");

    model.param().set("kx", "0");

    model.component().create("ucell");

    model.component("ucell").label("Unit cell FEM simulation");

    model.component("ucell").geom().create("ucell", 3);
    model.component("ucell").geom("ucell").label("Unit Cell");
    model.component("ucell").geom("ucell").feature().create("ucellWP", "WorkPlane");
    model.component("ucell").geom("ucell").feature("ucellWP").set("planetype", "quick");
    model.component("ucell").geom("ucell").feature("ucellWP").set("quickplane", "xy");
    model.component("ucell").geom("ucell").feature("ucellWP").set("quickz", -3.340505450048125E-7);
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature().create("ucellplane", "Rectangle");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane").set("type", "solid");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane").set("base", "corner");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane")
         .set("pos", new double[]{0, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane")
         .set("size", new double[]{5.284957734894248E-7, 4.6780941951086316E-7});
    model.component("ucell").geom("ucell").run("ucellWP");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature().create("hole_1", "Ellipse");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_1")
         .set("pos", new double[]{0, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_1")
         .set("semiaxes", new double[]{9.859973752716069E-8, 2.8923692684322615E-7});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature().create("hole_2", "Ellipse");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_2")
         .set("pos", new double[]{5.284957734894248E-7, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_2")
         .set("semiaxes", new double[]{9.859973752716069E-8, 2.8923692684322615E-7});
    model.component("ucell").geom("ucell").run("ucellWP");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature().create("ucellComp", "Compose");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellComp").selection("input")
         .set("ucellplane", "hole_1", "hole_2");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellComp")
         .set("formula", "ucellplane - hole_1 - hole_2");
    model.component("ucell").geom("ucell").run("ucellWP");
    model.component("ucell").geom("ucell").feature().create("ucellHoles", "Extrude");
    model.component("ucell").geom("ucell").feature("ucellHoles").set("distance", 6.68101090009625E-7);
    model.component("ucell").geom("ucell").run("ucellHoles");
    model.component("ucell").geom("ucell").feature().create("ucellTriWP", "WorkPlane");
    model.component("ucell").geom("ucell").feature("ucellTriWP").set("planetype", "coordinates");
    model.component("ucell").geom("ucell").feature("ucellTriWP")
         .set("genpoints", new double[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 1}});
    model.component("ucell").geom("ucell").feature("ucellTriWP").geom().feature().create("ucellTri", "Polygon");
    model.component("ucell").geom("ucell").feature("ucellTriWP").geom().feature("ucellTri").set("type", "solid");
    model.component("ucell").geom("ucell").feature("ucellTriWP").geom().feature("ucellTri")
         .set("x", new double[]{0, 0, 4.6780941951086316E-7});
    model.component("ucell").geom("ucell").feature("ucellTriWP").geom().feature("ucellTri")
         .set("y", new double[]{-3.340505450048125E-7, 3.340505450048125E-7, 3.340505450048125E-7});
    model.component("ucell").geom("ucell").run("ucellTriWP");
    model.component("ucell").geom("ucell").feature().create("ucellTriExt", "Extrude");
    model.component("ucell").geom("ucell").feature("ucellTriExt").set("distance", 5.284957734894248E-7);
    model.component("ucell").geom("ucell").feature().create("ucellHolesTri", "Compose");
    model.component("ucell").geom("ucell").feature("ucellHolesTri").selection("input").set("ucellHoles");
    model.component("ucell").geom("ucell").feature("ucellHolesTri").set("formula", "ucellTriExt * ucellHoles");
    model.component("ucell").geom("ucell").run("ucellHolesTri");
    model.component("ucell").geom("ucell").run();
    model.component("ucell").geom("ucell").feature().create("cyl_cut_wp", "WorkPlane");
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").set("planetype", "quick");
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").set("quickplane", "xz");
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").geom().feature().create("cyl_cut", "Rectangle");
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").geom().feature("cyl_cut").set("type", "solid");
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").geom().feature("cyl_cut")
         .set("pos", new double[]{0, 0});
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").geom().feature("cyl_cut")
         .set("size", new double[]{5.284957734894248E-7, 1.55E-6});
    model.component("ucell").geom("ucell").feature().create("air_cyl", "Revolve");
    model.component("ucell").geom("ucell").feature("air_cyl").selection("input").set("cyl_cut_wp");
    model.component("ucell").geom("ucell").feature("air_cyl").set("angle1", "-180");
    model.component("ucell").geom("ucell").feature("air_cyl").set("axis", new double[]{1, 0});
    model.component("ucell").geom("ucell").feature("air_cyl").set("pos", new double[]{0, 0});
    model.component("ucell").geom("ucell").feature("air_cyl").set("angle2", "0");
    model.component("ucell").geom("ucell").run();
    model.component("ucell").geom("ucell").feature().create("ucellHolesAir", "Compose");
    model.component("ucell").geom("ucell").feature("ucellHolesAir").selection("input").set("air_cyl");
    model.component("ucell").geom("ucell").feature("ucellHolesAir").set("formula", "ucellHolesTri + air_cyl");
    model.component("ucell").geom("ucell").run();
    model.component("ucell").geom("ucell").create("XsymSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("XsymSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XsymSel").set("xmax", 1.0E-8);
    model.component("ucell").geom("ucell").feature("XsymSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XsymSel").set("ymax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("XsymSel").set("zmin", -1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("XsymSel").set("zmax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("XsymSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("XsymSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").run("XsymSel");
    model.component("ucell").geom("ucell").create("XendSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("XendSel").set("xmin", 5.184957734894248E-7);
    model.component("ucell").geom("ucell").feature("XendSel").set("xmax", 5.384957734894248E-7);
    model.component("ucell").geom("ucell").feature("XendSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XendSel").set("ymax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("XsymSel").set("zmin", -1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("XsymSel").set("zmax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("XendSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("XendSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").run("XendSel");
    model.component("ucell").geom("ucell").create("YsymSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("YsymSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("YsymSel").set("xmax", 5.384957734894248E-7);
    model.component("ucell").geom("ucell").feature("YsymSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("YsymSel").set("ymax", 1.0E-8);
    model.component("ucell").geom("ucell").feature("YsymSel").set("zmin", -1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("YsymSel").set("zmax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("YsymSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("YsymSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").run("YsymSel");
    model.component("ucell").geom("ucell").create("cylCurvSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("xmin", 1.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("xmax", 2.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("ymin", 1.54E-6);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("ymax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("zmin", 1.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("zmax", 2.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("condition", "intersects");
    model.component("ucell").geom("ucell").run("cylCurvSel");
    model.component("ucell").geom("ucell").create("cylCurvSel2", "BoxSelection");
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("xmin", 1.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("xmax", 2.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("ymin", 1.54E-6);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("ymax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("zmin", -2.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("zmax", -1.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("condition", "intersects");
    model.component("ucell").geom("ucell").run("cylCurvSel2");
    model.component("ucell").geom("ucell").create("ucellSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("ucellSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("ucellSel").set("xmax", 5.384957734894248E-7);
    model.component("ucell").geom("ucell").feature("ucellSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("ucellSel").set("ymax", 4.778094195108631E-7);
    model.component("ucell").geom("ucell").feature("ucellSel").set("zmin", -3.440505450048125E-7);
    model.component("ucell").geom("ucell").feature("ucellSel").set("zmax", 3.440505450048125E-7);
    model.component("ucell").geom("ucell").feature("ucellSel").set("entitydim", 3);
    model.component("ucell").geom("ucell").feature("ucellSel").set("condition", "inside");
    model.component("ucell").geom("ucell").run("ucellSel");
    model.component("ucell").geom("ucell").create("cylSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("cylSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("cylSel").set("xmax", 5.384957734894248E-7);
    model.component("ucell").geom("ucell").feature("cylSel").set("ymin", 4.778094195108631E-7);
    model.component("ucell").geom("ucell").feature("cylSel").set("ymax", 4.878094195108631E-7);
    model.component("ucell").geom("ucell").feature("cylSel").set("zmin", -3.440505450048125E-7);
    model.component("ucell").geom("ucell").feature("cylSel").set("zmax", 3.440505450048125E-7);
    model.component("ucell").geom("ucell").feature("cylSel").set("entitydim", 3);
    model.component("ucell").geom("ucell").feature("cylSel").set("condition", "intersects");
    model.component("ucell").geom("ucell").run("cylSel");
    model.component("ucell").geom("ucell").run();

    model.component("ucell").material().create("diamond");
    model.component("ucell").material("diamond").label("diamond");
    model.component("ucell").material().create("air");
    model.component("ucell").material("air").label("Air");
    model.component("ucell").material("air").propertyGroup().create("air_ref", "Refractive index");
    model.component("ucell").material("air").propertyGroup("def").set("electricconductivity", 0);
    model.component("ucell").material("air").propertyGroup("def").set("relpermittivity", 1);
    model.component("ucell").material("air").propertyGroup("def").set("relpermeability", 1);
    model.component("ucell").material("air").propertyGroup("air_ref").set("n", 1);
    model.component("ucell").material("diamond").propertyGroup().create("bMat_ref", "Refractive index");
    model.component("ucell").material("diamond").propertyGroup("def").set("electricconductivity", "1e-12[S/m]");
    model.component("ucell").material("diamond").propertyGroup("def").set("relpermittivity", 5.692996000000001);
    model.component("ucell").material("diamond").propertyGroup("def").set("relpermeability", 1);
    model.component("ucell").material("diamond").propertyGroup("bMat_ref").set("n", 2.386);
    model.component("ucell").material("diamond").selection().geom("ucell", 3);
    model.component("ucell").material("diamond").selection().set(2);
    model.component("ucell").material("air").selection().geom("ucell", 3);
    model.component("ucell").material("air").selection().set(1);

    model.component("ucell").physics().create("emw", "ElectromagneticWaves", "ucell");
    model.component("ucell").physics("emw").selection().set(2, 1);
    model.component("ucell").physics("emw").create("perBCs", "PeriodicCondition", 2);
    model.component("ucell").physics("emw").feature("perBCs").label("Periodic BC");
    model.component("ucell").physics("emw").feature("perBCs").set("PeriodicType", "Floquet");
    model.component("ucell").physics("emw").feature("perBCs").selection().set(1, 4, 7, 14, 15, 16);
    model.component("ucell").physics("emw").feature("perBCs").create("perBC_dest", "DestinationDomains", 2);
    model.component("ucell").physics("emw").feature("perBCs").feature("perBC_dest").selection().set(14, 15, 16);
    model.component("ucell").physics("emw").feature("perBCs").set("kFloquet", new String[]{"kx", "0", "0"});
    model.component("ucell").physics("emw").create("PMCbnd", "PerfectMagneticConductor", 2);
    model.component("ucell").physics("emw").feature("PMCbnd").label("Perfect Magnetic Conductor");
    model.component("ucell").physics("emw").feature("PMCbnd").active(false);
    model.component("ucell").physics("emw").create("scatbnd", "Scattering", 2);
    model.component("ucell").physics("emw").feature("scatbnd").label("Scattering Boundary Condition");
    model.component("ucell").physics("emw").feature("scatbnd").selection().set(6, 3);
    model.component("ucell").physics("emw").feature("pec1").tag("PECbnd");
    model.component("ucell").physics("emw").feature("PECbnd").label("Perfect Electric Conductor");

    model.study().create("study");
    model.study("study").create("std_param", "Parametric");
    model.study("study").feature("std_param").set("pname", "kx");
    model.study("study").feature("std_param")
         .set("plistarr", "2377761.7996, 2496649.8895, 2615537.9795, 2734426.0695, 2853314.1595, 2972202.2495, 3091090.3394, 3209978.4294, 3328866.5194, 3447754.6094, 3566642.6994, 3685530.7893, 3804418.8793, 3923306.9693, 4042195.0593, 4161083.1492, 4279971.2392, 4398859.3292, 4517747.4192, 4636635.5092, 4755523.5991, 4874411.6891, 4993299.7791, 5112187.8691, 5231075.959, 5349964.049, 5468852.139, 5587740.229, 5706628.319, 5825516.4089, 5944404.4989");
    model.study("study").feature("std_param").set("punit", null);
    model.study("study").create("std_eigv", "Eigenfrequency");
    model.study("study").feature("std_eigv").set("neigsactive", true);
    model.study("study").feature("std_eigv").set("neigs", 4);
    model.study("study").feature("std_eigv").set("eigunit", "Hz");
    model.study("study").feature("std_eigv").set("shiftactive", true);
    model.study("study").feature("std_eigv").set("shift", "100000000000000");
    model.study("study").feature("std_eigv").set("eigwhich", "lr");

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
    model.sol("solv").feature("solv_eigv").set("eigref", "100000000000000");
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
         .set("plistarr", "2377761.7996, 2496649.8895, 2615537.9795, 2734426.0695, 2853314.1595, 2972202.2495, 3091090.3394, 3209978.4294, 3328866.5194, 3447754.6094, 3566642.6994, 3685530.7893, 3804418.8793, 3923306.9693, 4042195.0593, 4161083.1492, 4279971.2392, 4398859.3292, 4517747.4192, 4636635.5092, 4755523.5991, 4874411.6891, 4993299.7791, 5112187.8691, 5231075.959, 5349964.049, 5468852.139, 5587740.229, 5706628.319, 5825516.4089, 5944404.4989");
    model.batch("pbatch").set("punit", null);
    model.batch("pbatch").set("err", true);
    model.batch("pbatch").set("control", "std_param");
    model.batch("pbatch").feature("pbatch_solseq").set("psol", "psolv");
    model.batch("pbatch").feature("pbatch_solseq")
         .set("param", new String[]{"\"k\", \"2377761.7996\"", "\"k\", \"2496649.8895\"", "\"k\", \"2615537.9795\"", "\"k\", \"2734426.0695\"", "\"k\", \"2853314.1595\"", "\"k\", \"2972202.2495\"", "\"k\", \"3091090.3394\"", "\"k\", \"3209978.4294\"", "\"k\", \"3328866.5194\"", "\"k\", \"3447754.6094\"", 
         "\"k\", \"3566642.6994\"", "\"k\", \"3685530.7893\"", "\"k\", \"3804418.8793\"", "\"k\", \"3923306.9693\"", "\"k\", \"4042195.0593\"", "\"k\", \"4161083.1492\"", "\"k\", \"4279971.2392\"", "\"k\", \"4398859.3292\"", "\"k\", \"4517747.4192\"", "\"k\", \"4636635.5092\"", 
         "\"k\", \"4755523.5991\"", "\"k\", \"4874411.6891\"", "\"k\", \"4993299.7791\"", "\"k\", \"5112187.8691\"", "\"k\", \"5231075.959\"", "\"k\", \"5349964.049\"", "\"k\", \"5468852.139\"", "\"k\", \"5587740.229\"", "\"k\", \"5706628.319\"", "\"k\", \"5825516.4089\"", 
         "\"k\", \"5944404.4989\""});
    model.batch("pbatch").feature("pbatch_solseq").set("seq", "solv");

    model.component("ucell").mesh().create("mesh");
    model.component("ucell").mesh("mesh").feature("size").set("hauto", 3);
    model.component("ucell").mesh("mesh").create("ftri2", "FreeTri");
    model.component("ucell").mesh("mesh").feature("ftri2").selection().set(1, 4, 7);
    model.component("ucell").mesh("mesh").run();
    model.component("ucell").mesh("mesh").create("cpf1", "CopyFace");
    model.component("ucell").mesh("mesh").feature("cpf1").selection("source").set(1, 4, 7);
    model.component("ucell").mesh("mesh").feature("cpf1").selection("destination").set(14, 15, 16);
    model.component("ucell").mesh("mesh").run();
    model.component("ucell").mesh("mesh").create("ftet1", "FreeTet");
    model.component("ucell").mesh("mesh").feature("ftet1").selection().geom("ucell", 3);
    model.component("ucell").mesh("mesh").feature("ftet1").selection().set(1, 2);
    model.component("ucell").mesh("mesh").feature("ftet1").create("size1", "Size");
    model.component("ucell").mesh("mesh").feature("ftet1").feature("size1").set("hauto", 3);
    model.component("ucell").mesh("mesh").run();

    model.sol("solv").feature("solv_stdstep").xmeshInfo();
    model.sol("solv").feature("solv_stdstep").clearXmesh();
    model.sol("solv").runAll();

    model.batch("pbatch").run();

    model.result().dataset("dset1").tag("dset");
    model.result().dataset("dset").set("solution", "solv");
    model.result().dataset("dset2").tag("pdset");
    model.result().dataset("pdset").set("solution", "psolv");
    model.result().dataset().create("sec_Yeven", "Sector3D");
    model.result().dataset("sec_Yeven").label("Full unit cell - Y even");
    model.result().dataset("sec_Yeven").set("data", "pdset");
    model.result().dataset("sec_Yeven").set("method", "twopoint");
    model.result().dataset("sec_Yeven").setIndex("genpoints", "0", 0, 0);
    model.result().dataset("sec_Yeven").setIndex("genpoints", "0", 0, 1);
    model.result().dataset("sec_Yeven").setIndex("genpoints", "0", 0, 2);
    model.result().dataset("sec_Yeven").setIndex("genpoints", "0", 1, 0);
    model.result().dataset("sec_Yeven").setIndex("genpoints", "0", 1, 1);
    model.result().dataset("sec_Yeven").setIndex("genpoints", "1", 1, 2);
    model.result().dataset("sec_Yeven").set("sectors", 2);
    model.result().dataset("sec_Yeven").set("trans", "rotrefl");
    model.result().dataset("sec_Yeven").set("reflaxis", new String[]{"1", "0", "0"});
    model.result().dataset("sec_Yeven").set("rotinv", "on");
    model.result().dataset("sec_Yeven").set("reflinv", "off");
    model.result().dataset().duplicate("sec_Yodd", "sec_Yeven");
    model.result().dataset("sec_Yodd").label("Full unit cell - Y odd");
    model.result().dataset("sec_Yodd").set("reflinv", "on");
    model.result().create("Enormplt", "PlotGroup3D");
    model.result("Enormplt").set("data", "sec_Yeven");
    model.result("Enormplt").set("solrepresentation", "solutioninfo");
    model.result("Enormplt").set("titletype", "none");
    model.result("Enormplt").create("Enormplt_slc", "Slice");
    model.result("Enormplt").feature("Enormplt_slc").set("planetype", "quick");
    model.result("Enormplt").feature("Enormplt_slc").set("quickxmethod", "coord");
    model.result("Enormplt").feature("Enormplt_slc").set("quickx", 2.642478867447124E-7);
    model.result("Enormplt").feature("Enormplt_slc").set("rangedataactive", "on");
    model.result("Enormplt").feature("Enormplt_slc").set("rangecoloractive", "on");
    model.result("Enormplt").feature("Enormplt_slc").set("data", "parent");
    model.result("Enormplt").run();
    model.result().create("Eyplt", "PlotGroup3D");
    model.result("Eyplt").set("data", "sec_Yeven");
    model.result("Eyplt").set("solrepresentation", "solutioninfo");
    model.result("Eyplt").set("titletype", "none");
    model.result("Eyplt").create("Eyplt_slc", "Slice");
    model.result("Eyplt").feature("Eyplt_slc").set("planetype", "quick");
    model.result("Eyplt").feature("Eyplt_slc").set("quickxmethod", "coord");
    model.result("Eyplt").feature("Eyplt_slc").set("quickx", 2.642478867447124E-7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangedataactive", "on");
    model.result("Eyplt").feature("Eyplt_slc").set("rangecoloractive", "on");
    model.result("Eyplt").feature("Eyplt_slc").set("data", "parent");
    model.result("Eyplt").run();
    model.result().create("Ezplt", "PlotGroup3D");
    model.result("Ezplt").set("data", "sec_Yodd");
    model.result("Ezplt").set("solrepresentation", "solutioninfo");
    model.result("Ezplt").set("titletype", "none");
    model.result("Ezplt").create("Ezplt_slc", "Slice");
    model.result("Ezplt").feature("Ezplt_slc").set("planetype", "quick");
    model.result("Ezplt").feature("Ezplt_slc").set("quickxmethod", "coord");
    model.result("Ezplt").feature("Ezplt_slc").set("quickx", 2.642478867447124E-7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangedataactive", "on");
    model.result("Ezplt").feature("Ezplt_slc").set("rangecoloractive", "on");
    model.result("Ezplt").feature("Ezplt_slc").set("data", "parent");
    model.result("Ezplt").run();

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
    model.sol("sol11").getPVals();
    model.sol("sol11").getPValsImag();
    model.sol("sol12").getPVals();
    model.sol("sol12").getPValsImag();
    model.sol("sol13").getPVals();
    model.sol("sol13").getPValsImag();
    model.sol("sol14").getPVals();
    model.sol("sol14").getPValsImag();
    model.sol("sol15").getPVals();
    model.sol("sol15").getPValsImag();
    model.sol("sol16").getPVals();
    model.sol("sol16").getPValsImag();
    model.sol("sol17").getPVals();
    model.sol("sol17").getPValsImag();
    model.sol("sol18").getPVals();
    model.sol("sol18").getPValsImag();
    model.sol("sol19").getPVals();
    model.sol("sol19").getPValsImag();
    model.sol("sol20").getPVals();
    model.sol("sol20").getPValsImag();
    model.sol("sol21").getPVals();
    model.sol("sol21").getPValsImag();
    model.sol("sol22").getPVals();
    model.sol("sol22").getPValsImag();
    model.sol("sol23").getPVals();
    model.sol("sol23").getPValsImag();
    model.sol("sol24").getPVals();
    model.sol("sol24").getPValsImag();
    model.sol("sol25").getPVals();
    model.sol("sol25").getPValsImag();
    model.sol("sol26").getPVals();
    model.sol("sol26").getPValsImag();
    model.sol("sol27").getPVals();
    model.sol("sol27").getPValsImag();
    model.sol("sol28").getPVals();
    model.sol("sol28").getPValsImag();
    model.sol("sol29").getPVals();
    model.sol("sol29").getPValsImag();
    model.sol("sol30").getPVals();
    model.sol("sol30").getPValsImag();
    model.sol("sol31").getPVals();
    model.sol("sol31").getPValsImag();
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
    model.sol("sol11").getPVals();
    model.sol("sol11").getPValsImag();
    model.sol("sol12").getPVals();
    model.sol("sol12").getPValsImag();
    model.sol("sol13").getPVals();
    model.sol("sol13").getPValsImag();
    model.sol("sol14").getPVals();
    model.sol("sol14").getPValsImag();
    model.sol("sol15").getPVals();
    model.sol("sol15").getPValsImag();
    model.sol("sol16").getPVals();
    model.sol("sol16").getPValsImag();
    model.sol("sol17").getPVals();
    model.sol("sol17").getPValsImag();
    model.sol("sol18").getPVals();
    model.sol("sol18").getPValsImag();
    model.sol("sol19").getPVals();
    model.sol("sol19").getPValsImag();
    model.sol("sol20").getPVals();
    model.sol("sol20").getPValsImag();
    model.sol("sol21").getPVals();
    model.sol("sol21").getPValsImag();
    model.sol("sol22").getPVals();
    model.sol("sol22").getPValsImag();
    model.sol("sol23").getPVals();
    model.sol("sol23").getPValsImag();
    model.sol("sol24").getPVals();
    model.sol("sol24").getPValsImag();
    model.sol("sol25").getPVals();
    model.sol("sol25").getPValsImag();
    model.sol("sol26").getPVals();
    model.sol("sol26").getPValsImag();
    model.sol("sol27").getPVals();
    model.sol("sol27").getPValsImag();
    model.sol("sol28").getPVals();
    model.sol("sol28").getPValsImag();
    model.sol("sol29").getPVals();
    model.sol("sol29").getPValsImag();
    model.sol("sol30").getPVals();
    model.sol("sol30").getPValsImag();
    model.sol("sol31").getPVals();
    model.sol("sol31").getPValsImag();

    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "emw.normE");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"emw.normE"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"emw.normE"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);

    return model;
  }

  public static Model run2(Model model) {
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Enormplt").set("looplevel", new String[]{"1", "31"});
    model.result("Enormplt").feature("Enormplt_slc").set("expr", "emw.normE");
    model.result("Enormplt").feature("Enormplt_slc").set("rangedatamin", "0");
    model.result("Enormplt").feature("Enormplt_slc").set("rangedatamax", 1.4100837263014314E8);
    model.result("Enormplt").feature("Enormplt_slc").set("rangecolormin", "0");
    model.result("Enormplt").feature("Enormplt_slc").set("rangecolormax", 1.4100837263014314E8);
    model.result("Enormplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.Ey)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ey)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ey)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Eyplt").set("looplevel", new String[]{"1", "31"});
    model.result("Eyplt").feature("Eyplt_slc").set("expr", "emw.Ey");
    model.result("Eyplt").feature("Eyplt_slc").set("rangedatamin", -7.616312928147395E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangedatamax", 7.616312928147395E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormin", -7.616312928147395E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormax", 7.616312928147395E7);
    model.result("Eyplt").feature("Eyplt_slc").set("colortable", "WaveLight");
    model.result("Eyplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.Ez)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ez)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ez)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Ezplt").set("looplevel", new String[]{"1", "31"});
    model.result("Ezplt").feature("Ezplt_slc").set("expr", "emw.Ez");
    model.result("Ezplt").feature("Ezplt_slc").set("rangedatamin", -6.34973176404996E7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangedatamax", 6.34973176404996E7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecolormin", -6.34973176404996E7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecolormax", 6.34973176404996E7);
    model.result("Ezplt").feature("Ezplt_slc").set("colortable", "WaveLight");
    model.result("Ezplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "emw.normE");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"emw.normE"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 2);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"emw.normE"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "2");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"2", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Enormplt").set("looplevel", new String[]{"2", "31"});
    model.result("Enormplt").feature("Enormplt_slc").set("expr", "emw.normE");
    model.result("Enormplt").feature("Enormplt_slc").set("rangedatamin", "0");
    model.result("Enormplt").feature("Enormplt_slc").set("rangedatamax", 8.104576351252091E7);
    model.result("Enormplt").feature("Enormplt_slc").set("rangecolormin", "0");
    model.result("Enormplt").feature("Enormplt_slc").set("rangecolormax", 8.104576351252091E7);
    model.result("Enormplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.Ey)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ey)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 2);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ey)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "2");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"2", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Eyplt").set("looplevel", new String[]{"2", "31"});
    model.result("Eyplt").feature("Eyplt_slc").set("expr", "emw.Ey");
    model.result("Eyplt").feature("Eyplt_slc").set("rangedatamin", -8.104407140181479E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangedatamax", 8.104407140181479E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormin", -8.104407140181479E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormax", 8.104407140181479E7);
    model.result("Eyplt").feature("Eyplt_slc").set("colortable", "WaveLight");
    model.result("Eyplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.Ez)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ez)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 2);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ez)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "2");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"2", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Ezplt").set("looplevel", new String[]{"2", "31"});
    model.result("Ezplt").feature("Ezplt_slc").set("expr", "emw.Ez");
    model.result("Ezplt").feature("Ezplt_slc").set("rangedatamin", -3.106280606883567E7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangedatamax", 3.106280606883567E7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecolormin", -3.106280606883567E7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecolormax", 3.106280606883567E7);
    model.result("Ezplt").feature("Ezplt_slc").set("colortable", "WaveLight");
    model.result("Ezplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "emw.normE");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"emw.normE"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 3);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"emw.normE"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "3");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"3", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Enormplt").set("looplevel", new String[]{"3", "31"});
    model.result("Enormplt").feature("Enormplt_slc").set("expr", "emw.normE");
    model.result("Enormplt").feature("Enormplt_slc").set("rangedatamin", "0");
    model.result("Enormplt").feature("Enormplt_slc").set("rangedatamax", 9.101406054362337E7);
    model.result("Enormplt").feature("Enormplt_slc").set("rangecolormin", "0");
    model.result("Enormplt").feature("Enormplt_slc").set("rangecolormax", 9.101406054362337E7);
    model.result("Enormplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.Ey)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ey)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 3);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ey)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "3");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"3", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Eyplt").set("looplevel", new String[]{"3", "31"});
    model.result("Eyplt").feature("Eyplt_slc").set("expr", "emw.Ey");
    model.result("Eyplt").feature("Eyplt_slc").set("rangedatamin", -9.101406054362337E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangedatamax", 9.101406054362337E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormin", -9.101406054362337E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormax", 9.101406054362337E7);
    model.result("Eyplt").feature("Eyplt_slc").set("colortable", "WaveLight");
    model.result("Eyplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.Ez)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);

    return model;
  }

  public static Model run3(Model model) {
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ez)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 3);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ez)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "3");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"3", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Ezplt").set("looplevel", new String[]{"3", "31"});
    model.result("Ezplt").feature("Ezplt_slc").set("expr", "emw.Ez");
    model.result("Ezplt").feature("Ezplt_slc").set("rangedatamin", -7.863672120317484E7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangedatamax", 7.863672120317484E7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecolormin", -7.863672120317484E7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecolormax", 7.863672120317484E7);
    model.result("Ezplt").feature("Ezplt_slc").set("colortable", "WaveLight");
    model.result("Ezplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "emw.normE");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"emw.normE"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 4);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"emw.normE"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "4");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"4", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Enormplt").set("looplevel", new String[]{"4", "31"});
    model.result("Enormplt").feature("Enormplt_slc").set("expr", "emw.normE");
    model.result("Enormplt").feature("Enormplt_slc").set("rangedatamin", "0");
    model.result("Enormplt").feature("Enormplt_slc").set("rangedatamax", 1.1314596846080391E8);
    model.result("Enormplt").feature("Enormplt_slc").set("rangecolormin", "0");
    model.result("Enormplt").feature("Enormplt_slc").set("rangecolormax", 1.1314596846080391E8);
    model.result("Enormplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.Ey)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ey)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 4);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ey)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "4");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"4", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Eyplt").set("looplevel", new String[]{"4", "31"});
    model.result("Eyplt").feature("Eyplt_slc").set("expr", "emw.Ey");
    model.result("Eyplt").feature("Eyplt_slc").set("rangedatamin", -4.80716429919543E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangedatamax", 4.80716429919543E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormin", -4.80716429919543E7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormax", 4.80716429919543E7);
    model.result("Eyplt").feature("Eyplt_slc").set("colortable", "WaveLight");
    model.result("Eyplt").run();
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "pdset");
    model.result().numerical("num1").selection().all();

    model.sol("psolv").getSizeMulti();
    model.sol("psolv").getSize();
    model.sol("psolv").getPVals();
    model.sol("psolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.Ez)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ez)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("sol31").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 4);
    model.result().numerical("num1").set("outersolnum", 31);
    model.result().numerical("num1").set("expr", new String[]{"abs(emw.Ez)"});
    model.result().numerical("num1").set("evalmethodactive", "off");
    model.result().numerical("num1").set("hasouter", true);
    model.result().numerical("num1").set("solnum", new int[]{});
    model.result().numerical("num1")
         .set("outersolnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31");
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("solnumindices", "4");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices", "all"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{}, 
         {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", 
         "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", 
         "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", 
         "31"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"4", ""});
    model.result().numerical("num1").set("interp", new String[]{"", ""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("Ezplt").set("looplevel", new String[]{"4", "31"});
    model.result("Ezplt").feature("Ezplt_slc").set("expr", "emw.Ez");
    model.result("Ezplt").feature("Ezplt_slc").set("rangedatamin", -1.098722542429922E8);
    model.result("Ezplt").feature("Ezplt_slc").set("rangedatamax", 1.098722542429922E8);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecolormin", -1.098722542429922E8);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecolormax", 1.098722542429922E8);
    model.result("Ezplt").feature("Ezplt_slc").set("colortable", "WaveLight");
    model.result("Ezplt").run();

    model.label("Bands_TE_wvo.mph");

    model.component("ucell").geom("ucell").feature("ucellWP").geom().run("ucellComp");
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").geom().run("cyl_cut");

    model.component("ucell").physics().remove("emw");
    model.component("ucell").physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", "ucell");

    model.study("study").feature("std_eigv").setSolveFor("/physics/ewfd", true);

    model.component("ucell").physics("ewfd").feature("wee1").set("minput_frequency_src", "userdef");
    model.component("ucell").physics("ewfd").feature("wee1").set("minput_frequency", "root.freq");
    model.component("ucell").physics("ewfd").feature("wee1").set("minput_temperature_src", "userdef");
    model.component("ucell").physics("ewfd").feature("wee1").set("DisplacementFieldModel", "RelativePermittivity");
    model.component("ucell").physics("ewfd").create("pc1", "PeriodicCondition", 2);
    model.component("ucell").physics("ewfd").feature("pc1").selection().named("ucell_XsymSel");
    model.component("ucell").physics("ewfd").feature("pc1").selection().named("ucell_XendSel");
    model.component("ucell").physics("ewfd").feature("pc1").selection().named("ucell_XsymSel");
    model.component("ucell").physics("ewfd").feature("pc1").selection().named("ucell_XendSel");
    model.component("ucell").physics("ewfd").feature("pc1").selection().named("ucell_XsymSel");
    model.component("ucell").physics("ewfd").feature("pc1").selection().named("ucell_XendSel");
    model.component("ucell").physics("ewfd").feature("pc1").selection().named("ucell_XsymSel");
    model.component("ucell").physics("ewfd").feature("pc1").selection().named("ucell_XendSel");
    model.component("ucell").physics("ewfd").feature("pc1").selection().named("ucell_XsymSel");
    model.component("ucell").physics("ewfd").feature("pc1").selection().set(1, 4, 7, 14, 15, 16);
    model.component("ucell").physics("ewfd").feature("pc1").set("PeriodicType", "Floquet");
    model.component("ucell").physics("ewfd").feature("pc1").set("kFloquet", new String[]{"kx", "0", "0"});
    model.component("ucell").physics("ewfd").create("pmc1", "PerfectMagneticConductor", 2);
    model.component("ucell").physics("ewfd").create("sctr1", "Scattering", 2);
    model.component("ucell").physics("ewfd").feature("sctr1").selection().named("ucell_cylCurvSel");
    model.component("ucell").physics("ewfd").feature("sctr1").selection().named("ucell_YsymSel");
    model.component("ucell").physics("ewfd").feature("sctr1").selection().named("ucell_cylCurvSel2");
    model.component("ucell").physics("ewfd").feature("sctr1").selection().named("ucell_cylCurvSel");
    model.component("ucell").physics("ewfd").feature("sctr1").selection().set(3, 6);

    model.batch("pbatch").run("compute");

    model.result("Enormplt").run();
    model.result("Enormplt").feature("Enormplt_slc").set("expr", "ewfd.normE");
    model.result("Enormplt").run();
    model.result("Enormplt").run();
    model.result("Enormplt").set("looplevel", new int[]{1, 31});
    model.result("Enormplt").run();
    model.result("Eyplt").feature("Eyplt_slc").set("expr", "ewfd.Ey");
    model.result("Eyplt").run();
    model.result("Eyplt").run();
    model.result("Eyplt").run();
    model.result("Eyplt").feature("Eyplt_slc").set("rangecoloractive", false);
    model.result("Eyplt").feature("Eyplt_slc").set("rangedataactive", true);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecoloractive", true);
    model.result("Eyplt").run();
    model.result("Eyplt").set("looplevel", new int[]{1, 31});
    model.result("Eyplt").run();
    model.result("Eyplt").run();
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormax", "5E7");
    model.result("Eyplt").run();
    model.result("Eyplt").feature("Eyplt_slc").set("rangedataactive", false);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormax", "6E7");
    model.result("Eyplt").run();
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormin", "-6E7");
    model.result("Eyplt").run();
    model.result("Ezplt").feature("Ezplt_slc").set("expr", "ewfd.Ez");
    model.result("Ezplt").run();
    model.result("Ezplt").run();
    model.result("Ezplt").set("looplevel", new int[]{1, 31});
    model.result("Ezplt").run();
    model.result("Ezplt").set("data", "sec_Yeven");
    model.result("Ezplt").run();
    model.result("Ezplt").set("data", "sec_Yodd");
    model.result("Ezplt").run();

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    run3(model);
  }

}
