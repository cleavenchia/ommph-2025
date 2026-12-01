/*
 * exampleOMC20190915_sme_wvo.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Mar 6 2025, 16:01 by COMSOL 6.3.0.290. */
public class exampleOMC20190915_sme_wvo {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\oldcomsolmodels");

    model.component().create("comp");

    model.component("comp").label("Nanobeam FEM simulation");

    model.component("comp").geom().create("beam", 3);
    model.component("comp").geom("beam").label("Nanobeam geometry");
    model.component("comp").geom("beam").feature().create("beamWP", "WorkPlane");
    model.component("comp").geom("beam").feature("beamWP").set("planetype", "quick");
    model.component("comp").geom("beam").feature("beamWP").set("quickplane", "xy");
    model.component("comp").geom("beam").feature("beamWP").set("quickz", -2.6870000000000007E-7);
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("beamplane", "Rectangle");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamplane").set("type", "solid");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamplane").set("base", "corner");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamplane")
         .set("pos", new double[]{0, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamplane")
         .set("size", new double[]{1.0060538911000003E-5, 5.374E-7});
    model.component("comp").geom("beam").run("beamWP");
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_1", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_1").set("pos", new double[]{0, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_1")
         .set("semiaxes", new double[]{1.6156982965954466E-7, 1.7299075651155346E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_2", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_2")
         .set("pos", new double[]{4.7571975800000005E-7, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_2")
         .set("semiaxes", new double[]{1.5943596595190707E-7, 1.7758764595225305E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_3", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_3")
         .set("pos", new double[]{9.553058545234376E-7, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_3")
         .set("semiaxes", new double[]{1.5391950683647407E-7, 1.903615872896721E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_4", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_4")
         .set("pos", new double[]{1.4450850253359376E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_4")
         .set("semiaxes", new double[]{1.4642240026389633E-7, 2.1006700777058282E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_5", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_5")
         .set("pos", new double[]{1.9492750942812503E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_5")
         .set("semiaxes", new double[]{1.3821695939879291E-7, 2.35377245935249E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_6", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_6")
         .set("pos", new double[]{2.46998497328125E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_6")
         .set("semiaxes", new double[]{1.303003035450503E-7, 2.6442039326633525E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_7", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_7")
         .set("pos", new double[]{3.0072146623359377E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_7")
         .set("semiaxes", new double[]{1.233850118639165E-7, 2.94450681233921E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_8", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_8")
         .set("pos", new double[]{3.5588552495234377E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_8")
         .set("semiaxes", new double[]{1.1796774626826675E-7, 3.217191710521391E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_9", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_9")
         .set("pos", new double[]{4.120688911E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_9")
         .set("semiaxes", new double[]{1.1442981228907978E-7, 3.416355597724704E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_10", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_10")
         .set("pos", new double[]{4.686388911000001E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_10")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_11", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_11")
         .set("pos", new double[]{5.252088911000001E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_11")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_12", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_12")
         .set("pos", new double[]{5.817788911000001E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_12")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_13", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_13")
         .set("pos", new double[]{6.383488911000002E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_13")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_14", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_14")
         .set("pos", new double[]{6.949188911000002E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_14")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_15", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_15")
         .set("pos", new double[]{7.5148889110000025E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_15")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_16", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_16")
         .set("pos", new double[]{8.080588911000002E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_16")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_17", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_17")
         .set("pos", new double[]{8.646288911000002E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_17")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_18", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_18")
         .set("pos", new double[]{9.211988911000003E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_18")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("hole_19", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_19")
         .set("pos", new double[]{9.777688911000003E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_19")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").run("beamWP");
    model.component("comp").geom("beam").feature("beamWP").geom().feature().create("beamComp", "Compose");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamComp").selection("input")
         .set(new String[]{"beamplane", "hole_1", "hole_2", "hole_3", "hole_4", "hole_5", "hole_6", "hole_7", "hole_8", "hole_9", 
         "hole_10", "hole_11", "hole_12", "hole_13", "hole_14", "hole_15", "hole_16", "hole_17", "hole_18", "hole_19"});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamComp")
         .set("formula", "beamplane - hole_1 - hole_2 - hole_3 - hole_4 - hole_5 - hole_6 - hole_7 - hole_8 - hole_9 - hole_10 - hole_11 - hole_12 - hole_13 - hole_14 - hole_15 - hole_16 - hole_17 - hole_18 - hole_19");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamComp").set("intbnd", false);
    model.component("comp").geom("beam").run("beamWP");
    model.component("comp").geom("beam").feature().create("beamHoles", "Extrude");
    model.component("comp").geom("beam").feature("beamHoles").set("distance", 5.374000000000001E-7);
    model.component("comp").geom("beam").run("beamHoles");
    model.component("comp").geom("beam").feature().create("beamTriWP", "WorkPlane");
    model.component("comp").geom("beam").feature("beamTriWP").set("planetype", "coordinates");
    model.component("comp").geom("beam").feature("beamTriWP")
         .set("genpoints", new double[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 1}});
    model.component("comp").geom("beam").feature("beamTriWP").geom().feature().create("beamTri", "Polygon");
    model.component("comp").geom("beam").feature("beamTriWP").geom().feature("beamTri").set("type", "solid");
    model.component("comp").geom("beam").feature("beamTriWP").geom().feature("beamTri")
         .set("x", new double[]{0, 0, 5.374E-7});
    model.component("comp").geom("beam").feature("beamTriWP").geom().feature("beamTri")
         .set("y", new double[]{-2.6870000000000007E-7, 2.6870000000000007E-7, 2.6870000000000007E-7});
    model.component("comp").geom("beam").run("beamTriWP");
    model.component("comp").geom("beam").feature().create("beamTriExt", "Extrude");
    model.component("comp").geom("beam").feature("beamTriExt").set("distance", 1.0060538911000003E-5);
    model.component("comp").geom("beam").feature().create("beamHolesTri", "Compose");
    model.component("comp").geom("beam").feature("beamHolesTri").selection("input").set(new String[]{"beamHoles"});
    model.component("comp").geom("beam").feature("beamHolesTri").set("formula", "beamTriExt * beamHoles");
    model.component("comp").geom("beam").run("beamHolesTri");
    model.component("comp").geom("beam").run();
    model.component("comp").geom("beam").feature().create("cyl_cut_wp", "WorkPlane");
    model.component("comp").geom("beam").feature("cyl_cut_wp").set("planetype", "quick");
    model.component("comp").geom("beam").feature("cyl_cut_wp").set("quickplane", "xz");
    model.component("comp").geom("beam").feature("cyl_cut_wp").geom().feature().create("cyl_cut", "Rectangle");
    model.component("comp").geom("beam").feature("cyl_cut_wp").geom().feature("cyl_cut").set("type", "solid");
    model.component("comp").geom("beam").feature("cyl_cut_wp").geom().feature("cyl_cut")
         .set("pos", new double[]{0, 0});
    model.component("comp").geom("beam").feature("cyl_cut_wp").geom().feature("cyl_cut")
         .set("size", new double[]{1.0060538911000003E-5, 3.6614000000000002E-6});
    model.component("comp").geom("beam").feature().create("air_cyl", "Revolve");
    model.component("comp").geom("beam").feature("air_cyl").selection("input").set(new String[]{"cyl_cut_wp"});
    model.component("comp").geom("beam").feature("air_cyl").set("angle1", "-180");
    model.component("comp").geom("beam").feature("air_cyl").set("axis", new double[]{1, 0});
    model.component("comp").geom("beam").feature("air_cyl").set("pos", new double[]{0, 0});
    model.component("comp").geom("beam").feature("air_cyl").set("angle2", "0");
    model.component("comp").geom("beam").feature().create("beamHolesAir", "Compose");
    model.component("comp").geom("beam").feature("beamHolesAir").selection("input").set(new String[]{"air_cyl"});
    model.component("comp").geom("beam").feature("beamHolesAir").set("formula", "beamHolesTri + air_cyl");
    model.component("comp").geom("beam").run();
    model.component("comp").geom("beam").create("beamSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamSel").set("xmin", -1.0E-8);
    model.component("comp").geom("beam").feature("beamSel").set("xmax", 1.0070538911000003E-5);
    model.component("comp").geom("beam").feature("beamSel").set("ymin", -1.0E-8);
    model.component("comp").geom("beam").feature("beamSel").set("ymax", 5.474E-7);
    model.component("comp").geom("beam").feature("beamSel").set("zmin", -2.787000000000001E-7);
    model.component("comp").geom("beam").feature("beamSel").set("zmax", 2.787000000000001E-7);
    model.component("comp").geom("beam").feature("beamSel").set("entitydim", 3);
    model.component("comp").geom("beam").feature("beamSel").set("condition", "inside");
    model.component("comp").geom("beam").run("beamSel");
    model.component("comp").geom("beam").create("beamCylSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamCylSel").set("xmin", -1.0E-8);
    model.component("comp").geom("beam").feature("beamCylSel").set("xmax", 1.0070538911000003E-5);
    model.component("comp").geom("beam").feature("beamCylSel").set("ymin", -1.0E-8);
    model.component("comp").geom("beam").feature("beamCylSel").set("ymax", 3.6714E-6);
    model.component("comp").geom("beam").feature("beamCylSel").set("zmin", -3.6714E-6);
    model.component("comp").geom("beam").feature("beamCylSel").set("zmax", 3.6714E-6);
    model.component("comp").geom("beam").feature("beamCylSel").set("condition", "inside");
    model.component("comp").geom("beam").run("beamCylSel");
    model.component("comp").geom("beam").create("cylSel", "DifferenceSelection");
    model.component("comp").geom("beam").feature("cylSel").set("entitydim", 3);
    model.component("comp").geom("beam").feature("cylSel").set("add", "beamCylSel");
    model.component("comp").geom("beam").feature("cylSel").set("subtract", "beamSel");
    model.component("comp").geom("beam").run("cylSel");
    model.component("comp").geom("beam").create("beamXsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamXsymSel").set("xmin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamXsymSel").set("xmax", 5.0E-9);
    model.component("comp").geom("beam").feature("beamXsymSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamXsymSel").set("ymax", 5.424E-7);
    model.component("comp").geom("beam").feature("beamXsymSel").set("zmin", -2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamXsymSel").set("zmax", 2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamXsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("beamXsymSel").set("condition", "allvertices");
    model.component("comp").geom("beam").run("beamXsymSel");
    model.component("comp").geom("beam").create("beamXendSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamXendSel").set("xmin", 1.0055538911000002E-5);
    model.component("comp").geom("beam").feature("beamXendSel").set("xmax", 1.0065538911000004E-5);
    model.component("comp").geom("beam").feature("beamXendSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamXendSel").set("ymax", 5.424E-7);
    model.component("comp").geom("beam").feature("beamXendSel").set("zmin", -2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamXendSel").set("zmax", 2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamXendSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("beamXendSel").set("condition", "allvertices");
    model.component("comp").geom("beam").run("beamXendSel");
    model.component("comp").geom("beam").create("beamYsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamYsymSel").set("xmin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamYsymSel").set("xmax", 1.0065538911000004E-5);
    model.component("comp").geom("beam").feature("beamYsymSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamYsymSel").set("ymax", 5.0E-9);
    model.component("comp").geom("beam").feature("beamYsymSel").set("zmin", -2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamYsymSel").set("zmax", 2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamYsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("beamYsymSel").set("condition", "allvertices");
    model.component("comp").geom("beam").run("beamYsymSel");
    model.component("comp").geom("beam").create("beamZsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamZsymSel").set("xmin", 5.0E-9);
    model.component("comp").geom("beam").feature("beamZsymSel").set("xmax", 1.0E-8);
    model.component("comp").geom("beam").feature("beamZsymSel").set("ymin", 5.274E-7);
    model.component("comp").geom("beam").feature("beamZsymSel").set("ymax", 5.324000000000001E-7);
    model.component("comp").geom("beam").feature("beamZsymSel").set("zmin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamZsymSel").set("zmax", 5.0E-9);
    model.component("comp").geom("beam").feature("beamZsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("beamZsymSel").set("condition", "intersects");
    model.component("comp").geom("beam").run("beamZsymSel");
    model.component("comp").geom("beam").create("cylXsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylXsymSel").set("xmin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylXsymSel").set("xmax", 5.0E-9);
    model.component("comp").geom("beam").feature("cylXsymSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylXsymSel").set("ymax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylXsymSel").set("zmin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylXsymSel").set("zmax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylXsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylXsymSel").set("condition", "allvertices");
    model.component("comp").geom("beam").run("cylXsymSel");
    model.component("comp").geom("beam").create("cylXendSel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylXendSel").set("xmin", 1.0055538911000002E-5);
    model.component("comp").geom("beam").feature("cylXendSel").set("xmax", 1.0065538911000004E-5);
    model.component("comp").geom("beam").feature("cylXendSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylXendSel").set("ymax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylXendSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylXendSel").set("ymax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylXendSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylXendSel").set("condition", "allvertices");
    model.component("comp").geom("beam").run("cylXendSel");
    model.component("comp").geom("beam").create("cylYsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylYsymSel").set("xmin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylYsymSel").set("xmax", 1.0065538911000004E-5);
    model.component("comp").geom("beam").feature("cylYsymSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylYsymSel").set("ymax", 5.0E-9);
    model.component("comp").geom("beam").feature("cylYsymSel").set("zmin", -3.6664E-6);
    model.component("comp").geom("beam").feature("cylYsymSel").set("zmax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylYsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylYsymSel").set("condition", "allvertices");
    model.component("comp").geom("beam").run("cylYsymSel");
    model.component("comp").geom("beam").create("cylZsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylZsymSel").set("xmin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylZsymSel").set("xmax", 1.0065538911000004E-5);
    model.component("comp").geom("beam").feature("cylZsymSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylZsymSel").set("ymax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylZsymSel").set("zmin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylZsymSel").set("zmax", 5.0E-9);
    model.component("comp").geom("beam").feature("cylZsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylZsymSel").set("condition", "allvertices");
    model.component("comp").geom("beam").run("cylZsymSel");
    model.component("comp").geom("beam").create("cylCurvSel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylCurvSel").set("xmin", 5.0E-9);
    model.component("comp").geom("beam").feature("cylCurvSel").set("xmax", 1.0E-8);
    model.component("comp").geom("beam").feature("cylCurvSel").set("ymin", 2.539000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurvSel").set("ymax", 2.639000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurvSel").set("zmin", 2.539000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurvSel").set("zmax", 2.639000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurvSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylCurvSel").set("condition", "intersects");
    model.component("comp").geom("beam").run("cylCurvSel");
    model.component("comp").geom("beam").create("cylCurv2Sel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("xmin", 5.0E-9);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("xmax", 1.0E-8);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("ymin", 2.539000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("ymax", 2.639000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("zmin", -2.639000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("zmax", -2.539000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("condition", "intersects");
    model.component("comp").geom("beam").run("cylCurv2Sel");

    model.component("comp").material().create("diamond");
    model.component("comp").material("diamond").label("diamond");
    model.component("comp").material("diamond").propertyGroup("def").set("density", 3500);
    model.component("comp").material("diamond").propertyGroup()
         .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
    model.component("comp").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("DVo", new double[]{1.076E12, 1.25E11, 1.076E12, 1.25E11, 1.25E11, 1.076E12, 0, 0, 0, 5.78E11, 0, 0, 0, 0, 5.78E11, 0, 0, 0, 0, 0, 5.78E11});
    model.component("comp").material("diamond").selection().geom("beam", 3);
    model.component("comp").material("diamond").selection().set(new int[]{2});
    model.component("comp").material().create("air");
    model.component("comp").material("air").label("Air");
    model.component("comp").material("air").propertyGroup().create("air_ref", "Refractive index");
    model.component("comp").material("air").propertyGroup("def").set("electricconductivity", 0);
    model.component("comp").material("air").propertyGroup("def").set("relpermittivity", 1);
    model.component("comp").material("air").propertyGroup("def").set("relpermeability", 1);
    model.component("comp").material("air").propertyGroup("air_ref").set("n", 1);
    model.component("comp").material("diamond").propertyGroup().create("bMat_ref", "Refractive index");
    model.component("comp").material("diamond").propertyGroup("def").set("electricconductivity", "1e-12[S/m]");
    model.component("comp").material("diamond").propertyGroup("def").set("relpermittivity", 5.692996000000001);
    model.component("comp").material("diamond").propertyGroup("def").set("relpermeability", 1);
    model.component("comp").material("diamond").propertyGroup("bMat_ref").set("n", 2.386);
    model.component("comp").material("air").selection().geom("beam", 3);
    model.component("comp").material("air").selection().set(new int[]{1});

    model.component("comp").physics().create("smech", "SolidMechanics", "beam");
    model.component("comp").physics("smech").feature("lemm1").set("SolidModel", "Anisotropic");
    model.component("comp").physics("smech").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
    model.component("comp").physics("smech").feature("lemm1").set("DVo_mat", "from_mat");
    model.component("comp").physics("smech").feature("lemm1").set("rho_mat", "from_mat");
    model.component("comp").physics("smech").selection().set(new int[]{2});
    model.component("comp").physics("smech").create("fixedBCs", "Fixed", 2);
    model.component("comp").physics("smech").feature("fixedBCs").label("Fixed Constraint");
    model.component("comp").physics("smech").feature("fixedBCs").selection().set(new int[]{87, 88});
    model.component("comp").physics("smech").create("symBCs", "SymmetrySolid", 2);
    model.component("comp").physics("smech").feature("symBCs").label("Symmetric BC");
    model.component("comp").physics("smech").feature("symBCs").selection()
         .set(new int[]{7, 10, 12, 13, 16, 17, 20, 21, 24, 25, 28, 29, 32, 33, 36, 37, 40, 41, 44, 45, 48, 49, 52, 53, 56, 57, 60, 61, 64, 65, 68, 69, 72, 73, 76, 77, 80, 81, 84, 85});
    model.component("comp").physics("smech").create("asymBCs", "Antisymmetry", 2);
    model.component("comp").physics("smech").feature("asymBCs").label("Anti-symmetric BC");
    model.component("comp").physics("smech").feature("asymBCs").active(false);
    model.component("comp").physics().create("emw", "ElectromagneticWaves", "beam");
    model.component("comp").physics("emw").selection().set(new int[]{2, 1});
    model.component("comp").physics("emw").create("PMCbnd", "PerfectMagneticConductor", 2);
    model.component("comp").physics("emw").feature("PMCbnd").label("Perfect Magnetic Conductor");
    model.component("comp").physics("emw").feature("PMCbnd").active(false);
    model.component("comp").physics("emw").create("scatbnd", "Scattering", 2);
    model.component("comp").physics("emw").feature("scatbnd").label("Scattering Boundary Condition");
    model.component("comp").physics("emw").feature("scatbnd").selection().set(new int[]{86, 87, 88, 89, 6, 3});
    model.component("comp").physics("emw").feature("pec1").tag("PECbnd");
    model.component("comp").physics("emw").feature("PECbnd").label("Perfect Electric Conductor");

    model.study().create("ostudy");
    model.study("ostudy").create("ostd_eigv", "Eigenvalue");
    model.study("ostudy").label("Optical Eigenmode Study");
    model.study("ostudy").feature("ostd_eigv").set("neigsactive", true);
    model.study("ostudy").feature("ostd_eigv").set("neigs", 1);
    model.study("ostudy").feature("ostd_eigv").set("shiftactive", true);
    model.study("ostudy").feature("ostd_eigv").set("shift", "0-1205922898405156i");
    model.study("ostudy").feature("ostd_eigv").set("useadvanceddisable", "on");
    model.study("ostudy").feature("ostd_eigv").set("disabledphysics", "smech");

    model.sol().create("osolv");
    model.sol("osolv").study("ostudy");
    model.sol("osolv").attach("ostudy");
    model.sol("osolv").create("osolv_stdstep", "StudyStep");
    model.sol("osolv").create("osolv_vars", "Variables");
    model.sol("osolv").create("osolv_eigv", "Eigenvalue");

    model.result().dataset("dset1").tag("odset");
    model.result().dataset("odset").set("solution", "osolv");
    model.result().dataset("odset").set("geom", "beam");
    model.result().dataset("odset").label("Optical Solutions");

    model.sol("osolv").label("Optical Eigenmode Solver");
    model.sol("osolv").feature("osolv_stdstep").set("study", "ostudy");
    model.sol("osolv").feature("osolv_stdstep").set("studystep", "ostd_eigv");
    model.sol("osolv").feature("osolv_vars").set("control", "ostd_eigv");
    model.sol("osolv").feature("osolv_eigv").set("control", "ostd_eigv");
    model.sol("osolv").feature("osolv_eigv").set("eigref", "0-1205922898405156i");
    model.sol("osolv").feature("osolv_eigv").feature("dDef").set("linsolver", "pardiso");
    model.sol("osolv").feature("osolv_eigv").feature("aDef").set("complexfun", "on");

    model.study("ostudy").feature("ostd_eigv").set("useadvanceddisable", "on");
    model.study("ostudy").feature("ostd_eigv").set("disabledphysics", "smech");

    model.component("comp").mesh().create("mesh");
    model.component("comp").mesh("mesh").feature("size").set("custom", "off");
    model.component("comp").mesh("mesh").feature("size").set("hauto", 4);
    model.component("comp").mesh("mesh").feature("size").set("custom", "on");
    model.component("comp").mesh("mesh").feature("size").set("hmax", 3.124E-7);

    model.sol("osolv").feature("osolv_stdstep").xmeshInfo();
    model.sol("osolv").feature("osolv_stdstep").clearXmesh();
    model.sol("osolv").runAll();

    model.result().dataset("odset").set("solution", "osolv");

    model.sol("osolv").getPVals();
    model.sol("osolv").getPValsImag();

    model.study().create("mstudy");
    model.study("mstudy").create("mstd_eigv", "Eigenvalue");
    model.study("mstudy").label("Mechanical Eigenmode Study");
    model.study("mstudy").feature("mstd_eigv").set("neigsactive", true);
    model.study("mstudy").feature("mstd_eigv").set("neigs", 10);
    model.study("mstudy").feature("mstd_eigv").set("shiftactive", true);
    model.study("mstudy").feature("mstd_eigv").set("shift", "0-31415926535.8979i");
    model.study("mstudy").feature("mstd_eigv").set("useadvanceddisable", "on");
    model.study("mstudy").feature("mstd_eigv").set("disabledphysics", "emw");

    model.sol().create("msolv");
    model.sol("msolv").study("mstudy");
    model.sol("msolv").attach("mstudy");
    model.sol("msolv").create("msolv_stdstep", "StudyStep");
    model.sol("msolv").create("msolv_vars", "Variables");
    model.sol("msolv").create("msolv_eigv", "Eigenvalue");

    model.result().dataset("dset1").tag("mdset");
    model.result().dataset("mdset").set("solution", "msolv");
    model.result().dataset("mdset").set("geom", "beam");
    model.result().dataset("mdset").label("Mechanical Solutions");

    return model;
  }

  public static Model run2(Model model) {

    model.sol("msolv").label("Mechanical Eigenmode Solver");
    model.sol("msolv").feature("msolv_stdstep").set("study", "mstudy");
    model.sol("msolv").feature("msolv_stdstep").set("studystep", "mstd_eigv");
    model.sol("msolv").feature("msolv_vars").set("control", "mstd_eigv");
    model.sol("msolv").feature("msolv_eigv").set("control", "mstd_eigv");
    model.sol("msolv").feature("msolv_eigv").set("eigref", "0-31415926535.8979i");
    model.sol("msolv").feature("msolv_eigv").feature("dDef").set("linsolver", "mumps");
    model.sol("msolv").feature("msolv_eigv").feature("aDef").set("complexfun", "off");

    model.study("mstudy").feature("mstd_eigv").set("useadvanceddisable", "on");
    model.study("mstudy").feature("mstd_eigv").set("disabledphysics", "emw");

    model.component("comp").mesh("mesh").feature("size").set("custom", "off");
    model.component("comp").mesh("mesh").feature("size").set("hauto", 3);

    model.sol("msolv").feature("msolv_stdstep").xmeshInfo();
    model.sol("msolv").feature("msolv_stdstep").clearXmesh();
    model.sol("msolv").runAll();

    model.result().dataset("mdset").label("Mechanical Solutions");
    model.result().dataset("mdset").set("solution", "msolv");

    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical().create("num1", "IntVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1").selection().set(new int[]{2});

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "solid.disp");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "IntVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1").selection().set(new int[]{2});

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "if(((abs(x-0)<1.1314e-06)&&(abs(y)<1.0748e-06)),1,0)*solid.disp");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "IntVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1").selection().set(new int[]{2});

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "solid.disp^2");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().set(new int[]{2});

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "solid.disp^2");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");

    model.component("comp").geom("beam").create("beamBndsAll", "AdjacentSelection");
    model.component("comp").geom("beam").feature("beamBndsAll").set("entitydim", 3);
    model.component("comp").geom("beam").feature("beamBndsAll").set("input", "beamSel");
    model.component("comp").geom("beam").feature("beamBndsAll").set("outputdim", 2);
    model.component("comp").geom("beam").feature("beamBndsAll").set("selkeep", "on");

    model.result().dataset().duplicate("mdset_bnd", "mdset");
    model.result().dataset("mdset_bnd").label("Mechanical Solutions (Boundary)");
    model.result().dataset("mdset_bnd").selection().geom("beam", 2);
    model.result().dataset("mdset_bnd").selection()
         .set(new int[]{8, 9, 11, 14, 15, 18, 19, 22, 23, 26, 27, 30, 31, 34, 35, 38, 39, 42, 43, 46, 47, 50, 51, 54, 55, 58, 59, 62, 63, 66, 67, 70, 71, 74, 75, 78, 79, 82, 83, 87, 88});
    model.result().dataset().duplicate("odset_bnd", "odset");
    model.result().dataset("odset_bnd").label("Optical Solutions (Boundary)");
    model.result().dataset("odset_bnd").selection().geom("beam", 2);
    model.result().dataset("odset_bnd").selection()
         .set(new int[]{8, 9, 11, 14, 15, 18, 19, 22, 23, 26, 27, 30, 31, 34, 35, 38, 39, 42, 43, 46, 47, 50, 51, 54, 55, 58, 59, 62, 63, 66, 67, 70, 71, 74, 75, 78, 79, 82, 83, 87, 88});
    model.result().dataset().create("jdset_bnd", "Join");
    model.result().dataset("jdset_bnd").label("OM Solutions (Boundary)");
    model.result().dataset("jdset_bnd").set("data", "odset_bnd");
    model.result().dataset("jdset_bnd").set("solutions", "one");
    model.result().dataset("jdset_bnd").set("data2", "mdset_bnd");
    model.result().dataset("jdset_bnd").set("solutions2", "one");
    model.result().dataset("jdset_bnd").set("method", "explicit");
    model.result().dataset().duplicate("mdset_vol", "mdset");
    model.result().dataset("mdset_vol").label("Mechanical Solutions (Volume)");
    model.result().dataset("mdset_vol").selection().geom("beam", 3);
    model.result().dataset("mdset_vol").selection().set(new int[]{2});
    model.result().dataset().duplicate("odset_vol", "odset");
    model.result().dataset("odset_vol").label("Optical Solutions (Volume)");
    model.result().dataset("odset_vol").selection().geom("beam", 3);
    model.result().dataset("odset_vol").selection().set(new int[]{2});
    model.result().dataset().create("jdset_vol", "Join");
    model.result().dataset("jdset_vol").label("OM Solutions (Volume)");
    model.result().dataset("jdset_vol").set("data", "odset_vol");
    model.result().dataset("jdset_vol").set("solutions", "one");
    model.result().dataset("jdset_vol").set("data2", "mdset_vol");
    model.result().dataset("jdset_vol").set("solutions2", "one");
    model.result().dataset("jdset_vol").set("method", "explicit");
    model.result().numerical().create("num1", "IntVolume");
    model.result().numerical("num1").set("data", "odset");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1").selection().all();

    model.sol("osolv").getSizeMulti();
    model.sol("osolv").getSize();
    model.sol("osolv").getPVals();
    model.sol("osolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.normE)^2*emw.epsrAv*epsilon0_const");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("odset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1").set("looplevel", new String[][]{{"1"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("osolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("odset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1").set("looplevel", new String[][]{{"1"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "odset");
    model.result().numerical("num1").selection().all();

    model.sol("osolv").getSizeMulti();
    model.sol("osolv").getSize();
    model.sol("osolv").getPVals();
    model.sol("osolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.normE)^2*emw.epsrAv*epsilon0_const");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("odset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1").set("looplevel", new String[][]{{"1"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("osolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("odset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1").set("looplevel", new String[][]{{"1"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 3);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "3");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"3"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().dataset("jdset_bnd").set("solnum", 1);
    model.result().dataset("jdset_vol").set("solnum", 1);
    model.result().dataset("jdset_bnd").set("solnum2", 3);
    model.result().dataset("jdset_vol").set("solnum2", 3);
    model.result().numerical().create("num1", "IntSurface");
    model.result().numerical("num1").set("data", "jdset_bnd");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("intvolume", "off");
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1")
         .set("expr", "data2(u*nX + v*nY + w*nZ)*((4.693)*epsilon0_const*data1(abs(emw.normE)^2-abs(nx*emw.Ex+ny*emw.Ey+nz*emw.Ez)^2)-(-0.82435)/epsilon0_const*data1(abs(nx*emw.Dx)^2+abs(ny*emw.Dy)^2+abs(nz*emw.Dz)^2))");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_bnd").set("hasbeenevaluated", true);
    model.result().dataset("odset_bnd").set("hasbeenevaluated", true);
    model.result().dataset("mdset_bnd").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");

    model.sol("osolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_bnd").set("hasbeenevaluated", true);
    model.result().dataset("odset_bnd").set("hasbeenevaluated", true);
    model.result().dataset("mdset_bnd").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_bnd").set("hasbeenevaluated", true);
    model.result().dataset("odset_bnd").set("hasbeenevaluated", true);
    model.result().dataset("mdset_bnd").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "IntVolume");
    model.result().numerical("num1").set("data", "jdset_vol");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1")
         .set("expr", "(-0.25*data2(solid.eXX))*data1(epsilon0_const*abs(emw.Ex)^2)+(-0.25*data2(solid.eYY))*data1(epsilon0_const*abs(emw.Ey)^2)+(-0.25*data2(solid.eZZ))*data1(epsilon0_const*abs(emw.Ez)^2)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");

    model.sol("osolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "IntVolume");
    model.result().numerical("num1").set("data", "jdset_vol");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1")
         .set("expr", "2*0*data1(epsilon0_const*real(emw.Ey*conj(emw.Ez)))+2*0*data1(epsilon0_const*real(emw.Ex*conj(emw.Ez)))+2*0*data1(epsilon0_const*real(emw.Ex*conj(emw.Ey)))");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);

    return model;
  }

  public static Model run3(Model model) {
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");

    model.sol("osolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "IntVolume");
    model.result().numerical("num1").set("data", "jdset_vol");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1")
         .set("expr", "( (0.043*data2(solid.eYY)) + (0.043*data2(solid.eZZ)) )*data1(epsilon0_const*abs(emw.Ex)^2)+( (0.043*data2(solid.eXX)) + (0.043*data2(solid.eZZ)) )*data1(epsilon0_const*abs(emw.Ey)^2)+( (0.043*data2(solid.eXX)) + (0.043*data2(solid.eYY)) )*data1(epsilon0_const*abs(emw.Ez)^2)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");

    model.sol("osolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "IntVolume");
    model.result().numerical("num1").set("data", "jdset_vol");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1")
         .set("expr", "2*0*data1(epsilon0_const*real(emw.Ey*conj(emw.Ez)))+2*0*data1(epsilon0_const*real(emw.Ex*conj(emw.Ez)))+2*0*data1(epsilon0_const*real(emw.Ex*conj(emw.Ey)))");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");

    model.sol("osolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "IntVolume");
    model.result().numerical("num1").set("data", "jdset_vol");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1")
         .set("expr", "0*data1(epsilon0_const*abs(emw.Ex)^2)+0*data1(epsilon0_const*abs(emw.Ey)^2)+0*data1(epsilon0_const*abs(emw.Ez)^2)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");

    model.sol("osolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "IntVolume");
    model.result().numerical("num1").set("data", "jdset_vol");
    model.result().numerical("num1").set("intorder", 4);
    model.result().numerical("num1").set("method", "auto");
    model.result().numerical("num1")
         .set("expr", "2*(-0.172*data2(2*solid.eYZ))*data1(epsilon0_const*real(emw.Ey*conj(emw.Ez)))+2*(-0.172*data2(2*solid.eXZ))*data1(epsilon0_const*real(emw.Ex*conj(emw.Ez)))+2*(-0.172*data2(2*solid.eXY))*data1(epsilon0_const*real(emw.Ex*conj(emw.Ey)))");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");

    model.sol("osolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("jdset_vol").set("hasbeenevaluated", true);
    model.result().dataset("odset_vol").set("hasbeenevaluated", true);
    model.result().dataset("mdset_vol").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{});
    model.result().numerical("num1").set("looplevel", new String[][]{});
    model.result().numerical("num1").set("looplevelindices", new String[]{});
    model.result().numerical("num1").set("interp", new String[]{});
    model.result().numerical("num1").set("solrepresentation", "solnum");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().dataset().create("odset_sec", "Sector3D");
    model.result().dataset("odset_sec").label("O Sol Full Beam XY");
    model.result().dataset("odset_sec").set("data", "odset");
    model.result().dataset("odset_sec").set("method", "twopoint");
    model.result().dataset("odset_sec").setIndex("genpoints", "0", 0, 0);
    model.result().dataset("odset_sec").setIndex("genpoints", "0", 0, 1);
    model.result().dataset("odset_sec").setIndex("genpoints", "0", 0, 2);
    model.result().dataset("odset_sec").setIndex("genpoints", "0", 1, 0);
    model.result().dataset("odset_sec").setIndex("genpoints", "0", 1, 1);
    model.result().dataset("odset_sec").setIndex("genpoints", "1", 1, 2);
    model.result().dataset("odset_sec").set("sectors", 4);
    model.result().dataset("odset_sec").set("trans", "rotrefl");
    model.result().dataset("odset_sec").set("reflaxis", new String[]{"1", "0", "0"});
    model.result().dataset("odset_sec").set("rotinv", "on");
    model.result().dataset("odset_sec").set("reflinv", "off");
    model.result().create("eytopplot", "PlotGroup3D");
    model.result("eytopplot").create("eytopplot_slc", "Slice");
    model.result("eytopplot").label("Electric Field, y-component, top view");
    model.result("eytopplot").set("data", "odset_sec");
    model.result("eytopplot").set("titletype", "none");
    model.result("eytopplot").feature("eytopplot_slc").set("planetype", "quick");
    model.result("eytopplot").feature("eytopplot_slc").set("quickzmethod", "coord");
    model.result("eytopplot").feature("eytopplot_slc").set("quickz", 2.6870000000000007E-7);
    model.result("eytopplot").feature("eytopplot_slc").set("rangecoloractive", "on");
    model.result("eytopplot").feature("eytopplot_slc").set("rangecolormax", 1);
    model.result("eytopplot").feature("eytopplot_slc").set("rangecolormin", -1);
    model.result("eytopplot").feature("eytopplot_slc").set("colortable", "WaveLight");
    model.result().create("eyxsecplot", "PlotGroup3D");
    model.result("eyxsecplot").create("eyxsecplot_slc", "Slice");
    model.result("eyxsecplot").label("Electric Field, y-component, cross section");
    model.result("eyxsecplot").set("data", "odset_sec");
    model.result("eyxsecplot").set("titletype", "none");
    model.result("eyxsecplot").feature("eyxsecplot_slc").set("planetype", "quick");
    model.result("eyxsecplot").feature("eyxsecplot_slc").set("quickxmethod", "coord");
    model.result("eyxsecplot").feature("eyxsecplot_slc").set("quickx", 2.389268108538188E-7);
    model.result("eyxsecplot").feature("eyxsecplot_slc").set("rangecoloractive", "on");
    model.result("eyxsecplot").feature("eyxsecplot_slc").set("rangecolormax", 1);
    model.result("eyxsecplot").feature("eyxsecplot_slc").set("rangecolormin", -1);
    model.result("eyxsecplot").feature("eyxsecplot_slc").set("colortable", "WaveLight");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "odset");
    model.result().numerical("num1").selection().all();

    model.sol("osolv").getSizeMulti();
    model.sol("osolv").getSize();
    model.sol("osolv").getPVals();
    model.sol("osolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(emw.Ey)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("odset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1").set("looplevel", new String[][]{{"1"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("osolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("odset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1").set("looplevel", new String[][]{{"1"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("eytopplot").set("solnum", 1);
    model.result("eytopplot").feature("eytopplot_slc").set("expr", "emw.Ey/267459391.1832");
    model.result("eytopplot").run();
    model.result("eyxsecplot").set("solnum", 1);
    model.result("eyxsecplot").feature("eyxsecplot_slc").set("expr", "emw.Ey/267459391.1832");
    model.result("eyxsecplot").run();
    model.result().dataset("mdset").set("phase", 0);
    model.result().dataset().create("mdset_sec", "Sector3D");
    model.result().dataset("mdset_sec").label("M Sol Full Beam XY");
    model.result().dataset("mdset_sec").set("data", "mdset");
    model.result().dataset("mdset_sec").set("method", "twopoint");
    model.result().dataset("mdset_sec").setIndex("genpoints", "0", 0, 0);
    model.result().dataset("mdset_sec").setIndex("genpoints", "0", 0, 1);
    model.result().dataset("mdset_sec").setIndex("genpoints", "0", 0, 2);
    model.result().dataset("mdset_sec").setIndex("genpoints", "0", 1, 0);
    model.result().dataset("mdset_sec").setIndex("genpoints", "0", 1, 1);
    model.result().dataset("mdset_sec").setIndex("genpoints", "1", 1, 2);
    model.result().dataset("mdset_sec").set("sectors", 4);
    model.result().dataset("mdset_sec").set("trans", "rotrefl");
    model.result().dataset("mdset_sec").set("reflaxis", new String[]{"1", "0", "0"});

    return model;
  }

  public static Model run4(Model model) {
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 3);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "3");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"3"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");

    model.component("comp").view("view1").hideEntities().create("hide1");
    model.component("comp").view("view1").hideEntities("hide1").set(new int[]{1});

    model.result().create("dispplot", "PlotGroup3D");
    model.result("dispplot").create("dispplot_vol", "Volume");
    model.result("dispplot").feature("dispplot_vol").create("dispplot_def", "Deform");
    model.result("dispplot").label("Displacement Deformation Plots");
    model.result("dispplot").set("data", "mdset_sec");
    model.result("dispplot").set("edges", "off");
    model.result("dispplot").set("titletype", "none");
    model.result("dispplot").feature("dispplot_vol").set("data", "parent");
    model.result("dispplot").feature("dispplot_vol").set("rangecoloractive", "on");
    model.result("dispplot").feature("dispplot_vol").feature("dispplot_def")
         .set("expr", new String[]{"u", "v", "w"});
    model.result("dispplot").feature("dispplot_vol").feature("dispplot_def").set("scaleactive", "on");
    model.result("dispplot").set("solnum", 3);
    model.result("dispplot").feature("dispplot_vol").set("expr", "solid.disp/18.4596*3.5077e-15");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", "3.5077e-15");
    model.result("dispplot").feature("dispplot_vol").set("rangecolormin", "0");
    model.result("dispplot").feature("dispplot_vol").feature("dispplot_def").set("scale", "18.4596*1e-9");
    model.result("dispplot").run();
    model.result().create("strplot", "PlotGroup3D");
    model.result("strplot").create("strplot_slcXY", "Slice");
    model.result("strplot").create("strplot_slcYZ", "Slice");
    model.result("strplot").label("Strain Profile");
    model.result("strplot").set("data", "mdset_sec");
    model.result("strplot").set("titletype", "none");
    model.result("strplot").feature("strplot_slcXY").set("planetype", "quick");
    model.result("strplot").feature("strplot_slcXY").set("data", "parent");
    model.result("strplot").feature("strplot_slcXY").set("quickzmethod", "coord");
    model.result("strplot").feature("strplot_slcXY").set("quickz", 2.6870000000000007E-7);
    model.result("strplot").feature("strplot_slcXY").set("rangecoloractive", "on");
    model.result("strplot").feature("strplot_slcXY").set("colortable", "WaveLight");
    model.result("strplot").feature("strplot_slcYZ").set("planetype", "quick");
    model.result("strplot").feature("strplot_slcYZ").set("data", "parent");
    model.result("strplot").feature("strplot_slcYZ").set("quickxmethod", "coord");
    model.result("strplot").feature("strplot_slcYZ").set("quickx", 2.389268108538188E-7);
    model.result("strplot").feature("strplot_slcYZ").set("rangecoloractive", "on");
    model.result("strplot").feature("strplot_slcYZ").set("colortable", "WaveLight");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "(solid.eXX+solid.eYY+solid.eZZ)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", 3);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "3");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"3"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result("strplot").set("solnum", 3);
    model.result("strplot").feature("strplot_slcXY")
         .set("expr", "(solid.eXX+solid.eYY+solid.eZZ)/18.4596*3.5077e-15");
    model.result("strplot").feature("strplot_slcXY").set("rangecolormax", "7.4117e-09");
    model.result("strplot").feature("strplot_slcXY").set("rangecolormin", "-7.4117e-09");
    model.result("strplot").feature("strplot_slcYZ")
         .set("expr", "(solid.eXX+solid.eYY+solid.eZZ)/18.4596*3.5077e-15");
    model.result("strplot").feature("strplot_slcYZ").set("rangecolormax", "7.4117e-09");
    model.result("strplot").feature("strplot_slcYZ").set("rangecolormin", "-7.4117e-09");
    model.result("strplot").run();

    model.component("comp").view("view1").hideEntities().remove("hide1");

    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");

    return model;
  }

  public static Model run5(Model model) {
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");

    return model;
  }

  public static Model run6(Model model) {
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();

    return model;
  }

  public static Model run7(Model model) {
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);

    return model;
  }

  public static Model run8(Model model) {
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().create("num1", "MaxVolume");
    model.result().numerical("num1").set("data", "mdset");
    model.result().numerical("num1").selection().all();

    model.sol("msolv").getSizeMulti();
    model.sol("msolv").getSize();
    model.sol("msolv").getPVals();
    model.sol("msolv").getPValsImag();

    model.result().numerical("num1").set("expr", "abs(solid.disp)");
    model.result().numerical("num1").run();
    model.result().numerical("num1").set("solnumindices", 1);
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");

    model.sol("msolv").getSizeMulti();

    model.result().numerical("num1").set("solnumindices", new double[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
    model.result().numerical("num1").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("num1").set("solnum", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnum", "1");
    model.result().numerical("num1").set("solnumindices", "1, 2, 3, 4, 5, 6, 7, 8, 9, 10");
    model.result().numerical("num1").set("outersolnumindices", "");
    model.result().numerical("num1").set("innerinput", "manualindices");
    model.result().numerical("num1").set("outerinput", "all");
    model.result().numerical("num1").set("looplevelinput", new String[]{"manualindices"});
    model.result().numerical("num1")
         .set("looplevel", new String[][]{{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}});
    model.result().numerical("num1").set("looplevelindices", new String[]{"1, 2, 3, 4, 5, 6, 7, 8, 9, 10"});
    model.result().numerical("num1").set("interp", new String[]{""});
    model.result().numerical("num1").set("solrepresentation", "solutioninfo");
    model.result().numerical().remove("num1");
    model.result().numerical().remove("interp_internal");
    model.result().numerical().create("interp_internal", "Interp");
    model.result().numerical("interp_internal").set("data", "mdset");
    model.result().numerical("interp_internal").set("edim", 3);
    model.result().numerical("interp_internal")
         .set("expr", new String[]{"solid.eXX", "solid.eYY", "solid.eZZ", "solid.eYZ", "solid.eXZ", "solid.eXY"});
    model.result().numerical("interp_internal").set("unit", new String[]{"1", "1", "1", "1", "1", "1"});
    model.result().numerical("interp_internal").set("complexfun", "on");
    model.result().numerical("interp_internal").set("matherr", "off");
    model.result().numerical("interp_internal").set("phase", 0);
    model.result().numerical("interp_internal").set("recover", "off");
    model.result().numerical("interp_internal").set("evalmethod", "harmonic");

    return model;
  }

  public static Model run9(Model model) {
    model.result().numerical("interp_internal").set("differential", "on");
    model.result().numerical("interp_internal").selection().set(new int[]{2});
    model.result().numerical("interp_internal").set("solnum", 3);
    model.result().numerical("interp_internal").set("coorderr", "off");
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(0);
    model.result().numerical("interp_internal").getImagData(0);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(1);
    model.result().numerical("interp_internal").getImagData(1);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(2);
    model.result().numerical("interp_internal").getImagData(2);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(3);
    model.result().numerical("interp_internal").getImagData(3);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(4);
    model.result().numerical("interp_internal").getImagData(4);
    model.result().numerical("interp_internal").set("outersolnum", 1);
    model.result().dataset("mdset").set("hasbeenevaluated", true);
    model.result().numerical("interp_internal").set("solnum", "3");
    model.result().numerical("interp_internal").set("outersolnum", "1");
    model.result().numerical("interp_internal").set("timeinterp", "off");
    model.result().numerical("interp_internal").getData(5);
    model.result().numerical("interp_internal").getImagData(5);
    model.result().numerical().remove("interp_internal");

    model.label("exampleOMC20190915wvo1.mph");

    model.component("comp").geom("beam").feature("beamWP").geom().run("beamComp");
    model.component("comp").geom("beam").feature("cyl_cut_wp").geom().run("cyl_cut");
    model.component("comp").geom("beam").run();

    model.component("comp").physics().remove("emw");

    model.study().remove("ostudy");

    model.sol("msolv").runAll();

    model.result("dispplot").run();
    model.result("dispplot").set("looplevel", new int[]{1});
    model.result("dispplot").run();
    model.result("dispplot").stepNext(0);
    model.result("dispplot").run();
    model.result("dispplot").stepNext(0);
    model.result("dispplot").run();
    model.result("dispplot").stepNext(0);
    model.result("dispplot").run();
    model.result("dispplot").stepNext(0);
    model.result("dispplot").run();
    model.result("dispplot").stepNext(0);
    model.result("dispplot").run();
    model.result("dispplot").stepNext(0);
    model.result("dispplot").run();
    model.result("dispplot").stepNext(0);
    model.result("dispplot").run();

    model.component("comp").physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", "beam");

    model.study("mstudy").feature("mstd_eigv").setSolveFor("/physics/ewfd", true);

    model.component("comp").physics("ewfd").create("sctr1", "Scattering", 2);
    model.component("comp").physics("ewfd").feature("sctr1").selection().named("beam_cylXendSel");
    model.component("comp").physics("ewfd").feature("sctr1").selection().named("beam_cylCurvSel");
    model.component("comp").physics("ewfd").feature("sctr1").selection().named("beam_cylCurv2Sel");
    model.component("comp").physics("ewfd").feature("sctr1").selection().named("beam_cylXendSel");
    model.component("comp").physics("ewfd").feature("sctr1").selection().set(3, 6, 86, 87, 88, 89);

    model.component("comp").mesh("mesh").run();

    model.study().create("std1");
    model.study("std1").create("eig", "Eigenfrequency");
    model.study("std1").feature("eig").set("plotgroup", "Default");
    model.study("std1").feature("eig").set("ftplistmethod", "manual");
    model.study("std1").feature("eig").set("linpsolnum", "auto");
    model.study("std1").feature("eig").set("solnum", "auto");
    model.study("std1").feature("eig").set("notsolnum", "auto");
    model.study("std1").feature("eig").set("outputmap", new String[]{});
    model.study("std1").feature("eig").set("ngenAUX", "1");
    model.study("std1").feature("eig").set("goalngenAUX", "1");
    model.study("std1").feature("eig").set("ngenAUX", "1");
    model.study("std1").feature("eig").set("goalngenAUX", "1");
    model.study("std1").feature("eig").setSolveFor("/physics/smech", false);
    model.study("std1").feature("eig").setSolveFor("/physics/ewfd", true);
    model.study("std1").label("Optical Eigenmode Study");
    model.study("std1").feature("eig").set("neigsactive", true);
    model.study("std1").feature("eig").set("neigs", 1);
    model.study("std1").feature("eig").set("shift", "c_const/1.55[um]");
    model.study("std1").showAutoSequences("all");

    model.sol("sol1").label("Optical Eigenmode Solver");
    model.sol("sol1").feature("e1").feature("dDef").set("linsolver", "pardiso");
    model.sol("sol1").feature("e1").feature("dDef").active(true);

    model.study("std1").createAutoSequences("all");

    model.component("comp").physics("ewfd").feature("wee1").set("minput_frequency_src", "userdef");
    model.component("comp").physics("ewfd").feature("wee1").set("minput_frequency", "root.freq");
    model.component("comp").physics("ewfd").feature("wee1").set("minput_temperature_src", "userdef");
    model.component("comp").physics("ewfd").feature("wee1").set("DisplacementFieldModel", "RelativePermittivity");
    model.component("comp").physics("ewfd").feature("wee1").set("epsilonr_mat", "from_mat");

    model.study("std1").createAutoSequences("all");

    model.sol("sol1").runAll();

    model.result().create("pg1", "PlotGroup3D");
    model.result("pg1").label("Electric Field (ewfd)");
    model.result("pg1").set("data", "dset1");
    model.result("pg1").setIndex("looplevel", 1, 0);
    model.result("pg1").set("frametype", "spatial");
    model.result("pg1").feature().create("mslc1", "Multislice");
    model.result("pg1").feature("mslc1").set("expr", "ewfd.normE");
    model.result("pg1").feature("mslc1").set("colortable", "RainbowLight");
    model.result("pg1").feature("mslc1").set("smooth", "internal");
    model.result("pg1").feature("mslc1").set("data", "parent");
    model.result().numerical().create("gev1", "EvalGlobal");
    model.result().numerical("gev1").label("Eigenfrequencies (ewfd)");
    model.result().numerical("gev1").set("data", "dset1");
    model.result().numerical("gev1").set("expr", new String[]{"ewfd.freq", "ewfd.Qfactor"});
    model.result().numerical("gev1").set("unit", new String[]{"THz", "1"});
    model.result().table().create("tbl1", "Table");
    model.result().numerical("gev1").set("table", "tbl1");
    model.result().numerical("gev1").run();
    model.result().numerical("gev1").setResult();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").feature("mslc1").set("multiplaneymethod", "coord");
    model.result("pg1").feature("mslc1").set("ycoord", 0);
    model.result("pg1").run();
    model.result("pg1").feature("mslc1").set("multiplanexmethod", "coord");
    model.result("pg1").feature("mslc1").set("xcoord", 0);
    model.result("pg1").run();

    model.study("mstudy").feature("mstd_eigv").set("useadvanceddisable", false);
    model.study("mstudy").feature("mstd_eigv").setSolveFor("/physics/ewfd", false);

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    model = run3(model);
    model = run4(model);
    model = run5(model);
    model = run6(model);
    model = run7(model);
    model = run8(model);
    run9(model);
  }

}
