// import org.apache.calcite.rel.core.Calc;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestNanobeam01GOM {
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            
            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testnanobeam01_1std2sol_solved.mph");
            
            // Params.setDiamondMaterialParams(model, 0);
            Params.setParam(model, "mIdx", 1, "Mechanical eigenmode index");
            Params.setParam(model, "oIdx", 1, "Optical eigenmode index");
            Params.setParam(model, "symFac", "2^(xsym+ysym+zsym)", "Total no. of sectors in full structure");
            Params.setParam(model, "Dn2", "(n^2)-1", "n_dia^2 - n_air^2");
            Params.setParam(model, "Dn2_1", "(1/n^2)-1", "1/n_dia^2 - 1/n_air^2");
            Params.setParam(model, "P11", "-0.25", "Photoelasticity tensor, Voigt, 11-component [Pa]");
            Params.setParam(model, "P12", "0.043", "Photoelasticity tensor, Voigt, 12-component [Pa]");
            Params.setParam(model, "P13", "P12", "Photoelasticity tensor, Voigt, 13-component [Pa]");
            Params.setParam(model, "P33", "P11", "Photoelasticity tensor, Voigt, 33-component [Pa]");
            Params.setParam(model, "P44", "-0.172", "Photoelasticity tensor, Voigt, 44-component [Pa]");
            Params.setParam(model, "P66", "P44", "Photoelasticity tensor, Voigt, 66-component [Pa]");
            String[][] vars0 = Calc.prepEVars("sol2", "2");
            String[][] vars1 = Calc.prepMVars();
            String[][] vars2 = Calc.prepGOMVars();
            Calc.addVars(model, "vars", vars0);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_1std2sol_solved1.mph");
            Calc.addVars(model, "vars", vars1);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_1std2sol_solved1.mph");
            Calc.addVars(model, "vars", vars2);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_1std2sol_solved1.mph");
            
            
            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_1std2sol_solved1.mph");
            

            
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol1.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
    }
}
