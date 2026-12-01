public class brillouinnotes1e {
    // * comsol_simulation_file_fig1e_silicon_waveguide_example_tutorial_full_domain_forward.java

    public static param() {
        // sol_opt_p, sol_opt_s, sol_mech defined as strings with single quote marks
        // 'sol2', 'sol3', 'sol1'
        model.param().set("domain_width", "10e-6 [m]", "domain height");
        model.param().set("wGuide", "485e-9[m]", "waveguide radius");
        model.param().set("lambda0", "1550e-9 [m]", "Vacuum wavelength");
        model.param().set("mass_factor", "1", "Mass factor: 2 for half domain symmetry");
        model.param().set("Lwg", "2*pi*10e-6[m]", "corresponding cavity length (for g0 calculation)");
        model.param().set("sol_opt_p", "'sol2'", "solver label for pump solution (emw_p)");
        model.param().set("sol_opt_s", "'sol3'", "solver label for stokes solution (emw_s)");
        model.param().set("sol_mech", "'sol1'", "solver label for mechanical solution (emw_p)");
        model.param().set("signBS", "+1", "sign of Stokes z-component of E-field (BSBS: -1, FSBS: 1)");
        model.param().set("Qmech", "1", "Mechanical quality factor - only matters for gain calculation");
        model.param().set("i_opt_p", "1", "eigenvalue index for pump solution mode");
        model.param().set("i_opt_s", "1", "eigenvalue index for stokes solution mode");
        model.param().set("tGuide", "230e-9[m]");
        model.param().set("tClad", "3e-6[m]");
        model.param().set("wUnder", "(wGuide-15e-9[m])/2");
        model.param()
            .set("theta", "45 [degree]", "rotation angle over z-axis for correcting Silicon (cubic) anisotropy");

    }

    public static compGeom() {
        // 2D geometry
        model.component().create("comp1", true);
        model.component("comp1").geom().create("geom1", 2);
        model.component("comp1").geom("geom1").absRepairTol(1.0E-9);
        model.component("comp1").geom("geom1").repairTolType("auto");
        model.component("comp1").geom("geom1").create("r1", "Rectangle");
        model.component("comp1").geom("geom1").feature("r1").set("pos", new String[]{"-wGuide/2", "tClad"});
        model.component("comp1").geom("geom1").feature("r1").set("size", new String[]{"wGuide", "tGuide"});
        model.component("comp1").geom("geom1").create("r2", "Rectangle");
        model.component("comp1").geom("geom1").feature("r2").set("pos", new String[]{"-domain_width/2", "0"});
        model.component("comp1").geom("geom1").feature("r2").set("size", new String[]{"domain_width", "tClad-wUnder"});
        model.component("comp1").geom("geom1").create("r3", "Rectangle");
        model.component("comp1").geom("geom1").feature("r3").set("pos", new String[]{"-wGuide/2", "tClad-wUnder"});
        model.component("comp1").geom("geom1").feature("r3").set("size", new String[]{"wGuide", "wUnder"});
        model.component("comp1").geom("geom1").create("c1", "Circle");
        model.component("comp1").geom("geom1").feature("c1").set("pos", new String[]{"-wGuide/2-20e-9", "tClad"});
        model.component("comp1").geom("geom1").feature("c1").set("r", "wUnder+20e-9");
        model.component("comp1").geom("geom1").create("c3", "Circle");
        model.component("comp1").geom("geom1").feature("c3").set("pos", new String[]{"+wGuide/2+20e-9", "tClad"});
        model.component("comp1").geom("geom1").feature("c3").set("r", "wUnder+20e-9");
        model.component("comp1").geom("geom1").create("dif1", "Difference");
        model.component("comp1").geom("geom1").feature("dif1").set("repairtoltype", "absolute");
        model.component("comp1").geom("geom1").feature("dif1").selection("input").set(new String[]{"r3"});
        model.component("comp1").geom("geom1").feature("dif1").selection("input2").set(new String[]{"c1", "c3"});
        model.component("comp1").geom("geom1").create("r5", "Rectangle");
        model.component("comp1").geom("geom1").feature("r5").set("pos", new String[]{"-domain_width/2", "tClad-wUnder"});
        model.component("comp1").geom("geom1").feature("r5").set("size", new String[]{"domain_width", "domain_width"});
        model.component("comp1").geom("geom1").run();
    }

    public static compSelections() {
        model.component("comp1").selection().create("sel2", "Explicit");
        model.component("comp1").selection("sel2").label("Mechanical domain");
        model.component("comp1").selection("sel2").set(new int[]{3, 4});

        model.component("comp1").selection().create("sel3", "Explicit");
        model.component("comp1").selection("sel3").label("Optical domain");
        model.component("comp1").selection("sel3").set(new int[]{1, 2, 3, 4});

        model.component("comp1").selection().create("sel4", "Explicit");
        model.component("comp1").selection("sel4").label("MB boundaries");
        model.component("comp1").selection("sel4").geom("geom1", 1);
        model.component("comp1").selection("sel4").set(new int[]{6, 7, 8, 9, 11, 13, 16, 17});
        
        model.component("comp1").selection().create("int1", "Intersection");
        model.component("comp1").selection("int1").label("PE domains");
        model.component("comp1").selection("int1").set("input", new String[]{"sel2", "sel3"});
    }

    public static compVars() {
        // skip for now
        model.component("comp1").variable("var8").label("Basic - optical");
        model.component("comp1").variable().create("var8");
        model.component("comp1").variable("var8")
        .set("Ep1", "withsol(sol_opt_p,emw_p.Ex,setind(lambda,i_opt_p))", "Electric field (p) - comp. 1");
        .set("Ep2", "withsol(sol_opt_p,emw_p.Ey,setind(lambda,i_opt_p))", "Electric field (p) - comp. 2");
        .set("Ep3", "withsol(sol_opt_p,emw_p.Ez,setind(lambda,i_opt_p))", "Electric field (p) - comp. 3");
        .set("Es1", "withsol(sol_opt_s,emw_s.Ex,setind(lambda,i_opt_s))", "Electric field (s) - comp. 1");
        .set("Es2", "withsol(sol_opt_s,emw_s.Ey,setind(lambda,i_opt_s))", "Electric field (s) - comp. 2");
        .set("Es3", "withsol(sol_opt_s,emw_s.Ez,setind(lambda,i_opt_s))*signBS", "Electric field (s) - comp. 3");
        .set("Dp1", "withsol(sol_opt_p,emw_p.Dx,setind(lambda,i_opt_p))", "Displacement field (p) - comp. 1");
        .set("Dp2", "withsol(sol_opt_p,emw_p.Dy,setind(lambda,i_opt_p))", "Displacement field (p) - comp. 2");
        .set("Dp3", "withsol(sol_opt_p,emw_p.Dz,setind(lambda,i_opt_p))", "Displacement field (p) - comp. 3");
        .set("Ds1", "withsol(sol_opt_s,emw_s.Dx,setind(lambda,i_opt_s))", "Displacement field (s) - comp. 1");
        .set("Ds2", "withsol(sol_opt_s,emw_s.Dy,setind(lambda,i_opt_s))", "Displacement field (s) - comp. 2");
        .set("Ds3", "withsol(sol_opt_s,emw_s.Dz,setind(lambda,i_opt_s))*signBS", "Displacement field (s) - comp. 3");
        .set("Hp1", "withsol(sol_opt_p,emw_p.Hx,setind(lambda,i_opt_p))", "Magnetic field (p) - comp. 1");
        .set("Hp2", "withsol(sol_opt_p,emw_p.Hy,setind(lambda,i_opt_p))", "Magnetic field (p) - comp. 2");
        .set("Hp3", "withsol(sol_opt_p,emw_p.Hz,setind(lambda,i_opt_p))", "Magnetic field (p) - comp. 3");
        .set("Hs1", "withsol(sol_opt_s,emw_s.Hx,setind(lambda,i_opt_s))*signBS", "Magnetic field (s) - comp. 1");
        .set("Hs2", "withsol(sol_opt_s,emw_s.Hy,setind(lambda,i_opt_s))*signBS", "Magnetic field (s) - comp. 2");
        .set("Hs3", "withsol(sol_opt_s,emw_s.Hz,setind(lambda,i_opt_s))", "Magnetic field (s) - comp. 3");
        .set("int_norm_energy_s", "epsilon0_const*material.def.epsilonr_iso* (abs(Es1)^2+abs(Es2)^2+abs(Es3)^2)", "Electric energy normalization integrand (p)");
        .set("int_norm_energy_p", "epsilon0_const*material.def.epsilonr_iso* (abs(Ep1)^2+abs(Ep2)^2+abs(Ep3)^2)", "Electric energy normalization integrand (s)");
        .set("norm_p", "intop_opt(int_norm_energy_p)", "Normalization integral (p)");
        .set("norm_s", "intop_opt(int_norm_energy_s)", "Normalization integral (s)");
        .set("Sz_p", "real((conj(Ep1)*Hp2 - conj(Ep2)*Hp1))", "time-average Poynting vector (p) - z-component");
        .set("Sz_s", "real((conj(Es1)*Hs2 - conj(Es2)*Hs1))", "time-average Poynting vector (s) - z-component");
        .set("we_s", "2*int_norm_energy_s", "Electric energy density (p)");
        .set("we_p", "2*int_norm_energy_p", "Electric energy density (s)");
        .set("Popt_p", "2*intop_opt(Sz_p)", "Optical power integrated  (p)");
        .set("Popt_s", "2*intop_opt(Sz_s)", "Optical power integrated  (s)");
        .set("We_p", "intop_opt(we_p)", "Electrical energy  (p)");
        .set("We_s", "intop_opt(we_s)", "Electrical energy  (s)");
        .set("vg_p", "Popt_p/(We_p)", "Group velocity (p)");
        .set("vg_s", "Popt_s/(We_s)", "Group velocity (s)");

        model.component("comp1").variable("var11").label("Basic - mechanical");
        
        
        model.component("comp1").variable("var7").label("MB - optical");
        
        
        model.component("comp1").variable("var12").label("MB - mechanical");
        
        
        model.component("comp1").variable("var13").label("MB - mixed");
        
        
        model.component("comp1").variable("var10").label("PE - mechanical");
        
        
        model.component("comp1").variable("var2").label("PE - mixed");
        
        
        model.component("comp1").variable("var14").label("Total - mixed");
        
        
        model.component("comp1").variable("var15").label("Basic - global");


    }

    public static compMaterial() {
        model.component("comp1").material().create("mat1", "Common");
        model.component("comp1").material("mat1").selection().set(new int[]{1, 4});
        model.component("comp1").material("mat1").label("Material Silica - 2019_Wiederhecker_APL_Photonics_Tutorial");
        model.component("comp1").material("mat1").propertyGroup("def")
            .set("electricconductivity", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0"});
        model.component("comp1").material("mat1").propertyGroup("def")
            .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
        model.component("comp1").material("mat1").propertyGroup("def")
            .set("relpermittivity", new String[]{"1.444^2", "0", "0", "0", "1.444^2", "0", "0", "0", "1.444^2"});
        model.component("comp1").material("mat1").propertyGroup("def").set("youngsmodulus", "73.066e9");
        model.component("comp1").material("mat1").propertyGroup("def").set("poissonsratio", "0.17");
        model.component("comp1").material("mat1").propertyGroup("def").set("density", "2203");
        // SiO2 - define p11, p12, p44
        model.component("comp1").material("mat1").propertyGroup("def").set("p11", "0.121");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("p11", "p11, photoelastic tensor components");
        model.component("comp1").material("mat1").propertyGroup("def").set("p12", "0.27");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("p12", "p12, photoelastic tensor components");
        model.component("comp1").material("mat1").propertyGroup("def").set("p44", "0.5*(p11-p12)");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("p44", "p44, photoelastic tensor components");
        // SiO2 - define rotated PE components
        model.component("comp1").material("mat1").propertyGroup("def").set("P11", "p11");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P11", "p11 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P12", "p12");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P12", "p12 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P13", "p12");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P13", "p13 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P14", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P14", "p14 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P15", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P15", "p15 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P16", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P16", "p16 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P22", "p11");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P22", "p22 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P23", "p12");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P23", "p23 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P24", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P24", "p24 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P25", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P25", "p25 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P26", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P26", "p26 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P33", "p11");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P33", "p33 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P34", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P34", "p34 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P35", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P35", "p35 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P36", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P36", "p36 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P44", "p44");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P44", "p44 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P45", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P45", "p45 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P46", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P46", "p46 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P55", "p44");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P55", "p55 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P56", "0");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P56", "p56 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat1").propertyGroup("def").set("P66", "p44");
        model.component("comp1").material("mat1").propertyGroup("def")
            .descr("P66", "p66 photoelastic isotropic component rotated over z-axis");
        
        model.component("comp1").material().create("mat2", "Common");
        model.component("comp1").material("mat2").selection().set(new int[]{2});
        model.component("comp1").material("mat2").label("Material Air - 2019_Wiederhecker_APL_Photonics_Tutorial");
        model.component("comp1").material("mat2").propertyGroup("def")
            .set("electricconductivity", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0"});
        model.component("comp1").material("mat2").propertyGroup("def")
            .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
        model.component("comp1").material("mat2").propertyGroup("def")
            .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
        // air - rotated PE components also used for air - likely because integral expressions use material.def.Pij?
        model.component("comp1").material("mat2").propertyGroup("def").set("P11", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P11", "p11 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P12", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P12", "p12 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P13", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P13", "p13 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P14", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P14", "p14 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P15", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P15", "p15 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P16", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P16", "p16 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P22", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
         .descr("P22", "p22 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P23", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P23", "p23 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P24", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P24", "p24 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P25", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P25", "p25 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P26", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P26", "p26 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P33", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P33", "p33 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P34", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P34", "p34 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P35", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P35", "p35 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P36", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P36", "p36 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P44", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P44", "p44 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P45", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P45", "p45 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P46", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P46", "p46 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P55", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P55", "p55 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P56", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P56", "p56 photoelastic isotropic component rotated over z-axis");
        model.component("comp1").material("mat2").propertyGroup("def").set("P66", "0");
        model.component("comp1").material("mat2").propertyGroup("def")
            .descr("P66", "p66 photoelastic isotropic component rotated over z-axis");

        // Si
        model.component("comp1").material().create("mat4", "Common");
        model.component("comp1").material("mat4").selection().set(new int[]{3});
        model.component("comp1").material("mat4").propertyGroup()
            .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
        model.component("comp1").material("mat4")
         .label("Material Silicon Anisotropic - 2019_Wiederhecker_APL_Photonics_Tutorial");
        model.component("comp1").material("mat4").propertyGroup("def")
            .set("electricconductivity", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0"});
        model.component("comp1").material("mat4").propertyGroup("def")
            .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
        model.component("comp1").material("mat4").propertyGroup("def")
            .set("relpermittivity", new String[]{"3.45^2", "0", "0", "0", "3.45^2", "0", "0", "0", "3.45^2"});
        model.component("comp1").material("mat4").propertyGroup("def").set("youngsmodulus", "165.26e9");
        model.component("comp1").material("mat4").propertyGroup("def").set("poissonsratio", "0.046");
        model.component("comp1").material("mat4").propertyGroup("def").set("density", "2329[kg/m^3]");
        // Si - unrot PE
        model.component("comp1").material("mat4").propertyGroup("def").set("p11", "-0.094");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("p11", "p11 - photoelastic tensor components Si");
        model.component("comp1").material("mat4").propertyGroup("def").set("p12", "0.017");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("p12", "p12 - photoelastic tensor components Si");
        model.component("comp1").material("mat4").propertyGroup("def").set("p44", "-0.051");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("p44", "p44 - photoelastic tensor components Si");
        // Si - rot PE with expressions
        // P11 = p11-((p11-p12)/2-p44)*sin(2*theta)^2
        // P12 = p12+((p11-p12)/2-p44)*sin(2*theta)^2
        // ...
        model.component("comp1").material("mat4").propertyGroup("def")
            .set("P11", "p11-((p11-p12)/2-p44)*sin(2*theta)^2");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P11", "p11 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def")
            .set("P12", "p12+((p11-p12)/2-p44)*sin(2*theta)^2");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P12", "p12 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P13", "p12");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P13", "p13 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P14", "0");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P14", "p14 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P15", "0");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P15", "p15 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def")
            .set("P16", "-((p11-p12)/2-p44)*sin(2*theta)*cos(2*theta)");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P16", "p16 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P22", "P11");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P22", "p22 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P23", "p12");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P23", "p23 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P24", "0");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P24", "p24 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P25", "0");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P25", "p25 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P26", "-P16");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P26", "p26 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P33", "P11");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P33", "p33 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P34", "0");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P34", "p34 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P35", "0");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P35", "p35 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P36", "0");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P36", "p36 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P44", "p44");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P44", "p44 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P45", "0");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P45", "p45 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P46", "0");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P46", "p46 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P55", "p44");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P55", "p55 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def").set("P56", "0");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P56", "p56 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("def")
            .set("P66", "p44+((p11-p12)/2-p44)*sin(2*theta)^2");
        model.component("comp1").material("mat4").propertyGroup("def")
            .descr("P66", "p66 - elasticity matrix rotated over z-axis for cubic symmetry");
        // Si - elasticity tensor - 6x6 Voigt
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("DVo", "");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("eta_DVo", "");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .set("DVo", new String[]{"C11", "C12", "C13", "C14", "C15", "C16", "C12", "C22", "C23", "C24", 
            "C25", "C26", "C13", "C23", "C33", "C34", "C35", "C36", "C14", "C24", 
            "C34", "C44", "C45", "C46", "C15", "C25", "C35", "C45", "C55", "C56", 
            "C16", "C26", "C36", "C46", "C56", "C66"});
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .set("eta_DVo", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
            "0", "0", "0", "0", "0", "0"});
        // Si - elasticity tensor compts
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("c11", "166e9[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("c11", "xx-elasticity matrix for silicon - Voigth notation");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("c12", "64e9[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("c12", "yy-elasticity matrix for silicon - Voigth notation");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("c44", "79e9[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("c44", "xy-elasticity matrix for silicon - Voigth notation");

        // Si - elasticity tensor compts - rotated
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .set("C11", "c11-((c11-c12)/2-c44)*sin(2*theta)^2");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C11", "c11 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .set("C12", "c12+((c11-c12)/2-c44)*sin(2*theta)^2");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C12", "c12 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C13", "c12");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C13", "c13 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C14", "0[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C14", "c14 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C15", "0[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C15", "c15 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .set("C16", "-((c11-c12)/2-c44)*sin(2*theta)*cos(2*theta)");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C16", "c16 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C22", "C11");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C22", "c22 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C23", "c12");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C23", "c23 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C24", "0[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C24", "c24 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C25", "0[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C25", "c25 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C26", "-C16");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C26", "c26 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C33", "c11");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C33", "c33 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C34", "0[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C34", "c34 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C35", "0[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C35", "c35 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C36", "0[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C36", "c36 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C44", "c44");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C44", "c44 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C45", "0[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C45", "c45 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C46", "0[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C46", "c46 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C55", "c44");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C55", "c55 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp").set("C56", "0[Pa]");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C56", "c56 - elasticity matrix rotated over z-axis for cubic symmetry");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .set("C66", "c44+((c11-c12)/2-c44)*sin(2*theta)^2");
        model.component("comp1").material("mat4").propertyGroup("AnisotropicVoGrp")
            .descr("C66", "c66 - elasticity matrix rotated over z-axis for cubic symmetry");

    }

    public static compCpl() {
        model.component("comp1").cpl().create("intop4", "Integration");
        model.component("comp1").cpl("intop4").label("suface integral - mechanical domain ");
        model.component("comp1").cpl("intop4").set("opname", "intop_mech");
        model.component("comp1").cpl("intop4").selection().named("sel2");

        model.component("comp1").cpl().create("intop2", "Integration");
        model.component("comp1").cpl("intop2").label("surface integral - optical domain");
        model.component("comp1").cpl("intop2").set("opname", "intop_opt");
        model.component("comp1").cpl("intop2").selection().named("sel3");

        model.component("comp1").cpl().create("intop1", "Integration");
        model.component("comp1").cpl("intop1").label("suface integral - PE domain");
        model.component("comp1").cpl("intop1").set("opname", "intop_pe");
        model.component("comp1").cpl("intop1").selection().named("int1");

        model.component("comp1").cpl().create("intop3", "Integration");
        model.component("comp1").cpl("intop3").label("line integral - MB boundaries");
        model.component("comp1").cpl("intop3").set("opname", "intop_mb");
        model.component("comp1").cpl("intop3").selection().named("sel4");

        model.component("comp1").cpl().create("maxop1", "Maximum");
        model.component("comp1").cpl("maxop1").label("Maximum - mechanical domain");
        model.component("comp1").cpl("maxop1").set("opname", "maxop_mech");
        model.component("comp1").cpl("maxop2").selection().named("sel3");

        model.component("comp1").cpl().create("maxop2", "Maximum");
        model.component("comp1").cpl("maxop2").label("Maximum - optical domain");
        model.component("comp1").cpl("maxop2").set("opname", "maxop_opt");
        model.component("comp1").cpl("maxop1").selection().named("sel2");
        
    }

    public static compPhysicsEmwP() {
        model.component("comp1").physics().create("emw_p", "ElectromagneticWaves", "geom1");
        model.component("comp1").physics("emw_p").identifier("emw_p");
        model.component("comp1").physics("emw_p").selection().named("sel3");
        model.component("comp1").physics("emw_p").prop("ShapeProperty").set("order_electricfield", 1);
    }

    public static compPhysicsEmwS() {
        model.component("comp1").physics().create("emw_s", "ElectromagneticWaves", "geom1");
        model.component("comp1").physics("emw_s").identifier("emw_s");
        model.component("comp1").physics("emw_s").selection().named("sel3");
        model.component("comp1").physics("emw_s").prop("ShapeProperty").set("order_electricfield", 1);
    }

    public static compPhysicsSolid() {
        model.component("comp1").physics().create("solid", "SolidMechanics", "geom1");
        model.component("comp1").physics("solid").selection().named("sel2");
        model.component("comp1").physics("solid").prop("ShapeProperty").set("order_displacement", 1);
        model.component("comp1").physics("solid").prop("Type2D").set("ModeExtension", true);
        model.component("comp1").physics("solid").prop("Type2D").set("kz", "abs(beta_ac)");
        // TODO: check w model file. why lemm2?
        model.component("comp1").physics("solid").create("lemm2", "LinearElasticModel", 2);
        model.component("comp1").physics("solid").feature("lemm2").selection().set(new int[]{4});

        model.component("comp1").physics("solid").feature("lemm1").set("SolidModel", "Anisotropic");
        model.component("comp1").physics("solid").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
        // TODO: check w model file
        model.component("comp1").physics("solid").feature("lemm1")
            .set("DVo", new String[][]{{"C11"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}, 
            {"0"}});
        model.component("comp1").physics("solid").feature("lemm1").set("D_mat", "userdef");
        model.component("comp1").physics("solid").create("fix1", "Fixed", 1);
        model.component("comp1").physics("solid").feature("fix1").selection().set(new int[]{9});

    }

    public static compMesh() {
        model.component("comp1").mesh().create("mesh1");
        model.component("comp1").mesh("mesh1").create("ftri2", "FreeTri");
        model.component("comp1").mesh("mesh1").feature("ftri2").selection().named("sel3");
        model.component("comp1").mesh("mesh1").feature("ftri2").create("size1", "Size");
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size1").selection().set(new int[]{3, 4});
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size1").set("hauto", 1);
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size1").set("custom", "on");
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size1").set("hmax", "15e-9");
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size1").set("hmaxactive", true);
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size1").set("hmin", 2.56E-10);
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size1").set("hminactive", false);

        model.component("comp1").mesh("mesh1").feature("ftri2").create("size2", "Size");
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size2").selection().set(new int[]{1, 2});
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size2").set("custom", "on");
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size2").set("hmax", "1e-6");
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size2").set("hmaxactive", true);
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size2").set("hmin", 6.0E-9);
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size2").set("hgrad", 1.1);
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size2").set("hgradactive", true);
        model.component("comp1").mesh("mesh1").feature("ftri2").feature("size2").set("hminactive", false);
        model.component("comp1").mesh("mesh1").run();
    }

    public static view() {
        model.view().create("view2", 2);
        model.view().create("view4", 3);
        model.view().create("view5", 3);

        model.component("comp1").view("view1").set("showgrid", false);
        model.component("comp1").view("view1").axis().set("xmin", -1.169013444268785E-6);
        model.component("comp1").view("view1").axis().set("xmax", 1.014648091768322E-6);
        model.component("comp1").view("view1").axis().set("ymin", 1.9711217191797914E-6);
        model.component("comp1").view("view1").axis().set("ymax", 4.119420282222563E-6);
        model.component("comp1").view("view1").axis().set("abstractviewlratio", -1.4627685546875);
        model.component("comp1").view("view1").axis().set("abstractviewrratio", 1.2035894393920898);
        model.component("comp1").view("view1").axis().set("abstractviewbratio", -1.6489535570144653);
        model.component("comp1").view("view1").axis().set("abstractviewtratio", 1.8473836183547974);
        model.component("comp1").view("view1").axis().set("abstractviewxscale", 4.420367627488986E-9);
        model.component("comp1").view("view1").axis().set("abstractviewyscale", 4.420367627488986E-9);
        model.view("view2").axis().set("ymin", -1.4051446914672852);
        model.view("view2").axis().set("ymax", 1.4051446914672852);
    }

    public static study() {
        model.study().create("std1");

        model.study("std1").create("mode", "ModeAnalysis");
        model.study("std1").feature("mode")
        .set("activate", new String[]{"emw_p", "on", "emw_s", "off", "solid", "off", "frame:spatial1", "on"});
       
        model.study("std1").create("mode1", "ModeAnalysis");
        model.study("std1").feature("mode1")
        .set("activate", new String[]{"emw_p", "off", "emw_s", "on", "solid", "off", "frame:spatial1", "on"});
        
        model.study("std1").create("eig", "Eigenfrequency");
        model.study("std1").feature("eig")
        .set("activate", new String[]{"emw_p", "off", "emw_s", "off", "solid", "on", "frame:spatial1", "on"});

    }

    public static result() {
        model.result().table().create("tbl2", "Table");
        model.result().table("tbl2").label("Brillouin Gain Results Forward (theta=45 degree)");
        model.result().table("tbl2")
            .comments("Global Evaluation 1 (beta_ac, gainMB, gainPE, gainTotal, sign(real(g0MB))*abs(g0MB), sign(real(g0PE))*abs(g0PE), g0Total, g0Total/2/pi/1e3)");

    }
}
