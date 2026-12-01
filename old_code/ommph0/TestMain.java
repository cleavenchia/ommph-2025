import java.io.IOException;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestMain {
    public static void main(String[] args) {
        ModelUtil.initStandalone(false);
        Model model = TestModel1.init_model("D:\\chiac\\testcomsol", "bt1.mph");
        TestParams.add_default_params(model);
        TestParams.add_param(model, "kx", 0, "");
        TestParams.add_param(model, "th", 3.44E-7, "Thickness");
        TestGeom.add_geometry(model);
        TestMaterial.add_material(model);
        TestPhysics.add_physics(model);
        TestStudy.add_study(model);
        TestModel1.save_model(model, "D:\\chiac\\testcomsol", "bt1.mph");
        // try {
        //     model.save("D:\\chiac\\testcomsol\\bt1.mph");
        // } catch (IOException e) {
        //     // TODO Auto-generated catch block
        //     e.printStackTrace();
        // }
        System.out.println("main finished running!");
        System.exit(0);
    }
}
