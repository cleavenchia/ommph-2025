import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestMBands01 {
    /**
     * TestNanobeam02: to test the following modules
     * 
     * to run
     * 
     */
    
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            Model model = ModelTools.initModel();
            Params.setDefaultModelParams(model);
            Params.setDiamondMaterialParams(model, 45);
            Params.setGeom_a_w_hx_hy(model, 5.80E-7, 9.29E-7, 2.50E-7, 5.90E-7);
            Params.setGeom_theta(model, 35);
            // Params.setGeom_ntot_ndef_holeatctr(model, 14, 7, 1);
            // Params.setGeom_maxdef_oblong_taperfn(model, 0.2, 2.2, 2);
            
            Params.setMecBCs(model, 9, 1, 0);
            Params.setMec_neigs_freq(model, 9, 0);
            Params.setMecBands_nkpts(model, 10);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01.mph");
            // Params.setOptBCs(model, -1, -1, 0);
            // Params.setOpt_neigs_wvl(model, 1, 1550E-9);

            // from old matlab
            // P.oevenx = -1^(P.holeatctr);            % +/-1 to find even/odd optical mode about x (-1 == fundamental for hole in center)
            // P.oeveny = -1;                          % +/-1 to find even/odd optical mode about y (-1 == TE-like)
            // P.oevenz = 1;                           % +/-1 to find even/odd optical mode about z 
            ModelUtil.showProgress(null);
            Geom.addWgHoleUnitCell(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01.mph");
            Definitions.selectAllDomsBnds(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01.mph");
            Definitions.selectNanobeamDomsBnds(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01.mph");
            // Definitions.selectCylDomsBnds(model);
            
            Definitions.genMecBCSelections(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01.mph");
            // Definitions.genOptBCSelections(model);
            // Definitions.genMovingBndsSelection(model);
            Definitions.createMaxNBOpr(model);

            Material.addDiamondCPE(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01.mph");
            // Material.addAirMat(model);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam02.mph");
            SMech.addSmech(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01.mph");
            // Ewfd.addEwfd(model);
            Mesh.addMesh(model, 5);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01.mph");
            Study.paramSweep(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01.mph");
            
            

            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01.mph");
            // version for editing
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam01_osol_msol.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
        

    }

}
