// import org.apache.calcite.rel.core.Calc;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestNanobeam01Res {
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            
            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testnanobeam01_osol_msol.mph");
            
            // Params.setDiamondMaterialParams(model, 0);
            Params.setParam(model, "mIdx", 1, "Mechanical eigenmode index");
            Params.setParam(model, "oIdx", 1, "Optical eigenmode index");
            Params.setParam(model, "symFac", "2^(xsym+ysym+zsym)", "Total no. of sectors in full structure");
            Params.setParam(model, "Delta_n2", "n^2-1", "n_dia^2 - n_air^2");
            Params.setParam(model, "Delta_n2_1", "1/n^2-1", "1/n_dia^2 - 1/n_air^2");

            Calc.prepJoinDatasets(model);
            Calc.calcMec(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");
            Calc.calcOpt(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");
            Calc.calcGOM(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");
            // ======================
            // Variables.prepExprs(model);

            // Variables.addVars1(model);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");

            // model.sol("osolv").updateSolution();
            // model.sol("msolv").updateSolution();
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");

            // CalcGOM.prepJoinDatasets(model);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");

            // Params.setParam(model, "oIdx", 2, "Optical eigenmode index");
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");
            // model.result().numerical().create("gev1", "EvalGlobal");
            // model.result().numerical("gev1").set("data", "odset");
            // model.result().table().create("tbl1", "Table");
            // model.result().table("tbl1").comments("Global Evaluation 1 {gev1}");
            // model.result().numerical("gev1").set("table", "tbl1");
            // model.result().numerical("gev1")
            // .setIndex("expr", "Vnorm", 0);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");
            // model.result().numerical("gev1").setResult();

            // model.result().numerical().create("gev2", "EvalGlobal");
            // model.result().numerical("gev2").set("data", "mdset");
            // model.result().table().create("tbl2", "Table");
            // model.result().table("tbl2").comments("Global Evaluation 2 {gev2}");
            // model.result().numerical("gev2").set("table", "tbl2");
            // model.result().numerical("gev2")
            // .setIndex("expr", "meff", 0)
            // .setIndex("expr", "xzpf", 1);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");
            // model.result().numerical("gev2").setResult();
            
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");




            // =======
            // model.component("compt").variable().create("var1");
            // model.component("compt").variable("var1").set("Dn2", "n^2 - 1");
            // model.component("compt").variable("var1").set("Dn2_1", "1/n^2 - 1");
            // model.component("compt").variable("var1").set("Dn2", "root.n^2 - 1");
            // model.component("compt").variable("var1").set("Dn2_1", "1/root.n^2 - 1");
            // model.component("compt").variable("var1").set("epsE2", "root.epsilon0_const*ewfd.epsrAv*abs(ewfd.normE)^2");
            // model.component("compt").variable("var1").descr("epsE2", "eps*|E|^2");
            // model.sol("osolv").updateSolution();
            // model.result().numerical("gev1").setIndex("expr", "4*intopAll(epsE2)/maxopAll(epsE2)", 2);
            // model.result().table().remove("tbl2");
            // model.result().table().remove("tbl1");
            // model.result().table().create("tbl1", "Table");
            // model.result().table("tbl1").comments("Global Evaluation 1 {gev1}");
            // model.result().numerical("gev1").set("table", "tbl1");
            // model.result().numerical("gev1").setResult();
            // model.result().numerical("gev1")
            // .setIndex("expr", "4*intopAll(epsE2)/maxopAll(epsE2)/(0.5*ewfd.lambda0/root.n)^3", 3);
            // model.result().table().remove("tbl1");
            // model.result().table().create("tbl1", "Table");
            // model.result().table("tbl1").comments("Global Evaluation 1 {gev1}");
            // model.result().numerical("gev1").set("table", "tbl1");
            // model.result().numerical("gev1").setResult();
            // model.result().numerical("gev1").setIndex("expr", "ewfd.epsrAv", 4);
            // model.result().table().create("tbl2", "Table");
            // model.result().table("tbl2").comments("Global Evaluation 1 {gev1}");
            // model.result().numerical("gev1").set("table", "tbl2");
            // model.component("compt").variable("var1")
            // .set("epsE2", "root.epsilon0_const*material.def.epsilonr_iso*abs(ewfd.normE)^2");
            // model.sol("osolv").updateSolution();
            // model.result().numerical("gev1").setIndex("expr", "material.ded.epsilonr_iso", 4);
            // model.result().table().remove("tbl2");
            // model.result().table().remove("tbl1");
            // model.result().table().create("tbl1", "Table");
            // model.result().table("tbl1").comments("Global Evaluation 1 {gev1}");
            // model.result().numerical("gev1").set("table", "tbl1");
            // model.result().numerical("gev1").setIndex("expr", "material.def.epsilonr_iso", 4);
            // model.result().numerical("gev1").set("table", "tbl1");
            // model.result().numerical("gev1").setIndex("expr", "", 4);
            // model.result().table().create("tbl2", "Table");
            // model.result().table("tbl2").comments("Global Evaluation 1 {gev1}");
            // model.result().numerical("gev1").set("table", "tbl2");
            // model.result().numerical("gev1").setResult();
            // model.result().numerical("gev1").setIndex("expr", "4*intopNB(epsE2)/maxopNB(epsE2)", 2);
            // model.result().numerical("gev1")
            // .setIndex("expr", "4*intopNB(epsE2)/maxopNB(epsE2)/(0.5*ewfd.lambda0/root.n)^3", 3);
            // model.result().table().create("tbl3", "Table");
            // model.result().table("tbl3").comments("Global Evaluation 1 {gev1}");
            // model.result().numerical("gev1").set("table", "tbl3");
            // model.result().numerical("gev1").setResult();
            // model.result().numerical().create("gev2", "EvalGlobal");
            // model.result().numerical("gev2").set("data", "mdset");
            // model.result().numerical("gev1").set("data", "odset");
            // model.result().table().remove("tbl3");
            // model.result().table().remove("tbl1");
            // model.result().table().remove("tbl2");
            // model.result().table().create("tbl1", "Table");
            // model.result().table("tbl1").comments("Global Evaluation 1 {gev1}");
            // model.result().numerical("gev1").set("table", "tbl1");
            // model.result().numerical("gev1").setResult();
            // model.result().numerical("gev2")
            // .setIndex("expr", "4*material.def.rho*intopNB(solid.disp^2)/maxopNB(solid.disp^2)", 0);
            // model.result().table().create("tbl2", "Table");
            // model.result().table("tbl2").comments("Global Evaluation 2 {gev2}");
            // model.result().numerical("gev2").set("table", "tbl2");
            // model.result().numerical("gev2").setIndex("expr", "4*root.rho_d*intopNB(solid.disp^2)/maxopNB(solid.disp^2)", 0);
            // model.result().numerical("gev2").set("table", "tbl2");
            // model.result().numerical("gev2").setResult();
            // model.result().numerical("gev2")
            // .setIndex("expr", "sqrt(hbar_const/(2*(4*root.rho_d*intopNB(solid.disp^2)/maxopNB(solid.disp^2))*solid.omega))", 1);
            // model.result().numerical("gev2").set("table", "tbl2");
            // model.result().numerical("gev2").appendResult();
            // app.mainWindow().set("title", "Testnanobeam01 osol msol1");

            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
    }
}
