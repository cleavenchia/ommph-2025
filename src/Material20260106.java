import com.comsol.model.*;

public class Material20260106 {
    // TODO: add methods to add general material
    public static void addDiamondMat(Model model) {
        String cmpt = model.param().get("comptName");
        String matName = "diamond";
        String matDom = "sel_NBdom";
        // double refIdx = 2.386;
        
        model.component(cmpt).material().create(matName, "Common");
        model.component(cmpt).material(matName).label(matName);

        // solid mech properties
        model.component(cmpt).material(matName).propertyGroup("def")
            .set("density", "rho_d");
        model.component(cmpt).material(matName).propertyGroup()
            .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
        model.component(cmpt).material(matName).propertyGroup("AnisotropicVoGrp")
            .set("DVo", new String[]{"D11", "D12", "D13", "0", "0", "0", 
                                     "D12", "D11", "D13", "0", "0", "0", 
                                     "D13", "D13", "D33", "0", "0", "0", 
                                     "0", "0", "0", "D44", "0", "0", 
                                     "0", "0", "0", "0", "D44", "0", 
                                     "0", "0", "0", "0", "0", "D66"});
        // model.component(cmpt).material(matName).selection().geom(geomName);
        model.component(cmpt).material(matName).selection().named(matDom);

        // optical properties
        model.component(cmpt).material(matName).propertyGroup("def")
            .set("relpermittivity", new String[]{"n^2"})
            .set("relpermeability", new String[]{"1"})
            .set("electricconductivity", new String[]{"1e-12"});
        // problem: The method create(String, String) in the type MaterialModelList is not applicable for the arguments (String, String, String)Java(67108979)
        // MaterialModel com.comsol.model.MaterialModelList.create(String tag, String descr)
        // model.component(cmpt).material(matName).propertyGroup()
        //     .create("RefractiveIndex", "RefractiveIndex", "Refractive_index");
        model.component(cmpt).material(matName).propertyGroup()
            .create("RefractiveIndex", "RefractiveIndex");
        model.component(cmpt).material(matName).propertyGroup("RefractiveIndex")
            .set("n", new String[]{"n"});
        
        // select domain
        model.component(cmpt).material(matName).selection().named(matDom);

        System.out.println("addDiamondMat: done");
    }

    public static void addDiamondCPE(Model model) {
        String cmpt = model.param().get("comptName");
        String matName = "diamond";
        String matDom = "sel_NBdom";
        // double refIdx = 2.386;
        
        model.component(cmpt).material().create(matName, "Common");
        model.component(cmpt).material(matName).label(matName);

        // solid mech properties
        model.component(cmpt).material(matName).propertyGroup("def")
        .set("density", "rho_d")
        .set("p11", "-0.25")
        .set("p12", "0.043")
        .set("p44", "-0.172")
        .set("P11", "p11-((p11-p12)/2-p44)*sin(2*rxtal)^2")
        .set("P12", "p12+((p11-p12)/2-p44)*sin(2*rxtal)^2")
        .set("P13", "p12")
        .set("P14", "0")
        .set("P15", "0")
        .set("P16", "-((p11-p12)/2-p44)*sin(2*rxtal)*cos(2*rxtal)")
        .set("P22", "P11")
        .set("P23", "p12")
        .set("P24", "0")
        .set("P25", "0")
        .set("P26", "-P16")
        .set("P33", "P11")
        .set("P34", "0")
        .set("P35", "0")
        .set("P36", "0")
        .set("P44", "p44")
        .set("P45", "0")
        .set("P46", "0")
        .set("P55", "p44")
        .set("P56", "0")
        .set("P66", "p44+((p11-p12)/2-p44)*sin(2*rxtal)^2");

        model.component(cmpt).material(matName).propertyGroup()
            .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
        model.component(cmpt).material(matName).propertyGroup("AnisotropicVoGrp")
        .set("c11", "1.076E12")
        .set("c12", "1.25E11")
        .set("c44", "5.78E11")
        .set("C11", "c11-((c11-c12)/2-c44)*sin(2*rxtal)^2")
        .set("C12", "c12+((c11-c12)/2-c44)*sin(2*rxtal)^2")
        .set("C13", "c12")
        .set("C14", "0[Pa]")
        .set("C15", "0[Pa]")
        .set("C16", "-((c11-c12)/2-c44)*sin(2*rxtal)*cos(2*rxtal)")
        .set("C22", "C11")
        .set("C23", "c12")
        .set("C24", "0[Pa]")
        .set("C25", "0[Pa]")
        .set("C26", "-C16")
        .set("C33", "c11")
        .set("C34", "0[Pa]")
        .set("C35", "0[Pa]")
        .set("C36", "0[Pa]")
        .set("C44", "c44")
        .set("C45", "0[Pa]")
        .set("C46", "0[Pa]")
        .set("C55", "c44")
        .set("C56", "0[Pa]")
        .set("C66", "c44+((c11-c12)/2-c44)*sin(2*rxtal)^2")
        .set("DVo", new String[]{"C11", "C12", "C13", "C14", "C15", "C16", "C12", "C22", "C23", "C24", 
            "C25", "C26", "C13", "C23", "C33", "C34", "C35", "C36", "C14", "C24", 
            "C34", "C44", "C45", "C46", "C15", "C25", "C35", "C45", "C55", "C56", 
            "C16", "C26", "C36", "C46", "C56", "C66"})
        .set("eta_DVo", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0"});

            // .set("DVo", new String[]{"D11", "D12", "D13", "0", "0", "0", 
            //                          "D12", "D11", "D13", "0", "0", "0", 
            //                          "D13", "D13", "D33", "0", "0", "0", 
            //                          "0", "0", "0", "D44", "0", "0", 
            //                          "0", "0", "0", "0", "D44", "0", 
            //                          "0", "0", "0", "0", "0", "D66"});
        // model.component(cmpt).material(matName).selection().geom(geomName);
        model.component(cmpt).material(matName).selection().named(matDom);

        // optical properties
        model.component(cmpt).material(matName).propertyGroup("def")
            .set("relpermittivity", new String[]{"n^2"})
            .set("relpermeability", new String[]{"1"})
            .set("electricconductivity", new String[]{"1e-12"});
        // problem: The method create(String, String) in the type MaterialModelList is not applicable for the arguments (String, String, String)Java(67108979)
        // MaterialModel com.comsol.model.MaterialModelList.create(String tag, String descr)
        // model.component(cmpt).material(matName).propertyGroup()
        //     .create("RefractiveIndex", "RefractiveIndex", "Refractive_index");
        model.component(cmpt).material(matName).propertyGroup()
            .create("RefractiveIndex", "RefractiveIndex");
        model.component(cmpt).material(matName).propertyGroup("RefractiveIndex")
            .set("n", new String[]{"n"});
        
        // select domain
        model.component(cmpt).material(matName).selection().named(matDom);

        System.out.println("addDiamondCPE: done");
    }

    public static void addSiliconCPE(Model model) {
        String cmpt = model.param().get("comptName");
        String matName = "silicon";
        String matDom = "sel_NBdom";
        // double refIdx = 2.386;
        
        model.component(cmpt).material().create(matName, "Common");
        model.component(cmpt).material(matName).label(matName);

        // solid mech properties
        // TODO: edit photoelasric constants for Si
        model.component(cmpt).material(matName).propertyGroup("def")
        .set("density", "rho_d")
        .set("p11", "-0.094")
        .set("p12", "0.017")
        .set("p44", "-0.051")
        .set("P11", "p11-((p11-p12)/2-p44)*sin(2*rxtal)^2")
        .set("P12", "p12+((p11-p12)/2-p44)*sin(2*rxtal)^2")
        .set("P13", "p12")
        .set("P14", "0")
        .set("P15", "0")
        .set("P16", "-((p11-p12)/2-p44)*sin(2*rxtal)*cos(2*rxtal)")
        .set("P22", "P11")
        .set("P23", "p12")
        .set("P24", "0")
        .set("P25", "0")
        .set("P26", "-P16")
        .set("P33", "P11")
        .set("P34", "0")
        .set("P35", "0")
        .set("P36", "0")
        .set("P44", "p44")
        .set("P45", "0")
        .set("P46", "0")
        .set("P55", "p44")
        .set("P56", "0")
        .set("P66", "p44+((p11-p12)/2-p44)*sin(2*rxtal)^2");

        model.component(cmpt).material(matName).propertyGroup()
            .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
        model.component(cmpt).material(matName).propertyGroup("AnisotropicVoGrp")
        .set("c11", "D11")
        .set("c12", "D12")
        .set("c44", "D13")
        .set("C11", "c11-((c11-c12)/2-c44)*sin(2*rxtal)^2")
        .set("C12", "c12+((c11-c12)/2-c44)*sin(2*rxtal)^2")
        .set("C13", "c12")
        .set("C14", "0[Pa]")
        .set("C15", "0[Pa]")
        .set("C16", "-((c11-c12)/2-c44)*sin(2*rxtal)*cos(2*rxtal)")
        .set("C22", "C11")
        .set("C23", "c12")
        .set("C24", "0[Pa]")
        .set("C25", "0[Pa]")
        .set("C26", "-C16")
        .set("C33", "c11")
        .set("C34", "0[Pa]")
        .set("C35", "0[Pa]")
        .set("C36", "0[Pa]")
        .set("C44", "c44")
        .set("C45", "0[Pa]")
        .set("C46", "0[Pa]")
        .set("C55", "c44")
        .set("C56", "0[Pa]")
        .set("C66", "c44+((c11-c12)/2-c44)*sin(2*rxtal)^2")
        .set("DVo", new String[]{"C11", "C12", "C13", "C14", "C15", "C16", "C12", "C22", "C23", "C24", 
            "C25", "C26", "C13", "C23", "C33", "C34", "C35", "C36", "C14", "C24", 
            "C34", "C44", "C45", "C46", "C15", "C25", "C35", "C45", "C55", "C56", 
            "C16", "C26", "C36", "C46", "C56", "C66"})
        .set("eta_DVo", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0"});

            // .set("DVo", new String[]{"D11", "D12", "D13", "0", "0", "0", 
            //                          "D12", "D11", "D13", "0", "0", "0", 
            //                          "D13", "D13", "D33", "0", "0", "0", 
            //                          "0", "0", "0", "D44", "0", "0", 
            //                          "0", "0", "0", "0", "D44", "0", 
            //                          "0", "0", "0", "0", "0", "D66"});
        // model.component(cmpt).material(matName).selection().geom(geomName);
        model.component(cmpt).material(matName).selection().named(matDom);

        // optical properties
        model.component(cmpt).material(matName).propertyGroup("def")
            .set("relpermittivity", new String[]{"n^2"})
            .set("relpermeability", new String[]{"1"})
            .set("electricconductivity", new String[]{"1e-12"});
        // problem: The method create(String, String) in the type MaterialModelList is not applicable for the arguments (String, String, String)Java(67108979)
        // MaterialModel com.comsol.model.MaterialModelList.create(String tag, String descr)
        // model.component(cmpt).material(matName).propertyGroup()
        //     .create("RefractiveIndex", "RefractiveIndex", "Refractive_index");
        model.component(cmpt).material(matName).propertyGroup()
            .create("RefractiveIndex", "RefractiveIndex");
        model.component(cmpt).material(matName).propertyGroup("RefractiveIndex")
            .set("n", new String[]{"n"});
        
        // select domain
        model.component(cmpt).material(matName).selection().named(matDom);

        System.out.println("addSiliconCPE: done");
    }

    public static void addSilicon110CPE(Model model) {
        String cmpt = model.param().get("comptName");
        String matName = "silicon";
        String matDom = "sel_NBdom";
        // double refIdx = 2.386;
        
        model.component(cmpt).material().create(matName, "Common");
        model.component(cmpt).material(matName).label(matName);

        // solid mech properties
        model.component(cmpt).material(matName).propertyGroup("def")
        .set("density", "rho_d")
        .set("p11", "-0.094")
        .set("p12", "0.017")
        .set("p44", "-0.051")
        .set("P11", "p11-((p11-p12)/2-p44)*sin(2*rxtal)^2")
        .set("P12", "p12+((p11-p12)/2-p44)*sin(2*rxtal)^2")
        .set("P13", "p12")
        .set("P14", "0")
        .set("P15", "0")
        .set("P16", "-((p11-p12)/2-p44)*sin(2*rxtal)*cos(2*rxtal)")
        .set("P22", "P11")
        .set("P23", "p12")
        .set("P24", "0")
        .set("P25", "0")
        .set("P26", "-P16")
        .set("P33", "P11")
        .set("P34", "0")
        .set("P35", "0")
        .set("P36", "0")
        .set("P44", "p44")
        .set("P45", "0")
        .set("P46", "0")
        .set("P55", "p44")
        .set("P56", "0")
        .set("P66", "p44+((p11-p12)/2-p44)*sin(2*rxtal)^2");

        model.component(cmpt).material(matName).propertyGroup()
            .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
        model.component(cmpt).material(matName).propertyGroup("AnisotropicVoGrp")
        .set("c11", "215.4E9")
        .set("c12", "83.8E9")
        .set("c44", "65.8E9")
        .set("C11", "c11-((c11-c12)/2-c44)*sin(2*rxtal)^2")
        .set("C12", "c12+((c11-c12)/2-c44)*sin(2*rxtal)^2")
        .set("C13", "c12")
        .set("C14", "0[Pa]")
        .set("C15", "0[Pa]")
        .set("C16", "-((c11-c12)/2-c44)*sin(2*rxtal)*cos(2*rxtal)")
        .set("C22", "C11")
        .set("C23", "c12")
        .set("C24", "0[Pa]")
        .set("C25", "0[Pa]")
        .set("C26", "-C16")
        .set("C33", "c11")
        .set("C34", "0[Pa]")
        .set("C35", "0[Pa]")
        .set("C36", "0[Pa]")
        .set("C44", "c44")
        .set("C45", "0[Pa]")
        .set("C46", "0[Pa]")
        .set("C55", "c44")
        .set("C56", "0[Pa]")
        .set("C66", "c44+((c11-c12)/2-c44)*sin(2*rxtal)^2")
        .set("DVo", new String[]{"C11", "C12", "C13", "C14", "C15", "C16", "C12", "C22", "C23", "C24", 
            "C25", "C26", "C13", "C23", "C33", "C34", "C35", "C36", "C14", "C24", 
            "C34", "C44", "C45", "C46", "C15", "C25", "C35", "C45", "C55", "C56", 
            "C16", "C26", "C36", "C46", "C56", "C66"})
        .set("eta_DVo", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0"});

            // .set("DVo", new String[]{"D11", "D12", "D13", "0", "0", "0", 
            //                          "D12", "D11", "D13", "0", "0", "0", 
            //                          "D13", "D13", "D33", "0", "0", "0", 
            //                          "0", "0", "0", "D44", "0", "0", 
            //                          "0", "0", "0", "0", "D44", "0", 
            //                          "0", "0", "0", "0", "0", "D66"});
        // model.component(cmpt).material(matName).selection().geom(geomName);
        model.component(cmpt).material(matName).selection().named(matDom);

        // optical properties
        model.component(cmpt).material(matName).propertyGroup("def")
            .set("relpermittivity", new String[]{"n^2"})
            .set("relpermeability", new String[]{"1"})
            .set("electricconductivity", new String[]{"1e-12"});
        // problem: The method create(String, String) in the type MaterialModelList is not applicable for the arguments (String, String, String)Java(67108979)
        // MaterialModel com.comsol.model.MaterialModelList.create(String tag, String descr)
        // model.component(cmpt).material(matName).propertyGroup()
        //     .create("RefractiveIndex", "RefractiveIndex", "Refractive_index");
        model.component(cmpt).material(matName).propertyGroup()
            .create("RefractiveIndex", "RefractiveIndex");
        model.component(cmpt).material(matName).propertyGroup("RefractiveIndex")
            .set("n", new String[]{"n"});
        
        // select domain
        model.component(cmpt).material(matName).selection().named(matDom);

        System.out.println("addSilicon110CPE: done");
    }

    public static void addCaWO4CPE(Model model) {
        String cmpt = model.param().get("comptName");
        String matName = "CaWO4";
        String matDom = "sel_NBdom";
        // double refIdx = 2.386;
        
        model.component(cmpt).material().create(matName, "Common");
        model.component(cmpt).material(matName).label(matName);

        // solid mech properties
        model.component(cmpt).material(matName).propertyGroup("def")
        .set("density", "6060")
        .set("p11", "-0.094")
        .set("p12", "0.017")
        .set("p44", "-0.051")
        .set("P11", "p11-((p11-p12)/2-p44)*sin(2*rxtal)^2")
        .set("P12", "p12+((p11-p12)/2-p44)*sin(2*rxtal)^2")
        .set("P13", "p12")
        .set("P14", "0")
        .set("P15", "0")
        .set("P16", "-((p11-p12)/2-p44)*sin(2*rxtal)*cos(2*rxtal)")
        .set("P22", "P11")
        .set("P23", "p12")
        .set("P24", "0")
        .set("P25", "0")
        .set("P26", "-P16")
        .set("P33", "P11")
        .set("P34", "0")
        .set("P35", "0")
        .set("P36", "0")
        .set("P44", "p44")
        .set("P45", "0")
        .set("P46", "0")
        .set("P55", "p44")
        .set("P56", "0")
        .set("P66", "p44+((p11-p12)/2-p44)*sin(2*rxtal)^2");

        // for tetragonal:
        // [ C₁₁  C₁₂  C₁₃   0    0    0  ]
        // [ C₁₂  C₁₁  C₁₃   0    0    0  ]
        // [ C₁₃  C₁₃  C₃₃   0    0    0  ]
        // [  0    0    0   C₄₄   0    0  ]
        // [  0    0    0    0   C₄₄   0  ]
        // [  0    0    0    0    0   C₆₆ ]

        model.component(cmpt).material(matName).propertyGroup()
            .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
        model.component(cmpt).material(matName).propertyGroup("AnisotropicVoGrp")
        .set("c11", "143.870E9")
        .set("c33", "130.180E9")
        .set("c12", "63.501E9")
        .set("c13", "56.170E9")
        .set("c16", "-16.355E9")
        .set("c44", "33.609E9")
        .set("c66", "45.073E9")
        .set("C11", "((cos(rxtal)^2*c11 + sin(rxtal)^2*c12 + 2*sin(rxtal)*cos(rxtal)*c16)*cos(rxtal)^2 + (cos(rxtal)^2*c12 + sin(rxtal)^2*c11)*sin(rxtal)^2 + (cos(rxtal)^2*c16 + 2*sin(rxtal)*cos(rxtal)*c66)*2*sin(rxtal)*cos(rxtal))")
        .set("C12", "((cos(rxtal)^2*c11 + sin(rxtal)^2*c12 + 2*sin(rxtal)*cos(rxtal)*c16)*sin(rxtal)^2 + (cos(rxtal)^2*c12 + sin(rxtal)^2*c11)*cos(rxtal)^2 + (cos(rxtal)^2*c16 + 2*sin(rxtal)*cos(rxtal)*c66)*-2*sin(rxtal)*cos(rxtal))")
        .set("C13", "((cos(rxtal)^2*c13 + sin(rxtal)^2*c12))")
        .set("C14", "0[Pa]")
        .set("C15", "0[Pa]")
        .set("C16", "((cos(rxtal)^2*c11 + sin(rxtal)^2*c12 + 2*sin(rxtal)*cos(rxtal)*c16)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12 + sin(rxtal)^2*c11)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16 + 2*sin(rxtal)*cos(rxtal)*c66)*(cos(rxtal)^2-sin(rxtal)^2))")
        .set("C22", "((sin(rxtal)^2*c11 + cos(rxtal)^2*c12 + -2*sin(rxtal)*cos(rxtal)*c16)*sin(rxtal)^2 + (sin(rxtal)^2*c12 + cos(rxtal)^2*c11)*cos(rxtal)^2 + (sin(rxtal)^2*c16 + -2*sin(rxtal)*cos(rxtal)*c66)*-2*sin(rxtal)*cos(rxtal))")
        .set("C23", "((sin(rxtal)^2*c13 + cos(rxtal)^2*c12))")
        .set("C24", "0[Pa]")
        .set("C25", "0[Pa]")
        .set("C26", "((sin(rxtal)^2*c11 + cos(rxtal)^2*c12 + -2*sin(rxtal)*cos(rxtal)*c16)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12 + cos(rxtal)^2*c11)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16 + -2*sin(rxtal)*cos(rxtal)*c66)*(cos(rxtal)^2-sin(rxtal)^2))")
        .set("C33", "c33")
        .set("C34", "0[Pa]")
        .set("C35", "0[Pa]")
        .set("C36", "((c13)*-sin(rxtal)*cos(rxtal) + (c12)*sin(rxtal)*cos(rxtal))")
        .set("C44", "((cos(rxtal)*c44)*cos(rxtal) + (-sin(rxtal)*c44)*-sin(rxtal))")
        .set("C45", "((cos(rxtal)*c44)*sin(rxtal) + (-sin(rxtal)*c44)*cos(rxtal))")
        .set("C46", "0[Pa]")
        .set("C55", "((sin(rxtal)*c44)*sin(rxtal) + (cos(rxtal)*c44)*cos(rxtal))")
        .set("C56", "0[Pa]")
        .set("C66", "((-sin(rxtal)*cos(rxtal)*c11 + sin(rxtal)*cos(rxtal)*c12 + (cos(rxtal)^2-sin(rxtal)^2)*c16)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12 + sin(rxtal)*cos(rxtal)*c11)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16 + (cos(rxtal)^2-sin(rxtal)^2)*c66)*(cos(rxtal)^2-sin(rxtal)^2))")
        .set("DVo", new String[]{"C11", "C12", "C13", "C14", "C15", "C16", "C12", "C22", "C23", "C24", 
            "C25", "C26", "C13", "C23", "C33", "C34", "C35", "C36", "C14", "C24", 
            "C34", "C44", "C45", "C46", "C15", "C25", "C35", "C45", "C55", "C56", 
            "C16", "C26", "C36", "C46", "C56", "C66"})
        .set("eta_DVo", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0"});

            // .set("DVo", new String[]{"D11", "D12", "D13", "0", "0", "0", 
            //                          "D12", "D11", "D13", "0", "0", "0", 
            //                          "D13", "D13", "D33", "0", "0", "0", 
            //                          "0", "0", "0", "D44", "0", "0", 
            //                          "0", "0", "0", "0", "D44", "0", 
            //                          "0", "0", "0", "0", "0", "D66"});
        // model.component(cmpt).material(matName).selection().geom(geomName);

        // full rotated compts from SymbMat.java
        // c11: ((c2*D11 + s2*D12 + 2sc*D16)*c2 + (c2*D12 + s2*D11)*s2 + (c2*D16 + 2sc*D66)*2sc)   
        // c12: ((c2*D11 + s2*D12 + 2sc*D16)*s2 + (c2*D12 + s2*D11)*c2 + (c2*D16 + 2sc*D66)*-2sc)   
        // c13: ((c2*D13 + s2*D12))   
        // c14: (0)   
        // c15: (0)   
        // c16: ((c2*D11 + s2*D12 + 2sc*D16)*-sc + (c2*D12 + s2*D11)*sc + (c2*D16 + 2sc*D66)*(c2-s2))   
        // c21: ((s2*D11 + c2*D12 + -2sc*D16)*c2 + (s2*D12 + c2*D11)*s2 + (s2*D16 + -2sc*D66)*2sc)   
        // c22: ((s2*D11 + c2*D12 + -2sc*D16)*s2 + (s2*D12 + c2*D11)*c2 + (s2*D16 + -2sc*D66)*-2sc)   
        // c23: ((s2*D13 + c2*D12))   
        // c24: (0)   
        // c25: (0)   
        // c26: ((s2*D11 + c2*D12 + -2sc*D16)*-sc + (s2*D12 + c2*D11)*sc + (s2*D16 + -2sc*D66)*(c2-s2))
        // c31: ((D13)*c2 + (D12)*s2)   
        // c32: ((D13)*s2 + (D12)*c2)   
        // c33: ((D33))   
        // c34: (0)   
        // c35: (0)   
        // c36: ((D13)*-sc + (D12)*sc)
        // c41-c43: (0)   (0)   (0)   
        // c44: ((c*D44)*c + (-s*D44)*-s)   
        // c45: ((c*D44)*s + (-s*D44)*c)   
        // c46: (0)
        // c51-c53: (0)   (0)   (0)   
        // c54: ((s*D44)*c + (c*D44)*-s)   
        // c55: ((s*D44)*s + (c*D44)*c)   
        // c56: (0)
        // c61: ((-sc*D11 + sc*D12 + (c2-s2)*D16)*c2 + (-sc*D12 + sc*D11)*s2 + (-sc*D16 + (c2-s2)*D66)*2sc)   
        // c62: ((-sc*D11 + sc*D12 + (c2-s2)*D16)*s2 + (-sc*D12 + sc*D11)*c2 + (-sc*D16 + (c2-s2)*D66)*-2sc)   
        // c63: ((-sc*D13 + sc*D12))   
        // c64-c65: (0)   (0)   
        // c66: ((-sc*D11 + sc*D12 + (c2-s2)*D16)*-sc + (-sc*D12 + sc*D11)*sc + (-sc*D16 + (c2-s2)*D66)*(c2-s2))

        // full rotated compts v2 from SymbMat.java
        // c11
        // ((cos(rxtal)^2*c11 + sin(rxtal)^2*c12 + 2*sin(rxtal)*cos(rxtal)*c16)*cos(rxtal)^2 + (cos(rxtal)^2*c12 + sin(rxtal)^2*c11)*sin(rxtal)^2 + (cos(rxtal)^2*c16 + 2*sin(rxtal)*cos(rxtal)*c66)*2*sin(rxtal)*cos(rxtal))   
        // ((cos(rxtal)^2*c11 + sin(rxtal)^2*c12 + 2*sin(rxtal)*cos(rxtal)*c16)*sin(rxtal)^2 + (cos(rxtal)^2*c12 + sin(rxtal)^2*c11)*cos(rxtal)^2 + (cos(rxtal)^2*c16 + 2*sin(rxtal)*cos(rxtal)*c66)*-2*sin(rxtal)*cos(rxtal))   
        // ((cos(rxtal)^2*c13 + sin(rxtal)^2*c12))   
        // (0)   
        // (0)   
        // ((cos(rxtal)^2*c11 + sin(rxtal)^2*c12 + 2*sin(rxtal)*cos(rxtal)*c16)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12 + sin(rxtal)^2*c11)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16 + 2*sin(rxtal)*cos(rxtal)*c66)*(cos(rxtal)^2-sin(rxtal)^2))

        // c21
        // ((sin(rxtal)^2*c11 + cos(rxtal)^2*c12 + -2*sin(rxtal)*cos(rxtal)*c16)*cos(rxtal)^2 + (sin(rxtal)^2*c12 + cos(rxtal)^2*c11)*sin(rxtal)^2 + (sin(rxtal)^2*c16 + -2*sin(rxtal)*cos(rxtal)*c66)*2*sin(rxtal)*cos(rxtal))   
        // ((sin(rxtal)^2*c11 + cos(rxtal)^2*c12 + -2*sin(rxtal)*cos(rxtal)*c16)*sin(rxtal)^2 + (sin(rxtal)^2*c12 + cos(rxtal)^2*c11)*cos(rxtal)^2 + (sin(rxtal)^2*c16 + -2*sin(rxtal)*cos(rxtal)*c66)*-2*sin(rxtal)*cos(rxtal))   
        // ((sin(rxtal)^2*c13 + cos(rxtal)^2*c12))   
        // (0)   
        // (0)   
        // ((sin(rxtal)^2*c11 + cos(rxtal)^2*c12 + -2*sin(rxtal)*cos(rxtal)*c16)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12 + cos(rxtal)^2*c11)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16 + -2*sin(rxtal)*cos(rxtal)*c66)*(cos(rxtal)^2-sin(rxtal)^2))   

        // c31
        // ((c13)*cos(rxtal)^2 + (c12)*sin(rxtal)^2)   
        // ((c13)*sin(rxtal)^2 + (c12)*cos(rxtal)^2)   
        // ((c33))   
        // (0)   
        // (0)   
        // ((c13)*-sin(rxtal)*cos(rxtal) + (c12)*sin(rxtal)*cos(rxtal))      

        // c41
        // (0)   (0)   (0)   
        // ((cos(rxtal)*c44)*cos(rxtal) + (-sin(rxtal)*c44)*-sin(rxtal))   
        // ((cos(rxtal)*c44)*sin(rxtal) + (-sin(rxtal)*c44)*cos(rxtal))   
        // (0)

        // c51
        // (0)   (0)   (0)   
        // ((sin(rxtal)*c44)*cos(rxtal) + (cos(rxtal)*c44)*-sin(rxtal))   
        // ((sin(rxtal)*c44)*sin(rxtal) + (cos(rxtal)*c44)*cos(rxtal))   
        // (0)

        // c61
        // ((-sin(rxtal)*cos(rxtal)*c11 + sin(rxtal)*cos(rxtal)*c12 + (cos(rxtal)^2-sin(rxtal)^2)*c16)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12 + sin(rxtal)*cos(rxtal)*c11)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16 + (cos(rxtal)^2-sin(rxtal)^2)*c66)*2*sin(rxtal)*cos(rxtal))   
        // ((-sin(rxtal)*cos(rxtal)*c11 + sin(rxtal)*cos(rxtal)*c12 + (cos(rxtal)^2-sin(rxtal)^2)*c16)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12 + sin(rxtal)*cos(rxtal)*c11)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16 + (cos(rxtal)^2-sin(rxtal)^2)*c66)*-2*sin(rxtal)*cos(rxtal))   
        // ((-sin(rxtal)*cos(rxtal)*c13 + sin(rxtal)*cos(rxtal)*c12))   
        // (0)   
        // (0)   
        // ((-sin(rxtal)*cos(rxtal)*c11 + sin(rxtal)*cos(rxtal)*c12 + (cos(rxtal)^2-sin(rxtal)^2)*c16)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12 + sin(rxtal)*cos(rxtal)*c11)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16 + (cos(rxtal)^2-sin(rxtal)^2)*c66)*(cos(rxtal)^2-sin(rxtal)^2))

        model.component(cmpt).material(matName).selection().named(matDom);

        // optical properties
        model.component(cmpt).material(matName).propertyGroup("def")
            .set("relpermittivity", new String[]{"n^2"})
            .set("relpermeability", new String[]{"1"})
            .set("electricconductivity", new String[]{"1e-12"});
        // problem: The method create(String, String) in the type MaterialModelList is not applicable for the arguments (String, String, String)Java(67108979)
        // MaterialModel com.comsol.model.MaterialModelList.create(String tag, String descr)
        // model.component(cmpt).material(matName).propertyGroup()
        //     .create("RefractiveIndex", "RefractiveIndex", "Refractive_index");
        model.component(cmpt).material(matName).propertyGroup()
            .create("RefractiveIndex", "RefractiveIndex");
        model.component(cmpt).material(matName).propertyGroup("RefractiveIndex")
            .set("n", new String[]{"n"});
        
        // select domain
        model.component(cmpt).material(matName).selection().named(matDom);

        System.out.println("addCaWO4CPE: done");
    }

    public static void addAirMat(Model model) {
        String cmpt = model.param().get("comptName");
        String matName = "air";
        String matDom = "sel_CylDom";
        // double refIdx = 2.386;
        
        model.component(cmpt).material().create(matName, "Common");
        model.component(cmpt).material(matName).label(matName);

        // optical properties
        model.component(cmpt).material(matName).propertyGroup("def")
            .set("relpermittivity", new String[]{"1"})
            .set("relpermeability", new String[]{"1"})
            .set("electricconductivity", new String[]{"0"});
        // problem: The method create(String, String) in the type MaterialModelList is not applicable for the arguments (String, String, String)Java(67108979)
        // MaterialModel com.comsol.model.MaterialModelList.create(String tag, String descr)
        // model.component(cmpt).material(matName).propertyGroup()
        //     .create("RefractiveIndex", "RefractiveIndex", "Refractive_index");
        model.component(cmpt).material(matName).propertyGroup()
            .create("RefractiveIndex", "RefractiveIndex");
        model.component(cmpt).material(matName).propertyGroup("RefractiveIndex")
            .set("n", new String[]{"1"});
        
        // select domain
        model.component(cmpt).material(matName).selection().named(matDom);

        System.out.println("addAirMat: done");
    }

    public static void createNewMat(Model model, String matName) {
        String cmpt = model.param().get("comptName");
        model.component(cmpt).material().create(matName, "Common");
        model.component(cmpt).material(matName).label(matName);
    }

    // overloaded method: set material property with string array value
    public static void setMatProp(Model model, String matName, String propGroup, String propName, String[] propVal) {
        String cmpt = model.param().get("comptName");
        model.component(cmpt).material(matName).propertyGroup(propGroup).set(propName, propVal);
    }

    // overloaded method: set material property with single value
    public static void setMatProp(Model model, String matName, String propGroup, String propName, String propVal) {
        String cmpt = model.param().get("comptName");
        model.component(cmpt).material(matName).propertyGroup(propGroup).set(propName, propVal);
    }

    public static void setAnisoMechProp(Model model, String matName, String[] CVoij) {
        // CVoij = String[] {C11, C12, C13, C14, C15, C16, C22, C23, C24, C25, C26
        //                   C33, C34, C35, C36, C44, C45, C46, C55, C56, C66}
        if (CVoij.length != 21) {
            String errmsg = "Specified list of elasticity constants should be of length 21, current length is " + CVoij.length;
            throw new RuntimeException(errmsg);
        }

        String cmpt = model.param().get("comptName");
        String anisoVo = "AnisotropicVoGrp";
        model.component(cmpt).material(matName).propertyGroup()
            .create(anisoVo, "Anisotropic, Voigt notation");
        
        for (int i = 0; i < CVoij.length; i++) {
            int[] voIdx = TensorOps.getVo2DFrLinIdx(i+1);
            String cName = "C" + voIdx[0] + voIdx[1];
            setMatProp(model, matName, anisoVo, cName, CVoij[i]);
            
        }
        model.component(cmpt).material(matName).propertyGroup(anisoVo)
        .set("DVo", new String[]{"C11", "C12", "C13", "C14", "C15", "C16", "C12", "C22", "C23", "C24", 
            "C25", "C26", "C13", "C23", "C33", "C34", "C35", "C36", "C14", "C24", 
            "C34", "C44", "C45", "C46", "C15", "C25", "C35", "C45", "C55", "C56", 
            "C16", "C26", "C36", "C46", "C56", "C66"})
        .set("eta_DVo", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0"});
    }

    public static SymbMat rotZVoigt() {
        String[][] Rstr = { {"cos(rxtal)^2", "sin(rxtal)^2", "0", "0", "0", "2sin(rxtal)*cos(rxtal)"}, 
                            {"sin(rxtal)^2", "cos(rxtal)^2", "0", "0", "0", "-2sin(rxtal)*cos(rxtal)"}, 
                            {"0", "0", "1", "0", "0", "0"}, 
                            {"0", "0", "0", "cos(rxtal)", "-sin(rxtal)", "0"}, 
                            {"0", "0", "0", "sin(rxtal)", "cos(rxtal)", "0"}, 
                            {"-sin(rxtal)*cos(rxtal)", "sin(rxtal)*cos(rxtal)", "0", "0", "0", "(cos(rxtal)^2-sin(rxtal)^2)"}};
        SymbMat R = new SymbMat(Rstr);
        return R;
    }
}
