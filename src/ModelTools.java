import java.io.IOException;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class ModelTools {
    public static Model initModel() {
        /* initializes model */
        Model model = ModelUtil.create("model");
        model.label("model");
        System.out.println("initModel: new model created");
        return model;
    }

    public static Model loadModel(String mfullpath) throws IOException {
        /* loads model */
        Model model = ModelUtil.load("model", mfullpath);
        System.out.println("loadModel: from " + mfullpath);
        return model;
    }

    public static void saveModel(Model model, String mpath, String mfname) {
        /* saves model */
        Utils.createDir(mpath);
        String mfullpath = mpath + "\\" + mfname;
        // model.save(mfullpath);
        try {
            model.save(mfullpath);
            System.out.println("saveModel: to " + mfullpath);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public static void saveModelJava(Model model, String mpath, String mfname) {
        /* saves model */
        Utils.createDir(mpath);
        String mfullpath = mpath + "\\" + mfname;
        
        // replace illegal characters
        mfullpath = mfullpath.replace(".", "_");
        mfullpath = mfullpath.replace("-", "m");
        model.save(mfullpath + ".java", "java");
        // try {
        //     model.save(mfullpath, "java");
        //     System.out.println("saveModel: to " + mfullpath);
        // } catch (IOException e) {
        //     // TODO Auto-generated catch block
        //     e.printStackTrace();
        // }
    }

    

    // public static void main(String[] args) {
    //     String fname = "D:\\chiac\\testommph\\testRunNB20250731\\model.mph";
    //     System.out.println(fname.contains(".mph"));
    // }

}
