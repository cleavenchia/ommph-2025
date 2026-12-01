import java.io.IOException;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestModel1 {
    static Model init_model(String mpath, String mlbl) {
        Model model = ModelUtil.create("Model");
        model.modelPath(mpath);
        model.label(mlbl);
        System.out.println("init_model: done");
        return model;
    }

    static void save_model(Model model, String mpath, String mfname) {
        String mfullpath = mpath + "\\" + mfname;
        // model.save(mfullpath);
        try {
            model.save(mfullpath);
            System.out.println("save_model: " + mfullpath);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    

}
