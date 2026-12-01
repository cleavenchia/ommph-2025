import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestPhysics {
    static void add_physics(Model model) {
        model.component("ucell").physics().create("smech", "SolidMechanics", "ucell");
        model.component("ucell").physics("smech").create("perBCs", "PeriodicCondition", 2);
        model.component("ucell").physics("smech").feature("perBCs").set("manualDestinationSelection", true);
        model.component("ucell").physics("smech").feature("perBCs").selection().named("ucell_unisel1");
        model.component("ucell").physics("smech").feature("perBCs").selection("destinationDomains")
            .named("ucell_XendSel");
        model.component("ucell").physics("smech").create("symBCs", "SymmetrySolid", 2);
        model.component("ucell").physics("smech").feature("symBCs").selection().named("ucell_unisel2");
        model.component("ucell").physics("smech").create("asymBCs", "Antisymmetry", 2);
        model.component("ucell").physics("smech").prop("AdvancedSettings").set("GroupPhysOdesRc", false);
        model.component("ucell").physics("smech").prop("AdvancedSettings").set("GroupPhysOdesAtt", false);
        model.component("ucell").physics("smech").prop("AdvancedSettings").set("GroupPhysOdesRd", false);
        model.component("ucell").physics("smech").feature("lemm1").set("SolidModel", "Anisotropic");
        model.component("ucell").physics("smech").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
        model.component("ucell").physics("smech").feature("lemm1").set("minput_temperature_src", "userdef");
        model.component("ucell").physics("smech").feature("lemm1")
            .set("minput_strainreferencetemperature_src", "userdef");
        model.component("ucell").physics("smech").feature("dcnt1").set("pairDisconnect", true);
        model.component("ucell").physics("smech").feature("dcnt1").label("Contact");
        model.component("ucell").physics("smech").feature("dcont1").set("pairDisconnect", true);
        model.component("ucell").physics("smech").feature("dcont1").label("Continuity");
        model.component("ucell").physics("smech").feature("perBCs").set("PeriodicType", "Floquet");
        model.component("ucell").physics("smech").feature("perBCs").set("constraintType", "unidirectionalConstraint");
        model.component("ucell").physics("smech").feature("perBCs")
            .set("kFloquet", new String[][]{{"kx"}, {"0"}, {"0"}});
        model.component("ucell").physics("smech").feature("perBCs").label("Periodic BC");
        model.component("ucell").physics("smech").feature("symBCs").label("Symmetric BC");
        model.component("ucell").physics("smech").feature("asymBCs").label("Anti-symmetric BC");
        System.out.println("add_physics: done");
    }
}
