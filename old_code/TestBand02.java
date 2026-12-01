import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestBand02 {
    /**
     * TestBand02: to test the following modules
     * - Study.paramsweep
     * 
     * Run OK 20250204
     * 
     * 20250206: added Study.createOprs
     * 20250207: 
     * - changed Geom.createUnitCellSelections to Definitions.createUnitCellSelections
     * - changed Study.createOprs to Definitions.createOprs
     * 
     * 20250210:
     * - renamed Params.addParamDefaults to Params.addParamDefaultsForMechBands
     */
    
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.showProgress(null);

            Model model = ModelTools.initModel();
            Params.addParamDefaultsForMechBands(model);
            Geom.addWgHoleUnitCell(model);
            Definitions.createUnitCellSelections(model);
            Material.addMat(model);
            SMech.addSme(model);
            Mesh.addMesh(model, 5);

            // new added 20250206, modified 20250207
            Definitions.createOprs(model);
            
            // new in TestBand02
            Study.paramSweep(model);
            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testband.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
        

    }
}
