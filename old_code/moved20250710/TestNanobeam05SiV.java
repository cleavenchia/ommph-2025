// import org.apache.calcite.rel.core.Calc;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestNanobeam05SiV {
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            
            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testnanobeam05.mph");
            
            String outdir = "D:\\chiac\\testcomsoljava\\testnanobeam05Res";

            CalcSiV.addCalcSiVVars(model);
            model.sol("sol1").updateSolution();

            

            Results.prepFullGeomDsets(model);
            CalcSiV.addgSiVEval(model, outdir);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam05SiV_1.mph");
            // Plot.dispSurfSlc(model, outdir);
            Plot.gSiVSurfSlc(model, outdir);

            
            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam05SiV.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
    }
}
