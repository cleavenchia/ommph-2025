package testch;

/*
 * Bands_eveny_evenz_wstudy_nosols_jch.java
 */

import java.io.IOException;

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Nov 25 2024, 01:08 by COMSOL 6.2.0.415. */
public class Bands_eveny_evenz_wstudy_nosols_jch {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\testcomsol\\old-omc-models");

    model.label("Bands_eveny_evenz_wpar_62.mph");

    model.param().set("kx", "0");
    model.param().set("a", "5.58E-7", "Lattice const");
    model.param().set("w", "7.63E-7", "Width");
    model.param().set("th", "3.44E-7", "Thickness");
    model.param().set("hx", "1.9E-7", "Hole x-diameter");
    model.param().set("hy", "5.91E-7", "Hole y-diameter");
    model.param().set("stol", "1E-8", "Tolerance for selections");
    model.param().set("rho", "3500", "Material density [kg m^-3]");
    model.param().set("D11", "1.1785E12", "Elasticity tensor, Voigt, 11-component [Pa]");
    model.param().set("D12", "2.25E10", "Elasticity tensor, Voigt, 12-component [Pa]");
    model.param().set("D13", "1.25E11", "Elasticity tensor, Voigt, 13-component [Pa]");
    model.param().set("D33", "1.076E12", "Elasticity tensor, Voigt, 33-component [Pa]");
    model.param().set("D44", "5.78E11", "Elasticity tensor, Voigt, 44-component [Pa]");
    model.param().set("D66", "4.755E11", "Elasticity tensor, Voigt, 66-component [Pa]");
    model.param().set("n_kpts", "10", "No. of k-points for band calc");
    model.param().set("shift", "0", "Freq shift [Hz]");
    model.param().set("neigs", "9", "No. of eigenmodes to solve for");

    model.component().create("ucell", false);

    model.component("ucell").geom().create("ucell", 3);

    model.component("ucell").label("Unit cell FEM simulation");

    model.component("ucell").curvedInterior(false);

    model.component("ucell").mesh().create("mesh");

    model.component("ucell").geom("ucell").label("Unit Cell");
    model.component("ucell").geom("ucell").create("ucellWP", "WorkPlane");
    model.component("ucell").geom("ucell").feature("ucellWP").set("quickz", "-th/2");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().create("ucellplane", "Rectangle");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane")
         .set("pos", new int[]{0, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellplane")
         .set("size", new String[]{"a", "w/2"});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().create("hole_1", "Ellipse");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_1").set("pos", new int[]{0, 0});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_1")
         .set("semiaxes", new String[]{"hx/2", "hy/2"});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().create("hole_2", "Ellipse");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_2")
         .set("pos", new String[]{"a", "0"});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("hole_2")
         .set("semiaxes", new String[]{"hx/2", "hy/2"});
    model.component("ucell").geom("ucell").feature("ucellWP").geom().create("ucellComp", "Compose");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellComp")
         .set("formula", "ucellplane - hole_1 - hole_2");
    model.component("ucell").geom("ucell").feature("ucellWP").geom().feature("ucellComp").selection("input")
         .set("ucellplane", "hole_1", "hole_2");
    model.component("ucell").geom("ucell").create("ucellHoles", "Extrude");
    model.component("ucell").geom("ucell").feature("ucellHoles").setIndex("distance", "th", 0);
    model.component("ucell").geom("ucell").feature("ucellHoles").selection("input").set("ucellWP");
    model.component("ucell").geom("ucell").create("symZWP", "WorkPlane");
    model.component("ucell").geom("ucell").feature("symZWP").set("quickz", "-th/2");
    model.component("ucell").geom("ucell").feature("symZWP").geom().create("symZPlane", "Rectangle");
    model.component("ucell").geom("ucell").feature("symZWP").geom().feature("symZPlane").set("pos", new int[]{0, 0});
    model.component("ucell").geom("ucell").feature("symZWP").geom().feature("symZPlane")
         .set("size", new double[]{5.58E-7, 3.815E-7});
    model.component("ucell").geom("ucell").create("symZPlaneExt", "Extrude");
    model.component("ucell").geom("ucell").feature("symZPlaneExt").setIndex("distance", "th/2", 0);
    model.component("ucell").geom("ucell").feature("symZPlaneExt").selection("input").set("symZWP");
    model.component("ucell").geom("ucell").create("symZComp", "Compose");
    model.component("ucell").geom("ucell").feature("symZComp").set("formula", "ucellHoles - symZPlaneExt");
    model.component("ucell").geom("ucell").run("fin");
    model.component("ucell").geom("ucell").create("ZsymSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("ZsymSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("ZsymSel").label("Z-symmetry plane");
    model.component("ucell").geom("ucell").feature("ZsymSel").set("xmin", "-stol");
    model.component("ucell").geom("ucell").feature("ZsymSel").set("xmax", "a+stol");
    model.component("ucell").geom("ucell").feature("ZsymSel").set("ymin", "-stol");
    model.component("ucell").geom("ucell").feature("ZsymSel").set("ymax", "w/2+stol");
    model.component("ucell").geom("ucell").feature("ZsymSel").set("zmin", "-stol");
    model.component("ucell").geom("ucell").feature("ZsymSel").set("zmax", "stol");
    model.component("ucell").geom("ucell").feature("ZsymSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").create("XsymSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("XsymSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("XsymSel").label("X-symmetry plane");
    model.component("ucell").geom("ucell").feature("XsymSel").set("xmin", "-stol");
    model.component("ucell").geom("ucell").feature("XsymSel").set("xmax", "stol");
    model.component("ucell").geom("ucell").feature("XsymSel").set("ymin", "-stol");
    model.component("ucell").geom("ucell").feature("XsymSel").set("ymax", "w/2+stol");
    model.component("ucell").geom("ucell").feature("XsymSel").set("zmin", "-stol");
    model.component("ucell").geom("ucell").feature("XsymSel").set("zmax", "th/2+stol");
    model.component("ucell").geom("ucell").feature("XsymSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").create("XendSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("XendSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("XendSel").label("X-end plane");
    model.component("ucell").geom("ucell").feature("XendSel").set("xmin", "a-stol");
    model.component("ucell").geom("ucell").feature("XendSel").set("xmax", "a+stol");
    model.component("ucell").geom("ucell").feature("XendSel").set("ymin", "-stol");
    model.component("ucell").geom("ucell").feature("XendSel").set("ymax", "w/2+stol");
    model.component("ucell").geom("ucell").feature("XendSel").set("zmin", "-stol");
    model.component("ucell").geom("ucell").feature("XendSel").set("zmax", "th/2+stol");
    model.component("ucell").geom("ucell").feature("XendSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").create("YsymSel", "BoxSelection");
    model.component("ucell").geom("ucell").feature("YsymSel").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("YsymSel").label("Y-symmetry plane");
    model.component("ucell").geom("ucell").feature("YsymSel").set("xmin", "-stol");
    model.component("ucell").geom("ucell").feature("YsymSel").set("xmax", "a+stol");
    model.component("ucell").geom("ucell").feature("YsymSel").set("ymin", "-stol");
    model.component("ucell").geom("ucell").feature("YsymSel").set("ymax", "stol");
    model.component("ucell").geom("ucell").feature("YsymSel").set("zmin", "-stol");
    model.component("ucell").geom("ucell").feature("YsymSel").set("zmax", "th/2+stol");
    model.component("ucell").geom("ucell").feature("YsymSel").set("condition", "allvertices");
    model.component("ucell").geom("ucell").create("unisel1", "UnionSelection");
    model.component("ucell").geom("ucell").feature("unisel1").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("unisel1").label("Periodicity planes");
    model.component("ucell").geom("ucell").feature("unisel1").set("input", new String[]{"XsymSel", "XendSel"});
    model.component("ucell").geom("ucell").create("unisel2", "UnionSelection");
    model.component("ucell").geom("ucell").feature("unisel2").set("entitydim", 2);
    model.component("ucell").geom("ucell").feature("unisel2").label("Symmetry planes");
    model.component("ucell").geom("ucell").feature("unisel2").set("input", new String[]{"ZsymSel", "YsymSel"});
    model.component("ucell").geom("ucell").run();

    model.view().create("view4", 3);

    model.component("ucell").material().create("diamond", "Common");
    model.component("ucell").material("diamond").propertyGroup()
         .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");

    model.component("ucell").physics().create("smech", "SolidMechanics", "ucell");
    model.component("ucell").physics("smech").create("perBCs", "PeriodicCondition", 2);
    model.component("ucell").physics("smech").feature("perBCs").set("manualDestinationSelection", true);
    model.component("ucell").physics("smech").feature("perBCs").selection().named("ucell_unisel1");
    model.component("ucell").physics("smech").feature("perBCs").selection("destinationDomains")
         .named("ucell_XendSel");
    model.component("ucell").physics("smech").create("symBCs", "SymmetrySolid", 2);
    model.component("ucell").physics("smech").feature("symBCs").selection().named("ucell_unisel2");
    model.component("ucell").physics("smech").create("asymBCs", "Antisymmetry", 2);

    model.component("ucell").view("view2").axis().set("xmin", -2.790000053209951E-8);
    model.component("ucell").view("view2").axis().set("xmax", 5.859000111740897E-7);
    model.component("ucell").view("view2").axis().set("ymin", -2.9856096261937637E-7);
    model.component("ucell").view("view2").axis().set("ymax", 6.800610208301805E-7);

    model.component("ucell").material("diamond").label("diamond");
    model.component("ucell").material("diamond").propertyGroup("def").set("density", "3500");
    model.component("ucell").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("DVo", new String[]{"D11", "D12", "D13", "0", "0", "0", "D12", "D11", "D13", "0", 
         "0", "0", "D13", "D13", "D33", "0", "0", "0", "0", "0", 
         "0", "D44", "0", "0", "0", "0", "0", "0", "D44", "0", 
         "0", "0", "0", "0", "0", "D66"});

    model.common("cminpt").label("Common model inputs 1");

    model.component("ucell").physics("smech").prop("AdvancedSettings").set("GroupPhysOdesRc", false);
    model.component("ucell").physics("smech").prop("AdvancedSettings").set("GroupPhysOdesAtt", false);
    model.component("ucell").physics("smech").prop("AdvancedSettings").set("GroupPhysOdesRd", false);
    model.component("ucell").physics("smech").feature("lemm1").set("SolidModel", "Anisotropic");
    model.component("ucell").physics("smech").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
    model.component("ucell").physics("smech").feature("lemm1").set("minput_temperature_src", "userdef");
    model.component("ucell").physics("smech").feature("lemm1")
         .set("minput_strainreferencetemperature_src", "userdef");
    model.component("ucell").physics("smech").feature("dcnt1").set("pairDisconnect", true);
    model.component("ucell").physics("smech").feature("dcnt1").label("Contact");
    model.component("ucell").physics("smech").feature("dcont1").set("pairDisconnect", true);
    model.component("ucell").physics("smech").feature("dcont1").label("Continuity");
    model.component("ucell").physics("smech").feature("perBCs").set("PeriodicType", "Floquet");
    model.component("ucell").physics("smech").feature("perBCs").set("constraintType", "unidirectionalConstraint");
    model.component("ucell").physics("smech").feature("perBCs")
         .set("kFloquet", new String[][]{{"kx"}, {"0"}, {"0"}});
    model.component("ucell").physics("smech").feature("perBCs").label("Periodic BC");
    model.component("ucell").physics("smech").feature("symBCs").label("Symmetric BC");
    model.component("ucell").physics("smech").feature("asymBCs").label("Anti-symmetric BC");

    model.study().create("study");
    model.study("study").create("std_param", "Parametric");
    model.study("study").create("std_eigv", "Eigenfrequency");

    model.sol().create("solv");
    model.sol("solv").study("study");
    model.sol("solv").attach("study");
    model.sol("solv").create("solv_stdstep", "StudyStep");
    model.sol("solv").create("solv_vars", "Variables");
    model.sol("solv").create("solv_eigv", "Eigenvalue");
    model.sol().create("psolv");
    model.sol("psolv").study("study");

    model.batch().create("pbatch", "Parametric");
    model.batch("pbatch").create("pbatch_solseq", "Solutionseq");
    model.batch("pbatch").study("study");

    model.result().dataset().create("dset", "Solution");
    model.result().dataset().create("pdset", "Solution");
    model.result().dataset().create("pdset_sec", "Sector3D");
    model.result().dataset().create("pdset_secZ", "Sector3D");
    model.result().dataset("pdset").set("solution", "psolv");
    model.result().dataset("pdset_sec").set("data", "pdset");
    model.result().dataset("pdset_secZ").set("data", "pdset_sec");
    model.result().dataset().remove("dset1");
    model.result().dataset().remove("dset2");
    model.result().create("dispplot", "PlotGroup3D");
    model.result().create("strplot", "PlotGroup3D");
    model.result("dispplot").set("data", "pdset_secZ");
    model.result("dispplot").create("dispplot_vol", "Volume");
    model.result("dispplot").feature("dispplot_vol").set("expr", "abs(solid.disp)");
    model.result("dispplot").feature("dispplot_vol").create("dispplot_def", "Deform");
    model.result("strplot").set("data", "pdset_secZ");
    model.result("strplot").create("strplot_slc", "Slice");
    model.result("strplot").feature("strplot_slc").set("expr", "ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ");

    model.study("study").feature("std_param").set("pname", new String[]{"kx"});
    model.study("study").feature("std_param")
         .set("plistarr", new String[]{"range(0,((n_kpts-1)/n_kpts*pi/a-0)/(n_kpts-1),(n_kpts-1)/n_kpts*pi/a)"});
    model.study("study").feature("std_param").set("punit", new String[]{""});
    model.study("study").feature("std_eigv").set("neigs", "neigs");
    model.study("study").feature("std_eigv").set("neigsactive", true);
    model.study("study").feature("std_eigv").set("shift", "shift");

    model.sol("solv").attach("study");
    model.sol("solv").feature("solv_stdstep").label("Compile Equations: Eigenfrequency");
    model.sol("solv").feature("solv_vars").label("Dependent Variables 1");
    model.sol("solv").feature("solv_eigv").label("Eigenvalue Solver 1");
    model.sol("solv").feature("solv_eigv").set("transform", "eigenfrequency");
    model.sol("solv").feature("solv_eigv").set("neigs", "neigs");
    model.sol("solv").feature("solv_eigv").set("shift", "shift");
    model.sol("solv").feature("solv_eigv").feature("dDef").label("Direct 1");
    model.sol("solv").feature("solv_eigv").feature("dDef").set("linsolver", "spooles");
    model.sol("solv").feature("solv_eigv").feature("dDef").set("thresh", 0.1);
    model.sol("solv").feature("solv_eigv").feature("aDef").label("Advanced 1");
    model.sol("solv").runAll();

    model.batch("pbatch").set("control", "std_param");
    model.batch("pbatch").set("pname", new String[]{"kx"});
    model.batch("pbatch")
         .set("plistarr", new String[]{"range(0,((n_kpts-1)/n_kpts*pi/a-0)/(n_kpts-1),(n_kpts-1)/n_kpts*pi/a)"});
    model.batch("pbatch").set("punit", new String[]{""});
    model.batch("pbatch").set("err", true);
    model.batch("pbatch").feature("pbatch_solseq").set("seq", "solv");
    model.batch("pbatch").feature("pbatch_solseq").set("psol", "psolv");
    model.batch("pbatch").feature("pbatch_solseq").set("keeprom", false);
    model.batch("pbatch").feature("pbatch_solseq")
         .set("param", new String[]{"\"kx\",\"0\"", "\"kx\",\"563009.436127203\"", "\"kx\",\"1126018.87225441\"", "\"kx\",\"1689028.30838161\"", "\"kx\",\"2252037.74450881\"", "\"kx\",\"2815047.18063602\"", "\"kx\",\"3378056.61676322\"", "\"kx\",\"3941066.05289042\"", "\"kx\",\"4504075.48901762\"", "\"kx\",\"5067084.92514483\""});
    model.batch("pbatch").attach("study");
    model.batch("pbatch").run();

    model.result().dataset("pdset_sec").label("M Sol Full Beam XY");
    model.result().dataset("pdset_sec").set("trans", "rotrefl");
    model.result().dataset("pdset_secZ").label("M Sol Full Beam XYZ");
    model.result().dataset("pdset_secZ").set("genpoints", new double[][]{{0, 0, 0}, {1, 0, 0}});
    model.result().dataset("pdset_secZ").set("trans", "rotrefl");
    model.result().dataset("pdset_secZ").set("reflaxis", new int[]{0, 1, 0});
    model.result("dispplot").set("looplevel", new int[]{5, 1});
    model.result("dispplot").set("titletype", "none");
    model.result("dispplot").feature("dispplot_vol")
         .set("const", new String[][]{{"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}});
    model.result("dispplot").feature("dispplot_vol").set("colortable", "RainbowClassic");
    model.result("dispplot").feature("dispplot_vol").set("resolution", "normal");
    model.result("dispplot").feature("dispplot_vol").feature("dispplot_def").set("scale", 1.6543888613257138E-8);
    model.result("dispplot").feature("dispplot_vol").feature("dispplot_def").set("scaleactive", false);
    model.result("strplot").set("looplevel", new int[]{9, 10});
    model.result("strplot").set("titletype", "none");
    model.result("strplot").feature("strplot_slc")
         .set("const", new String[][]{{"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}, {"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}});
    model.result("strplot").feature("strplot_slc").set("quickxmethod", "coord");
    model.result("strplot").feature("strplot_slc").set("quickx", 2.79E-7);
    model.result("strplot").feature("strplot_slc").set("rangecoloractive", true);
    model.result("strplot").feature("strplot_slc").set("rangecolormin", -5.048838859691339E7);
    model.result("strplot").feature("strplot_slc").set("rangecolormax", 5.048838859691339E7);
    model.result("strplot").feature("strplot_slc").set("rangedataactive", true);
    model.result("strplot").feature("strplot_slc").set("rangedatamin", -5.048838859691339E7);
    model.result("strplot").feature("strplot_slc").set("rangedatamax", 5.048838859691339E7);
    model.result("strplot").feature("strplot_slc").set("colortable", "WaveLightClassic");
    model.result("strplot").feature("strplot_slc").set("resolution", "normal");
    try {
     model.save("D:\\chiac\\testcomsol\\bt2.mph");
          System.out.println("model saved");
     } catch (IOException e) {
          // TODO Auto-generated catch block
          e.printStackTrace();
     }
    
    return model;
  }

  public static void main(String[] args) {
     ModelUtil.initStandalone(false);
    run();
    System.exit(0);
  }

}
