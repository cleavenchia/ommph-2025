import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestNanobeam03 {
    /**
     * TestNanobeam03: to test 2 compts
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
            // Params.setGeom_th(model, 400E-9);
            // Params.setGeom_xyzsymBC(model, 1, 1, 1);
            Params.setGeom_ntot_ndef_holeatctr(model, 14, 7, 1);
            Params.setGeom_maxdef_oblong_taperfn(model, 0.2, 2.2, 2);
            
            Params.setMecBCs(model, 1, 1, 0);
            Params.setMec_neigs_freq(model, 10, 5E9);
            Params.setOptBCs(model, -1, -1, 0);
            Params.setOpt_neigs_wvl(model, 1, 1550E-9);

            // from old matlab
            // P.oevenx = -1^(P.holeatctr);            % +/-1 to find even/odd optical mode about x (-1 == fundamental for hole in center)
            // P.oeveny = -1;                          % +/-1 to find even/odd optical mode about y (-1 == TE-like)
            // P.oevenz = 1;                           % +/-1 to find even/odd optical mode about z 

            Geom.addWgHoleNanobeam(model);
            FullCompt.createFullGeom(model);

            Definitions.selectAllDomsBnds(model);
            Definitions.selectNanobeamDomsBnds(model);
            Definitions.selectCylDomsBnds(model);
            
            Definitions.genMecBCSelections(model);
            Definitions.genOptBCSelections(model);
            Definitions.genMovingBndsSelection(model);
            Definitions.createOprs(model);
            
            
            FullCompt.selectDoms(model);
            FullCompt.createGenExtOprs(model);
            FullCompt.addMesh(model, 4);
            FullCompt.createViews(model);
            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam03_1.mph");

            Material.addDiamondCPE(model);
            Material.addAirMat(model);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam02.mph");
            SMech.addSmech(model);
            Ewfd.addEwfd(model);
            Mesh.addMesh(model, 5);
            // ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam03.mph");
            Study.omstudy(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testnanobeam03.mph");
            
            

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
