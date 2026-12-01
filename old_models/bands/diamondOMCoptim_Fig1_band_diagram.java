/*
 * diamondOMCoptim_Fig1_band_diagram.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Sep 18 2025, 15:16 by COMSOL 6.3.0.290. */
public class diamondOMCoptim_Fig1_band_diagram {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model
         .modelPath("D:\\chiac\\omcomsolexamples\\Optimization of diamond optomechanical crystal cavities_Fig1\\Fig1b-c");

    model.label("Fig2_geometry.mph");

    model.param().set("a", "a_j*Sfactor", "net parameter");
    model.param().set("tbeam", "450[nm]", "waveguide thikness");
    model.param().set("kmax", "pi/a");
    model.param().set("k_m", "0");
    model.param().set("kx_m", "k_m*kmax");
    model.param().set("k_o", "1");
    model.param().set("kx_o", "k_o*kmax");
    model.param().set("i_opt_p", "1");
    model.param().set("i_opt_s", "i_opt_p");
    model.param().set("sol_opt_p", "'sol1'");
    model.param().set("sol_opt_s", "'sol1'");
    model.param().set("lambda0", "1550e-9[m]");
    model.param().set("mass_factor", "4*7");
    model.param().set("Qmech", "1");
    model.param().set("epsulon", "1e-12");
    model.param().set("C11", "1076e9 [Pa]");
    model.param().set("C12", "125e9[Pa]");
    model.param().set("C44", "578e9 [Pa]");
    model.param().set("Tair", "3e-6[m]");
    model.param().set("Lwg", "2*pi*10E-6[m]");
    model.param().set("i_mech", "1");
    model.param().set("sol_mech", "'sol2'");
    model.param().set("Sfactor", "1.0");
    model.param().group().create("par2");
    model.param("par2").set("Ndef", "8", "Number of deffect holes");
    model.param("par2").set("Wbeam", "6.639127e-7", "waveguide width");
    model.param("par2").set("net_par", "6.108121e-07", "net parameter");
    model.param("par2").set("eps_m", "5.131481e-01", "eps mirror");
    model.param("par2").set("eps_0", "7.333997e-01", "eps deffect");
    model.param("par2").set("gamma_m", "8.392727e-01", "gamma mirror");
    model.param("par2").set("gamma_0", "5.608381e-01", "gamma defect");
    model.param("par2").set("d_par", "1.840096e-01", "d");
    model.param().group().create("par3");
    model.param("par3").set("H_x", "(net_par-2*delta_build)*eps_m+delta_build", "mirror elipse x");
    model.param("par3").set("H_y", "(Wbeam-3*delta_build)*gamma_m+delta_build", "mirror elipse y");
    model.param("par3").set("index_j", "8", "index of the deffect");
    model.param("par3").set("X_j", "index_j/Ndef", "X of the deffect");
    model.param("par3").set("Fx_j", "(2*X_j^3-3*X_j^2+1.0)");
    model.param("par3").set("d_j", "d_par*Fx_j");
    model.param("par3").set("a_j", "net_par*(1.0-d_j)", "Deffect net parameter");
    model.param("par3").set("Hx_j", "(a_j-2*delta_build)*eps_j+delta_build", "Deffect Hx");
    model.param("par3").set("Hy_j", "(Wbeam-3*delta_build)*gamma_j+delta_build", "Deffect Hy");
    model.param("par3").set("delta_build", "50[nm]", "minimum buildable size");
    model.param("par3").set("Delta_eps", "eps_m-eps_0");
    model.param("par3").set("Delta_gamma", "gamma_m-gamma_0");
    model.param("par3").set("gamma_j", "gamma_m-Delta_gamma*Fx_j");
    model.param("par3").set("eps_j", "eps_m-Delta_eps*Fx_j");
    model.param("par2").label("Optimization Parameters");
    model.param("par3").label("Geometry Parameters");

    model.component().create("comp1", true);

    model.component("comp1").geom().create("geom1", 3);

    model.component("comp1").mesh().create("mesh1");

    model.component("comp1").geom("geom1").create("wp1", "WorkPlane");
    model.component("comp1").geom("geom1").feature("wp1").set("unite", true);
    model.component("comp1").geom("geom1").feature("wp1").geom().create("r1", "Rectangle");
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("r1")
         .set("pos", new String[]{"-a_j/2*Sfactor", "-Wbeam/2*Sfactor"});
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("r1")
         .set("size", new String[]{"a_j*Sfactor", "Wbeam*Sfactor"});
    model.component("comp1").geom("geom1").feature("wp1").geom().create("e1", "Ellipse");
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("e1")
         .set("semiaxes", new String[]{"Hx_j/2*Sfactor", "Hy_j/2*Sfactor"});
    model.component("comp1").geom("geom1").feature("wp1").geom().create("dif1", "Difference");
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("dif1").selection("input").set("r1");
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("dif1").selection("input2").set("e1");
    model.component("comp1").geom("geom1").feature("wp1").geom().create("pard1", "PartitionDomains");
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("pard1").set("partitionwith", "lines");
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("pard1").selection("domain")
         .set("dif1(1)", 1);
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("pard1").selection("vertexline")
         .set("dif1(1)", 3, 6);
    model.component("comp1").geom("geom1").feature("wp1").geom().create("del1", "Delete");
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("del1").selection("input").init(2);
    model.component("comp1").geom("geom1").feature("wp1").geom().feature("del1").selection("input")
         .set("pard1(1)", 1);
    model.component("comp1").geom("geom1").create("ext1", "Extrude");
    model.component("comp1").geom("geom1").feature("ext1").setIndex("distance", "tbeam/2", 0);
    model.component("comp1").geom("geom1").feature("ext1").selection("input").set("wp1");
    model.component("comp1").geom("geom1").create("blk1", "Block");
    model.component("comp1").geom("geom1").feature("blk1").label("AirBox");
    model.component("comp1").geom("geom1").feature("blk1").set("pos", new String[]{"-a_j/2*Sfactor", "0", "0"});
    model.component("comp1").geom("geom1").feature("blk1")
         .set("size", new String[]{"a_j*Sfactor", "Wbeam/2*Sfactor+Tair", "Tair"});
    model.component("comp1").geom("geom1").run("fin");
    model.component("comp1").geom("geom1").create("pard2", "PartitionDomains");
    model.component("comp1").geom("geom1").feature("pard2").set("partitionwith", "extendedfaces");
    model.component("comp1").geom("geom1").feature("pard2").selection("domain").set("fin(1)", 2);
    model.component("comp1").geom("geom1").feature("pard2").selection("extendedface").set("fin(1)", 6);
    model.component("comp1").geom("geom1").run();

    model.component("comp1").selection().create("sel1", "Explicit");
    model.component("comp1").selection("sel1").set(1, 2, 3, 4);
    model.component("comp1").selection().create("sel2", "Explicit");
    model.component("comp1").selection("sel2").set(1);
    model.component("comp1").selection().create("adj1", "Adjacent");
    model.component("comp1").selection().create("adj2", "Adjacent");
    model.component("comp1").selection().create("box1", "Box");
    model.component("comp1").selection("box1").set("entitydim", 2);
    model.component("comp1").selection().create("box2", "Box");
    model.component("comp1").selection("box2").set("entitydim", 2);
    model.component("comp1").selection().create("box4", "Box");
    model.component("comp1").selection("box4").set("entitydim", 2);
    model.component("comp1").selection().create("box3", "Box");
    model.component("comp1").selection("box3").set("entitydim", 2);
    model.component("comp1").selection().create("dif1", "Difference");
    model.component("comp1").selection("dif1").set("entitydim", 2);
    model.component("comp1").selection().create("dif2", "Difference");
    model.component("comp1").selection().create("int1", "Intersection");
    model.component("comp1").selection().create("sel4", "Explicit");
    model.component("comp1").selection("sel4").geom("geom1", 3, 1, new String[]{"exterior", "interior"});
    model.component("comp1").selection("sel4").set(1, 4);
    model.component("comp1").selection().create("uni1", "Union");
    model.component("comp1").selection("uni1").set("entitydim", 2);
    model.component("comp1").selection().create("uni2", "Union");
    model.component("comp1").selection("uni2").set("entitydim", 2);
    model.component("comp1").selection("sel1").label("Optical domain");
    model.component("comp1").selection("sel2").label("Mechanical domain");
    model.component("comp1").selection("adj1").label("External boundaries");
    model.component("comp1").selection("adj1").set("input", new String[]{"sel1", "sel2"});
    model.component("comp1").selection("adj2").label("Mechanical boundaries");
    model.component("comp1").selection("adj2").set("input", new String[]{"sel2"});
    model.component("comp1").selection("box1").label("xy-sym plane");
    model.component("comp1").selection("box1").set("inputent", "selections");
    model.component("comp1").selection("box1").set("input", new String[]{"adj1"});
    model.component("comp1").selection("box1").set("zmin", "-epsulon");
    model.component("comp1").selection("box1").set("zmax", "epsulon");
    model.component("comp1").selection("box1").set("condition", "allvertices");
    model.component("comp1").selection("box2").label("yz-sym plane 1");
    model.component("comp1").selection("box2").set("inputent", "selections");
    model.component("comp1").selection("box2").set("input", new String[]{"adj1"});
    model.component("comp1").selection("box2").set("xmin", "-epsulon+a_j/2*Sfactor");
    model.component("comp1").selection("box2").set("xmax", "epsulon+a_j/2*Sfactor");
    model.component("comp1").selection("box2").set("condition", "allvertices");
    model.component("comp1").selection("box4").label("yz-sym plane 2");
    model.component("comp1").selection("box4").set("inputent", "selections");
    model.component("comp1").selection("box4").set("input", new String[]{"adj1"});
    model.component("comp1").selection("box4").set("xmin", "-epsulon-a_j/2*Sfactor");
    model.component("comp1").selection("box4").set("xmax", "epsulon-a_j/2*Sfactor");
    model.component("comp1").selection("box4").set("condition", "allvertices");
    model.component("comp1").selection("box3").label("zx-sym plane");
    model.component("comp1").selection("box3").set("inputent", "selections");
    model.component("comp1").selection("box3").set("input", new String[]{"adj1"});
    model.component("comp1").selection("box3").set("ymin", "-epsulon");
    model.component("comp1").selection("box3").set("ymax", "epsulon");
    model.component("comp1").selection("box3").set("condition", "allvertices");
    model.component("comp1").selection("dif1").label("MB boundaries");
    model.component("comp1").selection("dif1").set("add", new String[]{"adj2"});
    model.component("comp1").selection("dif1").set("subtract", new String[]{"box1", "box2", "box3", "box4"});
    model.component("comp1").selection("dif2").label("Air Domain");
    model.component("comp1").selection("dif2").set("add", new String[]{"sel1"});
    model.component("comp1").selection("dif2").set("subtract", new String[]{"sel2"});
    model.component("comp1").selection("int1").label("PE Domain");
    model.component("comp1").selection("int1").set("input", new String[]{"sel1", "sel2"});
    model.component("comp1").selection("uni1").label("periodic boundaries");
    model.component("comp1").selection("uni1").set("input", new String[]{"box2", "box4"});
    model.component("comp1").selection("uni2").label("Symmetry boundaries");
    model.component("comp1").selection("uni2").set("input", new String[]{"box1", "box3"});

    model.component("comp1").variable().create("var1");
    model.component("comp1").variable("var1")
         .set("omega0", "withsol(sol_opt_p,2*pi*emw.freq,setind(lambda,i_opt_p))", "Pump frequency");
    model.component("comp1").variable().create("var2");
    model.component("comp1").variable("var2")
         .set("Ep1", "withsol(sol_opt_p,emw.Ex,setind(lambda,i_opt_p))", "Electric field (p) - comp. 1");
    model.component("comp1").variable("var2")
         .set("Ep2", "withsol(sol_opt_p,emw.Ey,setind(lambda,i_opt_p))", "Electric field (p) - comp. 2");
    model.component("comp1").variable("var2")
         .set("Ep3", "withsol(sol_opt_p,emw.Ez,setind(lambda,i_opt_p))", "Electric field (p) - comp. 3");
    model.component("comp1").variable("var2")
         .set("Es1", "withsol(sol_opt_s,emw.Ex,setind(lambda,i_opt_s))", "Electric field (s) - comp. 1");
    model.component("comp1").variable("var2")
         .set("Es2", "withsol(sol_opt_s,emw.Ey,setind(lambda,i_opt_s))", "Electric field (s) - comp. 2");
    model.component("comp1").variable("var2")
         .set("Es3", "withsol(sol_opt_s,emw.Ez,setind(lambda,i_opt_s))", "Electric field (s) - comp. 3");
    model.component("comp1").variable("var2")
         .set("Dp1", "withsol(sol_opt_p,emw.Dx,setind(lambda,i_opt_p))", "Displacement field (p) - comp. 1");
    model.component("comp1").variable("var2")
         .set("Dp2", "withsol(sol_opt_p,emw.Dy,setind(lambda,i_opt_p))", "Displacement field (p) - comp. 2");
    model.component("comp1").variable("var2")
         .set("Dp3", "withsol(sol_opt_p,emw.Dz,setind(lambda,i_opt_p))", "Displacement field (p) - comp. 3");
    model.component("comp1").variable("var2")
         .set("Ds1", "withsol(sol_opt_s,emw.Dx,setind(lambda,i_opt_s))", "Displacement field (s) - comp. 1");
    model.component("comp1").variable("var2")
         .set("Ds2", "withsol(sol_opt_s,emw.Dy,setind(lambda,i_opt_s))", "Displacement field (s) - comp. 2");
    model.component("comp1").variable("var2")
         .set("Ds3", "withsol(sol_opt_s,emw.Dz,setind(lambda,i_opt_s))", "Displacement field (s) - comp. 3");
    model.component("comp1").variable("var2")
         .set("Hp1", "withsol(sol_opt_p,emw.Hx,setind(lambda,i_opt_p))", "Magnetic field (p) - comp. 1");
    model.component("comp1").variable("var2")
         .set("Hp2", "withsol(sol_opt_p,emw.Hy,setind(lambda,i_opt_p))", "Magnetic field (p) - comp. 2");
    model.component("comp1").variable("var2")
         .set("Hp3", "withsol(sol_opt_p,emw.Hz,setind(lambda,i_opt_p))", "Magnetic field (p) - comp. 3");
    model.component("comp1").variable("var2")
         .set("Hs1", "withsol(sol_opt_s,emw.Hx,setind(lambda,i_opt_s))", "Magnetic field (s) - comp. 1");
    model.component("comp1").variable("var2")
         .set("Hs2", "withsol(sol_opt_s,emw.Hy,setind(lambda,i_opt_s))", "Magnetic field (s) - comp. 2");
    model.component("comp1").variable("var2")
         .set("Hs3", "withsol(sol_opt_s,emw.Hz,setind(lambda,i_opt_s))", "Magnetic field (s) - comp. 3");
    model.component("comp1").variable("var2")
         .set("int_norm_energy_s", "epsilon0_const*material.def.epsilonr_iso* (abs(Es1)^2+abs(Es2)^2+abs(Es3)^2)", "Electric energy normalization integrand (p)");
    model.component("comp1").variable("var2")
         .set("int_norm_energy_p", "epsilon0_const*material.def.epsilonr_iso* (abs(Ep1)^2+abs(Ep2)^2+abs(Ep3)^2)", "Electric energy normalization integrand (s)");
    model.component("comp1").variable("var2")
         .set("norm_p", "intop_opt(int_norm_energy_p)", "Normalization integral (p)");
    model.component("comp1").variable("var2")
         .set("norm_s", "intop_opt(int_norm_energy_s)", "Normalization integral (s)");
    model.component("comp1").variable("var2")
         .set("Sz_p", "real((conj(Ep1)*Hp2 - conj(Ep2)*Hp1))", "time-average Poynting vector (p) - z-component");
    model.component("comp1").variable("var2")
         .set("Sz_s", "real((conj(Es1)*Hs2 - conj(Es2)*Hs1))", "time-average Poynting vector (s) - z-component");
    model.component("comp1").variable("var2").set("we_s", "2*int_norm_energy_s", "Electric energy density (p)");
    model.component("comp1").variable("var2").set("we_p", "2*int_norm_energy_p", "Electric energy density (s)");
    model.component("comp1").variable("var2").set("Popt_p", "2*intop_opt(Sz_p)", "Optical power integrated  (p)");
    model.component("comp1").variable("var2").set("Popt_s", "2*intop_opt(Sz_s)", "Optical power integrated  (s)");
    model.component("comp1").variable("var2").set("We_p", "intop_opt(we_p)", "Electrical energy  (p)");
    model.component("comp1").variable("var2").set("We_s", "intop_opt(we_s)", "Electrical energy  (s)");
    model.component("comp1").variable("var2").set("vg_p", "Popt_p/(We_p)", "Group velocity (p)");
    model.component("comp1").variable("var2").set("vg_s", "Popt_s/(We_s)", "Group velocity (s)");
    model.component("comp1").variable("var2").set("Ep1_t", "withsol(sol_opt_p,emw.tEx,setind(lambda,i_opt_p))");
    model.component("comp1").variable("var2").set("Ep2_t", "withsol(sol_opt_p,emw.tEy,setind(lambda,i_opt_p))");
    model.component("comp1").variable("var2").set("Ep3_t", "withsol(sol_opt_p,emw.tEz,setind(lambda,i_opt_p))");
    model.component("comp1").variable("var2").set("Es1_t", "withsol(sol_opt_s,emw.tEx,setind(lambda,i_opt_p))");
    model.component("comp1").variable("var2").set("Es2_t", "withsol(sol_opt_s,emw.tEy,setind(lambda,i_opt_p))");
    model.component("comp1").variable("var2").set("Es3_t", "withsol(sol_opt_s,emw.tEz,setind(lambda,i_opt_p))");
    model.component("comp1").variable().create("var3");
    model.component("comp1").variable("var3")
         .set("meff", "(intop_mech(rhoeff)/dispmax^2)*mass_factor", "effective mass per unit length");
    model.component("comp1").variable("var3")
         .set("keff", "meff*solid.omega^2", "effective stiffness per unit length");
    model.component("comp1").variable("var3")
         .set("rhoeff", "material.def.rho*(abs(u)^2+abs(v)^2+abs(w)^2)", "material.def.rho*withsol('sol2',(abs(u)^2+abs(v)^2+abs(w)^2)/maxop1(abs(u)^2+abs(v)^2+abs(w)^2),setind(lambda,i_mech))");
    model.component("comp1").variable("var3").set("dispmax", "maxop_mech(disptot)", "max. displaceent");
    model.component("comp1").variable("var3").set("disptot", "sqrt(disptot2)", "total displacement");
    model.component("comp1").variable("var3")
         .set("disptot2", "abs(u)^2+abs(v)^2+abs(w)^2", "total displacement square");
    model.component("comp1").variable("var3")
         .set("xzpf", "sqrt(hbar_const/(2*meff*solid.omega))", "zero-point fluctuation");
    model.component("comp1").variable().create("var4");
    model.component("comp1").variable("var4")
         .set("Dn2", "conj(Ds1*nx + Ds2*ny+ Ds3*nz) * (Dp1*nx + Dp2*ny+ Dp3*nz)", "relative permeability difference");
    model.component("comp1").variable("var4")
         .set("Et2", "conj(Es1_t)*Ep1_t + conj(Es2_t)*Ep2_t + conj(Es3_t)*Ep3_t", "relative inverse permeability difference");
    model.component("comp1").variable("var4")
         .set("deps", "down(material.def.epsilonr_iso)-up(material.def.epsilonr_iso)", "conj(Dn_s)*Dn_p (normal D)");
    model.component("comp1").variable("var4")
         .set("deps_inv", "down(1/material.def.epsilonr_iso)-up(1/material.def.epsilonr_iso)", "conj(Et_s)*Et_p (tangential E)");
    model.component("comp1").variable("var4").set("MB_int_nor", "-1/epsilon0_const*deps_inv*Dn2");
    model.component("comp1").variable("var4")
         .set("MB_int_tan", "epsilon0_const*deps*Et2", "Optomechanical coupling rate nor density (MB) [Hz^-1 m^-3]");
    model.component("comp1").variable("var4").set("MB_int", "(MB_int_tan+MB_int_nor)");
    model.component("comp1").variable("var4")
         .set("gMB_density", "-0.5*omega0*MB_int/sqrt(norm_p*norm_s)", "MB integrand");
    model.component("comp1").variable("var4")
         .set("gMB_tan_density", "-0.5*omega0*MB_int_tan/sqrt(norm_p*norm_s)", "MB integrand - normal D contribution");
    model.component("comp1").variable("var4")
         .set("gMB_nor_density", "-0.5*omega0*MB_int_nor/sqrt(norm_p*norm_s)", "MB integrand - tangential E contribution");
    model.component("comp1").variable().create("var5");
    model.component("comp1").variable("var5")
         .set("unorm", "(u*nx+v*ny+w*nz)/dispmax", "normalized surface normal displacement");
    model.component("comp1").variable().create("var6");
    model.component("comp1").variable("var6")
         .set("gMB", "intop_mb(gMB_density*conj(unorm))", "Optomechanical frequency pull rate (MB)");
    model.component("comp1").variable("var6")
         .set("g0MB", "gMB*xzpf", "Optomechanical coupling rate, tangential(MB) [s^-1]");
    model.component("comp1").variable("var6")
         .set("gMB_tan", "intop_mb(gMB_tan_density*conj(unorm))*xzpf", "Optomechanical coupling rate, tangential(MB) [s^-1]");
    model.component("comp1").variable("var6")
         .set("gMB_nor", "intop_mb(gMB_nor_density*conj(unorm))*xzpf", "Optomechanical coupling rate, nor (MB) [s^-1]");
    model.component("comp1").variable().create("var7");
    model.component("comp1").variable("var7")
         .set("S1", "solid.eXX/dispmax", "Strain per unit length tensor 1, Voigt notation");
    model.component("comp1").variable("var7")
         .set("S2", "solid.eYY/dispmax", "Strain per unit length tensor 2, Voigt notation");
    model.component("comp1").variable("var7")
         .set("S3", "solid.eZZ/dispmax", "Strain per unit length tensor 3, Voigt notation");
    model.component("comp1").variable("var7")
         .set("S4", "solid.eYZ/dispmax", "Strain per unit length tensor 4, Voigt notation");
    model.component("comp1").variable("var7")
         .set("S5", "solid.eXZ/dispmax", "Strain per unit length tensor 5, Voigt notation");
    model.component("comp1").variable("var7")
         .set("S6", "solid.eXY/dispmax", "Strain per unit length tensor 6, Voigt notation");
    model.component("comp1").variable("var7")
         .set("u1norm", "u/dispmax", "normalized  displacement component, x direction (ux)");
    model.component("comp1").variable("var7")
         .set("u2norm", "v/dispmax", "normalized  displacement component, y direction (uy)");
    model.component("comp1").variable("var7")
         .set("u3norm", "w/dispmax", "normalized  displacement component, z direction (uz)");
    model.component("comp1").variable().create("var8");
    model.component("comp1").variable("var8")
         .set("depsXX", "-epsilon0_const * material.def.epsilonr_iso^(2) * (material.def.p11 * S1 + material.def.p12 * S2 + material.def.p12 * S3)", "Photo-elastic perturbation, XX");
    model.component("comp1").variable("var8")
         .set("depsYY", "-epsilon0_const * material.def.epsilonr_iso^(2) * (material.def.p12 * S1 + material.def.p11 * S2 + material.def.p12 * S3)", "Photo-elastic perturbation, YY");
    model.component("comp1").variable("var8")
         .set("depsZZ", "-epsilon0_const * material.def.epsilonr_iso^(2) * (material.def.p12 * S1 + material.def.p12 * S2 + material.def.p11 * S3)", "Photo-elastic perturbation, ZZ");
    model.component("comp1").variable("var8")
         .set("depsXY", "-epsilon0_const * material.def.epsilonr_iso^(2) * (2*material.def.p44 * S6)", "Photo-elastic perturbation, XY");
    model.component("comp1").variable("var8")
         .set("depsXZ", "-epsilon0_const * material.def.epsilonr_iso^(2) * (2*material.def.p44 * S5)", "Photo-elastic perturbation, XZ");
    model.component("comp1").variable("var8")
         .set("depsYZ", "-epsilon0_const * material.def.epsilonr_iso^(2) * (2*material.def.p44 * S4)", "Photo-elastic perturbation, YZ");
    model.component("comp1").variable("var8")
         .set("deps_intXX", "conj(depsXX)*conj(Es1)*Ep1", "Photo-elastic perturbation integrand, XX");
    model.component("comp1").variable("var8")
         .set("deps_intYY", "conj(depsYY)*conj(Es2)*Ep2", "Photo-elastic perturbation integrand, YY");
    model.component("comp1").variable("var8")
         .set("deps_intZZ", "conj(depsZZ)*conj(Es3)*Ep3", "Photo-elastic perturbation integrand, ZZ");
    model.component("comp1").variable("var8")
         .set("deps_intYZ", "conj(depsYZ)*(Ep2*conj(Es3)+Ep3*conj(Es2))", "Photo-elastic perturbation integrand, YZ");
    model.component("comp1").variable("var8")
         .set("deps_intXZ", "conj(depsXZ)*(Ep1*conj(Es3)+Ep3*conj(Es1))", "Photo-elastic perturbation integrand, XZ");
    model.component("comp1").variable("var8")
         .set("deps_intXY", "conj(depsXY)*(Ep2*conj(Es1)+Ep1*conj(Es2))", "Photo-elastic perturbation integrand, ZZ");
    model.component("comp1").variable("var8")
         .set("deps_int", "deps_intXX+deps_intYY+deps_intZZ+deps_intYZ+deps_intXZ+deps_intXY", "Photo-elastic perturbation integrand, total");
    model.component("comp1").variable("var8")
         .set("gPE_prefactor", "-0.5*omega0/sqrt(norm_p*norm_s)*xzpf", "Auxiliary variable - PE coupling");
    model.component("comp1").variable("var8")
         .set("gPE_density", "gPE_prefactor*deps_int", "PE frequency shift (dw/dx)per unit area");
    model.component("comp1").variable("var8")
         .set("g0PE", "intop_pe(gPE_density)", "Optomechanical coupling rate (PE)");
    model.component("comp1").variable("var8")
         .set("gPE_RR", "gPE_prefactor*intop_pe(deps_intRR)", "RR-Optomechanical coupling rate (PE)");
    model.component("comp1").variable("var8")
         .set("gPE_PHIPHI", "gPE_prefactor*intop_pe(deps_intPHIPHI)", "PHIPHI-Optomechanical coupling rate (PE)");
    model.component("comp1").variable("var8")
         .set("gPE_ZZ", "gPE_prefactor*intop_pe(deps_intZZ)", "ZZ-Optomechanical coupling rate (PE)");
    model.component("comp1").variable("var8")
         .set("gPE_RPHI", "gPE_prefactor*intop_pe(deps_intRPHI)", "RPHI-Optomechanical coupling rate (PE)");
    model.component("comp1").variable("var8")
         .set("gPE_RZ", "gPE_prefactor*intop_pe(deps_intRZ)", "RZ-Optomechanical coupling rate (PE)");
    model.component("comp1").variable("var8")
         .set("gPE_PHIZ", "gPE_prefactor*intop_pe(deps_intPHIZ)", "PHIZ-Optomechanical coupling rate (PE)");
    model.component("comp1").variable().create("var9");
    model.component("comp1").variable("var9").set("g0Total", "abs(g0MB+g0PE)", "Total g0[rad/s]");

    model.component("comp1").view("view1").hideEntities().create("hide1");
    model.component("comp1").view("view1").hideEntities("hide1").set(1);
    model.view().create("view3", 3);
    model.view().create("view4", 3);
    model.view().create("view5", 3);
    model.view().create("view6", 3);

    model.component("comp1").material().create("mat1", "Common");
    model.component("comp1").material().create("mat2", "Common");
    model.component("comp1").material("mat1").selection().set(1);
    model.component("comp1").material("mat1").propertyGroup().create("Enu", "Young's modulus and Poisson's ratio");
    model.component("comp1").material("mat1").propertyGroup().create("RefractiveIndex", "Refractive index");
    model.component("comp1").material("mat2").selection().set(2, 3, 4);
    model.component("comp1").material("mat2").propertyGroup("def").func().create("eta", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("Cp", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("rho", "Analytic");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("k", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("cs", "Analytic");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("an1", "Analytic");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("an2", "Analytic");
    model.component("comp1").material("mat2").propertyGroup().create("RefractiveIndex", "Refractive index");
    model.component("comp1").material("mat2").propertyGroup().create("NonlinearModel", "Nonlinear model");

    model.component("comp1").cpl().create("intop_mech", "Integration");
    model.component("comp1").cpl().create("intop_opt", "Integration");
    model.component("comp1").cpl().create("intop_pe", "Integration");
    model.component("comp1").cpl().create("intop_mb", "Integration");
    model.component("comp1").cpl().create("maxop_opt", "Maximum");
    model.component("comp1").cpl().create("maxop_mech", "Maximum");
    model.component("comp1").cpl("intop_mech").selection().named("sel2");
    model.component("comp1").cpl("intop_opt").selection().named("sel1");
    model.component("comp1").cpl("intop_pe").selection().named("int1");
    model.component("comp1").cpl("intop_mb").selection().named("dif1");
    model.component("comp1").cpl("maxop_opt").selection().named("sel1");
    model.component("comp1").cpl("maxop_mech").selection().named("sel2");

    model.component("comp1").physics().create("solid", "SolidMechanics", "geom1");
    model.component("comp1").physics("solid").selection().named("sel2");
    model.component("comp1").physics("solid").create("pc1", "PeriodicCondition", 2);
    model.component("comp1").physics("solid").feature("pc1").selection().named("uni1");
    model.component("comp1").physics("solid").create("sym1", "SymmetrySolid", 2);
    model.component("comp1").physics("solid").feature("sym1").selection().named("uni2");
    model.component("comp1").physics("solid").create("as1", "Antisymmetry", 2);
    model.component("comp1").physics("solid").feature("as1").selection().named("box3");
    model.component("comp1").physics().create("emw", "ElectromagneticWaves", "geom1");
    model.component("comp1").physics("emw").selection().named("sel1");
    model.component("comp1").physics("emw").create("pc1", "PeriodicCondition", 2);
    model.component("comp1").physics("emw").feature("pc1").selection().named("uni1");
    model.component("comp1").physics("emw").create("pmc1", "PerfectMagneticConductor", 2);
    model.component("comp1").physics("emw").feature("pmc1").selection().named("box1");
    model.component("comp1").physics("emw").create("sctr1", "Scattering", 2);
    model.component("comp1").physics("emw").feature("sctr1").selection().set(7, 12, 13);

    model.component("comp1").mesh("mesh1").create("size2", "Size");
    model.component("comp1").mesh("mesh1").create("size1", "Size");
    model.component("comp1").mesh("mesh1").create("edg1", "Edge");
    model.component("comp1").mesh("mesh1").create("ftri1", "FreeTri");
    model.component("comp1").mesh("mesh1").create("cpf1", "CopyFace");
    model.component("comp1").mesh("mesh1").create("ftet1", "FreeTet");
    model.component("comp1").mesh("mesh1").feature("size2").selection().geom("geom1", 3);
    model.component("comp1").mesh("mesh1").feature("size2").selection().set(2, 3);
    model.component("comp1").mesh("mesh1").feature("size1").selection().named("sel4");
    model.component("comp1").mesh("mesh1").feature("edg1").selection()
         .set(1, 2, 3, 5, 6, 9, 11, 13, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 33, 35);
    model.component("comp1").mesh("mesh1").feature("ftri1").selection().named("box4");
    model.component("comp1").mesh("mesh1").feature("ftet1").selection().geom("geom1", 3);
    model.component("comp1").mesh("mesh1").feature("ftet1").selection().all();

    model.component("comp1").variable("var1").label("basic - global");
    model.component("comp1").variable("var2").label("basic - optical");
    model.component("comp1").variable("var3").label("basic - mechanichal");
    model.component("comp1").variable("var4").label("MB - optical");
    model.component("comp1").variable("var5").label("MB - mechanichal");
    model.component("comp1").variable("var6").label("MB - mixed");
    model.component("comp1").variable("var7").label("PE - mechanical");
    model.component("comp1").variable("var8").label("PE - mixed");
    model.component("comp1").variable("var9").label("Total - mixed");

    model.component("comp1").view("view2").axis().set("xmin", -8.828143336359062E-7);
    model.component("comp1").view("view2").axis().set("xmax", 9.662227284934488E-7);
    model.component("comp1").view("view2").axis().set("ymin", -2.0159518498985562E-7);
    model.component("comp1").view("view2").axis().set("ymax", 7.250341695907991E-7);
    model.view("view4").set("scenelight", false);
    model.view("view5").set("scenelight", false);
    model.view("view6").set("showgrid", false);
    model.view("view6").set("showaxisorientation", false);
    model.view("view6").set("scenelight", false);

    model.component("comp1").material("mat1").label("Diamond (100)");
    model.component("comp1").material("mat1").set("family", "custom");
    model.component("comp1").material("mat1").set("specular", "custom");
    model.component("comp1").material("mat1").set("customspecular", new int[]{0, 0, 0});
    model.component("comp1").material("mat1").set("diffuse", "custom");
    model.component("comp1").material("mat1").set("customdiffuse", new int[]{0, 0, 0});
    model.component("comp1").material("mat1").set("ambient", "custom");
    model.component("comp1").material("mat1").set("customambient", new int[]{0, 0, 0});
    model.component("comp1").material("mat1").set("noise", true);
    model.component("comp1").material("mat1").set("noisefreq", 1);

    return model;
  }

  public static Model run2(Model model) {
    model.component("comp1").material("mat1").set("lighting", "phong");
    model.component("comp1").material("mat1").set("shininess", 64);
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"0.8e-6[1/K]", "0", "0", "0", "0.8e-6[1/K]", "0", "0", "0", "0.8e-6[1/K]"});
    model.component("comp1").material("mat1").propertyGroup("def").descr("thermalexpansioncoefficient_symmetry", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("heatcapacity", "520[J/(kg*K)]");
    model.component("comp1").material("mat1").propertyGroup("def").descr("heatcapacity_symmetry", "");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("relpermittivity", new String[]{"5.1", "0", "0", "0", "5.1", "0", "0", "0", "5.1"});
    model.component("comp1").material("mat1").propertyGroup("def").descr("relpermittivity_symmetry", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("density", "3515[kg/m^3]");
    model.component("comp1").material("mat1").propertyGroup("def").descr("density_symmetry", "");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("thermalconductivity", new String[]{"990[W/(m*K)]", "0", "0", "0", "990[W/(m*K)]", "0", "0", "0", "990[W/(m*K)]"});
    model.component("comp1").material("mat1").propertyGroup("def").descr("thermalconductivity_symmetry", "");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat1").propertyGroup("def").set("relpermeability_symmetry", "0");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("electricconductivity", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0"});
    model.component("comp1").material("mat1").propertyGroup("def").set("electricconductivity_symmetry", "0");
    model.component("comp1").material("mat1").propertyGroup("def").set("p11", "-0.25");
    model.component("comp1").material("mat1").propertyGroup("def").descr("p11", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("p12", "0.043");
    model.component("comp1").material("mat1").propertyGroup("def").descr("p12", "");
    model.component("comp1").material("mat1").propertyGroup("def").set("p44", "-0.172");
    model.component("comp1").material("mat1").propertyGroup("def").descr("p44", "");
    model.component("comp1").material("mat1").propertyGroup("Enu")
         .set("youngsmodulus", "(C11-C12)*(C11+2*C12)/(C11+C12)");
    model.component("comp1").material("mat1").propertyGroup("Enu").descr("youngsmodulus_symmetry", "");
    model.component("comp1").material("mat1").propertyGroup("Enu").set("poissonsratio", "C12/(C11+C12)");
    model.component("comp1").material("mat1").propertyGroup("Enu").descr("poissonsratio_symmetry", "");
    model.component("comp1").material("mat1").propertyGroup("RefractiveIndex").set("n", "");
    model.component("comp1").material("mat1").propertyGroup("RefractiveIndex").set("ki", "");
    model.component("comp1").material("mat1").propertyGroup("RefractiveIndex")
         .set("n", new String[]{"2.417", "0", "0", "0", "2.417", "0", "0", "0", "2.417"});
    model.component("comp1").material("mat1").propertyGroup("RefractiveIndex")
         .set("ki", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0"});
    model.component("comp1").material("mat1").propertyGroup("RefractiveIndex").set("n_symmetry", "0");
    model.component("comp1").material("mat1").propertyGroup("RefractiveIndex").set("ki_symmetry", "0");
    model.component("comp1").material("mat2").label("Air");
    model.component("comp1").material("mat2").set("family", "air");
    model.component("comp1").material("mat2").propertyGroup("def").func("eta").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("eta")
         .set("pieces", new String[][]{{"200.0", "1600.0", "-8.38278E-7+8.35717342E-8*T^1-7.69429583E-11*T^2+4.6437266E-14*T^3-1.06585607E-17*T^4"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("eta").set("argunit", "K");
    model.component("comp1").material("mat2").propertyGroup("def").func("eta").set("fununit", "Pa*s");
    model.component("comp1").material("mat2").propertyGroup("def").func("Cp").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("Cp")
         .set("pieces", new String[][]{{"200.0", "1600.0", "1047.63657-0.372589265*T^1+9.45304214E-4*T^2-6.02409443E-7*T^3+1.2858961E-10*T^4"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("Cp").set("argunit", "K");
    model.component("comp1").material("mat2").propertyGroup("def").func("Cp").set("fununit", "J/(kg*K)");
    model.component("comp1").material("mat2").propertyGroup("def").func("rho")
         .set("expr", "pA*0.02897/R_const[K*mol/J]/T");
    model.component("comp1").material("mat2").propertyGroup("def").func("rho").set("args", new String[]{"pA", "T"});
    model.component("comp1").material("mat2").propertyGroup("def").func("rho").set("dermethod", "manual");
    model.component("comp1").material("mat2").propertyGroup("def").func("rho")
         .set("argders", new String[][]{{"pA", "d(pA*0.02897/R_const/T,pA)"}, {"T", "d(pA*0.02897/R_const/T,T)"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("rho").set("argunit", "Pa,K");
    model.component("comp1").material("mat2").propertyGroup("def").func("rho").set("fununit", "kg/m^3");
    model.component("comp1").material("mat2").propertyGroup("def").func("rho")
         .set("plotargs", new String[][]{{"pA", "0", "1"}, {"T", "0", "1"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("k").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("k")
         .set("pieces", new String[][]{{"200.0", "1600.0", "-0.00227583562+1.15480022E-4*T^1-7.90252856E-8*T^2+4.11702505E-11*T^3-7.43864331E-15*T^4"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("k").set("argunit", "K");
    model.component("comp1").material("mat2").propertyGroup("def").func("k").set("fununit", "W/(m*K)");
    model.component("comp1").material("mat2").propertyGroup("def").func("cs")
         .set("expr", "sqrt(1.4*R_const[K*mol/J]/0.02897*T)");
    model.component("comp1").material("mat2").propertyGroup("def").func("cs").set("args", new String[]{"T"});
    model.component("comp1").material("mat2").propertyGroup("def").func("cs").set("dermethod", "manual");
    model.component("comp1").material("mat2").propertyGroup("def").func("cs").set("argunit", "K");
    model.component("comp1").material("mat2").propertyGroup("def").func("cs").set("fununit", "m/s");
    model.component("comp1").material("mat2").propertyGroup("def").func("cs")
         .set("plotargs", new String[][]{{"T", "273.15", "373.15"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("an1").set("funcname", "alpha_p");
    model.component("comp1").material("mat2").propertyGroup("def").func("an1")
         .set("expr", "-1/rho(pA,T)*d(rho(pA,T),T)");
    model.component("comp1").material("mat2").propertyGroup("def").func("an1").set("args", new String[]{"pA", "T"});
    model.component("comp1").material("mat2").propertyGroup("def").func("an1").set("argunit", "Pa,K");
    model.component("comp1").material("mat2").propertyGroup("def").func("an1").set("fununit", "1/K");
    model.component("comp1").material("mat2").propertyGroup("def").func("an1")
         .set("plotargs", new String[][]{{"pA", "101325", "101325"}, {"T", "273.15", "373.15"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("an2").set("funcname", "muB");
    model.component("comp1").material("mat2").propertyGroup("def").func("an2").set("expr", "0.6*eta(T)");
    model.component("comp1").material("mat2").propertyGroup("def").func("an2").set("args", new String[]{"T"});
    model.component("comp1").material("mat2").propertyGroup("def").func("an2").set("argunit", "K");
    model.component("comp1").material("mat2").propertyGroup("def").func("an2").set("fununit", "Pa*s");
    model.component("comp1").material("mat2").propertyGroup("def").func("an2")
         .set("plotargs", new String[][]{{"T", "200", "1600"}});
    model.component("comp1").material("mat2").propertyGroup("def").set("thermalexpansioncoefficient", "");
    model.component("comp1").material("mat2").propertyGroup("def").set("molarmass", "");
    model.component("comp1").material("mat2").propertyGroup("def").set("bulkviscosity", "");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"alpha_p(pA,T)", "0", "0", "0", "alpha_p(pA,T)", "0", "0", "0", "alpha_p(pA,T)"});
    model.component("comp1").material("mat2").propertyGroup("def").set("molarmass", "0.02897[kg/mol]");
    model.component("comp1").material("mat2").propertyGroup("def").set("bulkviscosity", "muB(T)");
    model.component("comp1").material("mat2").propertyGroup("def").descr("thermalexpansioncoefficient_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def").descr("molarmass_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def").descr("bulkviscosity_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat2").propertyGroup("def").descr("relpermeability_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat2").propertyGroup("def").descr("relpermittivity_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def").set("dynamicviscosity", "eta(T)");
    model.component("comp1").material("mat2").propertyGroup("def").descr("dynamicviscosity_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def").set("ratioofspecificheat", "1.4");
    model.component("comp1").material("mat2").propertyGroup("def").descr("ratioofspecificheat_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("electricconductivity", new String[]{"0[S/m]", "0", "0", "0", "0[S/m]", "0", "0", "0", "0[S/m]"});
    model.component("comp1").material("mat2").propertyGroup("def").descr("electricconductivity_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def").set("heatcapacity", "Cp(T)");
    model.component("comp1").material("mat2").propertyGroup("def").descr("heatcapacity_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def").set("density", "rho(pA,T)");
    model.component("comp1").material("mat2").propertyGroup("def").descr("density_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalconductivity", new String[]{"k(T)", "0", "0", "0", "k(T)", "0", "0", "0", "k(T)"});
    model.component("comp1").material("mat2").propertyGroup("def").descr("thermalconductivity_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def").set("soundspeed", "cs(T)");
    model.component("comp1").material("mat2").propertyGroup("def").descr("soundspeed_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("def").addInput("temperature");
    model.component("comp1").material("mat2").propertyGroup("def").addInput("pressure");
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex").set("n", "");
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex").set("ki", "");
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex").set("n", "");
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex").set("ki", "");
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex").set("n", "");
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex").set("ki", "");
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex")
         .set("n", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex")
         .set("ki", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0"});
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex").descr("n_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("RefractiveIndex").descr("ki_symmetry", "");
    model.component("comp1").material("mat2").propertyGroup("NonlinearModel").set("BA", "(def.gamma+1)/2");
    model.component("comp1").material("mat2").propertyGroup("NonlinearModel").descr("BA_symmetry", "");

    model.component("comp1").cpl("intop_mech").label("volume integral - mechanical domain");
    model.component("comp1").cpl("intop_opt").label("volume integral - optical domain");
    model.component("comp1").cpl("intop_pe").label("volume integral - PE domain");
    model.component("comp1").cpl("intop_mb").label("surface integral - MB boundaries");
    model.component("comp1").cpl("maxop_opt").label("Maximum - optical domain");
    model.component("comp1").cpl("maxop_mech").label("Maximum - mechanical domain");

    model.component("comp1").physics("solid").prop("ShapeProperty").set("order_displacement", 1);
    model.component("comp1").physics("solid").feature("lemm1").set("SolidModel", "Anisotropic");
    model.component("comp1").physics("solid").feature("lemm1").set("D_mat", "userdef");
    model.component("comp1").physics("solid").feature("lemm1")
         .set("D", new String[][]{{"C11"}, 
         {"C12"}, 
         {"C12"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"C12"}, 
         {"C11"}, 
         {"C12"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"C12"}, 
         {"C12"}, 
         {"C11"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"C44"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"C44"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"0"}, 
         {"C44"}});
    model.component("comp1").physics("solid").feature("lemm1")
         .set("minput_strainreferencetemperature_src", "userdef");
    model.component("comp1").physics("solid").feature("pc1").set("PeriodicType", "Floquet");
    model.component("comp1").physics("solid").feature("pc1").set("kFloquet", new String[][]{{"kx_m"}, {"0"}, {"0"}});
    model.component("comp1").physics("emw").prop("ShapeProperty").set("order_electricfield", 1);
    model.component("comp1").physics("emw").feature("wee1").set("minput_temperature_src", "userdef");
    model.component("comp1").physics("emw").feature("pc1").set("PeriodicType", "Floquet");
    model.component("comp1").physics("emw").feature("pc1").set("kFloquet", new String[][]{{"kx_o"}, {"0"}, {"0"}});
    model.component("comp1").physics("emw").feature("sctr1").set("WaveType", "CylindricalWave");
    model.component("comp1").physics("emw").feature("sctr1").set("raxis", new int[][]{{1}, {0}, {0}});

    model.component("comp1").mesh("mesh1").feature("size2").set("custom", "on");
    model.component("comp1").mesh("mesh1").feature("size2").set("hmax", "100e-9");
    model.component("comp1").mesh("mesh1").feature("size2").set("hmaxactive", true);
    model.component("comp1").mesh("mesh1").feature("size2").set("hmin", 6.04E-8);
    model.component("comp1").mesh("mesh1").feature("size2").set("hgrad", 1.2);
    model.component("comp1").mesh("mesh1").feature("size2").set("hgradactive", true);
    model.component("comp1").mesh("mesh1").feature("size2").set("hminactive", false);
    model.component("comp1").mesh("mesh1").feature("size1").set("hauto", 1);
    model.component("comp1").mesh("mesh1").feature("size1").set("custom", "on");
    model.component("comp1").mesh("mesh1").feature("size1").set("hmax", "22e-9");
    model.component("comp1").mesh("mesh1").feature("size1").set("hmaxactive", true);
    model.component("comp1").mesh("mesh1").feature("size1").set("hmin", 6.71E-10);
    model.component("comp1").mesh("mesh1").feature("size1").set("hminactive", false);
    model.component("comp1").mesh("mesh1").feature("cpf1").selection("source").named("box4");
    model.component("comp1").mesh("mesh1").feature("cpf1").selection("destination").named("box2");
    model.component("comp1").mesh("mesh1").run();

    model.study().create("std7");
    model.study("std7").create("param", "Parametric");
    model.study("std7").create("eig", "Eigenfrequency");
    model.study("std7").feature("eig")
         .set("activate", new String[]{"solid", "off", "emw", "on", "frame:spatial1", "on", "frame:material1", "on"});
    model.study().create("std8");
    model.study("std8").create("param1", "Parametric");
    model.study("std8").create("eig", "Eigenfrequency");
    model.study("std8").feature("eig")
         .set("activate", new String[]{"solid", "on", "emw", "off", "frame:spatial1", "on", "frame:material1", "on"});
    model.study().create("std9");
    model.study("std9").create("param", "Parametric");
    model.study("std9").create("eig", "Eigenfrequency");
    model.study("std9").feature("eig")
         .set("activate", new String[]{"solid", "off", "emw", "on", "frame:spatial1", "on", "frame:material1", "on"});
    model.study().create("std10");
    model.study("std10").create("param", "Parametric");
    model.study("std10").create("eig", "Eigenfrequency");
    model.study("std10").feature("eig")
         .set("activate", new String[]{"solid", "on", "emw", "off", "frame:spatial1", "on", "frame:material1", "on"});

    model.sol().create("sol5");
    model.sol("sol5").study("std7");
    model.sol("sol5").attach("std7");
    model.sol("sol5").create("st1", "StudyStep");
    model.sol("sol5").create("v1", "Variables");
    model.sol("sol5").create("e1", "Eigenvalue");
    model.sol("sol5").feature("e1").create("d1", "Direct");
    model.sol("sol5").feature("e1").create("i1", "Iterative");
    model.sol("sol5").feature("e1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("pr").create("sv1", "SORVector");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("po").create("sv1", "SORVector");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol().create("sol6");
    model.sol("sol6").study("std7");
    model.sol("sol6").label("Parametric Solutions 1");
    model.sol().create("sol12");
    model.sol("sol12").study("std7");
    model.sol("sol12").label("Parametric Solutions 1 - Copy 1");
    model.sol().create("sol27");
    model.sol("sol27").study("std8");
    model.sol("sol27").attach("std8");
    model.sol("sol27").create("st1", "StudyStep");
    model.sol("sol27").create("v1", "Variables");
    model.sol("sol27").create("e1", "Eigenvalue");
    model.sol().create("sol28");
    model.sol("sol28").study("std8");
    model.sol("sol28").label("Parametric Solutions 2");
    model.sol().create("sol38");
    model.sol("sol38").study("std9");
    model.sol("sol38").attach("std9");
    model.sol("sol38").create("st1", "StudyStep");
    model.sol("sol38").create("v1", "Variables");
    model.sol("sol38").create("e1", "Eigenvalue");
    model.sol("sol38").feature("e1").create("d1", "Direct");
    model.sol("sol38").feature("e1").create("i1", "Iterative");
    model.sol("sol38").feature("e1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol38").feature("e1").feature("i1").feature("mg1").feature("pr").create("sv1", "SORVector");
    model.sol("sol38").feature("e1").feature("i1").feature("mg1").feature("po").create("sv1", "SORVector");
    model.sol("sol38").feature("e1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol().create("sol39");
    model.sol("sol39").study("std9");
    model.sol("sol39").label("Parametric Solutions 3");
    model.sol().create("sol96");
    model.sol("sol96").study("std10");
    model.sol("sol96").attach("std10");
    model.sol("sol96").create("st1", "StudyStep");
    model.sol("sol96").create("v1", "Variables");
    model.sol("sol96").create("e1", "Eigenvalue");
    model.sol().create("sol97");
    model.sol("sol97").study("std10");
    model.sol("sol97").label("Parametric Solutions 4");

    model.batch().create("p1", "Parametric");
    model.batch().create("p2", "Parametric");
    model.batch().create("p3", "Parametric");
    model.batch().create("p4", "Parametric");
    model.batch("p1").create("so1", "Solutionseq");
    model.batch("p2").create("so1", "Solutionseq");
    model.batch("p3").create("so1", "Solutionseq");
    model.batch("p4").create("so1", "Solutionseq");
    model.batch("p1").study("std7");
    model.batch("p2").study("std8");
    model.batch("p3").study("std9");
    model.batch("p4").study("std10");

    model.result().dataset().remove("dset1");
    model.result().dataset().remove("dset2");
    model.result().dataset().remove("dset3");
    model.result().dataset().remove("dset4");
    model.result().dataset().remove("dset5");
    model.result().dataset().remove("dset6");
    model.result().dataset().remove("dset7");
    model.result().dataset().remove("dset8");
    model.result().dataset().remove("dset9");

    model.study("std7").label("Defect_Sweep (opt)");
    model.study("std7").feature("param").set("pname", new String[]{"index_j"});
    model.study("std7").feature("param").set("plistarr", new String[]{"range(0,1,Ndef)"});
    model.study("std7").feature("param").set("punit", new String[]{""});
    model.study("std7").feature("eig").set("neigs", 4);
    model.study("std7").feature("eig").set("neigsactive", true);
    model.study("std7").feature("eig").set("eigunit", "Hz");
    model.study("std7").feature("eig").set("shift", "195e12");
    model.study("std7").feature("eig").set("ngen", 5);
    model.study("std8").label("Defect_Sweep (mech)");
    model.study("std8").feature("param1").label("Parametric Sweep");
    model.study("std8").feature("param1").set("pname", new String[]{"index_j"});
    model.study("std8").feature("param1").set("plistarr", new String[]{"range(0,1,Ndef)"});
    model.study("std8").feature("param1").set("punit", new String[]{""});
    model.study("std8").feature("eig").set("neigs", 7);
    model.study("std8").feature("eig").set("neigsactive", true);
    model.study("std8").feature("eig").set("shift", "5.9/Sfactor");
    model.study("std8").feature("eig").set("ngen", 5);
    model.study("std9").label("band diagram (opt)");
    model.study("std9").feature("param").set("pname", new String[]{"k_o"});
    model.study("std9").feature("param").set("plistarr", new String[]{"range(0.1,0.05,1)"});
    model.study("std9").feature("param").set("punit", new String[]{""});
    model.study("std9").feature("eig").set("neigs", 8);
    model.study("std9").feature("eig").set("neigsactive", true);
    model.study("std9").feature("eig").set("eigunit", "THz");
    model.study("std9").feature("eig").set("shift", "min(95/0.4*k_o,160)");
    model.study("std9").feature("eig").set("ngen", 5);
    model.study("std10").label("band diagram (mech)");
    model.study("std10").feature("param").set("pname", new String[]{"k_m"});
    model.study("std10").feature("param").set("plistarr", new String[]{"range(0,0.05,1)"});
    model.study("std10").feature("param").set("punit", new String[]{""});
    model.study("std10").feature("eig").set("shift", "10");
    model.study("std10").feature("eig").set("ngen", 5);

    model.sol("sol5").attach("std7");
    model.sol("sol5").feature("e1").set("transform", "eigenfrequency");
    model.sol("sol5").feature("e1").set("neigs", 4);
    model.sol("sol5").feature("e1").set("shift", "195e12");
    model.sol("sol5").feature("e1").set("eigref", "195e12");
    model.sol("sol5").feature("e1").feature("aDef").set("complexfun", true);
    model.sol("sol5").feature("e1").feature("d1").active(true);
    model.sol("sol5").feature("e1").feature("d1").label("Suggested Direct Solver (emw)");
    model.sol("sol5").feature("e1").feature("d1").set("linsolver", "pardiso");
    model.sol("sol5").feature("e1").feature("i1").label("Suggested Iterative Solver (emw)");
    model.sol("sol5").feature("e1").feature("i1").set("itrestart", 300);
    model.sol("sol5").feature("e1").feature("i1").set("prefuntype", "right");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").set("iter", 1);
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
         .set("sorvecdof", new String[]{"comp1_E"});
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
         .set("sorvecdof", new String[]{"comp1_E"});
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol5").runAll();
    model.sol("sol27").attach("std8");
    model.sol("sol27").feature("e1").set("transform", "eigenfrequency");
    model.sol("sol27").feature("e1").set("neigs", 7);
    model.sol("sol27").feature("e1").set("shift", "5.9/Sfactor");
    model.sol("sol27").feature("e1").set("eigvfunscale", "maximum");
    model.sol("sol27").feature("e1").set("eigvfunscaleparam", 4.5E-12);
    model.sol("sol27").feature("e1").feature("aDef").set("cachepattern", true);
    model.sol("sol27").runAll();
    model.sol("sol38").attach("std9");
    model.sol("sol38").feature("e1").set("transform", "eigenfrequency");
    model.sol("sol38").feature("e1").set("neigs", 8);
    model.sol("sol38").feature("e1").set("shift", "min(95/0.4*k_o,160)");
    model.sol("sol38").feature("e1").set("eigref", "min(95/0.4*k_o,160)");
    model.sol("sol38").feature("e1").feature("aDef").set("complexfun", true);
    model.sol("sol38").feature("e1").feature("d1").active(true);
    model.sol("sol38").feature("e1").feature("d1").label("Suggested Direct Solver (emw)");
    model.sol("sol38").feature("e1").feature("d1").set("linsolver", "pardiso");
    model.sol("sol38").feature("e1").feature("i1").label("Suggested Iterative Solver (emw)");
    model.sol("sol38").feature("e1").feature("i1").set("itrestart", 300);
    model.sol("sol38").feature("e1").feature("i1").set("prefuntype", "right");
    model.sol("sol38").feature("e1").feature("i1").feature("mg1").set("iter", 1);
    model.sol("sol38").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
         .set("sorvecdof", new String[]{"comp1_E"});
    model.sol("sol38").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
         .set("sorvecdof", new String[]{"comp1_E"});
    model.sol("sol38").feature("e1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol38").runAll();
    model.sol("sol96").attach("std10");
    model.sol("sol96").feature("e1").set("transform", "eigenfrequency");
    model.sol("sol96").feature("e1").set("shift", "10");
    model.sol("sol96").feature("e1").set("eigvfunscale", "maximum");
    model.sol("sol96").feature("e1").set("eigvfunscaleparam", 4.519999999999999E-12);
    model.sol("sol96").feature("e1").feature("aDef").set("cachepattern", true);
    model.sol("sol96").runAll();

    model.batch("p1").set("control", "param");
    model.batch("p1").set("pname", new String[]{"index_j"});
    model.batch("p1").set("plistarr", new String[]{"range(0,1,Ndef)"});
    model.batch("p1").set("punit", new String[]{""});
    model.batch("p1").set("err", true);
    model.batch("p1").feature("so1").set("seq", "sol5");
    model.batch("p1").feature("so1").set("psol", "sol6");
    model.batch("p1").attach("std7");
    model.batch("p1").run();
    model.batch("p2").set("control", "param1");
    model.batch("p2").set("pname", new String[]{"index_j"});
    model.batch("p2").set("plistarr", new String[]{"range(0,1,Ndef)"});
    model.batch("p2").set("punit", new String[]{""});
    model.batch("p2").set("err", true);
    model.batch("p2").feature("so1").set("seq", "sol27");
    model.batch("p2").feature("so1").set("psol", "sol28");
    model.batch("p2").feature("so1")
         .set("param", new String[]{"\"index_j\",\"0\"", "\"index_j\",\"1\"", "\"index_j\",\"2\"", "\"index_j\",\"3\"", "\"index_j\",\"4\"", "\"index_j\",\"5\"", "\"index_j\",\"6\"", "\"index_j\",\"7\"", "\"index_j\",\"8\""});
    model.batch("p2").attach("std8");
    model.batch("p2").run();
    model.batch("p3").set("control", "param");
    model.batch("p3").set("pname", new String[]{"k_o"});
    model.batch("p3").set("plistarr", new String[]{"range(0.1,0.05,1)"});
    model.batch("p3").set("punit", new String[]{""});
    model.batch("p3").set("err", true);
    model.batch("p3").feature("so1").set("seq", "sol38");
    model.batch("p3").feature("so1").set("psol", "sol39");
    model.batch("p3").feature("so1")
         .set("param", new String[]{"\"k_o\",\"0.1\"", "\"k_o\",\"0.15\"", "\"k_o\",\"0.2\"", "\"k_o\",\"0.25\"", "\"k_o\",\"0.3\"", "\"k_o\",\"0.35\"", "\"k_o\",\"0.4\"", "\"k_o\",\"0.45\"", "\"k_o\",\"0.5\"", "\"k_o\",\"0.55\"", 
         "\"k_o\",\"0.6\"", "\"k_o\",\"0.65\"", "\"k_o\",\"0.7\"", "\"k_o\",\"0.75\"", "\"k_o\",\"0.8\"", "\"k_o\",\"0.85\"", "\"k_o\",\"0.9\"", "\"k_o\",\"0.95\"", "\"k_o\",\"1\""});
    model.batch("p3").attach("std9");
    model.batch("p3").run();
    model.batch("p4").set("control", "param");
    model.batch("p4").set("pname", new String[]{"k_m"});
    model.batch("p4").set("plistarr", new String[]{"range(0,0.05,1)"});
    model.batch("p4").set("punit", new String[]{""});
    model.batch("p4").set("err", true);
    model.batch("p4").feature("so1").set("seq", "sol96");
    model.batch("p4").feature("so1").set("psol", "sol97");
    model.batch("p4").feature("so1")
         .set("param", new String[]{"\"k_m\",\"0\"", "\"k_m\",\"0.05\"", "\"k_m\",\"0.1\"", "\"k_m\",\"0.15\"", "\"k_m\",\"0.2\"", "\"k_m\",\"0.25\"", "\"k_m\",\"0.3\"", "\"k_m\",\"0.35\"", "\"k_m\",\"0.4\"", "\"k_m\",\"0.45\"", 
         "\"k_m\",\"0.5\"", "\"k_m\",\"0.55\"", "\"k_m\",\"0.6\"", "\"k_m\",\"0.65\"", "\"k_m\",\"0.7\"", "\"k_m\",\"0.75\"", "\"k_m\",\"0.8\"", "\"k_m\",\"0.85\"", "\"k_m\",\"0.9\"", "\"k_m\",\"0.95\"", 
         "\"k_m\",\"1\""});
    model.batch("p4").attach("std10");
    model.batch("p4").run();

    model.label("Fig2_geometry.mph");

    model.component("comp1").mesh("mesh1").run("size");

    model.sol("sol5").study("std7");

    model.study("std7").feature("eig").set("notlistsolnum", 1);
    model.study("std7").feature("eig").set("notsolnum", "auto");
    model.study("std7").feature("eig").set("listsolnum", 1);
    model.study("std7").feature("eig").set("solnum", "auto");

    model.sol("sol5").feature().remove("e1");
    model.sol("sol5").feature().remove("v1");
    model.sol("sol5").feature().remove("st1");
    model.sol("sol5").create("st1", "StudyStep");
    model.sol("sol5").feature("st1").set("study", "std7");
    model.sol("sol5").feature("st1").set("studystep", "eig");
    model.sol("sol5").create("v1", "Variables");
    model.sol("sol5").feature("v1").set("control", "eig");
    model.sol("sol5").create("e1", "Eigenvalue");
    model.sol("sol5").feature("e1").set("eigref", "195e12");
    model.sol("sol5").feature("e1").set("control", "eig");
    model.sol("sol5").feature("e1").feature("aDef").set("complexfun", true);
    model.sol("sol5").feature("e1").create("d1", "Direct");
    model.sol("sol5").feature("e1").feature("d1").set("linsolver", "pardiso");
    model.sol("sol5").feature("e1").feature("d1").label("Suggested Direct Solver (emw)");

    return model;
  }

  public static Model run3(Model model) {
    model.sol("sol5").feature("e1").create("i1", "Iterative");
    model.sol("sol5").feature("e1").feature("i1").set("linsolver", "gmres");
    model.sol("sol5").feature("e1").feature("i1").set("prefuntype", "right");
    model.sol("sol5").feature("e1").feature("i1").set("itrestart", "300");
    model.sol("sol5").feature("e1").feature("i1").label("Suggested Iterative Solver (emw)");
    model.sol("sol5").feature("e1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").set("iter", "1");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("pr").create("sv1", "SORVector");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
         .set("prefun", "sorvec");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
         .set("sorvecdof", new String[]{"comp1_E"});
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("po").create("sv1", "SORVector");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
         .set("prefun", "soruvec");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
         .set("sorvecdof", new String[]{"comp1_E"});
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol5").feature("e1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol5").feature("e1").feature("d1").active(true);
    model.sol().remove("sol27");
    model.sol().remove("sol28");
    model.sol().remove("sol186");
    model.sol().remove("sol187");
    model.sol().remove("sol188");
    model.sol().remove("sol189");
    model.sol().remove("sol190");
    model.sol().remove("sol191");
    model.sol().remove("sol192");
    model.sol().remove("sol193");
    model.sol().remove("sol194");
    model.sol().create("sol186");
    model.sol("sol186").study("std8");

    model.study("std8").feature("eig").set("notlistsolnum", 1);
    model.study("std8").feature("eig").set("notsolnum", "auto");
    model.study("std8").feature("eig").set("listsolnum", 1);
    model.study("std8").feature("eig").set("solnum", "auto");

    model.sol("sol186").create("st1", "StudyStep");
    model.sol("sol186").feature("st1").set("study", "std8");
    model.sol("sol186").feature("st1").set("studystep", "eig");
    model.sol("sol186").create("v1", "Variables");
    model.sol("sol186").feature("v1").set("control", "eig");
    model.sol("sol186").create("e1", "Eigenvalue");
    model.sol("sol186").feature("e1").set("eigvfunscale", "maximum");
    model.sol("sol186").feature("e1").set("eigvfunscaleparam", "4.519999999999999E-12");
    model.sol("sol186").feature("e1").set("control", "eig");
    model.sol("sol186").feature("e1").feature("aDef").set("cachepattern", true);
    model.sol("sol186").attach("std8");

    model.batch("p2").detach();
    model.batch().create("p5", "Parametric");
    model.batch("p5").study("std8");
    model.batch("p5").create("so1", "Solutionseq");
    model.batch("p5").feature("so1").set("seq", "sol186");
    model.batch("p5").feature("so1").set("store", "on");
    model.batch("p5").feature("so1").set("clear", "on");
    model.batch("p5").feature("so1").set("psol", "none");
    model.batch("p5").set("pname", new String[]{"index_j"});
    model.batch("p5").set("plistarr", new String[]{"range(0,1,Ndef)"});
    model.batch("p5").set("sweeptype", "sparse");
    model.batch("p5").set("probesel", "all");
    model.batch("p5").set("probes", new String[]{});
    model.batch("p5").set("plot", "off");
    model.batch("p5").set("err", "on");
    model.batch("p5").attach("std8");
    model.batch("p5").set("control", "param1");

    model.sol().create("sol187");
    model.sol("sol187").study("std8");
    model.sol("sol187").label("Parametric Solutions 2");

    model.batch("p5").feature("so1").set("psol", "sol187");

    model.result().create("pg1", "PlotGroup3D");
    model.result("pg1").set("data", "dset2");
    model.result("pg1").set("showlegends", false);
    model.result("pg1").create("surf1", "Surface");
    model.result("pg1").feature("surf1").set("expr", new String[]{"solid.disp"});
    model.result("pg1").label("Mode Shape (solid)");
    model.result("pg1").feature("surf1").set("colortable", "AuroraBorealis");
    model.result("pg1").feature("surf1").create("def", "Deform");
    model.result("pg1").feature("surf1").feature("def").set("expr", new String[]{"u", "v", "w"});
    model.result("pg1").feature("surf1").feature("def").set("descr", "Displacement field");
    model.result().evaluationGroup().create("std8EvgFrq", "EvaluationGroup");
    model.result().evaluationGroup("std8EvgFrq").set("data", "dset2");
    model.result().evaluationGroup("std8EvgFrq").label("Eigenfrequencies (Defect_Sweep (mech))");
    model.result().evaluationGroup("std8EvgFrq").create("gev1", "EvalGlobal");
    model.result().evaluationGroup("std8EvgFrq").feature("gev1").setIndex("expr", "freq*2*pi", 0);
    model.result().evaluationGroup("std8EvgFrq").feature("gev1").setIndex("unit", "rad/s", 0);
    model.result().evaluationGroup("std8EvgFrq").feature("gev1").setIndex("descr", "Angular frequency", 0);
    model.result().evaluationGroup("std8EvgFrq").feature("gev1").setIndex("expr", "imag(freq)/abs(freq)", 1);
    model.result().evaluationGroup("std8EvgFrq").feature("gev1").setIndex("unit", "1", 1);
    model.result().evaluationGroup("std8EvgFrq").feature("gev1").setIndex("descr", "Damping ratio", 1);
    model.result().evaluationGroup("std8EvgFrq").feature("gev1").setIndex("expr", "abs(freq)/imag(freq)/2", 2);
    model.result().evaluationGroup("std8EvgFrq").feature("gev1").setIndex("unit", "1", 2);
    model.result().evaluationGroup("std8EvgFrq").feature("gev1").setIndex("descr", "Quality factor", 2);

    model.batch("p5").run();

    model.result("pg1").run();
    model.result().evaluationGroup("std8EvgFrq").run();

    model.sol().remove("sol5");
    model.sol().remove("sol6");
    model.sol().remove("sol12");
    model.sol().remove("sol13");
    model.sol().remove("sol14");
    model.sol().remove("sol15");
    model.sol().remove("sol16");
    model.sol().remove("sol17");
    model.sol().remove("sol186");
    model.sol().remove("sol187");
    model.sol().remove("sol188");
    model.sol().remove("sol189");
    model.sol().remove("sol190");
    model.sol().remove("sol191");
    model.sol().remove("sol192");
    model.sol().remove("sol193");
    model.sol().remove("sol194");
    model.sol().remove("sol195");
    model.sol().remove("sol196");
    model.sol().remove("sol38");
    model.sol().remove("sol39");
    model.sol().remove("sol167");
    model.sol().remove("sol168");
    model.sol().remove("sol169");
    model.sol().remove("sol170");
    model.sol().remove("sol171");
    model.sol().remove("sol172");
    model.sol().remove("sol173");
    model.sol().remove("sol174");
    model.sol().remove("sol175");
    model.sol().remove("sol176");
    model.sol().remove("sol177");
    model.sol().remove("sol178");
    model.sol().remove("sol179");
    model.sol().remove("sol180");
    model.sol().remove("sol181");
    model.sol().remove("sol182");
    model.sol().remove("sol183");
    model.sol().remove("sol184");
    model.sol().remove("sol185");
    model.sol().remove("sol96");
    model.sol().remove("sol97");
    model.sol().remove("sol146");
    model.sol().remove("sol147");
    model.sol().remove("sol148");
    model.sol().remove("sol149");
    model.sol().remove("sol150");
    model.sol().remove("sol151");
    model.sol().remove("sol152");
    model.sol().remove("sol153");
    model.sol().remove("sol154");
    model.sol().remove("sol155");
    model.sol().remove("sol156");
    model.sol().remove("sol157");
    model.sol().remove("sol158");
    model.sol().remove("sol159");
    model.sol().remove("sol160");
    model.sol().remove("sol161");
    model.sol().remove("sol162");
    model.sol().remove("sol163");
    model.sol().remove("sol164");
    model.sol().remove("sol165");
    model.sol().remove("sol166");

    model.batch("p1").detach();
    model.batch().remove("p1");
    model.batch().remove("p2");
    model.batch().remove("p5");
    model.batch().remove("p3");
    model.batch().remove("p4");

    model.component("comp1").mesh("mesh1").run("size");

    model.label("Fig1_band_diagram.mph");

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    run3(model);
  }

}
