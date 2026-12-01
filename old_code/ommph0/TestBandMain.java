import com.comsol.model.*; 
import com.comsol.model.util.*;

// import ommph.BuildModel;

public class TestBandMain {
    public static void main(String[] args) {
        // ModelUtil.initStandalone(false);
        run(); 
        System.out.println("main finished running!");
        // System.exit(5);
    }
    public static Model run() {
        ModelUtil.initStandalone(false);
        Model model = BuildBandSim.init_model();
        BuildBandSim.save_model(model, "D:\\chiac\\testcomsoljava", "bandtest1.mph");
        
        System.out.println("model initialized");
        return model; 
    } 

}
