import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestMBands01Res {
    /**
     * TestMBands01Res: to test the following modules
     * - Results
     * 
     * Run OK 202502
     */
    
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testMbands01.mph");
            
            BandsResults.datasets(model);
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01Res.mph");
            BandsResults.savePlots(model, "D:\\chiac\\testcomsoljava\\testMbands01");
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01Res.mph");
            BandsResults.saveFreqs(model, "D:\\chiac\\testcomsoljava\\testMbands01");
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01Res.mph");
            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testMbands01Res.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
        

    }
}
