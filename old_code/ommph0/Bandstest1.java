import com.comsol.model.*;
import com.comsol.model.util.*;

public class Bandstest1 {
    public static Model init_model(String mpath, String mlbl) {
        Model model = ModelUtil.create("Model");

        model.modelPath(mpath);

        model.label(mlbl);

        return model;
    }

    public static void add_parameters(Model model) {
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
    }

    public static void add_geometry(Model model) {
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
    }

    public static void main(String[] args) {
        ModelUtil.initStandalone(false);
        Model model = init_model("D:\\chiac\\testcomsol", "bt1.mph");
        add_parameters(model);
        add_geometry(model);
        System.out.println("main finished running!");
    }
}
