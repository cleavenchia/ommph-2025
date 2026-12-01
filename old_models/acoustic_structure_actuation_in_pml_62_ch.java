/*
 * acoustic_structure_actuation_in_pml_62_ch.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Sep 2 2025, 00:34 by COMSOL 6.3.0.290. */
public class acoustic_structure_actuation_in_pml_62_ch {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\comsolexamples\\pml");

    model.label("acoustic_structure_actuation_in_pml_62.mph");

    model.param().set("W", "5[mm]");

    model.component().create("comp1", true);

    model.component("comp1").geom().create("geom1", 3);

    model.result().table().create("tbl1", "Table");
    model.result().table().create("mrkvl1", "Table");
    model.result().table().create("mrkvl2", "Table");
    model.result().evaluationGroup().create("eg1", "EvaluationGroup");
    model.result().evaluationGroup("eg1").create("av1", "AvVolume");
    model.result().evaluationGroup("eg1").create("av2", "AvVolume");

    model.component("comp1").func().create("an1", "Analytic");

    model.component("comp1").mesh().create("mesh1");

    model.component("comp1").geom("geom1").lengthUnit("mm");
    model.component("comp1").geom("geom1").geomRep("comsol");
    model.component("comp1").geom("geom1").create("blk1", "Block");
    model.component("comp1").geom("geom1").feature("blk1").set("size", new String[]{"W", "1", "3"});
    model.component("comp1").geom("geom1").feature("blk1").set("layername", new String[]{"Layer 1"});
    model.component("comp1").geom("geom1").feature("blk1").setIndex("layer", "1", 0);
    model.component("comp1").geom("geom1").feature("blk1").set("layerleft", true);
    model.component("comp1").geom("geom1").feature("blk1").set("layerright", true);
    model.component("comp1").geom("geom1").feature("blk1").set("layertop", true);
    model.component("comp1").geom("geom1").create("cyl1", "Cylinder");
    model.component("comp1").geom("geom1").feature("cyl1").set("r", 0.9);
    model.component("comp1").geom("geom1").feature("cyl1").set("pos", new double[]{0, 0, 1.5});
    model.component("comp1").geom("geom1").feature("cyl1").set("axis", new int[]{0, 1, 0});
    model.component("comp1").geom("geom1").create("uni1", "Union");
    model.component("comp1").geom("geom1").feature("uni1").selection("input").set("blk1", "cyl1");
    model.component("comp1").geom("geom1").create("del1", "Delete");
    model.component("comp1").geom("geom1").feature("del1").selection("input").init(3);
    model.component("comp1").geom("geom1").feature("del1").selection("input").set("uni1(1)", 1);
    model.component("comp1").geom("geom1").create("cmd1", "CompositeDomains");
    model.component("comp1").geom("geom1").feature("cmd1").selection("input").set("fin(1)", 2, 3, 4, 6);
    model.component("comp1").geom("geom1").run();

    model.component("comp1").material().create("mat1", "Common");
    model.component("comp1").material().create("mat2", "Common");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("eta", "Piecewise");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("Cp", "Piecewise");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("rho", "Piecewise");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("k", "Piecewise");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("cs", "Interpolation");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("an1", "Analytic");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("an2", "Analytic");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("an3", "Analytic");
    model.component("comp1").material("mat2").selection().set(1, 3, 4, 6, 7, 9);
    model.component("comp1").material("mat2").propertyGroup()
         .create("Enu", "Enu", "Young's modulus and Poisson's ratio");
    model.component("comp1").material("mat2").propertyGroup()
         .create("RefractiveIndex", "RefractiveIndex", "Refractive index");

    model.component("comp1").coordSystem().create("pml1", "PML");
    model.component("comp1").coordSystem("pml1").selection().set(7, 8, 9);

    model.component("comp1").physics().create("acpr", "PressureAcoustics", "geom1");
    model.component("comp1").physics("acpr").selection().set(2, 5, 8);
    model.component("comp1").physics("acpr").create("sym1", "Symmetry", 2);
    model.component("comp1").physics("acpr").feature("sym1").selection().set(4, 43);
    model.component("comp1").physics().create("solid", "SolidMechanics", "geom1");
    model.component("comp1").physics("solid").selection().set(1, 3, 4, 6, 7, 9);
    model.component("comp1").physics("solid").create("disp1", "Displacement2", 2);
    model.component("comp1").physics("solid").feature("disp1").selection().set(3, 10, 18, 31);
    model.component("comp1").physics("solid").create("sym1", "SymmetrySolid", 2);
    model.component("comp1").physics("solid").feature("sym1").selection().set(1, 4, 7, 42, 44);

    model.component("comp1").multiphysics().create("asb1", "AcousticStructureBoundary", 2);
    model.component("comp1").multiphysics("asb1").selection()
         .set(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44);

    model.component("comp1").mesh("mesh1").create("size1", "Size");
    model.component("comp1").mesh("mesh1").create("se1", "SizeExpression");
    model.component("comp1").mesh("mesh1").create("dis1", "Distribution");
    model.component("comp1").mesh("mesh1").create("ftet1", "FreeTet");
    model.component("comp1").mesh("mesh1").create("swe1", "Sweep");
    model.component("comp1").mesh("mesh1").feature("size1").selection().geom("geom1", 3);
    model.component("comp1").mesh("mesh1").feature("size1").selection().set(2, 5);
    model.component("comp1").mesh("mesh1").feature("se1").selection().geom("geom1", 3);
    model.component("comp1").mesh("mesh1").feature("se1").selection().set(5);
    model.component("comp1").mesh("mesh1").feature("dis1").selection().geom("geom1", 1);
    model.component("comp1").mesh("mesh1").feature("dis1").selection().set(45, 48, 51, 53, 55, 57, 59, 60);
    model.component("comp1").mesh("mesh1").feature("ftet1").selection().geom("geom1", 3);
    model.component("comp1").mesh("mesh1").feature("ftet1").selection().set(1, 2, 3, 4, 5, 6);
    model.component("comp1").mesh("mesh1").feature("swe1").selection().geom("geom1", 3);
    model.component("comp1").mesh("mesh1").feature("swe1").selection().set(7, 8, 9);
    model.component("comp1").mesh("mesh1").feature("swe1").create("dis1", "Distribution");

    model.result().table("tbl1").comments("Volume Average 1 {av1}");
    model.result().table("mrkvl1").label("Maximum and Minimum Values");
    model.result().table("mrkvl1").comments("Marker");
    model.result().table("mrkvl2").label("Maximum and Minimum Values 1");
    model.result().table("mrkvl2").comments("Marker");

    model.component("comp1").material("mat1").label("Water, liquid");
    model.component("comp1").material("mat1").set("family", "water");
    model.component("comp1").material("mat1").propertyGroup("def").func("eta").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("def").func("eta")
         .set("pieces", new String[][]{{"273.15", "413.15", "1.3799566804-0.021224019151*T^1+1.3604562827E-4*T^2-4.6454090319E-7*T^3+8.9042735735E-10*T^4-9.0790692686E-13*T^5+3.8457331488E-16*T^6"}, {"413.15", "553.75", "0.00401235783-2.10746715E-5*T^1+3.85772275E-8*T^2-2.39730284E-11*T^3"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("eta").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("def").func("eta").set("fununit", "Pa*s");
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp")
         .set("pieces", new String[][]{{"273.15", "553.75", "12010.1471-80.4072879*T^1+0.309866854*T^2-5.38186884E-4*T^3+3.62536437E-7*T^4"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp").set("fununit", "J/(kg*K)");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho").set("smooth", "contd1");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("pieces", new String[][]{{"273.15", "293.15", "0.000063092789034*T^3-0.060367639882855*T^2+18.9229382407066*T-950.704055329848"}, {"293.15", "373.15", "0.000010335053319*T^3-0.013395065634452*T^2+4.969288832655160*T+432.257114008512"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("rho").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho").set("fununit", "kg/m^3");
    model.component("comp1").material("mat1").propertyGroup("def").func("k").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("def").func("k")
         .set("pieces", new String[][]{{"273.15", "553.75", "-0.869083936+0.00894880345*T^1-1.58366345E-5*T^2+7.97543259E-9*T^3"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("k").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("def").func("k").set("fununit", "W/(m*K)");
    model.component("comp1").material("mat1").propertyGroup("def").func("cs")
         .set("table", new String[][]{{"273", "1403"}, 
         {"278", "1427"}, 
         {"283", "1447"}, 
         {"293", "1481"}, 
         {"303", "1507"}, 
         {"313", "1526"}, 
         {"323", "1541"}, 
         {"333", "1552"}, 
         {"343", "1555"}, 
         {"353", "1555"}, 
         {"363", "1550"}, 
         {"373", "1543"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("cs").set("interp", "piecewisecubic");
    model.component("comp1").material("mat1").propertyGroup("def").func("cs").set("fununit", new String[]{"m/s"});
    model.component("comp1").material("mat1").propertyGroup("def").func("cs").set("argunit", new String[]{"K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("funcname", "alpha_p");
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("expr", "-1/rho(T)*d(rho(T),T)");
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("args", new String[]{"T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("fununit", "1/K");
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("argunit", new String[]{"K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("plotfixedvalue", new String[]{"273.15"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("plotargs", new String[][]{{"T", "273.15", "373.15"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("funcname", "gamma_w");
    model.component("comp1").material("mat1").propertyGroup("def").func("an2")
         .set("expr", "1+(T/Cp(T))*(alpha_p(T)*cs(T))^2");
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("args", new String[]{"T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("fununit", "1");
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("argunit", new String[]{"K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2")
         .set("plotfixedvalue", new String[]{"273.15"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2")
         .set("plotargs", new String[][]{{"T", "273.15", "373.15"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("an3").set("funcname", "muB");
    model.component("comp1").material("mat1").propertyGroup("def").func("an3").set("expr", "2.79*eta(T)");
    model.component("comp1").material("mat1").propertyGroup("def").func("an3").set("args", new String[]{"T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an3").set("fununit", "Pa*s");
    model.component("comp1").material("mat1").propertyGroup("def").func("an3").set("argunit", new String[]{"K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an3")
         .set("plotfixedvalue", new String[]{"273.15"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an3")
         .set("plotargs", new String[][]{{"T", "273.15", "553.75"}});
    model.component("comp1").material("mat1").propertyGroup("def").set("thermalexpansioncoefficient", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("bulkviscosity", "");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"alpha_p(T)", "0", "0", "0", "alpha_p(T)", "0", "0", "0", "alpha_p(T)"});
    model.component("comp1").material("mat1").propertyGroup("def").set("bulkviscosity", "muB(T)");
    model.component("comp1").material("mat1").propertyGroup("def").set("dynamicviscosity", "eta(T)");
    model.component("comp1").material("mat1").propertyGroup("def").set("ratioofspecificheat", "gamma_w(T)");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("electricconductivity", new String[]{"5.5e-6[S/m]", "0", "0", "0", "5.5e-6[S/m]", "0", "0", "0", "5.5e-6[S/m]"});
    model.component("comp1").material("mat1").propertyGroup("def").set("heatcapacity", "Cp(T)");
    model.component("comp1").material("mat1").propertyGroup("def").set("density", "rho(T)");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("thermalconductivity", new String[]{"k(T)", "0", "0", "0", "k(T)", "0", "0", "0", "k(T)"});
    model.component("comp1").material("mat1").propertyGroup("def").set("soundspeed", "cs(T)");
    model.component("comp1").material("mat1").propertyGroup("def").addInput("temperature");
    model.component("comp1").material("mat2").label("Silica glass");
    model.component("comp1").material("mat2").set("family", "custom");
    model.component("comp1").material("mat2").set("diffuse", "custom");
    model.component("comp1").material("mat2").set("ambient", "custom");
    model.component("comp1").material("mat2").set("noise", true);
    model.component("comp1").material("mat2").set("fresnel", 0.99);
    model.component("comp1").material("mat2").set("roughness", 0.02);
    model.component("comp1").material("mat2").set("diffusewrap", 0);
    model.component("comp1").material("mat2").set("reflectance", 0);
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("electricconductivity", new String[]{"1e-14[S/m]", "0", "0", "0", "1e-14[S/m]", "0", "0", "0", "1e-14[S/m]"});
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"0.55e-6[1/K]", "0", "0", "0", "0.55e-6[1/K]", "0", "0", "0", "0.55e-6[1/K]"});
    model.component("comp1").material("mat2").propertyGroup("def").set("heatcapacity", "703[J/(kg*K)]");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("relpermittivity", new String[]{"3.75", "0", "0", "0", "3.75", "0", "0", "0", "3.75"});
    model.component("comp1").material("mat2").propertyGroup("def").set("density", "2203[kg/m^3]");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalconductivity", new String[]{"1.38[W/(m*K)]", "0", "0", "0", "1.38[W/(m*K)]", "0", "0", "0", "1.38[W/(m*K)]"});
    model.component("comp1").material("mat2").propertyGroup("Enu").set("E", "73.1[GPa]");
    model.component("comp1").material("mat2").propertyGroup("Enu").set("nu", "0.17");
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex")
         .set("n", new String[]{"1.45", "0", "0", "0", "1.45", "0", "0", "0", "1.45"});

    model.component("comp1").coordSystem("pml1").set("wavelengthSourceType", "userDefined");
    model.component("comp1").coordSystem("pml1").set("typicalWavelength", "3[mm]");
    model.component("comp1").coordSystem("pml1").set("PMLgamma", "3");

    model.component("comp1").physics("solid").feature("dcnt1")
         .set("pn", "((min(1e-3*(5^niterCMP),1))*solid.dcnt1.E_char)/solid.hmin_dst");
    model.component("comp1").physics("solid").feature("disp1")
         .set("Direction", new String[][]{{"prescribed"}, {"prescribed"}, {"prescribed"}});
    model.component("comp1").physics("solid").feature("disp1")
         .set("U0", new String[][]{{"0"}, {"0"}, {"1[\u00b5m]"}});

    model.component("comp1").mesh("mesh1").feature("size").set("hauto", 2);
    model.component("comp1").mesh("mesh1").feature("size1").active(false);
    model.component("comp1").mesh("mesh1").feature("size1").set("hauto", 1);
    model.component("comp1").mesh("mesh1").feature("size1").set("custom", "on");
    model.component("comp1").mesh("mesh1").feature("size1").set("hmax", 0.12);
    model.component("comp1").mesh("mesh1").feature("size1").set("hmaxactive", true);
    model.component("comp1").mesh("mesh1").feature("size1").set("hmin", 0.001);
    model.component("comp1").mesh("mesh1").feature("size1").set("hminactive", false);

    model.sol().create("sol1");

    model.study().create("std1");
    model.study("std1").create("param", "Parametric");
    model.study("std1").create("freq", "Frequency");

    model.component("comp1").mesh("mesh1").feature("se1").set("evaltype", "initialexpression");
    model.component("comp1").mesh("mesh1").feature("se1")
         .set("sizeexpr", "subst(real(acpr.c_c),acpr.freq,freqmax)/freqmax/5");
    model.component("comp1").mesh("mesh1").feature("se1").set("studystep", "std1/freq");
    model.component("comp1").mesh("mesh1").feature("dis1").set("type", "predefined");
    model.component("comp1").mesh("mesh1").feature("dis1").set("elemcount", 8);
    model.component("comp1").mesh("mesh1").feature("swe1").set("facemethod", "quad");
    model.component("comp1").mesh("mesh1").feature("swe1").feature("dis1").set("numelem", 8);

    model.batch().create("p1", "Parametric");
    model.batch("p1").create("so1", "Solutionseq");
    model.batch("p1").study("std1");

    model.sol("sol1").attach("std1");
    model.sol("sol1").create("st1", "StudyStep");
    model.sol("sol1").create("v1", "Variables");
    model.sol("sol1").create("s1", "Stationary");
    model.sol("sol1").feature("s1").create("p1", "Parametric");
    model.sol("sol1").feature("s1").create("fc1", "FullyCoupled");
    model.sol("sol1").feature("s1").create("d1", "Direct");
    model.sol("sol1").feature("s1").create("i1", "Iterative");
    model.sol("sol1").feature("s1").create("i2", "Iterative");
    model.sol("sol1").feature("s1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol1").feature("s1").feature("i1").create("mg2", "Multigrid");
    model.sol("sol1").feature("s1").feature("i1").feature("mg1").set("hybridization", "multi");
    model.sol("sol1").feature("s1").feature("i1").feature("mg2").set("hybridization", "multi");
    model.sol("sol1").feature("s1").feature("i2").create("mg1", "Multigrid");
    model.sol("sol1").feature("s1").feature("i2").create("dp1", "DirectPreconditioner");
    model.sol("sol1").feature("s1").feature("i2").feature("mg1").set("hybridization", "multi");
    model.sol("sol1").feature("s1").feature("i2").feature("dp1").set("hybridization", "multi");
    model.sol("sol1").feature("s1").feature().remove("fcDef");
    model.sol().create("sol3");
    model.sol("sol3").study("std1");
    model.sol("sol3").label("Parametric Solutions 1");

    model.result().dataset().create("dset3", "Solution");
    model.result().dataset("dset3").set("solution", "sol3");
    model.result().dataset().remove("dset2");
    model.result().numerical().create("av1", "AvVolume");
    model.result().numerical("av1").set("data", "dset3");
    model.result().numerical("av1").selection().set(2);
    model.result().create("pg9", "PlotGroup3D");
    model.result().create("pg12", "PlotGroup3D");
    model.result().create("pg13", "PlotGroup1D");
    model.result("pg9").set("data", "dset3");
    model.result("pg9").create("surf1", "Surface");
    model.result("pg9").create("surf2", "Surface");
    model.result("pg9").feature("surf2").set("expr", "acpr.p_t*i");
    model.result("pg9").feature("surf2").create("mrkr1", "Marker");
    model.result("pg12").set("data", "dset3");
    model.result("pg12").create("vol1", "Volume");
    model.result("pg12").feature("vol1").set("expr", "solid.disp");
    model.result("pg12").feature("vol1").create("def", "Deform");
    model.result("pg13").create("tblp1", "Table");

    model.study("std1").feature("param").set("pname", new String[]{"W"});
    model.study("std1").feature("param").set("plistarr", new String[]{"range(2.2[mm],1[mm],15.2[mm])"});
    model.study("std1").feature("param").set("punit", new String[]{"m"});
    model.study("std1").feature("freq").set("plist", "1000[kHz]");

    model.batch("p1").set("control", "param");
    model.batch("p1").set("pname", new String[]{"W"});
    model.batch("p1").set("plistarr", new String[]{"range(2.2[mm],1[mm],15.2[mm])"});
    model.batch("p1").set("punit", new String[]{"m"});
    model.batch("p1").set("err", true);
    model.batch("p1").feature("so1").set("seq", "sol1");
    model.batch("p1").feature("so1").set("psol", "sol3");
    model.batch("p1").feature("so1")
         .set("param", new String[]{"\"W\",\"0.0022\"", "\"W\",\"0.0032\"", "\"W\",\"0.0042\"", "\"W\",\"0.0052\"", "\"W\",\"0.0062\"", "\"W\",\"0.0072\"", "\"W\",\"0.0082\"", "\"W\",\"0.0092\"", "\"W\",\"0.0102\"", "\"W\",\"0.0112\"", 
         "\"W\",\"0.0122\"", "\"W\",\"0.0132\"", "\"W\",\"0.0142\"", "\"W\",\"0.0152\""});
    model.batch("p1").attach("std1");

    model.sol("sol1").feature("st1").label("Compile Equations: Frequency Domain");
    model.sol("sol1").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol1").feature("v1").set("clistctrl", new String[]{"p1"});
    model.sol("sol1").feature("v1").set("cname", new String[]{"freq"});
    model.sol("sol1").feature("v1").set("clist", new String[]{"1000[kHz]"});
    model.sol("sol1").feature("s1").label("Stationary Solver 1.1");
    model.sol("sol1").feature("s1").set("probesel", "none");
    model.sol("sol1").feature("s1").feature("dDef").label("Direct 2");
    model.sol("sol1").feature("s1").feature("aDef").label("Advanced 1");
    model.sol("sol1").feature("s1").feature("aDef").set("cachepattern", true);
    model.sol("sol1").feature("s1").feature("aDef").set("complexfun", true);
    model.sol("sol1").feature("s1").feature("p1").label("Parametric 1.1");
    model.sol("sol1").feature("s1").feature("p1").set("pname", new String[]{"freq"});
    model.sol("sol1").feature("s1").feature("p1").set("plistarr", new String[]{"1000[kHz]"});
    model.sol("sol1").feature("s1").feature("p1").set("punit", new String[]{"Hz"});
    model.sol("sol1").feature("s1").feature("p1").set("pcontinuationmode", "no");
    model.sol("sol1").feature("s1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol1").feature("s1").feature("fc1").set("linsolver", "d1");
    model.sol("sol1").feature("s1").feature("d1").label("Suggested Direct Solver (asb1) (Merged)");
    model.sol("sol1").feature("s1").feature("i1").label("Suggested Iterative Solver (GMRES with GMG) (asb1)");
    model.sol("sol1").feature("s1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg1").set("hybridvar", new String[]{"comp1_p"});
    model.sol("sol1").feature("s1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg2").label("Multigrid 2.1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg2").set("hybridvar", new String[]{"comp1_u"});
    model.sol("sol1").feature("s1").feature("i1").feature("mg2").feature("pr").label("Presmoother 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg2").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg2").feature("po").label("Postsmoother 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg2").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg2").feature("cs").label("Coarse Solver 1");
    model.sol("sol1").feature("s1").feature("i1").feature("mg2").feature("cs").feature("dDef").label("Direct 1");
    model.sol("sol1").feature("s1").feature("i2")
         .label("Suggested Iterative Solver (GMRES with GMG and Direct Precond.) (asb1)");
    model.sol("sol1").feature("s1").feature("i2").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol1").feature("s1").feature("i2").feature("mg1").label("Multigrid 1.1");
    model.sol("sol1").feature("s1").feature("i2").feature("mg1").set("hybridvar", new String[]{"comp1_p"});
    model.sol("sol1").feature("s1").feature("i2").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol1").feature("s1").feature("i2").feature("mg1").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol1").feature("s1").feature("i2").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol1").feature("s1").feature("i2").feature("mg1").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol1").feature("s1").feature("i2").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol1").feature("s1").feature("i2").feature("mg1").feature("cs").feature("dDef").label("Direct 1");
    model.sol("sol1").feature("s1").feature("i2").feature("dp1").label("Direct Preconditioner 1.1");
    model.sol("sol1").feature("s1").feature("i2").feature("dp1").set("mumpsblr", true);
    model.sol("sol1").feature("s1").feature("i2").feature("dp1").set("hybridvar", new String[]{"comp1_u"});

    model.study("std1").runNoGen();

    model.result().numerical("av1").set("table", "tbl1");
    model.result().numerical("av1").set("expr", new String[]{"abs(p)"});
    model.result().numerical("av1").set("unit", new String[]{"Pa"});
    model.result().numerical("av1").set("descr", new String[]{""});
    model.result().numerical("av1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result().numerical("av1").setResult();
    model.result().evaluationGroup("eg1").set("data", "dset3");
    model.result().evaluationGroup("eg1").set("looplevelinput", new String[]{"all", "all"});
    model.result().evaluationGroup("eg1").feature("av1")
         .set("expr", new String[]{"abs(p)", "abs(real(p))", "abs(imag(p))"});
    model.result().evaluationGroup("eg1").feature("av1").set("unit", new String[]{"Pa", "Pa", "Pa"});
    model.result().evaluationGroup("eg1").feature("av1").set("descr", new String[]{"", "", ""});
    model.result().evaluationGroup("eg1").feature("av1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result().evaluationGroup("eg1").feature("av1").selection().set(2);
    model.result().evaluationGroup("eg1").feature("av2").set("expr", new String[]{"abs(solid.disp)"});
    model.result().evaluationGroup("eg1").feature("av2").set("unit", new String[]{"mm"});
    model.result().evaluationGroup("eg1").feature("av2").set("descr", new String[]{""});
    model.result().evaluationGroup("eg1").feature("av2")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result().evaluationGroup("eg1").feature("av2").selection().set(1, 3);
    model.result().evaluationGroup("eg1").run();
    model.result("pg9").label("Acoustic Pressure (acpr) 2");
    model.result("pg9").set("showlegendsmaxmin", true);
    model.result("pg9").set("showlegendsunit", true);
    model.result("pg9").set("plotarrayenable", true);
    model.result("pg9").set("arrayaxis", "z");
    model.result("pg9").feature("surf1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg9").feature("surf1").set("rangecoloractive", true);
    model.result("pg9").feature("surf1").set("rangecolormin", "-3.8E7");
    model.result("pg9").feature("surf1").set("rangecolormax", "3.8E7");
    model.result("pg9").feature("surf1").set("resolution", "normal");
    model.result("pg9").feature("surf2")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg9").feature("surf2").set("rangecoloractive", true);
    model.result("pg9").feature("surf2").set("rangecolormin", "-2E7");
    model.result("pg9").feature("surf2").set("rangecolormax", "2E7");
    model.result("pg9").feature("surf2").set("resolution", "normal");
    model.result("pg9").feature("surf2").feature("mrkr1").set("display", "max");
    model.result("pg9").feature("surf2").feature("mrkr1").set("labelprefix", "max");
    model.result("pg12").label("Displacement");
    model.result("pg12").set("looplevel", new int[]{1, 13});
    model.result("pg12").set("frametype", "spatial");
    model.result("pg12").feature("vol1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg12").feature("vol1").set("colortable", "Prism");
    model.result("pg12").feature("vol1").set("colorscalemode", "linear");
    model.result("pg12").feature("vol1").set("resolution", "custom");
    model.result("pg12").feature("vol1").set("refine", 2);
    model.result("pg12").feature("vol1").set("threshold", "manual");
    model.result("pg12").feature("vol1").set("thresholdvalue", 0.2);
    model.result("pg12").feature("vol1").set("resolution", "custom");
    model.result("pg12").feature("vol1").set("refine", 2);
    model.result("pg12").feature("vol1").feature("def").set("scale", 258.52912085736904);
    model.result("pg12").feature("vol1").feature("def").set("scaleactive", true);
    model.result("pg13").set("xlabel", "W (m)");
    model.result("pg13").set("ylabel", "abs(p) (Pa)");

    return model;
  }

  public static Model run2(Model model) {
    model.result("pg13").set("xlabelactive", false);
    model.result("pg13").set("ylabelactive", false);
    model.result("pg13").feature("tblp1").set("source", "evaluationgroup");
    model.result("pg13").feature("tblp1").set("xaxisdata", 1);
    model.result("pg13").feature("tblp1").set("plotcolumninput", "manual");
    model.result("pg13").feature("tblp1").set("linewidth", "preference");

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    run2(model);
  }

}
