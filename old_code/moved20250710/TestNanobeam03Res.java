// import org.apache.calcite.rel.core.Calc;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestNanobeam03Res {
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            
            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testnanobeam03.mph");
            
            // // add variables
            // Calc.addOMVars(model, "sol2", "oIdx", "vars");
            // model.sol("sol1").updateSolution();
            
            // // add OM Evals
            // Calc.addOMEval(model, "dset2", "dset1", 
            //                         2, 16, "D:\\chiac\\testcomsoljava\\testnanobeam03Res");
            
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam03Res.mph");                        
            String outdir = "D:\\chiac\\testcomsoljava";
            Results.prepFullGeomDsets(model);
            Plot.dispSurfSlc(model, outdir);
            Plot.dispDeformation(model, outdir);
            Plot.strainSurfSlc(model, outdir);
            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam03Res.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
    }
}
