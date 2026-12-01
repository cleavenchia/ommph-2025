import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestMaterial {
    static void add_material(Model model) {
        model.component("ucell").material().create("diamond", "Common");
        model.component("ucell").material("diamond").propertyGroup()
            .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
        model.component("ucell").material("diamond").label("diamond");
        model.component("ucell").material("diamond").propertyGroup("def").set("density", "rho");
        model.component("ucell").material("diamond").propertyGroup("AnisotropicVoGrp")
                .set("DVo", new String[]{"D11", "D12", "D13", "0", "0", "0", "D12", "D11", "D13", "0", 
                "0", "0", "D13", "D13", "D33", "0", "0", "0", "0", "0", 
                "0", "D44", "0", "0", "0", "0", "0", "0", "D44", "0", 
                "0", "0", "0", "0", "0", "D66"});
        System.out.println("add_material: done");
    }
}
