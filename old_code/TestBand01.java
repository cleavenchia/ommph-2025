import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestBand01 {
    /**
     * TestBand01: to test the following modules
     * - ModelTools
     * - Params
     * - Geom
     * - Material
     * - SMech
     * - Mesh
     * 
     * Run OK 20250204
     * 
     * 20250207: changed Geom.createUnitCellSelections to Definitions.createUnitCellSelections
     * 
     * 20250210:
     * - renamed Params.addParamDefaults to Params.addParamDefaultsForMechBands
     */
    
    public static void main(String[] args) {
        ModelUtil.initStandalone(false);

        Model model = ModelTools.initModel();
        Params.addParamDefaultsForMechBands(model);
        Geom.addWgHoleUnitCell(model);
        Definitions.createUnitCellSelections(model);
        Material.addMat(model);
        SMech.addSme(model);
        Mesh.addMesh(model, 5);
        // Study.paramSweep(model);
        
        ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testband.mph");
        System.out.println("main finished running!");
        
        System.exit(0);

    }
}
