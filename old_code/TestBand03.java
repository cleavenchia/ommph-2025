import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestBand03 {
    /**
     * TestBand03: to test the following modules
     * - Results
     * 
     * Run OK 20250204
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

            // new in TestBand03 - run this after running TestBand02
            // Model model = ModelUtil.load("model", "D:\\chiac\\testcomsoljava\\testband.mph");
            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testband.mph");
            System.out.println(model.param().get("a"));

            Results.datasets(model);

            // added 20250226
            // additional methods abstracted out from Results.datasets
            Results.savePlots(model, "D:\\chiac\\testcomsoljava");
            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testband1.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
        

    }
}
