import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestBand04 {
    /**
     * TestBand04: to test the following modules
     * - Geom.addWgHoleUnitCell with tri x-sect
     * - test Params.setParam
     * 
     * Run OK 20250227
     * 
     */
    
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            Model model = ModelTools.initModel();
            Params.addParamDefaultsForMechBands(model);
            Params.setParam(model, "xsect", "tri", "");
            Params.setParam(model, "n_kpts", 1, "");
            Params.setParam(model, "theta", 35, "");
            Params.checkParams(model);
            Geom.addWgHoleUnitCell(model);
            
            Definitions.createUnitCellSelections(model);
            Material.addMat(model);
            SMech.addSme(model);
            Mesh.addMesh(model, 5);
            Definitions.createOprs(model);
            Study.paramSweep(model);

            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testband04_tri.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
        

    }
}
