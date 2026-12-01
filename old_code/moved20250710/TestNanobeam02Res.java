// import org.apache.calcite.rel.core.Calc;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestNanobeam02Res {
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            
            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testnanobeam02.mph");
            
            // add variables
            // TODO: SUBSUME ADDVARS INTO PREPVARS
            Calc.addOMVars(model, "sol2", "oIdx", "vars");
            model.sol("sol1").updateSolution();
            // add results params
            

            // TODO: SUBSUME ADDEXPRS INTO ADDEVALS
            Calc.addOMEval(model, "dset2", "dset1", 
                                    2, 16, "D:\\chiac\\testcomsoljava\\");
            // String[][] eExprs = Calc.prepEExprs();
            // String[][] mExprs = Calc.prepMExprs();
            // String[][] gomExprs = Calc.prepGOMExprs();
            // Calc.addEval(model, "eEval", "dset2", eExprs, "");
            // Calc.addEval(model, "mEval", "dset1", mExprs, "");
            // Calc.addEval(model, "gomEval", "dset1", gomExprs, "");


            

            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam02Res.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
    }
}
