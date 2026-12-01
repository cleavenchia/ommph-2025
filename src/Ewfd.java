import com.comsol.model.*;

public class Ewfd {
    public static void addEwfd(Model model) {
        String cmpt = model.param().get("comptName");
        String geom = model.param().get("geomName");
        
        int optBCx = Params.getParamEvalInt(model, "optBCx");
        int optBCy = Params.getParamEvalInt(model, "optBCy");
        int optBCz = Params.getParamEvalInt(model, "optBCz");

        model.component(cmpt).physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", geom);
        model.component(cmpt).physics("ewfd").feature("wee1")
            .set("DisplacementFieldModel", "RelativePermittivity")
            .set("epsilonr_mat", "from_mat");
        // defaults to all - to add: selections

        // set BCs
        // PEC is default BC 
        // TODO: to add checks that all remaining bnds are set to PEC
        if (optBCx == 1 || optBCy == 1 || optBCz == 1) {
            model.component(cmpt).physics("ewfd").create("pmc1", "PerfectMagneticConductor", 2);
            model.component(cmpt).physics("ewfd").feature("pmc1").label("PMC");
            model.component(cmpt).physics("ewfd").feature("pmc1").selection().named("sel_PMCBC");
        }

        // TODO: check PBC implemented correctly
        if (optBCx == 9 ){
            // set PBC for xsym, xend bnds
            model.component(cmpt).physics("ewfd").create("optPBC", "PeriodicCondition", 2);
            model.component(cmpt).physics("ewfd").feature("optPBC").label("Periodic BC");
            model.component(cmpt).physics("ewfd").feature("optPBC")
                .set("PeriodicType", "Floquet")
                .set("kFloquet", new String[]{"kx", "0", "0"});
            model.component(cmpt).physics("ewfd").feature("optPBC").selection().named("sel_optPBCx");
            // // KIV:
            // model.component(cmpt).physics("ewfd").feature("perBCs").create("perBC_dest", "DestinationDomains", 2);
            // model.component(cmpt).physics("ewfd").feature("perBCs").feature("perBC_dest").selection().set(new int[]{8});
        } else if (optBCx == 0 || Math.abs(optBCx) == 1) {
            model.component(cmpt).physics("ewfd").create("sctr1", "Scattering", 2);
            model.component(cmpt).physics("ewfd").feature("sctr1").label("Scattering BC");
            model.component(cmpt).physics("ewfd").feature("sctr1").selection().named("sel_scatBC");
        }

        System.out.println("Physics: ewfd added");

    }

}
