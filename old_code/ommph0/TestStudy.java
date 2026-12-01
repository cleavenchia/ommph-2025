import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestStudy {
    static void add_study(Model model) {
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
        System.out.println("add_study: dsets created");

        model.study("study").feature("std_param").set("pname", new String[]{"kx"});
        model.study("study").feature("std_param")
            .set("plistarr", new String[]{"range(0,((n_kpts-1)/n_kpts*pi/a-0)/(n_kpts-1),(n_kpts-1)/n_kpts*pi/a)"});
        model.study("study").feature("std_param").set("punit", new String[]{""});
        model.study("study").feature("std_eigv").set("neigs", "neigs");
        model.study("study").feature("std_eigv").set("neigsactive", true);
        model.study("study").feature("std_eigv").set("shift", "shift");
        System.out.println("add_study: study setup");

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
        System.out.println("add_study: solv setup");
        model.sol("solv").runAll();
        System.out.println("add_study: solv runAll");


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
        System.out.println("add_study: pbatch setup");
        model.batch("pbatch").run();
        System.out.println("add_study: done");


    }
}
