// import java.util.Arrays;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestBand03a {
    /**
     * TestBand03a: to test the following method
     * - model.sol("solv").getPVals();
     * 
     * 
     */
    
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            ModelUtil.showProgress(null);

            // Model model = ModelTools.initModel();
            // Params.addParamDefaults(model);
            // Geom.addWgHoleUnitCell(model);
            // Geom.createUnitCellSelections(model);
            // Material.addMat(model);
            // SMech.addSme(model);
            // Mesh.addMesh(model, 5);

            // // new in TestBand02
            // Study.paramSweep(model);

            // new in TestBand03
            // Model model = ModelUtil.load("model", "D:\\chiac\\testcomsoljava\\testband.mph");
            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testband.mph");
            // System.out.println(model.param().get("a"));
            String[] strarr = new String[] {"v", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
            for (String s : strarr) {
            // for (int s = 1; s <= 10; s++) {
                String solname = "sol" + s;
                double[] pv = model.sol(solname).getPVals();
                double[] pvi = model.sol(solname).getPValsImag();
                int pvlen = pv.length;
                int pvilen = pvi.length;
                System.out.println(pvlen == pvilen);

                
                for (int i = 0; i < pvlen; i++) {
                    System.out.println(solname + ", i=" + i + ", Re(p) = " + pv[i] + ", Im(p) = " + pvi[i]);
                }
                // System.out.println(solname + " PVals: " + Arrays.toString(pv));
                // System.out.println(solname + " PValsImag: " + Arrays.toString(pvi));
            }
            
            // Results.datasets(model);
            
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testband1.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
        

    }
}
