/*
 * exampleOMC20190915_sme_wvo_ch.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Mar 6 2025, 16:07 by COMSOL 6.3.0.290. */
public class exampleOMC20190915_sme_wvo_ch {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\oldcomsolmodels");

    model.label("exampleOMC20190915_sme_wvo.mph");

    model.component().create("comp", false);

    model.component("comp").geom().create("beam", 3);

    model.component("comp").label("Nanobeam FEM simulation");

    model.component("comp").curvedInterior(false);

    model.result().table().create("tbl1", "Table");

    model.component("comp").mesh().create("mesh");

    model.component("comp").geom("beam").label("Nanobeam geometry");
    model.component("comp").geom("beam").geomRep("comsol");
    model.component("comp").geom("beam").create("beamWP", "WorkPlane");
    model.component("comp").geom("beam").feature("beamWP").set("quickz", -2.6870000000000007E-7);
    model.component("comp").geom("beam").feature("beamWP").geom().create("beamplane", "Rectangle");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamplane")
         .set("size", new double[]{1.0060538911000003E-5, 5.374E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamplane").set("pos", new int[]{0, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_1", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_1")
         .set("semiaxes", new double[]{1.6156982965954466E-7, 1.7299075651155346E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_1").set("pos", new int[]{0, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_2", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_2")
         .set("semiaxes", new double[]{1.5943596595190707E-7, 1.7758764595225305E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_2")
         .set("pos", new double[]{4.7571975800000005E-7, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_3", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_3")
         .set("semiaxes", new double[]{1.5391950683647407E-7, 1.903615872896721E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_3")
         .set("pos", new double[]{9.553058545234376E-7, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_4", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_4")
         .set("semiaxes", new double[]{1.4642240026389633E-7, 2.1006700777058282E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_4")
         .set("pos", new double[]{1.4450850253359376E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_5", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_5")
         .set("semiaxes", new double[]{1.3821695939879291E-7, 2.35377245935249E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_5")
         .set("pos", new double[]{1.9492750942812503E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_6", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_6")
         .set("semiaxes", new double[]{1.303003035450503E-7, 2.6442039326633525E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_6")
         .set("pos", new double[]{2.46998497328125E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_7", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_7")
         .set("semiaxes", new double[]{1.233850118639165E-7, 2.94450681233921E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_7")
         .set("pos", new double[]{3.0072146623359377E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_8", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_8")
         .set("semiaxes", new double[]{1.1796774626826675E-7, 3.217191710521391E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_8")
         .set("pos", new double[]{3.5588552495234377E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_9", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_9")
         .set("semiaxes", new double[]{1.1442981228907978E-7, 3.416355597724704E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_9")
         .set("pos", new double[]{4.120688911E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_10", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_10")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_10")
         .set("pos", new double[]{4.686388911000001E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_11", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_11")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_11")
         .set("pos", new double[]{5.252088911000001E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_12", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_12")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_12")
         .set("pos", new double[]{5.817788911000001E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_13", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_13")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_13")
         .set("pos", new double[]{6.383488911000002E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_14", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_14")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_14")
         .set("pos", new double[]{6.949188911000002E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_15", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_15")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_15")
         .set("pos", new double[]{7.5148889110000025E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_16", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_16")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_16")
         .set("pos", new double[]{8.080588911000002E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_17", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_17")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_17")
         .set("pos", new double[]{8.646288911000002E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_18", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_18")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_18")
         .set("pos", new double[]{9.211988911000003E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("hole_19", "Ellipse");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_19")
         .set("semiaxes", new double[]{1.1315E-7, 3.493E-7});
    model.component("comp").geom("beam").feature("beamWP").geom().feature("hole_19")
         .set("pos", new double[]{9.777688911000003E-6, 0});
    model.component("comp").geom("beam").feature("beamWP").geom().create("beamComp", "Compose");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamComp")
         .set("formula", "beamplane - hole_1 - hole_2 - hole_3 - hole_4 - hole_5 - hole_6 - hole_7 - hole_8 - hole_9 - hole_10 - hole_11 - hole_12 - hole_13 - hole_14 - hole_15 - hole_16 - hole_17 - hole_18 - hole_19");
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamComp").set("intbnd", false);
    model.component("comp").geom("beam").feature("beamWP").geom().feature("beamComp").selection("input")
         .set("beamplane", "hole_1", "hole_2", "hole_3", "hole_4", "hole_5", "hole_6", "hole_7", "hole_8", "hole_9", "hole_10", "hole_11", "hole_12", "hole_13", "hole_14", "hole_15", "hole_16", "hole_17", "hole_18", "hole_19");
    model.component("comp").geom("beam").create("beamHoles", "Extrude");
    model.component("comp").geom("beam").feature("beamHoles").setIndex("distance", "5.374000000000001E-7", 0);
    model.component("comp").geom("beam").feature("beamHoles").selection("input").set("beamWP");
    model.component("comp").geom("beam").create("beamTriWP", "WorkPlane");
    model.component("comp").geom("beam").feature("beamTriWP").set("planetype", "coordinates");
    model.component("comp").geom("beam").feature("beamTriWP")
         .set("genpoints", new double[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 1}});
    model.component("comp").geom("beam").feature("beamTriWP").geom().create("beamTri", "Polygon");
    model.component("comp").geom("beam").feature("beamTriWP").geom().feature("beamTri")
         .set("x", new double[]{0, 0, 5.374E-7});
    model.component("comp").geom("beam").feature("beamTriWP").geom().feature("beamTri")
         .set("y", new double[]{-2.6870000000000007E-7, 2.6870000000000007E-7, 2.6870000000000007E-7});
    model.component("comp").geom("beam").create("beamTriExt", "Extrude");
    model.component("comp").geom("beam").feature("beamTriExt").setIndex("distance", "1.0060538911000003E-5", 0);
    model.component("comp").geom("beam").feature("beamTriExt").selection("input").set("beamTriWP");
    model.component("comp").geom("beam").create("beamHolesTri", "Compose");
    model.component("comp").geom("beam").feature("beamHolesTri").set("formula", "beamTriExt * beamHoles");
    model.component("comp").geom("beam").create("cyl_cut_wp", "WorkPlane");
    model.component("comp").geom("beam").feature("cyl_cut_wp").set("quickplane", "xz");
    model.component("comp").geom("beam").feature("cyl_cut_wp").geom().create("cyl_cut", "Rectangle");
    model.component("comp").geom("beam").feature("cyl_cut_wp").geom().feature("cyl_cut")
         .set("size", new double[]{1.0060538911000003E-5, 3.6614000000000002E-6});
    model.component("comp").geom("beam").feature("cyl_cut_wp").geom().feature("cyl_cut").set("pos", new int[]{0, 0});
    model.component("comp").geom("beam").create("air_cyl", "Revolve");
    model.component("comp").geom("beam").feature("air_cyl").set("angle1", -180);
    model.component("comp").geom("beam").feature("air_cyl").set("angle2", 0);
    model.component("comp").geom("beam").feature("air_cyl").set("axis", new int[]{1, 0});
    model.component("comp").geom("beam").feature("air_cyl").selection("input").set("cyl_cut_wp");
    model.component("comp").geom("beam").create("beamHolesAir", "Compose");
    model.component("comp").geom("beam").feature("beamHolesAir").set("formula", "beamHolesTri + air_cyl");
    model.component("comp").geom("beam").create("beamSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamSel").set("xmin", -1.0E-8);
    model.component("comp").geom("beam").feature("beamSel").set("xmax", 1.0070538911000003E-5);
    model.component("comp").geom("beam").feature("beamSel").set("ymin", -1.0E-8);
    model.component("comp").geom("beam").feature("beamSel").set("ymax", 5.474E-7);
    model.component("comp").geom("beam").feature("beamSel").set("zmin", -2.787000000000001E-7);
    model.component("comp").geom("beam").feature("beamSel").set("zmax", 2.787000000000001E-7);
    model.component("comp").geom("beam").feature("beamSel").set("condition", "inside");
    model.component("comp").geom("beam").create("beamCylSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamCylSel").set("xmin", -1.0E-8);
    model.component("comp").geom("beam").feature("beamCylSel").set("xmax", 1.0070538911000003E-5);
    model.component("comp").geom("beam").feature("beamCylSel").set("ymin", -1.0E-8);
    model.component("comp").geom("beam").feature("beamCylSel").set("ymax", 3.6714E-6);
    model.component("comp").geom("beam").feature("beamCylSel").set("zmin", -3.6714E-6);
    model.component("comp").geom("beam").feature("beamCylSel").set("zmax", 3.6714E-6);
    model.component("comp").geom("beam").feature("beamCylSel").set("condition", "inside");
    model.component("comp").geom("beam").create("cylSel", "DifferenceSelection");
    model.component("comp").geom("beam").feature("cylSel").set("add", new String[]{"beamCylSel"});
    model.component("comp").geom("beam").feature("cylSel").set("subtract", new String[]{"beamSel"});
    model.component("comp").geom("beam").create("beamXsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamXsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("beamXsymSel").set("xmin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamXsymSel").set("xmax", 5.0E-9);
    model.component("comp").geom("beam").feature("beamXsymSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamXsymSel").set("ymax", 5.424E-7);
    model.component("comp").geom("beam").feature("beamXsymSel").set("zmin", -2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamXsymSel").set("zmax", 2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamXsymSel").set("condition", "allvertices");
    model.component("comp").geom("beam").create("beamXendSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamXendSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("beamXendSel").set("xmin", 1.0055538911000002E-5);
    model.component("comp").geom("beam").feature("beamXendSel").set("xmax", 1.0065538911000004E-5);
    model.component("comp").geom("beam").feature("beamXendSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamXendSel").set("ymax", 5.424E-7);
    model.component("comp").geom("beam").feature("beamXendSel").set("zmin", -2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamXendSel").set("zmax", 2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamXendSel").set("condition", "allvertices");
    model.component("comp").geom("beam").create("beamYsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamYsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("beamYsymSel").set("xmin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamYsymSel").set("xmax", 1.0065538911000004E-5);
    model.component("comp").geom("beam").feature("beamYsymSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamYsymSel").set("ymax", 5.0E-9);
    model.component("comp").geom("beam").feature("beamYsymSel").set("zmin", -2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamYsymSel").set("zmax", 2.737000000000001E-7);
    model.component("comp").geom("beam").feature("beamYsymSel").set("condition", "allvertices");
    model.component("comp").geom("beam").create("beamZsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("beamZsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("beamZsymSel").set("xmin", 5.0E-9);
    model.component("comp").geom("beam").feature("beamZsymSel").set("xmax", 1.0E-8);
    model.component("comp").geom("beam").feature("beamZsymSel").set("ymin", 5.274E-7);
    model.component("comp").geom("beam").feature("beamZsymSel").set("ymax", 5.324000000000001E-7);
    model.component("comp").geom("beam").feature("beamZsymSel").set("zmin", -5.0E-9);
    model.component("comp").geom("beam").feature("beamZsymSel").set("zmax", 5.0E-9);
    model.component("comp").geom("beam").create("cylXsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylXsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylXsymSel").set("xmin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylXsymSel").set("xmax", 5.0E-9);
    model.component("comp").geom("beam").feature("cylXsymSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylXsymSel").set("ymax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylXsymSel").set("zmin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylXsymSel").set("zmax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylXsymSel").set("condition", "allvertices");
    model.component("comp").geom("beam").create("cylXendSel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylXendSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylXendSel").set("xmin", 1.0055538911000002E-5);
    model.component("comp").geom("beam").feature("cylXendSel").set("xmax", 1.0065538911000004E-5);
    model.component("comp").geom("beam").feature("cylXendSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylXendSel").set("ymax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylXendSel").set("condition", "allvertices");
    model.component("comp").geom("beam").create("cylYsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylYsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylYsymSel").set("xmin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylYsymSel").set("xmax", 1.0065538911000004E-5);
    model.component("comp").geom("beam").feature("cylYsymSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylYsymSel").set("ymax", 5.0E-9);
    model.component("comp").geom("beam").feature("cylYsymSel").set("zmin", -3.6664E-6);
    model.component("comp").geom("beam").feature("cylYsymSel").set("zmax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylYsymSel").set("condition", "allvertices");
    model.component("comp").geom("beam").create("cylZsymSel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylZsymSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylZsymSel").set("xmin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylZsymSel").set("xmax", 1.0065538911000004E-5);
    model.component("comp").geom("beam").feature("cylZsymSel").set("ymin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylZsymSel").set("ymax", 3.6664E-6);
    model.component("comp").geom("beam").feature("cylZsymSel").set("zmin", -5.0E-9);
    model.component("comp").geom("beam").feature("cylZsymSel").set("zmax", 5.0E-9);
    model.component("comp").geom("beam").feature("cylZsymSel").set("condition", "allvertices");
    model.component("comp").geom("beam").create("cylCurvSel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylCurvSel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylCurvSel").set("xmin", 5.0E-9);
    model.component("comp").geom("beam").feature("cylCurvSel").set("xmax", 1.0E-8);
    model.component("comp").geom("beam").feature("cylCurvSel").set("ymin", 2.539000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurvSel").set("ymax", 2.639000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurvSel").set("zmin", 2.539000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurvSel").set("zmax", 2.639000768636425E-6);
    model.component("comp").geom("beam").create("cylCurv2Sel", "BoxSelection");
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("entitydim", 2);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("xmin", 5.0E-9);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("xmax", 1.0E-8);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("ymin", 2.539000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("ymax", 2.639000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("zmin", -2.639000768636425E-6);
    model.component("comp").geom("beam").feature("cylCurv2Sel").set("zmax", -2.539000768636425E-6);
    model.component("comp").geom("beam").create("beamBndsAll", "AdjacentSelection");
    model.component("comp").geom("beam").feature("beamBndsAll").set("input", new String[]{"beamSel"});
    model.component("comp").geom("beam").run();

    model.view().create("view5", 3);
    model.view().create("view6", 3);

    model.component("comp").material().create("diamond", "Common");
    model.component("comp").material().create("air", "Common");
    model.component("comp").material("diamond").selection().set(2);
    model.component("comp").material("diamond").propertyGroup()
         .create("AnisotropicVoGrp", "AnisotropicVoGrp", "Anisotropic, Voigt notation");
    model.component("comp").material("diamond").propertyGroup().create("bMat_ref", "def", "Refractive index");
    model.component("comp").material("air").selection().set(1);
    model.component("comp").material("air").propertyGroup().create("air_ref", "def", "Refractive index");

    model.component("comp").physics().create("smech", "SolidMechanics", "beam");
    model.component("comp").physics("smech").selection().set(2);
    model.component("comp").physics("smech").create("fixedBCs", "Fixed", 2);
    model.component("comp").physics("smech").feature("fixedBCs").selection().set(87, 88);
    model.component("comp").physics("smech").create("symBCs", "SymmetrySolid", 2);
    model.component("comp").physics("smech").feature("symBCs").selection()
         .set(7, 10, 12, 13, 16, 17, 20, 21, 24, 25, 28, 29, 32, 33, 36, 37, 40, 41, 44, 45, 48, 49, 52, 53, 56, 57, 60, 61, 64, 65, 68, 69, 72, 73, 76, 77, 80, 81, 84, 85);
    model.component("comp").physics("smech").create("asymBCs", "Antisymmetry", 2);
    model.component("comp").physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", "beam");
    model.component("comp").physics("ewfd").create("sctr1", "Scattering", 2);
    model.component("comp").physics("ewfd").feature("sctr1").selection().set(3, 6, 86, 87, 88, 89);

    model.component("comp").mesh("mesh").create("auto_f1", "FreeTet");

    model.component("comp").material("diamond").label("diamond");
    model.component("comp").material("diamond").propertyGroup("def").set("density", "3500");
    model.component("comp").material("diamond").propertyGroup("def")
         .set("electricconductivity", new String[]{"1e-12[S/m]", "0", "0", "0", "1e-12[S/m]", "0", "0", "0", "1e-12[S/m]"});
    model.component("comp").material("diamond").propertyGroup("def")
         .set("relpermittivity", new String[]{"5.692996000000001", "0", "0", "0", "5.692996000000001", "0", "0", "0", "5.692996000000001"});
    model.component("comp").material("diamond").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("DVo", new String[]{"1.076E12", "1.25E11", "1.25E11", "0", "0", "0", "1.25E11", "1.076E12", "1.25E11", "0", 
         "0", "0", "1.25E11", "1.25E11", "1.076E12", "0", "0", "0", "0", "0", 
         "0", "5.78E11", "0", "0", "0", "0", "0", "0", "5.78E11", "0", 
         "0", "0", "0", "0", "0", "5.78E11"});
    model.component("comp").material("diamond").propertyGroup("bMat_ref").set("n", "2.386");
    model.component("comp").material("air").label("Air");
    model.component("comp").material("air").propertyGroup("def")
         .set("electricconductivity", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0"});
    model.component("comp").material("air").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp").material("air").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp").material("air").propertyGroup("air_ref").set("n", "1");

    model.common("cminpt").label("Common model inputs 1");

    model.component("comp").physics("smech").prop("AdvancedSettings").set("GroupPhysOdesRc", false);
    model.component("comp").physics("smech").prop("AdvancedSettings").set("GroupPhysOdesAtt", false);
    model.component("comp").physics("smech").prop("AdvancedSettings").set("GroupPhysOdesRd", false);
    model.component("comp").physics("smech").feature("lemm1").set("SolidModel", "Anisotropic");
    model.component("comp").physics("smech").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
    model.component("comp").physics("smech").feature("lemm1").set("minput_temperature_src", "userdef");
    model.component("comp").physics("smech").feature("lemm1")
         .set("minput_strainreferencetemperature_src", "userdef");
    model.component("comp").physics("smech").feature("dcnt1").set("pairDisconnect", true);
    model.component("comp").physics("smech").feature("dcnt1").label("Contact");
    model.component("comp").physics("smech").feature("dcont1").set("pairDisconnect", true);
    model.component("comp").physics("smech").feature("dcont1").label("Continuity");
    model.component("comp").physics("smech").feature("symBCs").label("Symmetric BC");
    model.component("comp").physics("smech").feature("asymBCs").active(false);
    model.component("comp").physics("smech").feature("asymBCs").label("Anti-symmetric BC");
    model.component("comp").physics("ewfd").feature("wee1").set("DisplacementFieldModel", "RelativePermittivity");
    model.component("comp").physics("ewfd").feature("wee1").set("minput_frequency_src", "userdef");
    model.component("comp").physics("ewfd").feature("wee1").set("minput_frequency", "root.freq");
    model.component("comp").physics("ewfd").feature("wee1").set("minput_temperature_src", "userdef");

    model.component("comp").mesh("mesh").feature("size").set("hauto", 3);
    model.component("comp").mesh("mesh").feature("auto_f1").set("optcurved", false);
    model.component("comp").mesh("mesh").run();

    model.study().create("mstudy");
    model.study("mstudy").create("mstd_eigv", "Eigenvalue");
    model.study("mstudy").feature("mstd_eigv")
         .set("activate", new String[]{"smech", "on", "ewfd", "off", "frame:spatial1", "on", "frame:material1", "on"});
    model.study().create("std1");
    model.study("std1").create("eig", "Eigenfrequency");
    model.study("std1").feature("eig")
         .set("activate", new String[]{"smech", "off", "ewfd", "on", "frame:spatial1", "on", "frame:material1", "on"});

    model.sol().create("msolv");
    model.sol("msolv").attach("mstudy");
    model.sol("msolv").create("msolv_stdstep", "StudyStep");
    model.sol("msolv").create("msolv_vars", "Variables");
    model.sol("msolv").create("msolv_eigv", "Eigenvalue");
    model.sol().create("sol1");

    model.result().dataset().remove("dset2");
    model.result().dataset("dset1").set("solution", "sol1");

    model.sol("sol1").attach("std1");
    model.sol("sol1").create("st1", "StudyStep");
    model.sol("sol1").create("v1", "Variables");
    model.sol("sol1").create("e1", "Eigenvalue");
    model.sol("sol1").feature("e1").create("d1", "Direct");
    model.sol("sol1").feature("e1").create("i1", "Iterative");
    model.sol("sol1").feature("e1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").create("sv1", "SORVector");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").create("sv1", "SORVector");

    model.result().dataset().create("mdset", "Solution");
    model.result().dataset().create("mdset_bnd", "Solution");
    model.result().dataset().create("mdset_vol", "Solution");
    model.result().dataset().create("mdset_sec", "Sector3D");
    model.result().dataset("mdset_bnd").selection().geom("beam", 2);
    model.result().dataset("mdset_bnd").selection()
         .set(8, 9, 11, 14, 15, 18, 19, 22, 23, 26, 27, 30, 31, 34, 35, 38, 39, 42, 43, 46, 47, 50, 51, 54, 55, 58, 59, 62, 63, 66, 67, 70, 71, 74, 75, 78, 79, 82, 83, 87, 88);
    model.result().dataset("mdset_vol").selection().geom("beam", 3);
    model.result().dataset("mdset_vol").selection().set(2);
    model.result().dataset("mdset_sec").set("data", "mdset");
    model.result().numerical().create("gev1", "EvalGlobal");
    model.result().create("dispplot", "PlotGroup3D");
    model.result().create("strplot", "PlotGroup3D");
    model.result().create("pg1", "PlotGroup3D");
    model.result("dispplot").set("data", "mdset_sec");
    model.result("dispplot").create("dispplot_vol", "Volume");
    model.result("dispplot").feature("dispplot_vol").set("expr", "solid.disp/18.4596*3.5077e-15");
    model.result("dispplot").feature("dispplot_vol").create("dispplot_def", "Deform");
    model.result("strplot").set("data", "mdset_sec");
    model.result("strplot").create("strplot_slcXY", "Slice");
    model.result("strplot").create("strplot_slcYZ", "Slice");
    model.result("strplot").feature("strplot_slcXY")
         .set("expr", "(solid.eXX+solid.eYY+solid.eZZ)/18.4596*3.5077e-15");
    model.result("strplot").feature("strplot_slcYZ")
         .set("expr", "(solid.eXX+solid.eYY+solid.eZZ)/18.4596*3.5077e-15");
    model.result("pg1").create("mslc1", "Multislice");
    model.result("pg1").feature("mslc1").set("expr", "ewfd.normE");

    model.study("mstudy").label("Mechanical Eigenmode Study");
    model.study("mstudy").feature("mstd_eigv").set("neigs", 10);
    model.study("mstudy").feature("mstd_eigv").set("neigsactive", true);
    model.study("mstudy").feature("mstd_eigv").set("shift", "0-31415926535.8979i");
    model.study("mstudy").feature("mstd_eigv").set("shiftactive", true);
    model.study("mstudy").feature("mstd_eigv").set("sortontransformedeig", false);
    model.study("std1").label("Optical Eigenmode Study");
    model.study("std1").feature("eig").set("neigs", 1);
    model.study("std1").feature("eig").set("neigsactive", true);
    model.study("std1").feature("eig").set("shift", "c_const/1.55[um]");
    model.study("std1").feature("eig").set("ftplistmethod", "manual");

    model.sol("msolv").label("Mechanical Eigenmode Solver");
    model.sol("msolv").feature("msolv_stdstep").label("Compile Equations: Eigenvalue");
    model.sol("msolv").feature("msolv_vars").label("Dependent Variables 1");
    model.sol("msolv").feature("msolv_eigv").label("Eigenvalue Solver 1");
    model.sol("msolv").feature("msolv_eigv").set("neigs", 10);
    model.sol("msolv").feature("msolv_eigv").set("shift", "0-31415926535.8979i");
    model.sol("msolv").feature("msolv_eigv").set("eigref", "0-31415926535.8979i");
    model.sol("msolv").feature("msolv_eigv").feature("dDef").label("Direct 1");
    model.sol("msolv").feature("msolv_eigv").feature("dDef").set("thresh", 0.1);
    model.sol("msolv").feature("msolv_eigv").feature("aDef").label("Advanced 1");

    model.study("mstudy").runNoGen();

    model.sol("sol1").label("Optical Eigenmode Solver");
    model.sol("sol1").feature("st1").label("Compile Equations: Eigenfrequency");

    return model;
  }

  public static Model run2(Model model) {
    model.sol("sol1").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol1").feature("e1").label("Eigenvalue Solver 1.1");
    model.sol("sol1").feature("e1").set("neigs", 1);
    model.sol("sol1").feature("e1").set("shift", "c_const/1.55[um]");
    model.sol("sol1").feature("e1").set("eigref", "c_const/1.55[um]");
    model.sol("sol1").feature("e1").set("filtereigexpression", new String[]{"real(freq)+1e-6>0"});
    model.sol("sol1").feature("e1").set("filtereigdescription", new String[]{"Damped natural frequency"});
    model.sol("sol1").feature("e1").feature("dDef").active(true);
    model.sol("sol1").feature("e1").feature("dDef").label("Direct 2");
    model.sol("sol1").feature("e1").feature("dDef").set("linsolver", "pardiso");
    model.sol("sol1").feature("e1").feature("aDef").label("Advanced 1");
    model.sol("sol1").feature("e1").feature("aDef").set("complexfun", true);
    model.sol("sol1").feature("e1").feature("d1").label("Suggested Direct Solver (ewfd)");
    model.sol("sol1").feature("e1").feature("i1").label("Suggested Iterative Solver (ewfd)");
    model.sol("sol1").feature("e1").feature("i1").set("linsolver", "bicgstab");
    model.sol("sol1").feature("e1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
         .label("SOR Vector 1.1");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
         .set("sorvecdof", new String[]{"comp_E"});
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
         .label("SOR Vector 1.1");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
         .set("sorvecdof", new String[]{"comp_E"});
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 1");

    model.study("std1").runNoGen();

    model.result().dataset("mdset").label("Mechanical Solutions");
    model.result().dataset("mdset_bnd").label("Mechanical Solutions (Boundary)");
    model.result().dataset("mdset_vol").label("Mechanical Solutions (Volume)");
    model.result().dataset("mdset_sec").label("M Sol Full Beam XY");
    model.result().dataset("mdset_sec").set("sectors", 4);
    model.result().dataset("mdset_sec").set("trans", "rotrefl");
    model.result().numerical("gev1").label("Eigenfrequencies (ewfd)");
    model.result().numerical("gev1").set("table", "tbl1");
    model.result().numerical("gev1").set("expr", new String[]{"ewfd.freq", "ewfd.Qfactor"});
    model.result().numerical("gev1").set("unit", new String[]{"THz", "1"});
    model.result().numerical("gev1").set("descr", new String[]{"Frequency", "Quality factor"});
    model.result().numerical("gev1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result().numerical("gev1").setResult();
    model.result("dispplot").label("Displacement Deformation Plots");
    model.result("dispplot").set("looplevel", new int[]{8});
    model.result("dispplot").set("titletype", "none");
    model.result("dispplot").set("edges", false);
    model.result("dispplot").feature("dispplot_vol")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}});
    model.result("dispplot").feature("dispplot_vol").set("rangecoloractive", true);
    model.result("dispplot").feature("dispplot_vol").set("rangecolormax", "3.5077e-15");
    model.result("dispplot").feature("dispplot_vol").set("colortable", "RainbowClassic");
    model.result("dispplot").feature("dispplot_vol").set("resolution", "normal");
    model.result("dispplot").feature("dispplot_vol").feature("dispplot_def").set("scale", "18.4596*1e-9");
    model.result("dispplot").feature("dispplot_vol").feature("dispplot_def").set("scaleactive", true);
    model.result("strplot").label("Strain Profile");
    model.result("strplot").set("looplevel", new int[]{3});
    model.result("strplot").set("titletype", "none");
    model.result("strplot").feature("strplot_slcXY")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}});
    model.result("strplot").feature("strplot_slcXY").set("quickplane", "xy");
    model.result("strplot").feature("strplot_slcXY").set("quickzmethod", "coord");
    model.result("strplot").feature("strplot_slcXY").set("quickz", 2.6870000000000007E-7);
    model.result("strplot").feature("strplot_slcXY").set("rangecoloractive", true);
    model.result("strplot").feature("strplot_slcXY").set("rangecolormin", "-7.4117e-09");
    model.result("strplot").feature("strplot_slcXY").set("rangecolormax", "7.4117e-09");
    model.result("strplot").feature("strplot_slcXY").set("colortable", "WaveLightClassic");
    model.result("strplot").feature("strplot_slcXY").set("resolution", "normal");
    model.result("strplot").feature("strplot_slcYZ")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y coordinate"}});
    model.result("strplot").feature("strplot_slcYZ").set("quickxmethod", "coord");
    model.result("strplot").feature("strplot_slcYZ").set("quickx", 2.389268108538188E-7);
    model.result("strplot").feature("strplot_slcYZ").set("rangecoloractive", true);
    model.result("strplot").feature("strplot_slcYZ").set("rangecolormin", "-7.4117e-09");
    model.result("strplot").feature("strplot_slcYZ").set("rangecolormax", "7.4117e-09");
    model.result("strplot").feature("strplot_slcYZ").set("colortable", "WaveLightClassic");
    model.result("strplot").feature("strplot_slcYZ").set("resolution", "normal");
    model.result("pg1").label("Electric Field (ewfd)");
    model.result("pg1").set("frametype", "spatial");
    model.result("pg1").feature("mslc1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg1").feature("mslc1").set("multiplanexmethod", "coord");
    model.result("pg1").feature("mslc1").set("xcoord", 0);
    model.result("pg1").feature("mslc1").set("multiplaneymethod", "coord");
    model.result("pg1").feature("mslc1").set("ycoord", 0);
    model.result("pg1").feature("mslc1").set("colortable", "RainbowLight");
    model.result("pg1").feature("mslc1").set("smooth", "internal");
    model.result("pg1").feature("mslc1").set("resolution", "normal");

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    run2(model);
  }

}
