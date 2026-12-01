/*
 * Shieding_unsaved_saved_by_Sucharitha.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Jan 9 2026, 14:17 by COMSOL 6.3.0.420. */
public class Shieding_unsaved_saved_by_Sucharitha {

  public static Model run() {
    ModelUtil.initStandalone(false);
    ModelUtil.clear();
    Model model = ModelUtil.create("Model");

    model.modelPath("C:\\Users\\cleav\\comsol");

    model.component().create("comp1", true);

    model.component("comp1").geom().create("geom1", 3);
    model.component("comp1").geom("geom1").geomRep("comsol");

    model.component("comp1").mesh().create("mesh1");
    model.component("comp1").mesh("mesh1").contribute("geom/detail", true);

    model.component("comp1").physics().create("mf", "InductionCurrents", "geom1");

    model.study().create("std1");
    model.study("std1").create("freq", "Frequency");
    model.study("std1").feature("freq").setSolveFor("/physics/mf", true);

    model.component("comp1").geom("geom1").lengthUnit("mm");
    model.component("comp1").geom("geom1").create("blk1", "Block");
    model.component("comp1").geom("geom1").feature("blk1").set("size", new int[]{600, 600, 600});
    model.component("comp1").geom("geom1").feature("blk1").set("pos", new int[]{-300, -300, -300});
    model.component("comp1").geom("geom1").run("blk1");
    model.component("comp1").geom("geom1").run();
    model.component("comp1").geom("geom1").create("cyl1", "Cylinder");
    model.component("comp1").geom("geom1").feature("cyl1").set("pos", new int[]{0, 0, -100});
    model.component("comp1").geom("geom1").feature("cyl1").set("r", 50);
    model.component("comp1").geom("geom1").feature("cyl1").set("h", 200);
    model.component("comp1").geom("geom1").run("cyl1");
    model.component("comp1").geom("geom1").run("cyl1");
    model.component("comp1").geom("geom1").run("cyl1");
    model.component("comp1").geom("geom1").run("cyl1");
    model.component("comp1").geom("geom1").feature("blk1").active(false);
    model.component("comp1").geom("geom1").feature("blk1").active(true);

    model.component("comp1").view("view1").set("renderwireframe", true);

    model.component("comp1").geom("geom1").create("cyl2", "Cylinder");
    model.component("comp1").geom("geom1").feature("cyl2").set("r", 49);
    model.component("comp1").geom("geom1").feature("cyl2").set("h", 200);
    model.component("comp1").geom("geom1").feature("cyl2").set("pos", new int[]{0, 0, -100});
    model.component("comp1").geom("geom1").run("cyl2");
    model.component("comp1").geom("geom1").run("cyl2");
    model.component("comp1").geom("geom1").feature("cyl1").active(false);
    model.component("comp1").geom("geom1").feature("blk1").active(false);
    model.component("comp1").geom("geom1").feature("blk1").active(true);
    model.component("comp1").geom("geom1").feature("cyl1").active(true);
    model.component("comp1").geom("geom1").create("dif1", "Difference");
    model.component("comp1").geom("geom1").feature("dif1").selection("input").set("cyl1");
    model.component("comp1").geom("geom1").feature("dif1").selection("input2").set("cyl2");
    model.component("comp1").geom("geom1").run("dif1");

    model.material().create("mat1", "Common", "");
    model.material("mat1").active(false);

    model.component("comp1").geom("geom1").run();

    model.component("comp1").material().create("mat2", "Common");
    model.component("comp1").material("mat2").label("Shield Mat");
    model.component("comp1").material("mat2").selection().geom("geom1", 1);
    model.component("comp1").material("mat2").selection().geom("geom1", 2);
    model.component("comp1").material("mat2").selection().geom("geom1", 3);
    model.component("comp1").material("mat2").selection().all();
    model.component("comp1").material("mat2").selection().set(2);
    model.component("comp1").material("mat2").propertyGroup("def").set("relpermeability", "");
    model.component("comp1").material("mat2").materialType("nonSolid");
    model.component("comp1").material("mat2").materialType("solid");
    model.component("comp1").material("mat2").propertyGroup("def").set("relpermeability", new String[]{"60000"});

    model.component("comp1").geom("geom1").create("wp1", "WorkPlane");
    model.component("comp1").geom("geom1").feature("wp1").set("unite", true);
    model.component("comp1").geom("geom1").run("wp1");
    model.component("comp1").geom("geom1").feature("wp1").geom().create("c1", "Circle");
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("c1").set("r", 60);
    model.component("comp1").geom("geom1").feature("wp1").geom().run("c1");
    model.component("comp1").geom("geom1").feature("wp1").geom().create("c2", "Circle");
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("c2").set("r", 60);
    model.component("comp1").geom("geom1").feature("wp1").geom().run("c2");
    model.component("comp1").geom("geom1").run();

    model.component("comp1").physics("mf").create("coil1", "Coil", 3);
    model.component("comp1").physics("mf").feature("coil1").selection().set(1);
    model.component("comp1").physics("mf").feature("coil1").set("ICoil", "0.1[A]");
    model.component("comp1").physics("mf").create("coil2", "Coil", 3);
    model.component("comp1").physics("mf").feature("coil2").selection().set(2);
    model.component("comp1").physics("mf").feature("coil2").set("ICoil", "0.1[A]");
    model.component("comp1").physics("mf").selection().set(2, 3);
    model.component("comp1").physics("mf").create("mfb1", "MagneticFieldBoundary", 2);
    model.component("comp1").physics("mf").feature().remove("mfb1");
    model.component("comp1").physics("mf").create("mfb1", "MagneticFieldBoundary", 2);
    model.component("comp1").physics("mf").feature("mfb1").set("H0", new String[]{"0", "0", "50e-6"});

    model.label("shieding.mph");

    return model;
  }

  public static void main(String[] args) {
    run();
    System.exit(0);
  }

}
