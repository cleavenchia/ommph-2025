/*
 * Bands_TE_wvo_ch.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Feb 26 2025, 16:47 by COMSOL 6.3.0.290. */
public class Bands_TE_wvo_ch {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\oldcomsolmodels");

    model.label("Bands_TE_wvo.mph");

    model.param().set("kx", "0");

    model.component().create("ucell", false);

    model.component("ucell").geom().create("ucell", 3);

    model.component("ucell").label("Unit cell FEM simulation");

    model.component("ucell").curvedInterior(false);

    model.component("ucell").mesh().create("mesh");

    model.component("ucell").geom("ucell").label("Unit Cell");
    model.component("ucell").geom("ucell").geomRep("comsol");
    model.component("ucell").geom("ucell").create("ucellWP", "WorkPlane");
    model.component("ucell").geom("ucell").feature("ucellWP").set("quickz", -3.340505450048125E-7);
    model.component("ucell").geom("ucell").feature("ucellWP").geom().create("ucellplane", "Rectangle");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane")
         .set("size", new double[]{5.284957734894248E-7, 4.6780941951086316E-7});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane")
         .set("pos", new int[]{0, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().create("hole_1", "Ellipse");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_1")
         .set("semiaxes", new double[]{9.859973752716069E-8, 2.8923692684322615E-7});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_1").set("pos", new int[]{0, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().create("hole_2", "Ellipse");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_2")
         .set("semiaxes", new double[]{9.859973752716069E-8, 2.8923692684322615E-7});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_2")
         .set("pos", new double[]{5.284957734894248E-7, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().create("ucellComp", "Compose");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellComp")
         .set("formula", "ucellplane - hole_1 - hole_2");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellComp").selection("input")
         .set("ucellplane", "hole_1", "hole_2");
    model.component("ucell").geom("ucell").create("ucellHoles", "Extrude");
    model.component("ucell").geom("ucell").feature("ucellHoles").setIndex("distance", "6.68101090009625E-7", 0);
    model.component("ucell").geom("ucell").feature("ucellHoles").selection("input").set("ucellWP");
    model.component("ucell").geom("ucell").create("ucellTriWP", "WorkPlane");
    model.component("ucell").geom("ucell").feature("ucellTriWP").set("planetype", "coordinates");
    model.component("ucell").geom("ucell").feature("ucellTriWP")
         .set("genpoints", new double[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 1}});
    model.component("ucell").geom("ucell").feature("ucellTriWP").geom().create("ucellTri", "Polygon");
    model.component("ucell").geom("ucell").feature("ucellTriWP").geom().feature("ucellTri")
         .set("x", new double[]{0, 0, 4.6780941951086316E-7});
    model.component("ucell").geom("ucell").feature("ucellTriWP").geom().feature("ucellTri")
         .set("y", new double[]{-3.340505450048125E-7, 3.340505450048125E-7, 3.340505450048125E-7});
    model.component("ucell").geom("ucell").create("ucellTriExt", "Extrude");
    model.component("ucell").geom("ucell").feature("ucellTriExt").setIndex("distance", "5.284957734894248E-7", 0);
    model.component("ucell").geom("ucell").feature("ucellTriExt").selection("input").set("ucellTriWP");
    model.component("ucell").geom("ucell").create("ucellHolesTri", "Compose");
    model.component("ucell").geom("ucell").feature("ucellHolesTri").set("formula", "ucellTriExt * ucellHoles");
    model.component("ucell").geom("ucell").create("cyl_cut_wp", "WorkPlane");
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").set("quickplane", "xz");
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").geom().create("cyl_cut", "Rectangle");
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").geom().feature("cyl_cut")
         .set("size", new double[]{5.284957734894248E-7, 1.55E-6});
    model.component("ucell").geom("ucell").feature("cyl_cut_wp").geom().feature("cyl_cut")
         .set("pos", new int[]{0, 0});
    model.component("ucell").geom("ucell").create("air_cyl", "Revolve");
    model.component("ucell").geom("ucell").feature("air_cyl").set("angle1", -180);
    model.component("ucell").geom("ucell").feature("air_cyl").set("angle2", 0);
    model.component("ucell").geom("ucell").feature("air_cyl").set("axis", new int[]{1, 0});
    model.component("ucell").geom("ucell").feature("air_cyl").selection("input").set("cyl_cut_wp");
    model.component("ucell").geom("ucell").create("ucellHolesAir", "Compose");
    model.component("ucell").geom("ucell").feature("ucellHolesAir").set("formula", "ucellHolesTri + air_cyl");
    model.component("ucell").geom("ucell").create("XsymSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("XsymSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("XsymSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XsymSel").set("xmax", 1.0E-8);
    model.component("ucell").geom("ucell").feature("XsymSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XsymSel").set("ymax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("XsymSel").set("zmin", -1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("XsymSel").set("zmax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("XsymSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").create("XendSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("XendSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("XendSel").set("xmin", 5.184957734894248E-7);
    model.component("ucell").geom("ucell").feature("XendSel").set("xmax", 5.384957734894248E-7);
    model.component("ucell").geom("ucell").feature("XendSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("XendSel").set("ymax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("XendSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").create("YsymSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("YsymSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("YsymSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("YsymSel").set("xmax", 5.384957734894248E-7);
    model.component("ucell").geom("ucell").feature("YsymSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("YsymSel").set("ymax", 1.0E-8);
    model.component("ucell").geom("ucell").feature("YsymSel").set("zmin", -1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("YsymSel").set("zmax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("YsymSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").create("cylCurvSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("xmin", 1.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("xmax", 2.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("ymin", 1.54E-6);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("ymax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("zmin", 1.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel").set("zmax", 2.0E-8);
    model.component("ucell").geom("ucell").create("cylCurvSel2", "BoxSelection");
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("xmin", 1.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("xmax", 2.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("ymin", 1.54E-6);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("ymax", 1.5599999999999999E-6);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("zmin", -2.0E-8);
    model.component("ucell").geom("ucell").feature("cylCurvSel2").set("zmax", -1.0E-8);
    model.component("ucell").geom("ucell").create("ucellSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("ucellSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("ucellSel").set("xmax", 5.384957734894248E-7);
    model.component("ucell").geom("ucell").feature("ucellSel").set("ymin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("ucellSel").set("ymax", 4.778094195108631E-7);
    model.component("ucell").geom("ucell").feature("ucellSel").set("zmin", -3.440505450048125E-7);
    model.component("ucell").geom("ucell").feature("ucellSel").set("zmax", 3.440505450048125E-7);
    model.component("ucell").geom("ucell").feature("ucellSel").set("condition", "inside");
    model.component("ucell").geom("ucell").create("cylSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("cylSel").set("xmin", -1.0E-8);
    model.component("ucell").geom("ucell").feature("cylSel").set("xmax", 5.384957734894248E-7);
    model.component("ucell").geom("ucell").feature("cylSel").set("ymin", 4.778094195108631E-7);
    model.component("ucell").geom("ucell").feature("cylSel").set("ymax", 4.878094195108631E-7);
    model.component("ucell").geom("ucell").feature("cylSel").set("zmin", -3.440505450048125E-7);
    model.component("ucell").geom("ucell").feature("cylSel").set("zmax", 3.440505450048125E-7);
    model.component("ucell").geom("ucell").run();

    model.view().create("view5", 3);
    model.view().create("view6", 3);

    model.component("ucell").material().create("diamond", "Common");
    model.component("ucell").material().create("air", "Common");
    model.component("ucell").material("diamond").selection().set(2);
    model.component("ucell").material("diamond").propertyGroup().create("bMat_ref", "def", "Refractive index");
    model.component("ucell").material("air").selection().set(1);
    model.component("ucell").material("air").propertyGroup().create("air_ref", "def", "Refractive index");

    model.component("ucell").physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", "ucell");
    model.component("ucell").physics("ewfd").create("pc1", "PeriodicCondition", 2);
    model.component("ucell").physics("ewfd").feature("pc1").selection().set(1, 4, 7, 14, 15, 16);
    model.component("ucell").physics("ewfd").create("pmc1", "PerfectMagneticConductor", 2);
    model.component("ucell").physics("ewfd").create("sctr1", "Scattering", 2);
    model.component("ucell").physics("ewfd").feature("sctr1").selection().set(3, 6);

    model.component("ucell").mesh("mesh").create("ftri2", "FreeTri");
    model.component("ucell").mesh("mesh").create("cpf1", "CopyFace");
    model.component("ucell").mesh("mesh").create("ftet1", "FreeTet");
    model.component("ucell").mesh("mesh").feature("ftri2").selection().set(1, 4, 7);
    model.component("ucell").mesh("mesh").feature("ftet1").selection().geom("ucell", 3);
    model.component("ucell").mesh("mesh").feature("ftet1").selection().set(1, 2);
    model.component("ucell").mesh("mesh").feature("ftet1").create("size1", "Size");

    model.component("ucell").material("diamond").label("diamond");
    model.component("ucell").material("diamond").propertyGroup("def")
         .set("electricconductivity", new String[]{"1e-12[S/m]", "0", "0", "0", "1e-12[S/m]", "0", "0", "0", "1e-12[S/m]"});
    model.component("ucell").material("diamond").propertyGroup("def")
         .set("relpermittivity", new String[]{"5.692996000000001", "0", "0", "0", "5.692996000000001", "0", "0", "0", "5.692996000000001"});
    model.component("ucell").material("diamond").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("ucell").material("diamond").propertyGroup("bMat_ref").set("n", "2.386");
    model.component("ucell").material("air").label("Air");
    model.component("ucell").material("air").propertyGroup("def")
         .set("electricconductivity", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0"});
    model.component("ucell").material("air").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("ucell").material("air").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("ucell").material("air").propertyGroup("air_ref").set("n", "1");

    model.component("ucell").physics("ewfd").feature("wee1").set("DisplacementFieldModel", "RelativePermittivity");
    model.component("ucell").physics("ewfd").feature("wee1").set("minput_frequency_src", "userdef");
    model.component("ucell").physics("ewfd").feature("wee1").set("minput_frequency", "root.freq");
    model.component("ucell").physics("ewfd").feature("wee1").set("minput_temperature_src", "userdef");
    model.component("ucell").physics("ewfd").feature("pc1").set("PeriodicType", "Floquet");
    model.component("ucell").physics("ewfd").feature("pc1").set("kFloquet", new String[][]{{"kx"}, {"0"}, {"0"}});

    model.component("ucell").mesh("mesh").feature("size").set("hauto", 3);
    model.component("ucell").mesh("mesh").feature("cpf1").selection("source").set(1, 4, 7);
    model.component("ucell").mesh("mesh").feature("cpf1").selection("destination").set(14, 15, 16);
    model.component("ucell").mesh("mesh").feature("ftet1").set("optcurved", false);
    model.component("ucell").mesh("mesh").feature("ftet1").feature("size1").set("hauto", 3);
    model.component("ucell").mesh("mesh").run();

    model.study().create("study");
    model.study("study").create("std_param", "Parametric");
    model.study("study").create("std_eigv", "Eigenfrequency");

    model.batch().create("pbatch", "Parametric");
    model.batch("pbatch").create("pbatch_solseq", "Solutionseq");
    model.batch("pbatch").study("study");

    model.sol().create("solv");
    model.sol("solv").attach("study");
    model.sol("solv").create("solv_stdstep", "StudyStep");
    model.sol("solv").create("solv_vars", "Variables");
    model.sol("solv").create("solv_eigv", "Eigenvalue");
    model.sol().create("psolv");
    model.sol("psolv").study("study");

    model.result().dataset().create("dset", "Solution");
    model.result().dataset().create("pdset", "Solution");
    model.result().dataset().create("sec_Yeven", "Sector3D");
    model.result().dataset().create("sec_Yodd", "Sector3D");
    model.result().dataset("pdset").set("solution", "psolv");
    model.result().dataset("sec_Yeven").set("data", "pdset");
    model.result().dataset("sec_Yodd").set("data", "pdset");
    model.result().dataset().remove("dset1");
    model.result().dataset().remove("dset2");
    model.result().create("Enormplt", "PlotGroup3D");
    model.result().create("Eyplt", "PlotGroup3D");
    model.result().create("Ezplt", "PlotGroup3D");
    model.result("Enormplt").set("data", "sec_Yeven");
    model.result("Enormplt").create("Enormplt_slc", "Slice");
    model.result("Eyplt").set("data", "sec_Yeven");
    model.result("Eyplt").create("Eyplt_slc", "Slice");
    model.result("Eyplt").feature("Eyplt_slc").set("expr", "ewfd.Ey");
    model.result("Ezplt").set("data", "sec_Yodd");
    model.result("Ezplt").create("Ezplt_slc", "Slice");
    model.result("Ezplt").feature("Ezplt_slc").set("expr", "ewfd.Ez");

    model.study("study").feature("std_param").set("pname", new String[]{"kx"});
    model.study("study").feature("std_param")
         .set("plistarr", new String[]{"2377761.7996, 2496649.8895, 2615537.9795, 2734426.0695, 2853314.1595, 2972202.2495, 3091090.3394, 3209978.4294, 3328866.5194, 3447754.6094, 3566642.6994, 3685530.7893, 3804418.8793, 3923306.9693, 4042195.0593, 4161083.1492, 4279971.2392, 4398859.3292, 4517747.4192, 4636635.5092, 4755523.5991, 4874411.6891, 4993299.7791, 5112187.8691, 5231075.959, 5349964.049, 5468852.139, 5587740.229, 5706628.319, 5825516.4089, 5944404.4989"});
    model.study("study").feature("std_param").set("punit", new String[]{""});
    model.study("study").feature("std_eigv").set("neigs", 4);
    model.study("study").feature("std_eigv").set("neigsactive", true);
    model.study("study").feature("std_eigv").set("eigunit", "Hz");
    model.study("study").feature("std_eigv").set("shift", "100000000000000");
    model.study("study").feature("std_eigv").set("eigwhich", "lr");

    model.batch("pbatch").set("control", "std_param");
    model.batch("pbatch").set("pname", new String[]{"kx"});
    model.batch("pbatch")
         .set("plistarr", new String[]{"2377761.7996, 2496649.8895, 2615537.9795, 2734426.0695, 2853314.1595, 2972202.2495, 3091090.3394, 3209978.4294, 3328866.5194, 3447754.6094, 3566642.6994, 3685530.7893, 3804418.8793, 3923306.9693, 4042195.0593, 4161083.1492, 4279971.2392, 4398859.3292, 4517747.4192, 4636635.5092, 4755523.5991, 4874411.6891, 4993299.7791, 5112187.8691, 5231075.959, 5349964.049, 5468852.139, 5587740.229, 5706628.319, 5825516.4089, 5944404.4989"});
    model.batch("pbatch").set("punit", new String[]{""});
    model.batch("pbatch").set("err", true);
    model.batch("pbatch").feature("pbatch_solseq").set("seq", "solv");
    model.batch("pbatch").feature("pbatch_solseq").set("psol", "psolv");
    model.batch("pbatch").feature("pbatch_solseq").set("keeprom", false);
    model.batch("pbatch").feature("pbatch_solseq")
         .set("param", new String[]{"\"kx\",\"2377761.7996\"", "\"kx\",\"2496649.8895\"", "\"kx\",\"2615537.9795\"", "\"kx\",\"2734426.0695\"", "\"kx\",\"2853314.1595\"", "\"kx\",\"2972202.2495\"", "\"kx\",\"3091090.3394\"", "\"kx\",\"3209978.4294\"", "\"kx\",\"3328866.5194\"", "\"kx\",\"3447754.6094\"", 
         "\"kx\",\"3566642.6994\"", "\"kx\",\"3685530.7893\"", "\"kx\",\"3804418.8793\"", "\"kx\",\"3923306.9693\"", "\"kx\",\"4042195.0593\"", "\"kx\",\"4161083.1492\"", "\"kx\",\"4279971.2392\"", "\"kx\",\"4398859.3292\"", "\"kx\",\"4517747.4192\"", "\"kx\",\"4636635.5092\"", 
         "\"kx\",\"4755523.5991\"", "\"kx\",\"4874411.6891\"", "\"kx\",\"4993299.7791\"", "\"kx\",\"5112187.8691\"", "\"kx\",\"5231075.959\"", "\"kx\",\"5349964.049\"", "\"kx\",\"5468852.139\"", "\"kx\",\"5587740.229\"", "\"kx\",\"5706628.319\"", "\"kx\",\"5825516.4089\"", 
         "\"kx\",\"5944404.4989\""});
    model.batch("pbatch").attach("study");

    model.sol("solv").feature("solv_stdstep").label("Compile Equations: Eigenfrequency");
    model.sol("solv").feature("solv_vars").label("Dependent Variables 1");
    model.sol("solv").feature("solv_eigv").label("Eigenvalue Solver 1");
    model.sol("solv").feature("solv_eigv").set("neigs", 4);
    model.sol("solv").feature("solv_eigv").set("eigunit", "Hz");
    model.sol("solv").feature("solv_eigv").set("shift", "100000000000000");
    model.sol("solv").feature("solv_eigv").set("eigwhich", "si");
    model.sol("solv").feature("solv_eigv").set("eigref", "100000000000000");
    model.sol("solv").feature("solv_eigv").feature("dDef").label("Direct 1");
    model.sol("solv").feature("solv_eigv").feature("dDef").set("linsolver", "spooles");
    model.sol("solv").feature("solv_eigv").feature("dDef").set("thresh", 0.1);
    model.sol("solv").feature("solv_eigv").feature("aDef").label("Advanced 1");

    model.study("study").runNoGen();

    model.result().dataset("sec_Yeven").label("Full unit cell - Y even");
    model.result().dataset("sec_Yeven").set("trans", "rotrefl");
    model.result().dataset("sec_Yodd").label("Full unit cell - Y odd");
    model.result().dataset("sec_Yodd").set("trans", "rotrefl");
    model.result().dataset("sec_Yodd").set("reflinv", true);
    model.result("Enormplt").set("titletype", "none");
    model.result("Enormplt").feature("Enormplt_slc").set("quickxmethod", "coord");
    model.result("Enormplt").feature("Enormplt_slc").set("quickx", 2.642478867447124E-7);
    model.result("Enormplt").feature("Enormplt_slc").set("rangecoloractive", true);
    model.result("Enormplt").feature("Enormplt_slc").set("rangecolormax", 1.1314596846080391E8);
    model.result("Enormplt").feature("Enormplt_slc").set("rangedataactive", true);
    model.result("Enormplt").feature("Enormplt_slc").set("rangedatamax", 1.1314596846080391E8);
    model.result("Enormplt").feature("Enormplt_slc").set("colortable", "RainbowClassic");
    model.result("Enormplt").feature("Enormplt_slc").set("resolution", "normal");
    model.result("Eyplt").set("titletype", "none");
    model.result("Eyplt").feature("Eyplt_slc").set("quickxmethod", "coord");
    model.result("Eyplt").feature("Eyplt_slc").set("quickx", 2.642478867447124E-7);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecoloractive", true);
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormin", "-6E7");
    model.result("Eyplt").feature("Eyplt_slc").set("rangecolormax", "6E7");
    model.result("Eyplt").feature("Eyplt_slc").set("colortable", "WaveLightClassic");
    model.result("Eyplt").feature("Eyplt_slc").set("resolution", "normal");
    model.result("Ezplt").set("titletype", "none");
    model.result("Ezplt").feature("Ezplt_slc").set("quickxmethod", "coord");
    model.result("Ezplt").feature("Ezplt_slc").set("quickx", 2.642478867447124E-7);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecoloractive", true);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecolormin", -1.098722542429922E8);
    model.result("Ezplt").feature("Ezplt_slc").set("rangecolormax", 1.098722542429922E8);
    model.result("Ezplt").feature("Ezplt_slc").set("rangedataactive", true);
    model.result("Ezplt").feature("Ezplt_slc").set("rangedatamin", -1.098722542429922E8);
    model.result("Ezplt").feature("Ezplt_slc").set("rangedatamax", 1.098722542429922E8);
    model.result("Ezplt").feature("Ezplt_slc").set("colortable", "WaveLightClassic");
    model.result("Ezplt").feature("Ezplt_slc").set("resolution", "normal");

    return model;
  }

  public static void main(String[] args) {
    run();
  }

}
