import com.comsol.model.*;

public class Definitions {
    public static void createOprs(Model model) {
        String cmpt = model.param().get("comptName");

        // max over nanobeam
        String maxNB = "maxNB";
        model.component(cmpt).cpl().create(maxNB, "Maximum");
        model.component(cmpt).cpl(maxNB).set("opname", maxNB);
        model.component(cmpt).cpl(maxNB).label("Maximum over nanobeam");
        model.component(cmpt).cpl(maxNB).selection().named("sel_NBdom");
        model.component(cmpt).cpl(maxNB).set("points", "node");

        // max over all domains
        String maxAll = "maxAll";
        model.component(cmpt).cpl().create(maxAll, "Maximum");
        model.component(cmpt).cpl(maxAll).set("opname", maxAll);
        model.component(cmpt).cpl(maxAll).label("Maximum over all domains");
        model.component(cmpt).cpl(maxAll).selection().named("sel_dom");
        model.component(cmpt).cpl(maxAll).set("points", "node");

        // integral over nanobeam
        String intdVNB = "intdVNB";
        model.component(cmpt).cpl().create(intdVNB, "Integration");
        model.component(cmpt).cpl(intdVNB).set("opname", intdVNB);
        model.component(cmpt).cpl(intdVNB).label("Integration (volume) over nanobeam");
        model.component(cmpt).cpl(intdVNB).selection().named("sel_NBdom");

        // integral over all domains
        String intdVAll = "intdVAll";
        model.component(cmpt).cpl().create(intdVAll, "Integration");
        model.component(cmpt).cpl(intdVAll).set("opname", intdVAll);
        model.component(cmpt).cpl(intdVAll).label("Integration (volume) over all domains");
        model.component(cmpt).cpl(intdVAll).selection().named("sel_dom");

        // integral over moving bnds
        if (Params.doesParamExists(model, "mechFreq") && Params.doesParamExists(model, "optWvl")) {
            String intdSMB = "intdSMB";
            model.component(cmpt).cpl().create(intdSMB, "Integration");
            model.component(cmpt).cpl(intdSMB).set("opname", intdSMB);
            model.component(cmpt).cpl(intdSMB).label("Integration (surface) over moving boundaries");
            model.component(cmpt).cpl(intdSMB).selection().named("sel_MB");
        }
        
        System.out.println("createOprs - done");
    }

    public static void createMaxNBOpr(Model model) {
        String cmpt = model.param().get("comptName");

        // max over nanobeam
        String maxNB = "maxNB";
        model.component(cmpt).cpl().create(maxNB, "Maximum");
        model.component(cmpt).cpl(maxNB).set("opname", maxNB);
        model.component(cmpt).cpl(maxNB).label("Maximum over nanobeam");
        model.component(cmpt).cpl(maxNB).selection().named("sel_NBdom");
        model.component(cmpt).cpl(maxNB).set("points", "node");

        System.out.println("createOprs - done");
    }

    public static void createMaxOprs(Model model) {
        String cmpt = model.param().get("comptName");

        // max over nanobeam
        String maxNB = "maxNB";
        model.component(cmpt).cpl().create(maxNB, "Maximum");
        model.component(cmpt).cpl(maxNB).set("opname", maxNB);
        model.component(cmpt).cpl(maxNB).label("Maximum over nanobeam");
        model.component(cmpt).cpl(maxNB).selection().named("sel_NBdom");
        model.component(cmpt).cpl(maxNB).set("points", "node");

        // max over all domains
        String maxAll = "maxAll";
        model.component(cmpt).cpl().create(maxAll, "Maximum");
        model.component(cmpt).cpl(maxAll).set("opname", maxAll);
        model.component(cmpt).cpl(maxAll).label("Maximum over all domains");
        model.component(cmpt).cpl(maxAll).selection().named("sel_dom");
        model.component(cmpt).cpl(maxAll).set("points", "node");

        System.out.println("createOprs - done");
    }

    // added 20250306
    // create selections for all doms, all bnds
    public static void selectAllDomsBnds(Model model) {
        String cmpt = model.param().get("comptName");
        String sel_domName = "sel_dom";
        model.component(cmpt).selection().create(sel_domName, "Explicit");
        model.component(cmpt).selection(sel_domName).label("All domains");
        model.component(cmpt).selection(sel_domName).all();

        String sel_bndName = "sel_bnd";
        model.component(cmpt).selection().create(sel_bndName, "Adjacent");
        model.component(cmpt).selection(sel_bndName).label("All boundaries");
        model.component(cmpt).selection(sel_bndName)
            .set("input", new String[]{sel_domName});
        
        System.out.println("selections created: "+sel_domName+", "+sel_bndName);
    }

    // added 20250306
    // selection for nanobeam
    public static void selectNanobeamDomsBnds(Model model) {
        String cmpt = model.param().get("comptName");
        String sel_NBdomName = "sel_NBdom";
        model.component(cmpt).selection().create(sel_NBdomName, "Box");
        model.component(cmpt).selection(sel_NBdomName).label("Nanobeam domain");
        model.component(cmpt).selection(sel_NBdomName)
            .set("entitydim", 3)
            .set("xmin", "-stol").set("xmax", "beamLen+stol")
            .set("ymin", "-w/2-stol").set("ymax", "w/2+stol")
            .set("zmin", "-th/2-stol").set("zmax", "th/2+stol")
            .set("condition", "allvertices");

        String sel_NBbndName = "sel_NBbnd";
        model.component(cmpt).selection().create(sel_NBbndName, "Adjacent");
        model.component(cmpt).selection(sel_NBbndName).label("Nanobeam boundaries");
        model.component(cmpt).selection(sel_NBbndName)
            .set("input", new String[]{sel_NBdomName});
        
        System.out.println("selections created: "+sel_NBdomName+", "+sel_NBbndName);

        String[] sides = {"xsym", "xend", "ysym", "zsym"};

        // set base settings
        for (String sd : sides) {
            String dirn = sd.substring(0,1);
            String face = sd.substring(1);
            String selName = "sel_" + sd;

            // init default coords, then set depending on type of symmetry indicated
            String[] boxcoords = {"-stol", "beamLen+stol", "-w/2-stol", "w/2+stol", "-th/2-stol", "th/2+stol"};
            if      (sd.equals("xsym")) {boxcoords[1] = "stol";}
            else if (sd.equals("xend")) {boxcoords[0] = "beamLen-stol";}
            else if (sd.equals("ysym")) {boxcoords[2] = "-stol"; boxcoords[3] = "stol";}
            else if (sd.equals("zsym")) {boxcoords[4] = "-stol"; boxcoords[5] = "stol";}

            
            model.component(cmpt).selection().create(selName, "Box");
            model.component(cmpt).selection(selName).label(dirn + "-" + face + " plane");
            model.component(cmpt).selection(selName)
                .set("entitydim", 2)
                .set("inputent", "selections")
                .set("input", new String[]{"sel_NBbnd"})  
                .set("xmin", boxcoords[0]).set("xmax", boxcoords[1])
                .set("ymin", boxcoords[2]).set("ymax", boxcoords[3])
                .set("zmin", boxcoords[4]).set("zmax", boxcoords[5])
                .set("condition", "allvertices");
            
            System.out.println("selections created: "+selName);
        }
    }


    public static void selectCylDomsBnds(Model model) {
        String cmpt = model.param().get("comptName");
        String[] sides = {"xsym", "xend", "ysym", "zsym"};

        if (Params.doesParamExists(model, "rPMLCyl")) {
            // cylinder domain (w/o nanobeam) = all doms - nanobeam dom
            String sel_CylDom = "sel_CylDom";
            model.component(cmpt).selection().create(sel_CylDom, "Difference");
            model.component(cmpt).selection(sel_CylDom).label("PML Cylinder domain (excluding nanobeam)");
            model.component(cmpt).selection(sel_CylDom)
                .set("entitydim", 3)
                .set("add", new String[]{"sel_dom"})
                .set("subtract", new String[]{"sel_NBdom"});

            // cylinder bnds (w/o nanobeam) = adjacent of cylinder domain
            String sel_CylBnd = "sel_CylBnd";
            model.component(cmpt).selection().create(sel_CylBnd, "Adjacent");
            model.component(cmpt).selection(sel_CylBnd).label("PML Cylinder boundaries (excluding nanobeam)");
            model.component(cmpt).selection(sel_CylBnd)
                .set("input", new String[]{sel_CylDom});
            
            System.out.println("selections created: "+sel_CylDom+", "+sel_CylBnd);

            // xend, xsym, ysym, zsym
            for (String sd : sides) {
                String dirn = sd.substring(0,1);
                String face = sd.substring(1);
                String selName = "sel_cyl_" + sd;
    
                // init default coords, then set depending on type of symmetry indicated
                String[] boxcoords = {"-stol", "beamLen+stol", "-rPMLCyl-stol", "rPMLCyl+stol", "-rPMLCyl-stol", "rPMLCyl+stol"};
                if      (sd.equals("xsym")) {boxcoords[1] = "stol";}
                else if (sd.equals("xend")) {boxcoords[0] = "beamLen-stol";}
                else if (sd.equals("ysym")) {boxcoords[2] = "-stol"; boxcoords[3] = "stol";}
                else if (sd.equals("zsym")) {boxcoords[4] = "-stol"; boxcoords[5] = "stol";}
    
                model.component(cmpt).selection().create(selName, "Box");
                model.component(cmpt).selection(selName).label(dirn + "-" + face + " PML cyl plane");
                model.component(cmpt).selection(selName)
                    .set("entitydim", 2)
                    .set("inputent", "selections")
                    .set("input", new String[]{sel_CylBnd})        
                    .set("xmin", boxcoords[0]).set("xmax", boxcoords[1])
                    .set("ymin", boxcoords[2]).set("ymax", boxcoords[3])
                    .set("zmin", boxcoords[4]).set("zmax", boxcoords[5])
                    .set("condition", "allvertices");
                
                System.out.println("selections created: "+selName);
            }

            // cyl curved planes = cyl bnds - cyl x-end planes - cyl x-sym planes
            //                      - cyl y-sym planes - - cyl z-sym planes
            //                      - nanobeam bnds
            String sel_CylCurvBnd = "sel_CylCurvBnd";
            model.component(cmpt).selection().create(sel_CylCurvBnd, "Difference");
            model.component(cmpt).selection(sel_CylCurvBnd).label("PML Cylinder curved boundaries");
            model.component(cmpt).selection(sel_CylCurvBnd)
                .set("entitydim", 2)
                .set("add", new String[]{"sel_CylBnd"})
                .set("subtract", new String[]{"sel_NBbnd", "sel_cyl_xend", "sel_cyl_xsym", "sel_cyl_ysym", "sel_cyl_zsym"});
            System.out.println("selections created: "+sel_CylCurvBnd);

        }
    }

    // added 20250306
    // union selection
    public static void unionSelection(Model model, String selName, String[] selTags, String selLbl) {
        String cmpt = model.param().get("comptName");
        model.component(cmpt).selection().create(selName, "Union");
        model.component(cmpt).selection(selName).label(selLbl);
        model.component(cmpt).selection(selName)
            .set("entitydim", 2).set("input", selTags);
        System.out.println("selections created: "+selName);
    }

    // added 20250309
    // solid mech BCs
    public static void genMecBCSelections(Model model) {
        int mecBCx = Params.getParamEvalInt(model, "mecBCx");
        int mecBCy = Params.getParamEvalInt(model, "mecBCy");
        int mecBCz = Params.getParamEvalInt(model, "mecBCz");

        // PBCs: mecBCx == 9
        if (mecBCx == 9) {
            String[] pBCTagsInput = new String[]{"sel_xend", "sel_xsym"};
            unionSelection(model, "sel_mecPBCx", pBCTagsInput, "Periodic BC x-planes (mech)");
        }

        // sym BCs
        String symBCTags = "";
        if (mecBCx == 1) {symBCTags = symBCTags + "sel_xsym, ";}
        if (mecBCy == 1) {symBCTags = symBCTags + "sel_ysym, ";}
        if (mecBCz == 1) {symBCTags = symBCTags + "sel_zsym, ";}

        if (!symBCTags.isEmpty()) {
            String[] symBCTagsInput = symBCTags.split(", ");
            unionSelection(model, "sel_symBC", symBCTagsInput, "Symmetry BC planes");
        }

        // antisym BCs
        String asymBCTags = "";
        if (mecBCx == -1) {asymBCTags = asymBCTags + "sel_xsym, ";}
        if (mecBCy == -1) {asymBCTags = asymBCTags + "sel_ysym, ";}
        if (mecBCz == -1) {asymBCTags = asymBCTags + "sel_zsym, ";}

        if (!asymBCTags.isEmpty()) {
            String[] asymBCTagsInput = asymBCTags.split(", ");
            unionSelection(model, "sel_antisymBC", asymBCTagsInput, "Antisymmetry BC planes");
        }

        // fixed BCs
        String fixedBCTags = "";
        // if xsym == 0, +/-1 (not PBC), apply fixed at x-end face
        if (mecBCx == 0 || Math.abs(mecBCx) == 1) {fixedBCTags = fixedBCTags + "sel_xend, ";}
        // if xsym = 0, apply fixed at x-sym face
        if (mecBCx == 0) {fixedBCTags = fixedBCTags + "sel_xsym, ";}

        if (!fixedBCTags.isEmpty()) {
            String[] fixedBCTagsInput = fixedBCTags.split(", ");
            unionSelection(model, "sel_fixedBC", fixedBCTagsInput, "Fixed BC planes");
        }
    }

    // added 20250309
    // optical BCs
    public static void genOptBCSelections(Model model) {
        int optBCx = Params.getParamEvalInt(model, "optBCx");
        int optBCy = Params.getParamEvalInt(model, "optBCy");
        int optBCz = Params.getParamEvalInt(model, "optBCz");

        // PBCs: optBCx == 9
        if (optBCx == 9) {
            String[] pBCTagsInput = new String[]{"sel_xend", "sel_xsym", "sel_cyl_xend", "sel_cyl_xsym"};
            unionSelection(model, "sel_optPBCx", pBCTagsInput, "Periodic BC x-planes (optical)");
        }

        // PMC BCs
        String PMCBCTags = "";
        if (optBCx == 1) {PMCBCTags = PMCBCTags + "sel_xsym, sel_cyl_xsym, ";}
        if (optBCy == 1) {PMCBCTags = PMCBCTags + "sel_ysym, sel_cyl_ysym, ";}
        if (optBCz == 1) {PMCBCTags = PMCBCTags + "sel_zsym, sel_cyl_zsym, ";}

        if (!PMCBCTags.isEmpty()) {
            String[] PMCBCTagsInput = PMCBCTags.split(", ");
            unionSelection(model, "sel_PMCBC", PMCBCTagsInput, "PMC BC planes");
        }

        // PEC BCs
        String PECBCTags = "";
        if (optBCx == -1) {PECBCTags = PECBCTags + "sel_xsym, sel_cyl_xsym, ";}
        if (optBCy == -1) {PECBCTags = PECBCTags + "sel_ysym, sel_cyl_ysym, ";}
        if (optBCz == -1) {PECBCTags = PECBCTags + "sel_zsym, sel_cyl_zsym, ";}

        if (!PECBCTags.isEmpty()) {
            String[] PECBCTagsInput = PECBCTags.split(", ");
            unionSelection(model, "sel_PECBC", PECBCTagsInput, "PEC BC planes");
        }

        // scattering BCs
        String scatBCTags = "";
        // if xsym == 0, +/-1 (not PBC), apply fixed at x-end face
        if (optBCx == 0 || Math.abs(optBCx) == 1) {scatBCTags = scatBCTags + "sel_xend, sel_cyl_xend, ";}
        // if xsym = 0, apply fixed at x-sym face
        if (optBCx == 0) {scatBCTags = scatBCTags + "sel_xsym, sel_cyl_xsym, ";}
        // apply at curv cyl faces
        scatBCTags = scatBCTags + "sel_CylCurvBnd";

        if (!scatBCTags.isEmpty()) {
            String[] scatBCTagsInput = scatBCTags.split(", ");
            unionSelection(model, "sel_scatBC", scatBCTagsInput, "Scattering BC planes");
        }
    }

    public static void genMovingBndsSelection(Model model) {
        String cmpt = model.param().get("comptName");
        String sel_MB = "sel_MB";
        model.component(cmpt).selection().create(sel_MB, "Difference");
        model.component("compt").selection(sel_MB).label("Moving boundaries (OM)");
        model.component("compt").selection(sel_MB)
            .set("entitydim", 2)
            .set("add", new String[]{"sel_NBbnd"})
            .set("subtract", new String[]{"sel_xsym", "sel_ysym", "sel_zsym"});
    }

    

    public static void createUnitCellSelections(Model model) {
        /* create selections */
        String comptName = model.param().get("comptName");

        /* z-symmetry plane */
        String sel_zsymName = "sel_zsym";
        model.component(comptName).selection().create(sel_zsymName, "Box");
        model.component(comptName).selection(sel_zsymName).label("Z-symmetry plane");
        model.component(comptName).selection(sel_zsymName)
            .set("entitydim", 2)
            .set("xmin", "-stol").set("xmax", "a+stol")
            .set("ymin", "-w/2-stol").set("ymax", "w/2+stol")
            .set("zmin", "-stol").set("zmax", "stol")
            .set("condition", "allvertices");
        
        /* x-symmetry plane */
        String sel_xsymName = "sel_xsym";
        model.component(comptName).selection().create(sel_xsymName, "Box");
        model.component(comptName).selection(sel_xsymName).label("X-symmetry plane");
        model.component(comptName).selection(sel_xsymName)
            .set("entitydim", 2)
            .set("xmin", "-stol").set("xmax", "stol")
            .set("ymin", "-w/2-stol").set("ymax", "w/2+stol")
            .set("zmin", "-th/2-stol").set("zmax", "th/2+stol")
            .set("condition", "allvertices");

        /* x-end plane */
        String sel_xendName = "sel_xend";
        model.component(comptName).selection().create(sel_xendName, "Box");
        model.component(comptName).selection(sel_xendName).label("X-end plane");
        model.component(comptName).selection(sel_xendName)
            .set("entitydim", 2)
            .set("xmin", "a-stol").set("xmax", "a+stol")
            .set("ymin", "-w/2-stol").set("ymax", "w/2+stol")
            .set("zmin", "-th/2-stol").set("zmax", "th/2+stol")
            .set("condition", "allvertices");

        /* y-symmetry plane */
        String sel_ysymName = "sel_ysym";
        model.component(comptName).selection().create(sel_ysymName, "Box");
        model.component(comptName).selection(sel_ysymName).label("Y-symmetry plane");
        model.component(comptName).selection(sel_ysymName)
            .set("entitydim", 2)
            .set("xmin", "-stol").set("xmax", "a+stol")
            .set("ymin", "-stol").set("ymax", "stol")
            .set("zmin", "-th/2-stol").set("zmax", "th/2+stol")
            .set("condition", "allvertices");
        
        String sel_pbcName = "sel_pbc";
        model.component(comptName).selection().create(sel_pbcName, "Union");
        model.component(comptName).selection(sel_pbcName).label("Periodicity planes");
        model.component(comptName).selection(sel_pbcName)
            .set("entitydim", 2)
            .set("input", new String[]{sel_xendName, sel_xsymName});

        String sel_symName = "sel_sym";
        model.component(comptName).selection().create(sel_symName, "Union");
        model.component(comptName).selection(sel_symName).label("Symmetry planes");
        model.component(comptName).selection(sel_symName)
            .set("entitydim", 2)
            .set("input", new String[]{sel_ysymName, sel_zsymName});

        String sel_domName = "sel_dom";
        model.component(comptName).selection().create(sel_domName, "Explicit");
        model.component(comptName).selection(sel_domName).label("All domains");
        model.component(comptName).selection(sel_domName).all();
        
        String sel_bndName = "sel_bnd";
        model.component(comptName).selection().create(sel_bndName, "Adjacent");
        model.component(comptName).selection(sel_bndName).label("All boundaries");
        model.component(comptName).selection(sel_bndName)
            .set("input", new String[]{sel_domName});

        System.out.println("createUnitCellSelections: done");

    }
}
