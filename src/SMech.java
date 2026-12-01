import com.comsol.model.*;

public class SMech {
    public static void addSmech(Model model) {
        String cmpt = model.param().get("comptName");
        String geom = model.param().get("geomName");
        
        int mecBCx = Params.getParamEvalInt(model, "mecBCx");
        int mecBCy = Params.getParamEvalInt(model, "mecBCy");
        int mecBCz = Params.getParamEvalInt(model, "mecBCz");


        model.component(cmpt).physics().create("smech", "SolidMechanics", geom);
        model.component(cmpt).physics("smech").feature("lemm1")
            .set("SolidModel", "Anisotropic")
            .set("AnisotropicOption", "AnisotropicVo")
            .set("DVo_mat", "from_mat")
            .set("rho_mat", "from_mat");
        // check if material needs to be rotated
        String[] ctags = model.component(cmpt).coordSystem().tags();
        for (String t : ctags) {
            String ctype = model.component(cmpt).coordSystem(t).getType();
            if (ctype.equals("Rotated")) {
                model.component(cmpt).physics("smech").feature("lemm1").set("coordinateSystem", t);
            }
        }
        model.component(cmpt).physics("smech").selection().named("sel_NBdom");

        // set BCs
        if (mecBCx == 1 || mecBCy == 1 || mecBCz == 1) {
            model.component(cmpt).physics("smech").create("symBCs", "SymmetrySolid", 2);
            model.component(cmpt).physics("smech").feature("symBCs").label("Symmetric BC");
            model.component(cmpt).physics("smech").feature("symBCs").selection().named("sel_symBC");    
        }

        if (mecBCx == -1 || mecBCy == -1 || mecBCz == -1) {
            model.component(cmpt).physics("smech").create("asymBCs", "Antisymmetry", 2);
            model.component(cmpt).physics("smech").feature("asymBCs").label("Anti-symmetric BC");
            model.component(cmpt).physics("smech").feature("asymBCs").selection().named("sel_antisymBC");
        }
        
        if (mecBCx == 9 ){
            // set PBC for xsym, xend bnds
            model.component(cmpt).physics("smech").create("mecPBC", "PeriodicCondition", 2);
            model.component(cmpt).physics("smech").feature("mecPBC").label("Periodic BC");
            model.component(cmpt).physics("smech").feature("mecPBC")
                .set("PeriodicType", "Floquet")
                .set("kFloquet", new String[]{"kx", "0", "0"});
            model.component(cmpt).physics("smech").feature("mecPBC").selection().named("sel_mecPBCx");
            // // KIV:
            // model.component(cmpt).physics("smech").feature("perBCs").create("perBC_dest", "DestinationDomains", 2);
            // model.component(cmpt).physics("smech").feature("perBCs").feature("perBC_dest").selection().set(new int[]{8});
        } else if (mecBCx == 0 || Math.abs(mecBCx) == 1) {
            // set fixed BC for xend bnds
            model.component(cmpt).physics("smech").create("fixedBCs", "Fixed", 2);
            model.component(cmpt).physics("smech").feature("fixedBCs").label("Fixed BC");
            model.component(cmpt).physics("smech").feature("fixedBCs").selection().named("sel_fixedBC");

        }

        System.out.println("Physics: smech added");

    }
}
