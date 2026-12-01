import java.io.IOException;

import com.comsol.model.*; 
import com.comsol.model.util.*;

public class BuildBandSim {
    static Model init_model() {
        String modelName = "model";
        String comptName = "compt";
        String geomName = "geom";
        Integer N_DIM = 3;
        Model model = ModelUtil.create(modelName);
        model.component().create(comptName, true);
        model.component(comptName).label(comptName);
        /* geometry */
        model.component(comptName).geom().create(geomName, N_DIM);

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
