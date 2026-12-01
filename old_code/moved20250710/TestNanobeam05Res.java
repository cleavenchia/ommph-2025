// import org.apache.calcite.rel.core.Calc;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestNanobeam05Res {
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            
            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testnanobeam05.mph");
            
            String outdir = "D:\\chiac\\testcomsoljava\\testnanobeam05Res";
            // calc GOM
            Calc.addOMVars(model, "sol2", "oIdx", "vars");
            model.sol("sol1").updateSolution();
            model.sol("sol2").updateSolution();
            
            Calc.addOMEval(model, "dset2", "dset1", 
                                    1, 5, outdir);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam05Res_1.mph");
            
            // plots
            Results.prepFullGeomDsets(model);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam05Res_2.mph");
            // Plot.dispSurfSlc(model, outdir);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam05Res_2.mph");
            Plot.dispDeformation(model, outdir);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam05Res_2.mph");
            // Plot.strainSurfSlc(model, outdir);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam05Res_2.mph");
            // Plot.enormSurfSlc(model, outdir);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam05Res_2.mph");
            // Plot.exyzSurfSlc(model, outdir);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam05Res_2.mph");
            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam05Res.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
    }
}
