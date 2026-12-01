/*
 * disc_resonator_anchor_losses.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on May 8 2025, 13:21 by COMSOL 6.3.0.290. */
public class disc_resonator_anchor_losses {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\comsolexamples");

    model.component().create("comp1", true);

    model.component("comp1").geom().create("geom1", 2);
    model.component("comp1").geom("geom1").axisymmetric(true);

    model.component("comp1").mesh().create("mesh1");

    model.component("comp1").physics().create("solid", "SolidMechanics", "geom1");

    model.study().create("std1");
    model.study("std1").create("eig", "Eigenfrequency");
    model.study("std1").feature("eig").set("conrad", "1");
    model.study("std1").feature("eig").set("solnum", "auto");
    model.study("std1").feature("eig").set("notsolnum", "auto");
    model.study("std1").feature("eig").set("ngenAUX", "1");
    model.study("std1").feature("eig").set("goalngenAUX", "1");
    model.study("std1").feature("eig").set("ngenAUX", "1");
    model.study("std1").feature("eig").set("goalngenAUX", "1");
    model.study("std1").feature("eig").setSolveFor("/physics/solid", true);

    model.component("comp1").common().create("mpf1", "ParticipationFactors");

    model.param().set("R_d", "10[um]");
    model.param().descr("R_d", "Disc radius");
    model.param().set("H_d", "3[um]");
    model.param().descr("H_d", "Disc height");
    model.param().set("H_p", "0.8[um]");
    model.param().descr("H_p", "Post height");
    model.param().set("R_p", "0.8[um]");
    model.param().descr("R_p", "Post radius");
    model.param().set("R_s", "40[um]");
    model.param().descr("R_s", "Substrate section radius");
    model.param().set("t_PML", "wl");
    model.param().descr("t_PML", "PML thickness");
    model.param().set("wl", "9.5[um]");
    model.param().descr("wl", "Wavelength of acoustic waves");

    model.component("comp1").geom("geom1").create("r1", "Rectangle");
    model.component("comp1").geom("geom1").feature("r1").set("size", new String[]{"R_d", "H_d"});
    model.component("comp1").geom("geom1").feature("r1").set("pos", new String[]{"0", "H_p"});
    model.component("comp1").geom("geom1").run("r1");
    model.component("comp1").geom("geom1").create("r2", "Rectangle");
    model.component("comp1").geom("geom1").feature("r2").set("size", new String[]{"R_p", "2*H_d+2*H_p"});
    model.component("comp1").geom("geom1").run("r2");
    model.component("comp1").geom("geom1").create("r3", "Rectangle");
    model.component("comp1").geom("geom1").feature("r3").set("size", new String[]{"2.5*R_p", "H_d"});
    model.component("comp1").geom("geom1").feature("r3").set("pos", new String[]{"0", "H_d+2*H_p"});
    model.component("comp1").geom("geom1").run("r3");
    model.component("comp1").geom("geom1").create("c1", "Circle");
    model.component("comp1").geom("geom1").feature("c1").set("r", "R_s+t_PML");
    model.component("comp1").geom("geom1").feature("c1").set("angle", 90);
    model.component("comp1").geom("geom1").feature("c1").set("rot", 270);
    model.component("comp1").geom("geom1").feature("c1").setIndex("layer", "t_PML", 0);
    model.component("comp1").geom("geom1").feature("c1").setIndex("layer", "R_s+-R_d", 1);
    model.component("comp1").geom("geom1").run("c1");

    model.component("comp1").coordSystem().create("pml1", "PML");

    model.component("comp1").geom("geom1").run();

    model.component("comp1").coordSystem("pml1").selection().set(1);

    model.component("comp1").material().create("mat1", "Common");
    model.component("comp1").material("mat1").label("Silicon Substrate");
    model.component("comp1").material("mat1").propertyGroup().create("Enu", "Young's_modulus_and_Poisson's_ratio");
    model.component("comp1").material("mat1").propertyGroup("Enu").set("E", new String[]{"130[GPa]"});
    model.component("comp1").material("mat1").propertyGroup("Enu").set("nu", new String[]{"0.28"});
    model.component("comp1").material("mat1").propertyGroup("def").set("density", new String[]{"2230[kg/m^3]"});
    model.component("comp1").material().create("mat2", "Common");
    model.component("comp1").material("mat2").label("Polysilicon");
    model.component("comp1").material("mat2").selection().set(4, 5, 6, 7, 9);
    model.component("comp1").material("mat2").propertyGroup().create("Enu", "Young's_modulus_and_Poisson's_ratio");
    model.component("comp1").material("mat2").propertyGroup("Enu").set("E", new String[]{"150[GPa]"});
    model.component("comp1").material("mat2").propertyGroup("Enu").set("nu", new String[]{"0.22"});
    model.component("comp1").material("mat2").propertyGroup("def").set("density", new String[]{"2330[kg/m^3]"});
    model.component("comp1").material().create("mat3", "Common");
    model.component("comp1").material("mat3").label("Diamond");
    model.component("comp1").material("mat3").selection().set(8);
    model.component("comp1").material("mat3").propertyGroup().create("Enu", "Young's_modulus_and_Poisson's_ratio");
    model.component("comp1").material("mat3").propertyGroup("Enu").set("E", new String[]{"1061[GPa]"});
    model.component("comp1").material("mat3").propertyGroup("Enu").set("nu", new String[]{"0.12"});
    model.component("comp1").material("mat3").propertyGroup("def").set("density", new String[]{"3440[kg/m^3]"});

    model.component("comp1").physics("solid").create("fix1", "Fixed", 1);
    model.component("comp1").physics("solid").feature("fix1").selection().set(26);

    model.component("comp1").mesh("mesh1").create("map1", "Map");
    model.component("comp1").mesh("mesh1").feature("map1").selection().geom("geom1", 2);
    model.component("comp1").mesh("mesh1").feature("map1").selection().set(1, 4, 5, 6, 7, 8, 9);
    model.component("comp1").mesh("mesh1").feature("map1").create("dis1", "Distribution");
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis1").selection().set(25);
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis1").set("numelem", 8);
    model.component("comp1").mesh("mesh1").feature("map1").create("dis2", "Distribution");
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis2").selection().set(5, 12, 13);
    model.component("comp1").mesh("mesh1").feature("map1").feature("dis2").set("numelem", 4);
    model.component("comp1").mesh("mesh1").create("ftri1", "FreeTri");
    model.component("comp1").mesh("mesh1").feature("size").set("hauto", 1);
    model.component("comp1").mesh("mesh1").run();

    model.study("std1").feature("eig").set("neigsactive", true);
    model.study("std1").feature("eig").set("neigs", 1);
    model.study("std1").feature("eig").set("shift", "5e8");

    model.sol().create("sol1");
    model.sol("sol1").study("std1");

    model.study("std1").feature("eig").set("notlistsolnum", 1);
    model.study("std1").feature("eig").set("notsolnum", "auto");
    model.study("std1").feature("eig").set("listsolnum", 1);
    model.study("std1").feature("eig").set("solnum", "auto");
    model.study("std1").feature("eig").set("linplistsolnum", new String[]{"1"});
    model.study("std1").feature("eig").set("linpsolnum", "auto");

    model.sol("sol1").create("st1", "StudyStep");
    model.sol("sol1").feature("st1").set("study", "std1");
    model.sol("sol1").feature("st1").set("studystep", "eig");
    model.sol("sol1").create("v1", "Variables");
    model.sol("sol1").feature("v1").set("control", "eig");
    model.sol("sol1").create("e1", "Eigenvalue");
    model.sol("sol1").feature("e1").set("eigvfunscale", "maximum");
    model.sol("sol1").feature("e1").set("eigvfunscaleparam", "7.559999999999999E-11");
    model.sol("sol1").feature("e1").set("control", "eig");
    model.sol("sol1").feature("e1").feature("aDef").set("cachepattern", true);
    model.sol("sol1").attach("std1");

    model.result().create("pg1", "PlotGroup2D");
    model.result("pg1").set("data", "dset1");
    model.result("pg1").set("defaultPlotID", "modeShape");
    model.result("pg1").label("Mode Shape (solid)");
    model.result("pg1").set("showlegends", false);
    model.result("pg1").create("surf1", "Surface");
    model.result("pg1").feature("surf1").set("expr", new String[]{"solid.disp"});
    model.result("pg1").feature("surf1").set("threshold", "manual");
    model.result("pg1").feature("surf1").set("thresholdvalue", 0.2);
    model.result("pg1").feature("surf1").set("colortable", "AuroraBorealis");
    model.result("pg1").feature("surf1").create("def", "Deform");
    model.result("pg1").feature("surf1").feature("def").set("expr", new String[]{"u", "w"});
    model.result("pg1").feature("surf1").feature("def").set("descr", "Displacement field");
    model.result().dataset().create("dset1solidrev", "Revolve2D");
    model.result().dataset("dset1solidrev").set("data", "dset1");
    model.result().dataset("dset1solidrev").set("revangle", 225);
    model.result().dataset("dset1solidrev").set("startangle", -90);
    model.result().dataset("dset1solidrev").set("hasspacevars", true);
    model.result().dataset("dset1solidrev").set("modenumber", "solid.mk");
    model.result().create("pg2", "PlotGroup3D");
    model.result("pg2").set("data", "dset1solidrev");
    model.result("pg2").set("defaultPlotID", "modeShape3D");
    model.result("pg2").label("Mode Shape, 3D (solid)");
    model.result("pg2").set("showlegends", false);
    model.result("pg2").create("surf1", "Surface");
    model.result("pg2").feature("surf1").set("expr", new String[]{"solid.disp"});
    model.result("pg2").feature("surf1").set("threshold", "manual");
    model.result("pg2").feature("surf1").set("thresholdvalue", 0.2);
    model.result("pg2").feature("surf1").set("colortable", "AuroraBorealis");
    model.result("pg2").feature("surf1").create("def", "Deform");
    model.result().dataset("dset1solidrev").set("hasspacevars", true);
    model.result("pg2").feature("surf1").feature("def").set("revcoordsys", "cylindrical");
    model.result("pg2").feature("surf1").feature("def").set("expr", new String[]{"u", "v", "w"});
    model.result("pg2").feature("surf1").feature("def").set("descr", "Displacement field");
    model.result("pg2").feature("surf1").feature("def").set("descractive", true);
    model.result().evaluationGroup().create("std1EvgFrq", "EvaluationGroup");
    model.result().evaluationGroup("std1EvgFrq").set("defaultPlotID", "eigenFrequenciesTable");
    model.result().evaluationGroup("std1EvgFrq").set("data", "dset1");
    model.result().evaluationGroup("std1EvgFrq").label("Eigenfrequencies (Study 1)");
    model.result().evaluationGroup("std1EvgFrq").create("gev1", "EvalGlobal");
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("expr", "freq*2*pi", 0);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("unit", "rad/s", 0);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("descr", "Angular frequency", 0);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("expr", "imag(freq)/abs(freq)", 1);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("unit", "1", 1);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("descr", "Damping ratio", 1);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("expr", "abs(freq)/imag(freq)/2", 2);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("unit", "1", 2);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("descr", "Quality factor", 2);
    model.result().evaluationGroup().create("std1mpf1", "EvaluationGroup");
    model.result().evaluationGroup("std1mpf1").set("data", "dset1");
    model.result().evaluationGroup("std1mpf1").label("Participation Factors (Study 1)");
    model.result().evaluationGroup("std1mpf1").create("gev1", "EvalGlobal");
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("expr", "mpf1.pfLnormR", 0);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("unit", "1", 0);
    model.result().evaluationGroup("std1mpf1").feature("gev1")
         .setIndex("descr", "Participation factor, normalized, R-translation", 0);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("expr", "mpf1.pfLnormZ", 1);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("unit", "1", 1);
    model.result().evaluationGroup("std1mpf1").feature("gev1")
         .setIndex("descr", "Participation factor, normalized, Z-translation", 1);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("expr", "mpf1.pfRnormZ", 2);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("unit", "1", 2);
    model.result().evaluationGroup("std1mpf1").feature("gev1")
         .setIndex("descr", "Participation factor, normalized, Z-rotation", 2);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("expr", "mpf1.mEffLR", 3);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("unit", "kg", 3);
    model.result().evaluationGroup("std1mpf1").feature("gev1")
         .setIndex("descr", "Effective modal mass, R-translation", 3);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("expr", "mpf1.mEffLZ", 4);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("unit", "kg", 4);
    model.result().evaluationGroup("std1mpf1").feature("gev1")
         .setIndex("descr", "Effective modal mass, Z-translation", 4);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("expr", "mpf1.mEffRZ", 5);
    model.result().evaluationGroup("std1mpf1").feature("gev1").setIndex("unit", "kg*m^2", 5);
    model.result().evaluationGroup("std1mpf1").feature("gev1")
         .setIndex("descr", "Effective modal mass, Z-rotation", 5);

    model.sol("sol1").runAll();

    model.result().evaluationGroup("std1EvgFrq").run();
    model.result().evaluationGroup("std1mpf1").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").feature("surf1").feature("def").set("scaleactive", true);
    model.result("pg1").feature("surf1").feature("def").set("scale", "1E-7");
    model.result("pg1").run();
    model.result("pg2").run();
    model.result("pg2").feature("surf1").feature("def").active(false);
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("surf1").set("unit", "\u00b5m");
    model.result("pg2").feature("surf1").set("rangecoloractive", true);
    model.result("pg2").feature("surf1").set("rangecolormax", "6e-7");
    model.result("pg2").run();
    model.result().numerical().create("gev1", "EvalGlobal");
    model.result().numerical("gev1").setIndex("expr", "imag(-lambda)/(2*abs(real(lambda)))", 0);
    model.result().table().create("tbl1", "Table");
    model.result().table("tbl1").comments("Global Evaluation 1");
    model.result().numerical("gev1").set("table", "tbl1");
    model.result().numerical("gev1").setResult();

    model.title("Disc Resonator Anchor Losses");

    model
         .description("This example shows how to compute the anchor loss limited quality factor of a diamond disc resonator. The resonator is anchored to the substrate by a polysilicon post and power is transmitted to the substrate through the post. A perfectly matched layer is used to represent the essentially infinite substrate. The model is based on a paper presented at the 2007 COMSOL conference in Grenoble (P. Steeneken \"Parameter Extraction and Support-Loss in MEMS Resonators\", COMSOL Users Conference 2007, Grenoble).");

    model.label("disc_resonator_anchor_losses.mph");

    model.result().report().create("rpt1", "Report");
    model.result().report("rpt1").set("templatesource", "complete");
    model.result().report("rpt1").feature().clear();
    model.result().report("rpt1").create("tp1", "TitlePage");
    model.result().report("rpt1").create("toc1", "TableOfContents");
    model.result().report("rpt1").create("sec1", "Section");
    model.result().report("rpt1").feature("sec1").set("source", "custom");
    model.result().report("rpt1").feature("sec1").set("heading", "Global Definitions");
    model.result().report("rpt1").feature("sec1").create("root1", "Model");
    model.result().report("rpt1").feature("sec1").create("sec1", "Section");
    model.result().report("rpt1").feature("sec1").feature("sec1").set("source", "custom");
    model.result().report("rpt1").feature("sec1").feature("sec1").set("heading", "Parameters");
    model.result().report("rpt1").feature("sec1").feature("sec1").create("param1", "Parameter");
    model.result().report("rpt1").feature("sec1").feature("sec1").feature("param1").set("noderef", "default");
    model.result().report("rpt1").create("sec2", "Section");
    model.result().report("rpt1").feature("sec2").set("source", "custom");
    model.result().report("rpt1").feature("sec2").set("heading", "Component 1");
    model.result().report("rpt1").feature("sec2").create("comp1", "ModelNode");
    model.result().report("rpt1").feature("sec2").feature("comp1").set("noderef", "comp1");
    model.result().report("rpt1").feature("sec2").feature("comp1").set("includeauthor", true);
    model.result().report("rpt1").feature("sec2").feature("comp1").set("includedatecreated", true);
    model.result().report("rpt1").feature("sec2").feature("comp1").set("includeversion", true);
    model.result().report("rpt1").feature("sec2").create("sec1", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec1").set("source", "custom");
    model.result().report("rpt1").feature("sec2").feature("sec1").set("heading", "Definitions");
    model.result().report("rpt1").feature("sec2").feature("sec1").create("sec1", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec1").set("source", "custom");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec1")
         .set("heading", "Variable Utilities");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec1").create("sec1", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec1").feature("sec1")
         .set("source", "firstchild");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec1").feature("sec1")
         .set("heading", "Participation Factors 1");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec1").feature("sec1")
         .create("mpf1", "ParticipationFactors");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec1").feature("sec1").feature("mpf1")
         .set("noderef", "mpf1");
    model.result().report("rpt1").feature("sec2").feature("sec1").create("sec2", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec2").set("source", "custom");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec2")
         .set("heading", "Coordinate Systems");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec2").create("sec1", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec2").feature("sec1")
         .set("source", "firstchild");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec2").feature("sec1")
         .set("heading", "Boundary System 1");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec2").feature("sec1")
         .create("csys1", "CoordinateSystem");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec2").feature("sec1").feature("csys1")
         .set("noderef", "sys1");
    model.result().report("rpt1").feature("sec2").feature("sec1").create("sec3", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec3").set("source", "custom");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec3")
         .set("heading", "Artificial Domains");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec3").create("sec1", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec3").feature("sec1")
         .set("source", "firstchild");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec3").feature("sec1")
         .set("heading", "Perfectly Matched Layer 1");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec3").feature("sec1")
         .create("pml1", "PML");
    model.result().report("rpt1").feature("sec2").feature("sec1").feature("sec3").feature("sec1").feature("pml1")
         .set("noderef", "pml1");
    model.result().report("rpt1").feature("sec2").create("sec2", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec2").set("source", "firstchild");
    model.result().report("rpt1").feature("sec2").feature("sec2").set("heading", "Geometry 1");
    model.result().report("rpt1").feature("sec2").feature("sec2").create("geom1", "Geometry");
    model.result().report("rpt1").feature("sec2").feature("sec2").feature("geom1").set("noderef", "geom1");
    model.result().report("rpt1").feature("sec2").create("sec3", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec3").set("source", "custom");
    model.result().report("rpt1").feature("sec2").feature("sec3").set("heading", "Materials");
    model.result().report("rpt1").feature("sec2").feature("sec3").create("sec1", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec1").set("source", "firstchild");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec1")
         .set("heading", "Silicon Substrate");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec1").create("mat1", "Material");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec1").feature("mat1")
         .set("noderef", "mat1");
    model.result().report("rpt1").feature("sec2").feature("sec3").create("sec2", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec2").set("source", "firstchild");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec2").set("heading", "Polysilicon");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec2").create("mat1", "Material");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec2").feature("mat1")
         .set("noderef", "mat2");
    model.result().report("rpt1").feature("sec2").feature("sec3").create("sec3", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec3").set("source", "firstchild");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec3").set("heading", "Diamond");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec3").create("mat1", "Material");
    model.result().report("rpt1").feature("sec2").feature("sec3").feature("sec3").feature("mat1")
         .set("noderef", "mat3");
    model.result().report("rpt1").feature("sec2").create("sec4", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec4").set("source", "firstchild");
    model.result().report("rpt1").feature("sec2").feature("sec4").set("heading", "Solid Mechanics");
    model.result().report("rpt1").feature("sec2").feature("sec4").create("phys1", "Physics");
    model.result().report("rpt1").feature("sec2").feature("sec4").feature("phys1").set("noderef", "solid");
    model.result().report("rpt1").feature("sec2").create("sec5", "Section");
    model.result().report("rpt1").feature("sec2").feature("sec5").set("source", "firstchild");
    model.result().report("rpt1").feature("sec2").feature("sec5").set("heading", "Mesh 1");
    model.result().report("rpt1").feature("sec2").feature("sec5").create("mesh1", "Mesh");
    model.result().report("rpt1").feature("sec2").feature("sec5").feature("mesh1").set("noderef", "mesh1");
    model.result().report("rpt1").create("sec3", "Section");
    model.result().report("rpt1").feature("sec3").set("source", "custom");
    model.result().report("rpt1").feature("sec3").set("heading", "Study 1");
    model.result().report("rpt1").feature("sec3").create("std1", "Study");
    model.result().report("rpt1").feature("sec3").feature("std1").set("noderef", "std1");
    model.result().report("rpt1").feature("sec3").create("sec1", "Section");
    model.result().report("rpt1").feature("sec3").feature("sec1").set("source", "custom");
    model.result().report("rpt1").feature("sec3").feature("sec1").set("heading", "Solver Configurations");
    model.result().report("rpt1").feature("sec3").feature("sec1").create("sec1", "Section");
    model.result().report("rpt1").feature("sec3").feature("sec1").feature("sec1").set("source", "firstchild");
    model.result().report("rpt1").feature("sec3").feature("sec1").feature("sec1").set("heading", "Solution 1");
    model.result().report("rpt1").feature("sec3").feature("sec1").feature("sec1").create("sol1", "Solver");
    model.result().report("rpt1").feature("sec3").feature("sec1").feature("sec1").feature("sol1")
         .set("noderef", "sol1");
    model.result().report("rpt1").create("sec4", "Section");
    model.result().report("rpt1").feature("sec4").set("source", "custom");
    model.result().report("rpt1").feature("sec4").set("heading", "Results");
    model.result().report("rpt1").feature("sec4").create("sec1", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec1").set("source", "custom");
    model.result().report("rpt1").feature("sec4").feature("sec1").set("heading", "Datasets");
    model.result().report("rpt1").feature("sec4").feature("sec1").create("sec1", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec1").feature("sec1").set("source", "firstchild");
    model.result().report("rpt1").feature("sec4").feature("sec1").feature("sec1")
         .set("heading", "Study 1/Solution 1");
    model.result().report("rpt1").feature("sec4").feature("sec1").feature("sec1").create("dset1", "DataSet");
    model.result().report("rpt1").feature("sec4").feature("sec1").feature("sec1").feature("dset1")
         .set("noderef", "dset1");
    model.result().report("rpt1").feature("sec4").feature("sec1").create("sec2", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec1").feature("sec2").set("source", "firstchild");
    model.result().report("rpt1").feature("sec4").feature("sec1").feature("sec2").set("heading", "Revolution 2D");
    model.result().report("rpt1").feature("sec4").feature("sec1").feature("sec2").create("dset1", "DataSet");
    model.result().report("rpt1").feature("sec4").feature("sec1").feature("sec2").feature("dset1")
         .set("noderef", "dset1solidrev");
    model.result().report("rpt1").feature("sec4").create("sec2", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec2").set("source", "custom");
    model.result().report("rpt1").feature("sec4").feature("sec2").set("heading", "Derived Values");
    model.result().report("rpt1").feature("sec4").feature("sec2").create("sec1", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec2").feature("sec1").set("source", "firstchild");
    model.result().report("rpt1").feature("sec4").feature("sec2").feature("sec1")
         .set("heading", "Global Evaluation 1");
    model.result().report("rpt1").feature("sec4").feature("sec2").feature("sec1").create("num1", "DerivedValues");
    model.result().report("rpt1").feature("sec4").feature("sec2").feature("sec1").feature("num1")
         .set("noderef", "gev1");
    model.result().report("rpt1").feature("sec4").create("sec3", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec3").set("source", "custom");
    model.result().report("rpt1").feature("sec4").feature("sec3").set("heading", "Tables");
    model.result().report("rpt1").feature("sec4").feature("sec3").create("sec1", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec3").feature("sec1").set("source", "firstchild");
    model.result().report("rpt1").feature("sec4").feature("sec3").feature("sec1").set("heading", "Table 1");
    model.result().report("rpt1").feature("sec4").feature("sec3").feature("sec1").create("mtbl1", "Table");
    model.result().report("rpt1").feature("sec4").feature("sec3").feature("sec1").feature("mtbl1")
         .set("noderef", "tbl1");
    model.result().report("rpt1").feature("sec4").create("sec4", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec4").set("source", "custom");
    model.result().report("rpt1").feature("sec4").feature("sec4").set("heading", "Plot Groups");
    model.result().report("rpt1").feature("sec4").feature("sec4").create("sec1", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec4").feature("sec1").set("source", "firstchild");
    model.result().report("rpt1").feature("sec4").feature("sec4").feature("sec1")
         .set("heading", "Mode Shape (solid)");
    model.result().report("rpt1").feature("sec4").feature("sec4").feature("sec1").create("pg1", "PlotGroup");
    model.result().report("rpt1").feature("sec4").feature("sec4").feature("sec1").feature("pg1")
         .set("noderef", "pg1");
    model.result().report("rpt1").feature("sec4").feature("sec4").create("sec2", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec4").feature("sec2").set("source", "firstchild");
    model.result().report("rpt1").feature("sec4").feature("sec4").feature("sec2")
         .set("heading", "Mode Shape, 3D (solid)");
    model.result().report("rpt1").feature("sec4").feature("sec4").feature("sec2").create("pg1", "PlotGroup");
    model.result().report("rpt1").feature("sec4").feature("sec4").feature("sec2").feature("pg1")
         .set("noderef", "pg2");
    model.result().report("rpt1").feature("sec4").create("sec5", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec5").set("source", "custom");
    model.result().report("rpt1").feature("sec4").feature("sec5").set("heading", "Evaluation Groups");
    model.result().report("rpt1").feature("sec4").feature("sec5").create("sec1", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec5").feature("sec1").set("source", "firstchild");
    model.result().report("rpt1").feature("sec4").feature("sec5").feature("sec1")
         .set("heading", "Eigenfrequencies (Study 1)");
    model.result().report("rpt1").feature("sec4").feature("sec5").feature("sec1").create("evgr1", "EvaluationGroup");
    model.result().report("rpt1").feature("sec4").feature("sec5").feature("sec1").feature("evgr1")
         .set("noderef", "std1EvgFrq");
    model.result().report("rpt1").feature("sec4").feature("sec5").create("sec2", "Section");
    model.result().report("rpt1").feature("sec4").feature("sec5").feature("sec2").set("source", "firstchild");
    model.result().report("rpt1").feature("sec4").feature("sec5").feature("sec2")
         .set("heading", "Participation Factors (Study 1)");
    model.result().report("rpt1").feature("sec4").feature("sec5").feature("sec2").create("evgr1", "EvaluationGroup");
    model.result().report("rpt1").feature("sec4").feature("sec5").feature("sec2").feature("evgr1")
         .set("noderef", "std1mpf1");
    model.result().report("rpt1").set("filename", "disc_resonator_anchor_losses");
    model.result().report("rpt1").set("enumlevel", "all");
    model.result().report("rpt1").run();
    model.result().report().create("pres1", "Presentation");
    model.result().report("pres1").set("templatesource", "detailed");
    model.result().report("pres1").feature().clear();
    model.result().report("pres1").create("tsld1", "TitleSlide");
    model.result().report("pres1").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec1").set("source", "custom");
    model.result().report("pres1").feature("sec1").set("heading", "Global Definitions");
    model.result().report("pres1").feature("sec1").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec1").feature("sec1").set("source", "custom");

    return model;
  }

  public static Model run2(Model model) {
    model.result().report("pres1").feature("sec1").feature("sec1").set("heading", "Parameters");
    model.result().report("pres1").feature("sec1").feature("sec1").create("param1", "Parameter");
    model.result().report("pres1").feature("sec1").feature("sec1").feature("param1").set("noderef", "default");
    model.result().report("pres1").create("sec2", "SectionSlide");
    model.result().report("pres1").feature("sec2").set("source", "custom");
    model.result().report("pres1").feature("sec2").set("heading", "Component 1");
    model.result().report("pres1").feature("sec2").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec2").feature("sec1").set("source", "custom");
    model.result().report("pres1").feature("sec2").feature("sec1").set("heading", "Definitions");
    model.result().report("pres1").feature("sec2").feature("sec1").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec2").feature("sec1").feature("sec1").set("source", "custom");
    model.result().report("pres1").feature("sec2").feature("sec1").feature("sec1")
         .set("heading", "Variable Utilities");
    model.result().report("pres1").feature("sec2").feature("sec1").feature("sec1").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec2").feature("sec1").feature("sec1").feature("sec1")
         .set("source", "firstchild");
    model.result().report("pres1").feature("sec2").feature("sec1").feature("sec1").feature("sec1")
         .set("heading", "Participation Factors 1");
    model.result().report("pres1").feature("sec2").feature("sec1").feature("sec1").feature("sec1")
         .create("mpf1", "ParticipationFactors");
    model.result().report("pres1").feature("sec2").feature("sec1").feature("sec1").feature("sec1").feature("mpf1")
         .set("noderef", "mpf1");
    model.result().report("pres1").feature("sec2").create("sec2", "SectionSlide");
    model.result().report("pres1").feature("sec2").feature("sec2").set("source", "firstchild");
    model.result().report("pres1").feature("sec2").feature("sec2").set("heading", "Geometry 1");
    model.result().report("pres1").feature("sec2").feature("sec2").create("geom1", "Geometry");
    model.result().report("pres1").feature("sec2").feature("sec2").feature("geom1").set("noderef", "geom1");
    model.result().report("pres1").feature("sec2").create("sec3", "SectionSlide");
    model.result().report("pres1").feature("sec2").feature("sec3").set("source", "custom");
    model.result().report("pres1").feature("sec2").feature("sec3").set("heading", "Materials");
    model.result().report("pres1").feature("sec2").feature("sec3").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec1").set("source", "firstchild");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec1")
         .set("heading", "Silicon Substrate");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec1").create("mat1", "Material");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec1").feature("mat1")
         .set("noderef", "mat1");
    model.result().report("pres1").feature("sec2").feature("sec3").create("sec2", "SectionSlide");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec2").set("source", "firstchild");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec2").set("heading", "Polysilicon");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec2").create("mat1", "Material");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec2").feature("mat1")
         .set("noderef", "mat2");
    model.result().report("pres1").feature("sec2").feature("sec3").create("sec3", "SectionSlide");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec3").set("source", "firstchild");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec3").set("heading", "Diamond");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec3").create("mat1", "Material");
    model.result().report("pres1").feature("sec2").feature("sec3").feature("sec3").feature("mat1")
         .set("noderef", "mat3");
    model.result().report("pres1").feature("sec2").create("sec4", "SectionSlide");
    model.result().report("pres1").feature("sec2").feature("sec4").set("source", "firstchild");
    model.result().report("pres1").feature("sec2").feature("sec4").set("heading", "Solid Mechanics");
    model.result().report("pres1").feature("sec2").feature("sec4").create("phys1", "Physics");
    model.result().report("pres1").feature("sec2").feature("sec4").feature("phys1").set("noderef", "solid");
    model.result().report("pres1").feature("sec2").create("sec5", "SectionSlide");
    model.result().report("pres1").feature("sec2").feature("sec5").set("source", "firstchild");
    model.result().report("pres1").feature("sec2").feature("sec5").set("heading", "Mesh 1");
    model.result().report("pres1").feature("sec2").feature("sec5").create("mesh1", "Mesh");
    model.result().report("pres1").feature("sec2").feature("sec5").feature("mesh1").set("noderef", "mesh1");
    model.result().report("pres1").create("sec3", "SectionSlide");
    model.result().report("pres1").feature("sec3").set("source", "custom");
    model.result().report("pres1").feature("sec3").set("heading", "Study 1");
    model.result().report("pres1").feature("sec3").create("std1", "Study");
    model.result().report("pres1").feature("sec3").feature("std1").set("noderef", "std1");
    model.result().report("pres1").create("sec4", "SectionSlide");
    model.result().report("pres1").feature("sec4").set("source", "custom");
    model.result().report("pres1").feature("sec4").set("heading", "Results");
    model.result().report("pres1").feature("sec4").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec1").set("source", "custom");
    model.result().report("pres1").feature("sec4").feature("sec1").set("heading", "Datasets");
    model.result().report("pres1").feature("sec4").feature("sec1").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec1").feature("sec1").set("source", "firstchild");
    model.result().report("pres1").feature("sec4").feature("sec1").feature("sec1")
         .set("heading", "Study 1/Solution 1");
    model.result().report("pres1").feature("sec4").feature("sec1").feature("sec1").create("dset1", "DataSet");
    model.result().report("pres1").feature("sec4").feature("sec1").feature("sec1").feature("dset1")
         .set("noderef", "dset1");
    model.result().report("pres1").feature("sec4").feature("sec1").create("sec2", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec1").feature("sec2").set("source", "firstchild");
    model.result().report("pres1").feature("sec4").feature("sec1").feature("sec2").set("heading", "Revolution 2D");
    model.result().report("pres1").feature("sec4").feature("sec1").feature("sec2").create("dset1", "DataSet");
    model.result().report("pres1").feature("sec4").feature("sec1").feature("sec2").feature("dset1")
         .set("noderef", "dset1solidrev");
    model.result().report("pres1").feature("sec4").create("sec2", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec2").set("source", "custom");
    model.result().report("pres1").feature("sec4").feature("sec2").set("heading", "Derived Values");
    model.result().report("pres1").feature("sec4").feature().remove("sec2");
    model.result().report("pres1").feature("sec4").create("sec2", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec2").set("source", "custom");
    model.result().report("pres1").feature("sec4").feature("sec2").set("heading", "Tables");
    model.result().report("pres1").feature("sec4").feature("sec2").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec2").feature("sec1").set("source", "firstchild");
    model.result().report("pres1").feature("sec4").feature("sec2").feature("sec1").set("heading", "Table 1");
    model.result().report("pres1").feature("sec4").feature("sec2").feature("sec1").create("mtbl1", "Table");
    model.result().report("pres1").feature("sec4").feature("sec2").feature("sec1").feature("mtbl1")
         .set("noderef", "tbl1");
    model.result().report("pres1").feature("sec4").create("sec3", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec3").set("source", "custom");
    model.result().report("pres1").feature("sec4").feature("sec3").set("heading", "Plot Groups");
    model.result().report("pres1").feature("sec4").feature("sec3").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec3").feature("sec1").set("source", "firstchild");
    model.result().report("pres1").feature("sec4").feature("sec3").feature("sec1")
         .set("heading", "Mode Shape (solid)");
    model.result().report("pres1").feature("sec4").feature("sec3").feature("sec1").create("pg1", "PlotGroup");
    model.result().report("pres1").feature("sec4").feature("sec3").feature("sec1").feature("pg1")
         .set("noderef", "pg1");
    model.result().report("pres1").feature("sec4").feature("sec3").create("sec2", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec3").feature("sec2").set("source", "firstchild");
    model.result().report("pres1").feature("sec4").feature("sec3").feature("sec2")
         .set("heading", "Mode Shape, 3D (solid)");
    model.result().report("pres1").feature("sec4").feature("sec3").feature("sec2").create("pg1", "PlotGroup");
    model.result().report("pres1").feature("sec4").feature("sec3").feature("sec2").feature("pg1")
         .set("noderef", "pg2");
    model.result().report("pres1").feature("sec4").create("sec4", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec4").set("source", "custom");
    model.result().report("pres1").feature("sec4").feature("sec4").set("heading", "Evaluation Groups");
    model.result().report("pres1").feature("sec4").feature("sec4").create("sec1", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec4").feature("sec1").set("source", "firstchild");
    model.result().report("pres1").feature("sec4").feature("sec4").feature("sec1")
         .set("heading", "Eigenfrequencies (Study 1)");
    model.result().report("pres1").feature("sec4").feature("sec4").feature("sec1")
         .create("evgr1", "EvaluationGroup");
    model.result().report("pres1").feature("sec4").feature("sec4").feature("sec1").feature("evgr1")
         .set("noderef", "std1EvgFrq");
    model.result().report("pres1").feature("sec4").feature("sec4").create("sec2", "SectionSlide");
    model.result().report("pres1").feature("sec4").feature("sec4").feature("sec2").set("source", "firstchild");
    model.result().report("pres1").feature("sec4").feature("sec4").feature("sec2")
         .set("heading", "Participation Factors (Study 1)");
    model.result().report("pres1").feature("sec4").feature("sec4").feature("sec2")
         .create("evgr1", "EvaluationGroup");
    model.result().report("pres1").feature("sec4").feature("sec4").feature("sec2").feature("evgr1")
         .set("noderef", "std1mpf1");
    model.result().report("pres1").set("filename", "disc_resonator_anchor_losses");
    model.result().report("pres1").set("sectionslidelevel", "3");
    model.result().report("pres1").set("openwhenfinished", false);
    model.result().report("pres1").run();

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    run2(model);
  }

}
