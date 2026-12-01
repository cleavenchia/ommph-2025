import com.comsol.model.*;
import com.comsol.model.util.*;

public class Mesh {
    public static void addMesh(Model model, Integer meshSizeInteger) {
        String comptName = model.param().get("comptName");
        model.component(comptName).mesh().create("mesh");
        model.component(comptName).mesh("mesh").automatic(true);
        model.component(comptName).mesh("mesh").autoMeshSize(meshSizeInteger);
        ModelUtil.showProgress(null);
        model.component(comptName).mesh("mesh").run();
        ModelUtil.showProgress(false);
        System.out.println("addMesh: done");

    }

    // added 20250530
    public static void addMesh(Model model, String cmpt, Integer meshSizeInteger) {
        // String comptName = model.param().get("comptName");
        String meshName = cmpt + "_mesh";
        model.component(cmpt).mesh().create(meshName);
        model.component(cmpt).mesh(meshName).automatic(true);
        model.component(cmpt).mesh(meshName).autoMeshSize(meshSizeInteger);
        ModelUtil.showProgress(null);
        model.component(cmpt).mesh(meshName).run();
        ModelUtil.showProgress(false);
        System.out.println("addMesh: added "+meshName+" to compt: "+cmpt);

    }
}
