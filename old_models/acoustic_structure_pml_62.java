/*
 * acoustic_structure_pml_62.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Sep 2 2025, 00:32 by COMSOL 6.3.0.290. */
public class acoustic_structure_pml_62 {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\comsolexamples\\pml");

    model.label("acoustic_structure_PML_60.mph");

    model.title("Acoustic-Structure Interaction with a Perfectly Matched Layer (PML)");

    model
         .description("This small tutorial model shows how to set up a model with a solid mechanics and a pressure acoustics domain including a common perfectly matched layer (PML). The PML is used to model an open or infinite domain for both the elastic waves and the pressure waves.");

    model.param().set("fmax", "1500[Hz]");
    model.param().set("c_fluid", "343[m/s]");
    model.param().set("c_solid", "5770[m/s]");
    model.param().set("lambda_min", "c_fluid/fmax");
    model.param().set("lambda_max", "c_solid/fmax");

    model.component().create("comp1", false);

    model.component("comp1").geom().create("geom1", 3);

    model.component("comp1").mesh().create("mesh1");

    model.component("comp1").geom("geom1").geomRep("comsol");
    model.component("comp1").geom("geom1").repairTolType("relative");
    model.component("comp1").geom("geom1").create("blk1", "Block");
    model.component("comp1").geom("geom1").feature("blk1").set("size", new double[]{1, 0.1, 1});
    model.component("comp1").geom("geom1").feature("blk1").set("layername", new String[]{"Layer 1"});
    model.component("comp1").geom("geom1").feature("blk1").setIndex("layer", "0.5", 0);
    model.component("comp1").geom("geom1").feature("blk1").set("layerleft", true);
    model.component("comp1").geom("geom1").feature("fin").set("repairtoltype", "relative");
    model.component("comp1").geom("geom1").run();

    model.component("comp1").selection().create("sel1", "Explicit");
    model.component("comp1").selection("sel1").geom("geom1", 2);
    model.component("comp1").selection("sel1").set(2, 5, 8, 9, 11, 14, 17, 18);
    model.component("comp1").selection("sel1").label("Symmetry");
    model.component("comp1").selection("sel1").set("groupcontang", true);

    model.component("comp1").material().create("mat1", "Common");
    model.component("comp1").material().create("mat2", "Common");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("eta", "Piecewise");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("Cp", "Piecewise");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("rho", "Analytic");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("k", "Piecewise");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("cs", "Analytic");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("an1", "Analytic");
    model.component("comp1").material("mat1").propertyGroup("def").func().create("an2", "Analytic");
    model.component("comp1").material("mat1").propertyGroup().create("RefractiveIndex", "Refractive index");
    model.component("comp1").material("mat1").propertyGroup().create("NonlinearModel", "Nonlinear model");
    model.component("comp1").material("mat2").selection().set(1, 3);
    model.component("comp1").material("mat2").propertyGroup().create("Enu", "Young's modulus and Poisson's ratio");

    model.component("comp1").coordSystem().create("pml1", "PML");
    model.component("comp1").coordSystem("pml1").selection().set(3, 4);

    model.component("comp1").physics().create("acpr", "PressureAcoustics", "geom1");
    model.component("comp1").physics("acpr").selection().set(2, 4);
    model.component("comp1").physics("acpr").create("sym1", "Symmetry", 2);
    model.component("comp1").physics("acpr").feature("sym1").selection().named("sel1");
    model.component("comp1").physics("acpr").create("nvel1", "NormalVelocity", 2);
    model.component("comp1").physics("acpr").feature("nvel1").selection().set(4);
    model.component("comp1").physics().create("solid", "SolidMechanics", "geom1");
    model.component("comp1").physics("solid").selection().set(1, 3);
    model.component("comp1").physics("solid").create("sym1", "SymmetrySolid", 2);
    model.component("comp1").physics("solid").feature("sym1").selection().named("sel1");
    model.component("comp1").physics("solid").create("vel1", "Velocity", 2);
    model.component("comp1").physics("solid").feature("vel1").selection().set(1);

    model.component("comp1").multiphysics().create("asb1", "AcousticStructureBoundary", 2);
    model.component("comp1").multiphysics("asb1").selection().all();

    model.component("comp1").mesh("mesh1").create("ftri1", "FreeTri");
    model.component("comp1").mesh("mesh1").create("map1", "Map");
    model.component("comp1").mesh("mesh1").create("swe1", "Sweep");
    model.component("comp1").mesh("mesh1").feature("ftri1").selection().set(2, 5);
    model.component("comp1").mesh("mesh1").feature("map1").selection().set(11, 14);
    model.component("comp1").mesh("mesh1").feature("map1").create("dis1", "Distribution");
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis1").selection().set(19);
    model.component("comp1").mesh("mesh1").feature("swe1").create("dis1", "Distribution");

    model.thermodynamics().label("Thermodynamics Package");

    model.component("comp1").material("mat1").label("Air");
    model.component("comp1").material("mat1").set("family", "air");
    model.component("comp1").material("mat1").propertyGroup("def").func("eta").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("def").func("eta")
         .set("pieces", new String[][]{{"200.0", "1600.0", "-8.38278E-7+8.35717342E-8*T^1-7.69429583E-11*T^2+4.6437266E-14*T^3-1.06585607E-17*T^4"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("eta").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("def").func("eta").set("fununit", "Pa*s");
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp")
         .set("pieces", new String[][]{{"200.0", "1600.0", "1047.63657-0.372589265*T^1+9.45304214E-4*T^2-6.02409443E-7*T^3+1.2858961E-10*T^4"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("def").func("Cp").set("fununit", "J/(kg*K)");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("expr", "pA*0.02897/R_const[K*mol/J]/T");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho").set("args", new String[]{"pA", "T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("rho").set("dermethod", "manual");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("argders", new String[][]{{"pA", "d(pA*0.02897/R_const/T,pA)"}, {"T", "d(pA*0.02897/R_const/T,T)"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("rho").set("fununit", "kg/m^3");
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("argunit", new String[]{"Pa", "K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("plotaxis", new String[]{"on", "on"});
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("plotfixedvalue", new String[]{"0", "0"});
    model.component("comp1").material("mat1").propertyGroup("def").func("rho")
         .set("plotargs", new String[][]{{"pA", "0", "1"}, {"T", "0", "1"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("k").set("arg", "T");
    model.component("comp1").material("mat1").propertyGroup("def").func("k")
         .set("pieces", new String[][]{{"200.0", "1600.0", "-0.00227583562+1.15480022E-4*T^1-7.90252856E-8*T^2+4.11702505E-11*T^3-7.43864331E-15*T^4"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("k").set("argunit", "K");
    model.component("comp1").material("mat1").propertyGroup("def").func("k").set("fununit", "W/(m*K)");
    model.component("comp1").material("mat1").propertyGroup("def").func("cs")
         .set("expr", "sqrt(1.4*R_const[K*mol/J]/0.02897*T)");
    model.component("comp1").material("mat1").propertyGroup("def").func("cs").set("args", new String[]{"T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("cs").set("dermethod", "manual");
    model.component("comp1").material("mat1").propertyGroup("def").func("cs").set("fununit", "m/s");
    model.component("comp1").material("mat1").propertyGroup("def").func("cs").set("argunit", new String[]{"K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("cs")
         .set("plotfixedvalue", new String[]{"273.15"});
    model.component("comp1").material("mat1").propertyGroup("def").func("cs")
         .set("plotargs", new String[][]{{"T", "273.15", "373.15"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("funcname", "alpha_p");
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("expr", "-1/rho(pA,T)*d(rho(pA,T),T)");
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("args", new String[]{"pA", "T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1").set("fununit", "1/K");
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("argunit", new String[]{"Pa", "K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("plotaxis", new String[]{"off", "on"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("plotfixedvalue", new String[]{"101325", "273.15"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an1")
         .set("plotargs", new String[][]{{"pA", "101325", "101325"}, {"T", "273.15", "373.15"}});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("funcname", "muB");
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("expr", "0.6*eta(T)");
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("args", new String[]{"T"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("fununit", "Pa*s");
    model.component("comp1").material("mat1").propertyGroup("def").func("an2").set("argunit", new String[]{"K"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2")
         .set("plotfixedvalue", new String[]{"200"});
    model.component("comp1").material("mat1").propertyGroup("def").func("an2")
         .set("plotargs", new String[][]{{"T", "200", "1600"}});
    model.component("comp1").material("mat1").propertyGroup("def").set("thermalexpansioncoefficient", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("molarmass", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("bulkviscosity", "");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"alpha_p(pA,T)", "0", "0", "0", "alpha_p(pA,T)", "0", "0", "0", "alpha_p(pA,T)"});
    model.component("comp1").material("mat1").propertyGroup("def").set("molarmass", "0.02897");
    model.component("comp1").material("mat1").propertyGroup("def").set("bulkviscosity", "muB(T)");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("def").set("dynamicviscosity", "eta(T)");
    model.component("comp1").material("mat1").propertyGroup("def").set("ratioofspecificheat", "1.4");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("electricconductivity", new String[]{"0[S/m]", "0", "0", "0", "0[S/m]", "0", "0", "0", "0[S/m]"});
    model.component("comp1").material("mat1").propertyGroup("def").set("heatcapacity", "Cp(T)");
    model.component("comp1").material("mat1").propertyGroup("def").set("density", "rho(pA,T)");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("thermalconductivity", new String[]{"k(T)", "0", "0", "0", "k(T)", "0", "0", "0", "k(T)"});
    model.component("comp1").material("mat1").propertyGroup("def").set("soundspeed", "cs(T)");
    model.component("comp1").material("mat1").propertyGroup("def").addInput("temperature");
    model.component("comp1").material("mat1").propertyGroup("def").addInput("pressure");
    model.component("comp1").material("mat1").propertyGroup("RefractiveIndex")
         .set("n", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("NonlinearModel").set("BA", "(def.gamma+1)/2");
    model.component("comp1").material("mat1").materialType("nonSolid");
    model.component("comp1").material("mat2").label("Steel AISI 4340");
    model.component("comp1").material("mat2").set("family", "steel");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("electricconductivity", new String[]{"4.032e6[S/m]", "0", "0", "0", "4.032e6[S/m]", "0", "0", "0", "4.032e6[S/m]"});
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"12.3e-6[1/K]", "0", "0", "0", "12.3e-6[1/K]", "0", "0", "0", "12.3e-6[1/K]"});
    model.component("comp1").material("mat2").propertyGroup("def").set("heatcapacity", "475[J/(kg*K)]");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat2").propertyGroup("def").set("density", "7850[kg/m^3]");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalconductivity", new String[]{"44.5[W/(m*K)]", "0", "0", "0", "44.5[W/(m*K)]", "0", "0", "0", "44.5[W/(m*K)]"});
    model.component("comp1").material("mat2").propertyGroup("Enu").set("E", "205e9[Pa]");
    model.component("comp1").material("mat2").propertyGroup("Enu").set("nu", "0.28");

    model.component("comp1").coordSystem("pml1").set("wavelengthSourceType", "userDefined");
    model.component("comp1").coordSystem("pml1").set("typicalWavelength", "c_solid/freq");
    model.component("comp1").coordSystem("pml1").set("PMLgamma", "3");

    model.component("comp1").physics("acpr").prop("PhysicsSymbols").set("PhysicsSymbols", false);
    model.component("comp1").physics("acpr").prop("EquationForm").set("modeFreq", "1[kHz]");
    model.component("comp1").physics("acpr").prop("cref").set("cref", "343[m/s]");
    model.component("comp1").physics("acpr").feature("fpam1").set("minput_practicalsalinity", "1000*0");
    model.component("comp1").physics("acpr").feature("dcont1").set("pairDisconnect", true);
    model.component("comp1").physics("acpr").feature("dcont1").label("Continuity");
    model.component("comp1").physics("acpr").feature("nvel1").set("nvel", 1);
    model.component("comp1").physics("solid").prop("ShapeProperty").set("order_displacement", 2);
    model.component("comp1").physics("solid").prop("AdvancedSettings").set("GroupPhysOdesRc", false);
    model.component("comp1").physics("solid").prop("AdvancedSettings").set("GroupPhysOdesAtt", false);
    model.component("comp1").physics("solid").prop("AdvancedSettings").set("GroupPhysOdesRd", false);
    model.component("comp1").physics("solid").feature("lemm1").set("minput_temperature_src", "userdef");
    model.component("comp1").physics("solid").feature("lemm1")
         .set("minput_strainreferencetemperature_src", "userdef");
    model.component("comp1").physics("solid").feature("dcnt1").set("pairDisconnect", true);
    model.component("comp1").physics("solid").feature("dcnt1").label("Contact");
    model.component("comp1").physics("solid").feature("dcont1").set("pairDisconnect", true);
    model.component("comp1").physics("solid").feature("dcont1").label("Continuity");
    model.component("comp1").physics("solid").feature("vel1").set("Direction", new int[][]{{1}, {0}, {0}});
    model.component("comp1").physics("solid").feature("vel1").set("v", new int[][]{{1}, {0}, {0}});

    model.component("comp1").multiphysics("asb1").label("Acoustic-Structure Boundary 1");

    model.component("comp1").mesh("mesh1").feature("size").set("hauto", 8);
    model.component("comp1").mesh("mesh1").feature("size").set("custom", "on");
    model.component("comp1").mesh("mesh1").feature("size").set("hmax", "lambda_min/5");
    model.component("comp1").mesh("mesh1").feature("size").set("hmin", "lambda_min/6");
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis1").set("numelem", 20);
    model.component("comp1").mesh("mesh1").feature("swe1").set("facemethod", "quadlegacy52");
    model.component("comp1").mesh("mesh1").feature("swe1").feature("dis1").set("numelem", 1);
    model.component("comp1").mesh("mesh1").run();

    model.study().create("std1");
    model.study("std1").create("freq", "Frequency");

    model.sol().create("sol1");
    model.sol("sol1").study("std1");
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

    model.result().create("pg1", "PlotGroup3D");
    model.result().create("pg2", "PlotGroup3D");
    model.result().create("pg3", "PlotGroup3D");
    model.result().create("pg4", "PlotGroup3D");
    model.result().create("pg5", "PlotGroup3D");
    model.result().create("pg7", "PlotGroup3D");
    model.result().create("pg6", "PlotGroup1D");
    model.result().create("pg8", "PlotGroup1D");
    model.result().create("pg9", "PlotGroup1D");
    model.result("pg1").create("surf1", "Surface");
    model.result("pg2").create("surf1", "Surface");
    model.result("pg2").feature("surf1").set("expr", "acpr.Lp");
    model.result("pg3").create("iso1", "Isosurface");
    model.result("pg4").create("surf1", "Surface");
    model.result("pg4").feature("surf1").set("expr", "solid.disp");
    model.result("pg5").create("surf1", "Surface");
    model.result("pg5").create("surf2", "Surface");
    model.result("pg5").feature("surf2").set("expr", "solid.disp");
    model.result("pg7").create("surf1", "Surface");
    model.result("pg7").create("surf2", "Surface");
    model.result("pg7").feature("surf1").set("expr", "log10(acpr.absp)");
    model.result("pg7").feature("surf2").set("expr", "log10(solid.disp)");
    model.result("pg6").create("oct1", "OctaveBand");
    model.result("pg6").feature("oct1").selection().set(9);
    model.result("pg8").create("lngr1", "LineGraph");
    model.result("pg8").feature("lngr1").selection().set(6, 19);
    model.result("pg8").feature("lngr1").set("expr", "acpr.absp");
    model.result("pg9").create("lngr1", "LineGraph");
    model.result("pg9").feature("lngr1").selection().set(6, 19);
    model.result("pg9").feature("lngr1").set("expr", "abs(u)");

    model.study("std1").feature("freq").set("plist", "range(900,10,1500)");
    model.study("std1").feature("freq").set("preusesol", "auto");

    model.sol("sol1").attach("std1");
    model.sol("sol1").feature("st1").label("Compile Equations: Frequency Domain");
    model.sol("sol1").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol1").feature("v1").set("clistctrl", new String[]{"p1"});
    model.sol("sol1").feature("v1").set("cname", new String[]{"freq"});
    model.sol("sol1").feature("v1").set("clist", new String[]{"range(900,10,1500)[Hz]"});
    model.sol("sol1").feature("s1").label("Stationary Solver 1.1");
    model.sol("sol1").feature("s1").feature("dDef").label("Direct 2");
    model.sol("sol1").feature("s1").feature("aDef").label("Advanced 1");
    model.sol("sol1").feature("s1").feature("aDef").set("cachepattern", true);
    model.sol("sol1").feature("s1").feature("aDef").set("complexfun", true);
    model.sol("sol1").feature("s1").feature("p1").label("Parametric 1.1");
    model.sol("sol1").feature("s1").feature("p1").set("pname", new String[]{"freq"});
    model.sol("sol1").feature("s1").feature("p1").set("plistarr", new String[]{"range(900,10,1500)"});
    model.sol("sol1").feature("s1").feature("p1").set("punit", new String[]{"Hz"});
    model.sol("sol1").feature("s1").feature("p1").set("pcontinuationmode", "no");
    model.sol("sol1").feature("s1").feature("p1").set("preusesol", "auto");
    model.sol("sol1").feature("s1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol1").feature("s1").feature("fc1").set("linsolver", "d1");
    model.sol("sol1").feature("s1").feature("d1").label("Suggested Direct Solver (asb1) (merged)");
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
    model.sol("sol1").runAll();

    model.result("pg1").label("Acoustic Pressure (acpr)");
    model.result("pg1").set("looplevel", new int[]{49});
    model.result("pg1").set("showlegendsunit", true);
    model.result("pg1").feature("surf1").set("descr", "Total acoustic pressure field");
    model.result("pg1").feature("surf1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}});
    model.result("pg1").feature("surf1").set("smooth", "internal");
    model.result("pg1").feature("surf1").set("resolution", "normal");
    model.result("pg2").label("Sound Pressure Level (acpr)");
    model.result("pg2").set("showlegendsunit", true);
    model.result("pg2").feature("surf1").set("descr", "Sound pressure level");
    model.result("pg2").feature("surf1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}});
    model.result("pg2").feature("surf1").set("colortable", "Rainbow");
    model.result("pg2").feature("surf1").set("colorscalemode", "linear");
    model.result("pg2").feature("surf1").set("smooth", "internal");
    model.result("pg2").feature("surf1").set("resolution", "normal");
    model.result("pg3").label("Acoustic Pressure, Isosurfaces (acpr)");
    model.result("pg3").feature("iso1").set("descr", "Total acoustic pressure field");
    model.result("pg3").feature("iso1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}});
    model.result("pg3").feature("iso1").set("number", 10);
    model.result("pg3").feature("iso1").set("levelrounding", false);
    model.result("pg3").feature("iso1").set("smooth", "internal");
    model.result("pg3").feature("iso1").set("resolution", "normal");
    model.result("pg4").label("Displacement (solid)");
    model.result("pg4").set("showlegendsunit", true);
    model.result("pg4").feature("surf1").set("unit", "\u00b5m");
    model.result("pg4").feature("surf1").set("descr", "Total displacement");
    model.result("pg4").feature("surf1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}});
    model.result("pg4").feature("surf1").set("colortable", "Rainbow");
    model.result("pg4").feature("surf1").set("colorscalemode", "linear");
    model.result("pg4").feature("surf1").set("smooth", "internal");
    model.result("pg4").feature("surf1").set("resolution", "normal");
    model.result("pg5").label("Combined Plot");
    model.result("pg5").set("looplevel", new int[]{19});
    model.result("pg5").set("titletype", "none");
    model.result("pg5").feature("surf1").set("descr", "Total acoustic pressure field");
    model.result("pg5").feature("surf1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}});
    model.result("pg5").feature("surf1").set("colorscalemode", "linear");
    model.result("pg5").feature("surf1").set("smooth", "internal");
    model.result("pg5").feature("surf1").set("resolution", "normal");
    model.result("pg5").feature("surf2").set("descr", "Total displacement");
    model.result("pg5").feature("surf2")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}});
    model.result("pg5").feature("surf2").set("colortable", "Rainbow");
    model.result("pg5").feature("surf2").set("colorscalemode", "linear");
    model.result("pg5").feature("surf2").set("smooth", "internal");
    model.result("pg5").feature("surf2").set("resolution", "normal");
    model.result("pg7").label("Combined Plot: Log Scale");
    model.result("pg7").set("looplevel", new int[]{1});
    model.result("pg7").set("titletype", "none");
    model.result("pg7").feature("surf1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}});
    model.result("pg7").feature("surf1").set("colorscalemode", "linear");
    model.result("pg7").feature("surf1").set("smooth", "internal");
    model.result("pg7").feature("surf1").set("resolution", "normal");
    model.result("pg7").feature("surf2")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}});
    model.result("pg7").feature("surf2").set("rangecoloractive", true);
    model.result("pg7").feature("surf2").set("rangecolormin", -9);
    model.result("pg7").feature("surf2").set("rangecolormax", -4.040844060658757);
    model.result("pg7").feature("surf2").set("colortable", "Rainbow");
    model.result("pg7").feature("surf2").set("colorscalemode", "linear");
    model.result("pg7").feature("surf2").set("smooth", "internal");
    model.result("pg7").feature("surf2").set("resolution", "normal");
    model.result("pg6").label("Response");
    model.result("pg6").set("xlabel", "Frequency (Hz)");
    model.result("pg6").set("ylabel", "dB(Z)");
    model.result("pg6").set("xlabelactive", false);
    model.result("pg6").set("ylabelactive", false);
    model.result("pg6").feature("oct1").label("Octave Band Plot 1");
    model.result("pg6").feature("oct1").set("descr", "Total acoustic pressure field");

    return model;
  }

  public static Model run2(Model model) {
    model.result("pg6").feature("oct1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}});
    model.result("pg6").feature("oct1").set("quantity", "continuous");
    model.result("pg6").feature("oct1").set("linewidth", 2);
    model.result("pg6").feature("oct1").set("linewidthslider", 2);
    model.result("pg8").label("Abs Pressure Through PML");
    model.result("pg8").set("looplevelinput", new String[]{"manual"});
    model.result("pg8").set("looplevel", new int[]{19});
    model.result("pg8").set("xlabel", "Arc length (m)");
    model.result("pg8").set("ylabel", "Absolute total acoustic pressure (Pa)");
    model.result("pg8").set("xlabelactive", false);
    model.result("pg8").set("ylabelactive", false);
    model.result("pg8").feature("lngr1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg8").feature("lngr1").set("linewidth", "preference");
    model.result("pg8").feature("lngr1").set("resolution", "normal");
    model.result("pg9").label("Abs Displacement Through PML");
    model.result("pg9").set("looplevelinput", new String[]{"manual"});
    model.result("pg9").set("looplevel", new int[]{32});
    model.result("pg9").set("xlabel", "Arc length (m)");
    model.result("pg9").set("ylabel", "abs(u) (m)");
    model.result("pg9").set("xlabelactive", false);
    model.result("pg9").set("ylabelactive", false);
    model.result("pg9").feature("lngr1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg9").feature("lngr1").set("linewidth", "preference");
    model.result("pg9").feature("lngr1").set("resolution", "normal");
    model.result("pg7").run();
    model.result("pg5").run();
    model.result("pg7").run();
    model.result("pg5").run();
    model.result("pg5").set("showlegendsunit", true);
    model.result("pg5").run();
    model.result("pg5").run();
    model.result("pg5").feature("surf2").set("unit", "mm");
    model.result("pg5").run();
    model.result("pg4").run();
    model.result("pg5").run();
    model.result("pg7").run();
    model.result("pg7").run();
    model.result("pg5").run();
    model.result("pg5").run();
    model.result("pg5").feature("surf2").set("unit", "um");
    model.result("pg5").run();
    model.result("pg4").run();
    model.result("pg5").run();
    model.result("pg5").feature("surf2").set("unit", "\u00b5m");
    model.result("pg5").run();
    model.result("pg4").run();
    model.result("pg5").run();
    model.result("pg3").run();
    model.result("pg3").set("showlegendsunit", true);
    model.result("pg2").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg5").run();

    model.label("acoustic_structure_pml_62.mph");

    model.result("pg5").run();

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    run2(model);
  }

}
