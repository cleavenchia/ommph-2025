import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestBand04res {
    /**
     * TestBand04res: to test the following modules
     * - Results
     * 
     * Run OK 202502
     */
    
    public static void main(String[] args) {
        try {
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            Model model = ModelTools.loadModel("D:\\chiac\\testcomsoljava\\testband04_tri.mph");
            
            Results.datasets(model);
            Results.savePlots(model, "D:\\chiac\\testcomsoljava\\testband04_tri");
            Results.saveFreqs(model, "D:\\chiac\\testcomsoljava\\testband04_tri");
            
            ModelTools.saveModel(model, "D:\\chiac\\testcomsoljava", "testband04res.mph");
            System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
        

    }
}
