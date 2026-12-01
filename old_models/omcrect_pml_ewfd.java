/*
 * omcrect_pml_ewfd.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Sep 17 2025, 21:46 by COMSOL 6.3.0.290. */
public class omcrect_pml_ewfd {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\testommph\\mantestomcpml");

    model.label("model");

    model.param().set("comptName", "compt", "Component name");
    model.param().set("geomName", "geom", "Geometry name");
    model.param().set("n_dims", 3, "No. of geometry dimensions");
    model.param().set("stol", "1E-8", "Tolerance for selections");
    model.param().set("rho_d", "3500", "Diamond material density [kg m^-3]");
    model.param().set("rxtal_deg", "45.0", "Crystal rotation about <001> axis, degrees");
    model.param().set("rxtal", "rxtal_deg/180*pi", "Crystal rotation about <001> axis, radians");
    model.param().set("D11", "1.1785E12", "Elasticity tensor, Voigt, 11-component [Pa]");
    model.param().set("D12", "2.25E10", "Elasticity tensor, Voigt, 12-component [Pa]");
    model.param().set("D13", "1.25E11", "Elasticity tensor, Voigt, 13-component [Pa]");
    model.param().set("D33", "1.076E12", "Elasticity tensor, Voigt, 33-component [Pa]");
    model.param().set("D44", "5.78E11", "Elasticity tensor, Voigt, 44-component [Pa]");
    model.param().set("D66", "4.755E11", "Elasticity tensor, Voigt, 66-component [Pa]");
    model.param().set("n", "2.386", "Diamond refractive index");
    model.param().set("a", "5.58E-7", "Lattice constant");
    model.param().set("w", "7.63E-7", "Width");
    model.param().set("hx", "1.9E-7", "Hole x-diameter");
    model.param().set("hy", "5.91E-7", "Hole y-diameter");
    model.param().set("th", "3.44E-7", "Thickness");
    model.param().set("xsect", "rect", "Cross-section geometry");
    model.param().set("ntot", "18", "Total no. of holes");
    model.param().set("ndef", "8", "No. of defect holes");
    model.param().set("holeatctr", "1", "1/0 if hole/dielectric at center");
    model.param().set("maxdef", "0.2044", "Maximum defect % of lattice constant");
    model.param().set("oblong", "2.1528", "Oblong parameter for hole deformation");
    model.param().set("tapern", "3", "Taper function order");
    model.param().set("mecBCx", "1", "Mech BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
    model.param().set("mecBCy", "1", "Mech BC at y-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("mecBCz", "1", "Mech BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("mechFreq", "8.0E9", "Freq shift [Hz]");
    model.param().set("neigs", "10", "No. of eigenmodes to solve for");
    model.param().set("optBCx", "-1", "Opt BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
    model.param().set("optBCy", "-1", "Opt BC at y-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("optBCz", "1", "Opt BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("optWvl", "1.55E-6", "Resonance wavelength [m]");
    model.param().set("rPMLCyl", "1.5*optWvl + 0.5*w", "Radius of PML cylinder");
    model.param().set("neigsE", "1", "No. of EM eigenmodes  to solve for");
    model.param().set("beamLen", "9.365806800000004E-6", "Total beam length");
    model.param().set("h0x", "0.0", "hole i = 0, x-position");
    model.param().set("h0y", "0.0", "hole i = 0, y-position");
    model.param().set("h0hx", "2.4730486787276615E-7", "hole i = 0, x-diameter");
    model.param().set("h0hy", "2.874074131487293E-7", "hole i = 0, y-diameter");
    model.param().set("h1x", "4.4884560937499997E-7", "hole i = 1, x-position");
    model.param().set("h1y", "0.0", "hole i = 1, y-position");
    model.param().set("h1hx", "2.4419462786552227E-7", "hole i = 1, x-diameter");
    model.param().set("h1hy", "2.97529848399123E-7", "hole i = 1, y-diameter");
    model.param().set("h2x", "9.10611534375E-7", "hole i = 2, x-position");
    model.param().set("h2y", "0.0", "hole i = 2, y-position");
    model.param().set("h2hx", "2.3633495471784165E-7", "hole i = 2, x-diameter");
    model.param().set("h2hy", "3.2537822667976055E-7", "hole i = 2, y-diameter");
    model.param().set("h3x", "1.3906441125E-6", "hole i = 3, x-position");
    model.param().set("h3y", "0.0", "hole i = 3, y-position");
    model.param().set("h3hx", "2.2599801685901882E-7", "hole i = 3, x-diameter");
    model.param().set("h3hy", "3.677134204154183E-7", "hole i = 3, y-diameter");
    model.param().set("h4x", "1.8916165125E-6", "hole i = 4, x-position");
    model.param().set("h4y", "0.0", "hole i = 4, y-position");
    model.param().set("h4hx", "2.1514346398701276E-7", "hole i = 4, x-diameter");
    model.param().set("h4hy", "4.2069962715234404E-7", "hole i = 4, y-diameter");
    model.param().set("h5x", "2.413528734375E-6", "hole i = 5, x-position");
    model.param().set("h5y", "0.0", "hole i = 5, y-position");
    model.param().set("h5hx", "2.0522352618525708E-7", "hole i = 5, x-diameter");
    model.param().set("h5hy", "4.78674698733691E-7", "hole i = 5, y-diameter");
    model.param().set("h6x", "2.953707609375E-6", "hole i = 6, x-position");
    model.param().set("h6y", "0.0", "hole i = 6, y-position");
    model.param().set("h6hx", "1.9724416511911015E-7", "hole i = 6, x-diameter");
    model.param().set("h6hy", "5.335114091972567E-7", "hole i = 6, y-diameter");
    model.param().set("h7x", "3.5068067999999997E-6", "hole i = 7, x-position");
    model.param().set("h7y", "0.0", "hole i = 7, y-position");
    model.param().set("h7hx", "1.9194207286892505E-7", "hole i = 7, x-diameter");
    model.param().set("h7hy", "5.747891336316716E-7", "hole i = 7, y-diameter");
    model.param().set("h8x", "4.0648068E-6", "hole i = 8, x-position");
    model.param().set("h8y", "0.0", "hole i = 8, y-position");
    model.param().set("h8hx", "1.9E-7", "hole i = 8, x-diameter");
    model.param().set("h8hy", "5.91E-7", "hole i = 8, y-diameter");
    model.param().set("h9x", "4.6228068E-6", "hole i = 9, x-position");
    model.param().set("h9y", "0.0", "hole i = 9, y-position");
    model.param().set("h9hx", "1.9E-7", "hole i = 9, x-diameter");
    model.param().set("h9hy", "5.91E-7", "hole i = 9, y-diameter");
    model.param().set("h10x", "5.1808068000000005E-6", "hole i = 10, x-position");
    model.param().set("h10y", "0.0", "hole i = 10, y-position");
    model.param().set("h10hx", "1.9E-7", "hole i = 10, x-diameter");
    model.param().set("h10hy", "5.91E-7", "hole i = 10, y-diameter");
    model.param().set("h11x", "5.738806800000001E-6", "hole i = 11, x-position");
    model.param().set("h11y", "0.0", "hole i = 11, y-position");
    model.param().set("h11hx", "1.9E-7", "hole i = 11, x-diameter");
    model.param().set("h11hy", "5.91E-7", "hole i = 11, y-diameter");
    model.param().set("h12x", "6.296806800000001E-6", "hole i = 12, x-position");
    model.param().set("h12y", "0.0", "hole i = 12, y-position");
    model.param().set("h12hx", "1.9E-7", "hole i = 12, x-diameter");
    model.param().set("h12hy", "5.91E-7", "hole i = 12, y-diameter");
    model.param().set("h13x", "6.854806800000002E-6", "hole i = 13, x-position");
    model.param().set("h13y", "0.0", "hole i = 13, y-position");
    model.param().set("h13hx", "1.9E-7", "hole i = 13, x-diameter");
    model.param().set("h13hy", "5.91E-7", "hole i = 13, y-diameter");
    model.param().set("h14x", "7.412806800000002E-6", "hole i = 14, x-position");
    model.param().set("h14y", "0.0", "hole i = 14, y-position");
    model.param().set("h14hx", "1.9E-7", "hole i = 14, x-diameter");
    model.param().set("h14hy", "5.91E-7", "hole i = 14, y-diameter");
    model.param().set("h15x", "7.970806800000003E-6", "hole i = 15, x-position");
    model.param().set("h15y", "0.0", "hole i = 15, y-position");
    model.param().set("h15hx", "1.9E-7", "hole i = 15, x-diameter");
    model.param().set("h15hy", "5.91E-7", "hole i = 15, y-diameter");
    model.param().set("h16x", "8.528806800000003E-6", "hole i = 16, x-position");
    model.param().set("h16y", "0.0", "hole i = 16, y-position");
    model.param().set("h16hx", "1.9E-7", "hole i = 16, x-diameter");
    model.param().set("h16hy", "5.91E-7", "hole i = 16, y-diameter");
    model.param().set("h17x", "9.086806800000003E-6", "hole i = 17, x-position");
    model.param().set("h17y", "0.0", "hole i = 17, y-position");
    model.param().set("h17hx", "1.9E-7", "hole i = 17, x-diameter");
    model.param().set("h17hy", "5.91E-7", "hole i = 17, y-diameter");
    model.param().set("xsym", "1", "x-symmetry of geometry");
    model.param().set("ysym", "1", "y-symmetry of geometry");
    model.param().set("zsym", "1", "z-symmetry of geometry");
    model.param().set("symFac", "2^(xsym+ysym+zsym)", "Total no. of sectors in full structure");

    model.component().create("compt", true);

    model.component("compt").label("Component - compt");

    model.component("compt").geom().create("geom", 3);
    model.component("compt").geom("geom").create("inplaneWP", "WorkPlane");
    model.component("compt").geom("geom").feature("inplaneWP").set("quickz", "-th/2");
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("rect", "Rectangle");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("rect").set("base", "corner");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("rect")
         .set("pos", new String[]{"-beamLen", "-w/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("rect")
         .set("size", new String[]{"2*beamLen", "w"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h0", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h0")
         .set("pos", new String[]{"h0x", "h0y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h0")
         .set("semiaxes", new String[]{"h0hx/2", "h0hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h1", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h1")
         .set("pos", new String[]{"h1x", "h1y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h1")
         .set("semiaxes", new String[]{"h1hx/2", "h1hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm1", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm1")
         .set("pos", new String[]{"-h1x", "h1y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm1")
         .set("semiaxes", new String[]{"h1hx/2", "h1hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h2", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h2")
         .set("pos", new String[]{"h2x", "h2y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h2")
         .set("semiaxes", new String[]{"h2hx/2", "h2hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm2", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm2")
         .set("pos", new String[]{"-h2x", "h2y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm2")
         .set("semiaxes", new String[]{"h2hx/2", "h2hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h3", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h3")
         .set("pos", new String[]{"h3x", "h3y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h3")
         .set("semiaxes", new String[]{"h3hx/2", "h3hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm3", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm3")
         .set("pos", new String[]{"-h3x", "h3y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm3")
         .set("semiaxes", new String[]{"h3hx/2", "h3hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h4", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h4")
         .set("pos", new String[]{"h4x", "h4y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h4")
         .set("semiaxes", new String[]{"h4hx/2", "h4hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm4", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm4")
         .set("pos", new String[]{"-h4x", "h4y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm4")
         .set("semiaxes", new String[]{"h4hx/2", "h4hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h5", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h5")
         .set("pos", new String[]{"h5x", "h5y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h5")
         .set("semiaxes", new String[]{"h5hx/2", "h5hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm5", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm5")
         .set("pos", new String[]{"-h5x", "h5y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm5")
         .set("semiaxes", new String[]{"h5hx/2", "h5hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h6", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h6")
         .set("pos", new String[]{"h6x", "h6y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h6")
         .set("semiaxes", new String[]{"h6hx/2", "h6hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm6", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm6")
         .set("pos", new String[]{"-h6x", "h6y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm6")
         .set("semiaxes", new String[]{"h6hx/2", "h6hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h7", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h7")
         .set("pos", new String[]{"h7x", "h7y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h7")
         .set("semiaxes", new String[]{"h7hx/2", "h7hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm7", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm7")
         .set("pos", new String[]{"-h7x", "h7y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm7")
         .set("semiaxes", new String[]{"h7hx/2", "h7hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h8", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h8")
         .set("pos", new String[]{"h8x", "h8y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h8")
         .set("semiaxes", new String[]{"h8hx/2", "h8hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm8", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm8")
         .set("pos", new String[]{"-h8x", "h8y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm8")
         .set("semiaxes", new String[]{"h8hx/2", "h8hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h9", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h9")
         .set("pos", new String[]{"h9x", "h9y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h9")
         .set("semiaxes", new String[]{"h9hx/2", "h9hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm9", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm9")
         .set("pos", new String[]{"-h9x", "h9y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm9")
         .set("semiaxes", new String[]{"h9hx/2", "h9hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h10", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h10")
         .set("pos", new String[]{"h10x", "h10y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h10")
         .set("semiaxes", new String[]{"h10hx/2", "h10hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm10", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm10")
         .set("pos", new String[]{"-h10x", "h10y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm10")
         .set("semiaxes", new String[]{"h10hx/2", "h10hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h11", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h11")
         .set("pos", new String[]{"h11x", "h11y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h11")
         .set("semiaxes", new String[]{"h11hx/2", "h11hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm11", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm11")
         .set("pos", new String[]{"-h11x", "h11y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm11")
         .set("semiaxes", new String[]{"h11hx/2", "h11hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h12", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h12")
         .set("pos", new String[]{"h12x", "h12y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h12")
         .set("semiaxes", new String[]{"h12hx/2", "h12hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm12", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm12")
         .set("pos", new String[]{"-h12x", "h12y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm12")
         .set("semiaxes", new String[]{"h12hx/2", "h12hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h13", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h13")
         .set("pos", new String[]{"h13x", "h13y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h13")
         .set("semiaxes", new String[]{"h13hx/2", "h13hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm13", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm13")
         .set("pos", new String[]{"-h13x", "h13y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm13")
         .set("semiaxes", new String[]{"h13hx/2", "h13hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h14", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h14")
         .set("pos", new String[]{"h14x", "h14y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h14")
         .set("semiaxes", new String[]{"h14hx/2", "h14hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm14", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm14")
         .set("pos", new String[]{"-h14x", "h14y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm14")
         .set("semiaxes", new String[]{"h14hx/2", "h14hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h15", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h15")
         .set("pos", new String[]{"h15x", "h15y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h15")
         .set("semiaxes", new String[]{"h15hx/2", "h15hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm15", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm15")
         .set("pos", new String[]{"-h15x", "h15y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm15")
         .set("semiaxes", new String[]{"h15hx/2", "h15hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h16", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h16")
         .set("pos", new String[]{"h16x", "h16y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h16")
         .set("semiaxes", new String[]{"h16hx/2", "h16hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm16", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm16")
         .set("pos", new String[]{"-h16x", "h16y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm16")
         .set("semiaxes", new String[]{"h16hx/2", "h16hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("h17", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h17")
         .set("pos", new String[]{"h17x", "h17y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("h17")
         .set("semiaxes", new String[]{"h17hx/2", "h17hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("hm17", "Ellipse");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm17")
         .set("pos", new String[]{"-h17x", "h17y"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("hm17")
         .set("semiaxes", new String[]{"h17hx/2", "h17hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("RectMinHoles", "Compose");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("RectMinHoles")
         .set("formula", "rect - h0 - h1 - hm1 - h2 - hm2 - h3 - hm3 - h4 - hm4 - h5 - hm5 - h6 - hm6 - h7 - hm7 - h8 - hm8 - h9 - hm9 - h10 - hm10 - h11 - hm11 - h12 - hm12 - h13 - hm13 - h14 - hm14 - h15 - hm15 - h16 - hm16 - h17 - hm17");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("RectMinHoles").selection("input")
         .set("rect", "h0", "h1", "hm1", "h2", "hm2", "h3", "hm3", "h4", "hm4", "h5", "hm5", "h6", "hm6", "h7", "hm7", "h8", "hm8", "h9", "hm9", "h10", "hm10", "h11", "hm11", "h12", "hm12", "h13", "hm13", "h14", "hm14", "h15", "hm15", "h16", "hm16", "h17", "hm17");
    model.component("compt").geom("geom").create("rectBeamHoles", "Extrude");
    model.component("compt").geom("geom").feature("rectBeamHoles").set("distance", "th");
    model.component("compt").geom("geom").feature("rectBeamHoles").selection("input").set("inplaneWP");
    model.component("compt").geom("geom").run("rectBeamHoles");

    model.param().set("fullBeamTag", "rectBeamHoles", "Final beam tag");

    model.component("compt").geom("geom").create("cylWP", "WorkPlane");
    model.component("compt").geom("geom").feature("cylWP").set("quickplane", "xz");
    model.component("compt").geom("geom").feature("cylWP").geom().create("cylPl", "Rectangle");
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl")
         .set("size", new String[]{"beamLen*2", "rPMLCyl"});
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl")
         .set("pos", new String[]{"-beamLen", "0"});
    model.component("compt").geom("geom").create("PMLCyl", "Revolve");
    model.component("compt").geom("geom").feature("PMLCyl").set("angtype", "full");
    model.component("compt").geom("geom").feature("PMLCyl").set("axis", new int[]{1, 0});
    model.component("compt").geom("geom").feature("PMLCyl").selection("input").set("cylWP");
    model.component("compt").geom("geom").run("PMLCyl");
    model.component("compt").geom("geom").create("fullBeamCyl", "Compose");
    model.component("compt").geom("geom").feature("fullBeamCyl").set("formula", "rectBeamHoles + PMLCyl");
    model.component("compt").geom("geom").feature("fullBeamCyl").selection("input").set("rectBeamHoles", "PMLCyl");

    model.param().set("fullBeamTag", "fullBeamCyl", "Final beam tag");

    model.component("compt").geom("geom").create("symblk", "Block");
    model.component("compt").geom("geom").feature("symblk").set("base", "corner");
    model.component("compt").geom("geom").feature("symblk").set("pos", new String[]{"0", "0", "0"});
    model.component("compt").geom("geom").feature("symblk")
         .set("size", new String[]{"2*beamLen", "2*rPMLCyl", "2*rPMLCyl"});
    model.component("compt").geom("geom").run("symblk");
    model.component("compt").geom("geom").create("rectsymBeamHoles", "Compose");
    model.component("compt").geom("geom").feature("rectsymBeamHoles").set("formula", "symblk * fullBeamCyl");
    model.component("compt").geom("geom").feature("rectsymBeamHoles").selection("input")
         .set("symblk", "fullBeamCyl");
    model.component("compt").geom("geom").run("rectsymBeamHoles");

    model.param().set("fullBeamTag", "rectsymBeamHoles", "Final beam tag");
    model.param().set("beamLen", "9.365806800000004E-6", "Total beam length");
    model.param().set("h0x", "0.0", "hole i = 0, x-position");
    model.param().set("h0y", "0.0", "hole i = 0, y-position");
    model.param().set("h0hx", "2.4730486787276615E-7", "hole i = 0, x-diameter");
    model.param().set("h0hy", "2.874074131487293E-7", "hole i = 0, y-diameter");
    model.param().set("h1x", "4.4884560937499997E-7", "hole i = 1, x-position");
    model.param().set("h1y", "0.0", "hole i = 1, y-position");
    model.param().set("h1hx", "2.4419462786552227E-7", "hole i = 1, x-diameter");
    model.param().set("h1hy", "2.97529848399123E-7", "hole i = 1, y-diameter");
    model.param().set("h2x", "9.10611534375E-7", "hole i = 2, x-position");
    model.param().set("h2y", "0.0", "hole i = 2, y-position");
    model.param().set("h2hx", "2.3633495471784165E-7", "hole i = 2, x-diameter");
    model.param().set("h2hy", "3.2537822667976055E-7", "hole i = 2, y-diameter");
    model.param().set("h3x", "1.3906441125E-6", "hole i = 3, x-position");
    model.param().set("h3y", "0.0", "hole i = 3, y-position");
    model.param().set("h3hx", "2.2599801685901882E-7", "hole i = 3, x-diameter");
    model.param().set("h3hy", "3.677134204154183E-7", "hole i = 3, y-diameter");
    model.param().set("h4x", "1.8916165125E-6", "hole i = 4, x-position");
    model.param().set("h4y", "0.0", "hole i = 4, y-position");
    model.param().set("h4hx", "2.1514346398701276E-7", "hole i = 4, x-diameter");
    model.param().set("h4hy", "4.2069962715234404E-7", "hole i = 4, y-diameter");
    model.param().set("h5x", "2.413528734375E-6", "hole i = 5, x-position");
    model.param().set("h5y", "0.0", "hole i = 5, y-position");
    model.param().set("h5hx", "2.0522352618525708E-7", "hole i = 5, x-diameter");
    model.param().set("h5hy", "4.78674698733691E-7", "hole i = 5, y-diameter");
    model.param().set("h6x", "2.953707609375E-6", "hole i = 6, x-position");
    model.param().set("h6y", "0.0", "hole i = 6, y-position");
    model.param().set("h6hx", "1.9724416511911015E-7", "hole i = 6, x-diameter");
    model.param().set("h6hy", "5.335114091972567E-7", "hole i = 6, y-diameter");
    model.param().set("h7x", "3.5068067999999997E-6", "hole i = 7, x-position");
    model.param().set("h7y", "0.0", "hole i = 7, y-position");
    model.param().set("h7hx", "1.9194207286892505E-7", "hole i = 7, x-diameter");
    model.param().set("h7hy", "5.747891336316716E-7", "hole i = 7, y-diameter");
    model.param().set("h8x", "4.0648068E-6", "hole i = 8, x-position");
    model.param().set("h8y", "0.0", "hole i = 8, y-position");
    model.param().set("h8hx", "1.9E-7", "hole i = 8, x-diameter");
    model.param().set("h8hy", "5.91E-7", "hole i = 8, y-diameter");
    model.param().set("h9x", "4.6228068E-6", "hole i = 9, x-position");
    model.param().set("h9y", "0.0", "hole i = 9, y-position");
    model.param().set("h9hx", "1.9E-7", "hole i = 9, x-diameter");
    model.param().set("h9hy", "5.91E-7", "hole i = 9, y-diameter");
    model.param().set("h10x", "5.1808068000000005E-6", "hole i = 10, x-position");
    model.param().set("h10y", "0.0", "hole i = 10, y-position");
    model.param().set("h10hx", "1.9E-7", "hole i = 10, x-diameter");
    model.param().set("h10hy", "5.91E-7", "hole i = 10, y-diameter");
    model.param().set("h11x", "5.738806800000001E-6", "hole i = 11, x-position");
    model.param().set("h11y", "0.0", "hole i = 11, y-position");
    model.param().set("h11hx", "1.9E-7", "hole i = 11, x-diameter");
    model.param().set("h11hy", "5.91E-7", "hole i = 11, y-diameter");
    model.param().set("h12x", "6.296806800000001E-6", "hole i = 12, x-position");
    model.param().set("h12y", "0.0", "hole i = 12, y-position");
    model.param().set("h12hx", "1.9E-7", "hole i = 12, x-diameter");
    model.param().set("h12hy", "5.91E-7", "hole i = 12, y-diameter");
    model.param().set("h13x", "6.854806800000002E-6", "hole i = 13, x-position");
    model.param().set("h13y", "0.0", "hole i = 13, y-position");
    model.param().set("h13hx", "1.9E-7", "hole i = 13, x-diameter");
    model.param().set("h13hy", "5.91E-7", "hole i = 13, y-diameter");
    model.param().set("h14x", "7.412806800000002E-6", "hole i = 14, x-position");
    model.param().set("h14y", "0.0", "hole i = 14, y-position");
    model.param().set("h14hx", "1.9E-7", "hole i = 14, x-diameter");
    model.param().set("h14hy", "5.91E-7", "hole i = 14, y-diameter");
    model.param().set("h15x", "7.970806800000003E-6", "hole i = 15, x-position");
    model.param().set("h15y", "0.0", "hole i = 15, y-position");
    model.param().set("h15hx", "1.9E-7", "hole i = 15, x-diameter");
    model.param().set("h15hy", "5.91E-7", "hole i = 15, y-diameter");
    model.param().set("h16x", "8.528806800000003E-6", "hole i = 16, x-position");
    model.param().set("h16y", "0.0", "hole i = 16, y-position");
    model.param().set("h16hx", "1.9E-7", "hole i = 16, x-diameter");
    model.param().set("h16hy", "5.91E-7", "hole i = 16, y-diameter");
    model.param().set("h17x", "9.086806800000003E-6", "hole i = 17, x-position");
    model.param().set("h17y", "0.0", "hole i = 17, y-position");
    model.param().set("h17hx", "1.9E-7", "hole i = 17, x-diameter");
    model.param().set("h17hy", "5.91E-7", "hole i = 17, y-diameter");
    model.param().set("xsym", "1", "x-symmetry of geometry");
    model.param().set("ysym", "1", "y-symmetry of geometry");
    model.param().set("zsym", "1", "z-symmetry of geometry");
    model.param().set("symFac", "2^(xsym+ysym+zsym)", "Total no. of sectors in full structure");

    model.component().create("compt1", true);

    model.component("compt1").label("Component - compt1");

    model.component("compt1").geom().create("geom1", 3);
    model.component("compt1").geom("geom1").create("inplaneWP", "WorkPlane");
    model.component("compt1").geom("geom1").feature("inplaneWP").set("quickz", "-th/2");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("rect", "Rectangle");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("rect").set("base", "corner");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("rect")
         .set("pos", new String[]{"-beamLen", "-w/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("rect")
         .set("size", new String[]{"2*beamLen", "w"});

    return model;
  }

  public static Model run2(Model model) {
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h0", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h0")
         .set("pos", new String[]{"h0x", "h0y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h0")
         .set("semiaxes", new String[]{"h0hx/2", "h0hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h1", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h1")
         .set("pos", new String[]{"h1x", "h1y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h1")
         .set("semiaxes", new String[]{"h1hx/2", "h1hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm1", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm1")
         .set("pos", new String[]{"-h1x", "h1y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm1")
         .set("semiaxes", new String[]{"h1hx/2", "h1hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h2", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h2")
         .set("pos", new String[]{"h2x", "h2y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h2")
         .set("semiaxes", new String[]{"h2hx/2", "h2hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm2", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm2")
         .set("pos", new String[]{"-h2x", "h2y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm2")
         .set("semiaxes", new String[]{"h2hx/2", "h2hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h3", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h3")
         .set("pos", new String[]{"h3x", "h3y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h3")
         .set("semiaxes", new String[]{"h3hx/2", "h3hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm3", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm3")
         .set("pos", new String[]{"-h3x", "h3y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm3")
         .set("semiaxes", new String[]{"h3hx/2", "h3hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h4", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h4")
         .set("pos", new String[]{"h4x", "h4y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h4")
         .set("semiaxes", new String[]{"h4hx/2", "h4hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm4", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm4")
         .set("pos", new String[]{"-h4x", "h4y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm4")
         .set("semiaxes", new String[]{"h4hx/2", "h4hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h5", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h5")
         .set("pos", new String[]{"h5x", "h5y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h5")
         .set("semiaxes", new String[]{"h5hx/2", "h5hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm5", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm5")
         .set("pos", new String[]{"-h5x", "h5y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm5")
         .set("semiaxes", new String[]{"h5hx/2", "h5hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h6", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h6")
         .set("pos", new String[]{"h6x", "h6y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h6")
         .set("semiaxes", new String[]{"h6hx/2", "h6hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm6", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm6")
         .set("pos", new String[]{"-h6x", "h6y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm6")
         .set("semiaxes", new String[]{"h6hx/2", "h6hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h7", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h7")
         .set("pos", new String[]{"h7x", "h7y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h7")
         .set("semiaxes", new String[]{"h7hx/2", "h7hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm7", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm7")
         .set("pos", new String[]{"-h7x", "h7y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm7")
         .set("semiaxes", new String[]{"h7hx/2", "h7hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h8", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h8")
         .set("pos", new String[]{"h8x", "h8y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h8")
         .set("semiaxes", new String[]{"h8hx/2", "h8hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm8", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm8")
         .set("pos", new String[]{"-h8x", "h8y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm8")
         .set("semiaxes", new String[]{"h8hx/2", "h8hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h9", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h9")
         .set("pos", new String[]{"h9x", "h9y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h9")
         .set("semiaxes", new String[]{"h9hx/2", "h9hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm9", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm9")
         .set("pos", new String[]{"-h9x", "h9y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm9")
         .set("semiaxes", new String[]{"h9hx/2", "h9hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h10", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h10")
         .set("pos", new String[]{"h10x", "h10y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h10")
         .set("semiaxes", new String[]{"h10hx/2", "h10hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm10", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm10")
         .set("pos", new String[]{"-h10x", "h10y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm10")
         .set("semiaxes", new String[]{"h10hx/2", "h10hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h11", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h11")
         .set("pos", new String[]{"h11x", "h11y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h11")
         .set("semiaxes", new String[]{"h11hx/2", "h11hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm11", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm11")
         .set("pos", new String[]{"-h11x", "h11y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm11")
         .set("semiaxes", new String[]{"h11hx/2", "h11hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h12", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h12")
         .set("pos", new String[]{"h12x", "h12y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h12")
         .set("semiaxes", new String[]{"h12hx/2", "h12hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm12", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm12")
         .set("pos", new String[]{"-h12x", "h12y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm12")
         .set("semiaxes", new String[]{"h12hx/2", "h12hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h13", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h13")
         .set("pos", new String[]{"h13x", "h13y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h13")
         .set("semiaxes", new String[]{"h13hx/2", "h13hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm13", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm13")
         .set("pos", new String[]{"-h13x", "h13y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm13")
         .set("semiaxes", new String[]{"h13hx/2", "h13hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h14", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h14")
         .set("pos", new String[]{"h14x", "h14y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h14")
         .set("semiaxes", new String[]{"h14hx/2", "h14hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm14", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm14")
         .set("pos", new String[]{"-h14x", "h14y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm14")
         .set("semiaxes", new String[]{"h14hx/2", "h14hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h15", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h15")
         .set("pos", new String[]{"h15x", "h15y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h15")
         .set("semiaxes", new String[]{"h15hx/2", "h15hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm15", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm15")
         .set("pos", new String[]{"-h15x", "h15y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm15")
         .set("semiaxes", new String[]{"h15hx/2", "h15hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h16", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h16")
         .set("pos", new String[]{"h16x", "h16y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h16")
         .set("semiaxes", new String[]{"h16hx/2", "h16hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm16", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm16")
         .set("pos", new String[]{"-h16x", "h16y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm16")
         .set("semiaxes", new String[]{"h16hx/2", "h16hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("h17", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h17")
         .set("pos", new String[]{"h17x", "h17y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("h17")
         .set("semiaxes", new String[]{"h17hx/2", "h17hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("hm17", "Ellipse");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm17")
         .set("pos", new String[]{"-h17x", "h17y"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("hm17")
         .set("semiaxes", new String[]{"h17hx/2", "h17hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("RectMinHoles", "Compose");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("RectMinHoles")
         .set("formula", "rect - h0 - h1 - hm1 - h2 - hm2 - h3 - hm3 - h4 - hm4 - h5 - hm5 - h6 - hm6 - h7 - hm7 - h8 - hm8 - h9 - hm9 - h10 - hm10 - h11 - hm11 - h12 - hm12 - h13 - hm13 - h14 - hm14 - h15 - hm15 - h16 - hm16 - h17 - hm17");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("RectMinHoles").selection("input")
         .set("rect", "h0", "h1", "hm1", "h2", "hm2", "h3", "hm3", "h4", "hm4", "h5", "hm5", "h6", "hm6", "h7", "hm7", "h8", "hm8", "h9", "hm9", "h10", "hm10", "h11", "hm11", "h12", "hm12", "h13", "hm13", "h14", "hm14", "h15", "hm15", "h16", "hm16", "h17", "hm17");
    model.component("compt1").geom("geom1").create("rectBeamHoles", "Extrude");
    model.component("compt1").geom("geom1").feature("rectBeamHoles").set("distance", "th");
    model.component("compt1").geom("geom1").feature("rectBeamHoles").selection("input").set("inplaneWP");
    model.component("compt1").geom("geom1").run("rectBeamHoles");

    model.param().set("fullBeamTag", "rectBeamHoles", "Final beam tag");

    model.component("compt1").geom("geom1").create("cylWP", "WorkPlane");
    model.component("compt1").geom("geom1").feature("cylWP").set("quickplane", "xz");
    model.component("compt1").geom("geom1").feature("cylWP").geom().create("cylPl", "Rectangle");
    model.component("compt1").geom("geom1").feature("cylWP").geom().feature("cylPl")
         .set("size", new String[]{"beamLen*2", "rPMLCyl"});
    model.component("compt1").geom("geom1").feature("cylWP").geom().feature("cylPl")
         .set("pos", new String[]{"-beamLen", "0"});
    model.component("compt1").geom("geom1").create("PMLCyl", "Revolve");
    model.component("compt1").geom("geom1").feature("PMLCyl").set("angtype", "full");
    model.component("compt1").geom("geom1").feature("PMLCyl").set("axis", new int[]{1, 0});
    model.component("compt1").geom("geom1").feature("PMLCyl").selection("input").set("cylWP");
    model.component("compt1").geom("geom1").run("PMLCyl");
    model.component("compt1").geom("geom1").create("fullBeamCyl", "Compose");
    model.component("compt1").geom("geom1").feature("fullBeamCyl").set("formula", "rectBeamHoles + PMLCyl");
    model.component("compt1").geom("geom1").feature("fullBeamCyl").selection("input").set("rectBeamHoles", "PMLCyl");

    model.param().set("fullBeamTag", "fullBeamCyl", "Final beam tag");

    model.component("compt").selection().create("sel_dom", "Explicit");
    model.component("compt").selection("sel_dom").label("All domains");
    model.component("compt").selection("sel_dom").all();
    model.component("compt").selection().create("sel_bnd", "Adjacent");
    model.component("compt").selection("sel_bnd").label("All boundaries");
    model.component("compt").selection("sel_bnd").set("input", new String[]{"sel_dom"});
    model.component("compt").selection().create("sel_NBdom", "Box");
    model.component("compt").selection("sel_NBdom").label("Nanobeam domain");
    model.component("compt").selection("sel_NBdom").set("entitydim", 3);
    model.component("compt").selection("sel_NBdom").set("xmin", "-stol");
    model.component("compt").selection("sel_NBdom").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_NBdom").set("ymin", "-w/2-stol");
    model.component("compt").selection("sel_NBdom").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_NBdom").set("zmin", "-th/2-stol");
    model.component("compt").selection("sel_NBdom").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_NBdom").set("condition", "allvertices");
    model.component("compt").selection().create("sel_NBbnd", "Adjacent");
    model.component("compt").selection("sel_NBbnd").label("Nanobeam boundaries");
    model.component("compt").selection("sel_NBbnd").set("input", new String[]{"sel_NBdom"});
    model.component("compt").selection().create("sel_xsym", "Box");
    model.component("compt").selection("sel_xsym").label("x-sym plane");
    model.component("compt").selection("sel_xsym").set("entitydim", 2);
    model.component("compt").selection("sel_xsym").set("inputent", "selections");
    model.component("compt").selection("sel_xsym").set("input", new String[]{"sel_NBbnd"});
    model.component("compt").selection("sel_xsym").set("xmin", "-stol");
    model.component("compt").selection("sel_xsym").set("xmax", "stol");
    model.component("compt").selection("sel_xsym").set("ymin", "-w/2-stol");
    model.component("compt").selection("sel_xsym").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_xsym").set("zmin", "-th/2-stol");
    model.component("compt").selection("sel_xsym").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_xsym").set("condition", "allvertices");
    model.component("compt").selection().create("sel_xend", "Box");
    model.component("compt").selection("sel_xend").label("x-end plane");
    model.component("compt").selection("sel_xend").set("entitydim", 2);
    model.component("compt").selection("sel_xend").set("inputent", "selections");
    model.component("compt").selection("sel_xend").set("input", new String[]{"sel_NBbnd"});
    model.component("compt").selection("sel_xend").set("xmin", "beamLen-stol");
    model.component("compt").selection("sel_xend").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_xend").set("ymin", "-w/2-stol");
    model.component("compt").selection("sel_xend").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_xend").set("zmin", "-th/2-stol");
    model.component("compt").selection("sel_xend").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_xend").set("condition", "allvertices");
    model.component("compt").selection().create("sel_ysym", "Box");
    model.component("compt").selection("sel_ysym").label("y-sym plane");
    model.component("compt").selection("sel_ysym").set("entitydim", 2);
    model.component("compt").selection("sel_ysym").set("inputent", "selections");
    model.component("compt").selection("sel_ysym").set("input", new String[]{"sel_NBbnd"});
    model.component("compt").selection("sel_ysym").set("xmin", "-stol");
    model.component("compt").selection("sel_ysym").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_ysym").set("ymin", "-stol");
    model.component("compt").selection("sel_ysym").set("ymax", "stol");
    model.component("compt").selection("sel_ysym").set("zmin", "-th/2-stol");
    model.component("compt").selection("sel_ysym").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_ysym").set("condition", "allvertices");
    model.component("compt").selection().create("sel_zsym", "Box");
    model.component("compt").selection("sel_zsym").label("z-sym plane");
    model.component("compt").selection("sel_zsym").set("entitydim", 2);
    model.component("compt").selection("sel_zsym").set("inputent", "selections");
    model.component("compt").selection("sel_zsym").set("input", new String[]{"sel_NBbnd"});
    model.component("compt").selection("sel_zsym").set("xmin", "-stol");
    model.component("compt").selection("sel_zsym").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_zsym").set("ymin", "-w/2-stol");
    model.component("compt").selection("sel_zsym").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_zsym").set("zmin", "-stol");
    model.component("compt").selection("sel_zsym").set("zmax", "stol");
    model.component("compt").selection("sel_zsym").set("condition", "allvertices");
    model.component("compt").selection().create("sel_CylDom", "Difference");
    model.component("compt").selection("sel_CylDom").label("PML Cylinder domain (excluding nanobeam)");
    model.component("compt").selection("sel_CylDom").set("entitydim", 3);
    model.component("compt").selection("sel_CylDom").set("add", new String[]{"sel_dom"});
    model.component("compt").selection("sel_CylDom").set("subtract", new String[]{"sel_NBdom"});
    model.component("compt").selection().create("sel_CylBnd", "Adjacent");
    model.component("compt").selection("sel_CylBnd").label("PML Cylinder boundaries (excluding nanobeam)");
    model.component("compt").selection("sel_CylBnd").set("input", new String[]{"sel_CylDom"});
    model.component("compt").selection().create("sel_cyl_xsym", "Box");
    model.component("compt").selection("sel_cyl_xsym").label("x-sym PML cyl plane");
    model.component("compt").selection("sel_cyl_xsym").set("entitydim", 2);
    model.component("compt").selection("sel_cyl_xsym").set("inputent", "selections");
    model.component("compt").selection("sel_cyl_xsym").set("input", new String[]{"sel_CylBnd"});
    model.component("compt").selection("sel_cyl_xsym").set("xmin", "-stol");
    model.component("compt").selection("sel_cyl_xsym").set("xmax", "stol");
    model.component("compt").selection("sel_cyl_xsym").set("ymin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_xsym").set("ymax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_xsym").set("zmin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_xsym").set("zmax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_xsym").set("condition", "allvertices");
    model.component("compt").selection().create("sel_cyl_xend", "Box");
    model.component("compt").selection("sel_cyl_xend").label("x-end PML cyl plane");
    model.component("compt").selection("sel_cyl_xend").set("entitydim", 2);
    model.component("compt").selection("sel_cyl_xend").set("inputent", "selections");
    model.component("compt").selection("sel_cyl_xend").set("input", new String[]{"sel_CylBnd"});
    model.component("compt").selection("sel_cyl_xend").set("xmin", "beamLen-stol");
    model.component("compt").selection("sel_cyl_xend").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_cyl_xend").set("ymin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_xend").set("ymax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_xend").set("zmin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_xend").set("zmax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_xend").set("condition", "allvertices");
    model.component("compt").selection().create("sel_cyl_ysym", "Box");
    model.component("compt").selection("sel_cyl_ysym").label("y-sym PML cyl plane");
    model.component("compt").selection("sel_cyl_ysym").set("entitydim", 2);
    model.component("compt").selection("sel_cyl_ysym").set("inputent", "selections");
    model.component("compt").selection("sel_cyl_ysym").set("input", new String[]{"sel_CylBnd"});
    model.component("compt").selection("sel_cyl_ysym").set("xmin", "-stol");
    model.component("compt").selection("sel_cyl_ysym").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_cyl_ysym").set("ymin", "-stol");
    model.component("compt").selection("sel_cyl_ysym").set("ymax", "stol");
    model.component("compt").selection("sel_cyl_ysym").set("zmin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_ysym").set("zmax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_ysym").set("condition", "allvertices");
    model.component("compt").selection().create("sel_cyl_zsym", "Box");
    model.component("compt").selection("sel_cyl_zsym").label("z-sym PML cyl plane");
    model.component("compt").selection("sel_cyl_zsym").set("entitydim", 2);
    model.component("compt").selection("sel_cyl_zsym").set("inputent", "selections");
    model.component("compt").selection("sel_cyl_zsym").set("input", new String[]{"sel_CylBnd"});
    model.component("compt").selection("sel_cyl_zsym").set("xmin", "-stol");
    model.component("compt").selection("sel_cyl_zsym").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_cyl_zsym").set("ymin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_zsym").set("ymax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_zsym").set("zmin", "-stol");
    model.component("compt").selection("sel_cyl_zsym").set("zmax", "stol");
    model.component("compt").selection("sel_cyl_zsym").set("condition", "allvertices");
    model.component("compt").selection().create("sel_CylCurvBnd", "Difference");
    model.component("compt").selection("sel_CylCurvBnd").label("PML Cylinder curved boundaries");
    model.component("compt").selection("sel_CylCurvBnd").set("entitydim", 2);
    model.component("compt").selection("sel_CylCurvBnd").set("add", new String[]{"sel_CylBnd"});
    model.component("compt").selection("sel_CylCurvBnd")
         .set("subtract", new String[]{"sel_NBbnd", "sel_cyl_xend", "sel_cyl_xsym", "sel_cyl_ysym", "sel_cyl_zsym"});
    model.component("compt").selection().create("sel_PMCBC", "Union");
    model.component("compt").selection("sel_PMCBC").label("PMC BC planes");
    model.component("compt").selection("sel_PMCBC").set("entitydim", 2);
    model.component("compt").selection("sel_PMCBC").set("input", new String[]{"sel_zsym", "sel_cyl_zsym"});
    model.component("compt").selection().create("sel_PECBC", "Union");
    model.component("compt").selection("sel_PECBC").label("PEC BC planes");
    model.component("compt").selection("sel_PECBC").set("entitydim", 2);
    model.component("compt").selection("sel_PECBC")
         .set("input", new String[]{"sel_xsym", "sel_cyl_xsym", "sel_ysym", "sel_cyl_ysym"});
    model.component("compt").selection().create("sel_scatBC", "Union");
    model.component("compt").selection("sel_scatBC").label("Scattering BC planes");
    model.component("compt").selection("sel_scatBC").set("entitydim", 2);
    model.component("compt").selection("sel_scatBC")
         .set("input", new String[]{"sel_xend", "sel_cyl_xend", "sel_CylCurvBnd"});
    model.component("compt").selection().create("sel_symBC", "Union");
    model.component("compt").selection("sel_symBC").label("Symmetry BC planes");
    model.component("compt").selection("sel_symBC").set("entitydim", 2);
    model.component("compt").selection("sel_symBC").set("input", new String[]{"sel_xsym", "sel_ysym", "sel_zsym"});
    model.component("compt").selection().create("sel_fixedBC", "Union");
    model.component("compt").selection("sel_fixedBC").label("Fixed BC planes");
    model.component("compt").selection("sel_fixedBC").set("entitydim", 2);
    model.component("compt").selection("sel_fixedBC").set("input", new String[]{"sel_xend"});
    model.component("compt").selection().create("sel_MB", "Difference");
    model.component("compt").selection("sel_MB").label("Moving boundaries (OM)");
    model.component("compt").selection("sel_MB").set("entitydim", 2);
    model.component("compt").selection("sel_MB").set("add", new String[]{"sel_NBbnd"});
    model.component("compt").selection("sel_MB").set("subtract", new String[]{"sel_xsym", "sel_ysym", "sel_zsym"});

    model.component("compt").cpl().create("maxNB", "Maximum");
    model.component("compt").cpl("maxNB").set("opname", "maxNB");
    model.component("compt").cpl("maxNB").label("Maximum over nanobeam");
    model.component("compt").cpl("maxNB").selection().named("sel_NBdom");
    model.component("compt").cpl("maxNB").set("points", "node");
    model.component("compt").cpl().create("maxAll", "Maximum");
    model.component("compt").cpl("maxAll").set("opname", "maxAll");
    model.component("compt").cpl("maxAll").label("Maximum over all domains");
    model.component("compt").cpl("maxAll").selection().named("sel_dom");
    model.component("compt").cpl("maxAll").set("points", "node");
    model.component("compt").cpl().create("intdVNB", "Integration");
    model.component("compt").cpl("intdVNB").set("opname", "intdVNB");
    model.component("compt").cpl("intdVNB").label("Integration (volume) over nanobeam");
    model.component("compt").cpl("intdVNB").selection().named("sel_NBdom");
    model.component("compt").cpl().create("intdVAll", "Integration");
    model.component("compt").cpl("intdVAll").set("opname", "intdVAll");
    model.component("compt").cpl("intdVAll").label("Integration (volume) over all domains");
    model.component("compt").cpl("intdVAll").selection().named("sel_dom");
    model.component("compt").cpl().create("intdSMB", "Integration");
    model.component("compt").cpl("intdSMB").set("opname", "intdSMB");
    model.component("compt").cpl("intdSMB").label("Integration (surface) over moving boundaries");
    model.component("compt").cpl("intdSMB").selection().named("sel_MB");

    model.component("compt1").selection().create("sel_dom1", "Explicit");
    model.component("compt1").selection("sel_dom1").label("All domains (full geometry)");
    model.component("compt1").selection("sel_dom1").all();
    model.component("compt1").selection().create("sel_NBdom1", "Box");
    model.component("compt1").selection("sel_NBdom1").label("Nanobeam domain (full geometry)");
    model.component("compt1").selection("sel_NBdom1").set("xmin", "-beamLen-stol");
    model.component("compt1").selection("sel_NBdom1").set("xmax", "beamLen+stol");
    model.component("compt1").selection("sel_NBdom1").set("ymin", "-w/2-stol");
    model.component("compt1").selection("sel_NBdom1").set("ymax", "w/2+stol");
    model.component("compt1").selection("sel_NBdom1").set("zmin", "-th/2-stol");
    model.component("compt1").selection("sel_NBdom1").set("zmax", "th/2+stol");
    model.component("compt1").selection("sel_NBdom1").set("condition", "allvertices");
    model.component("compt1").selection().create("sel_CylDom1", "Difference");
    model.component("compt1").selection("sel_CylDom1")
         .label("PML Cylinder domain (excluding nanobeam)  (full geometry)");
    model.component("compt1").selection("sel_CylDom1").set("add", new String[]{"sel_dom1"});
    model.component("compt1").selection("sel_CylDom1").set("subtract", new String[]{"sel_NBdom1"});

    model.component("compt").cpl().create("genextXpYpZp", "GeneralExtrusion");
    model.component("compt").cpl("genextXpYpZp").selection().named("sel_NBdom");
    model.component("compt").cpl("genextXpYpZp").label("General Extrusion, NB XpYpZp");
    model.component("compt").cpl("genextXpYpZp").set("opname", "geXpYpZp");
    model.component("compt").cpl("genextXpYpZp").set("dstmap", new String[]{"x", "y", "z"});
    model.component("compt").cpl().create("genextXpYpZpAll", "GeneralExtrusion");
    model.component("compt").cpl("genextXpYpZpAll").selection().named("sel_dom");
    model.component("compt").cpl("genextXpYpZpAll").label("General Extrusion, All XpYpZp");
    model.component("compt").cpl("genextXpYpZpAll").set("opname", "geXpYpZpAll");
    model.component("compt").cpl("genextXpYpZpAll").set("dstmap", new String[]{"x", "y", "z"});
    model.component("compt").cpl().create("genextXpYpZm", "GeneralExtrusion");

    return model;
  }

  public static Model run3(Model model) {
    model.component("compt").cpl("genextXpYpZm").selection().named("sel_NBdom");
    model.component("compt").cpl("genextXpYpZm").label("General Extrusion, NB XpYpZm");
    model.component("compt").cpl("genextXpYpZm").set("opname", "geXpYpZm");
    model.component("compt").cpl("genextXpYpZm").set("dstmap", new String[]{"x", "y", "-z"});
    model.component("compt").cpl().create("genextXpYpZmAll", "GeneralExtrusion");
    model.component("compt").cpl("genextXpYpZmAll").selection().named("sel_dom");
    model.component("compt").cpl("genextXpYpZmAll").label("General Extrusion, All XpYpZm");
    model.component("compt").cpl("genextXpYpZmAll").set("opname", "geXpYpZmAll");
    model.component("compt").cpl("genextXpYpZmAll").set("dstmap", new String[]{"x", "y", "-z"});
    model.component("compt").cpl().create("genextXpYmZp", "GeneralExtrusion");
    model.component("compt").cpl("genextXpYmZp").selection().named("sel_NBdom");
    model.component("compt").cpl("genextXpYmZp").label("General Extrusion, NB XpYmZp");
    model.component("compt").cpl("genextXpYmZp").set("opname", "geXpYmZp");
    model.component("compt").cpl("genextXpYmZp").set("dstmap", new String[]{"x", "-y", "z"});
    model.component("compt").cpl().create("genextXpYmZpAll", "GeneralExtrusion");
    model.component("compt").cpl("genextXpYmZpAll").selection().named("sel_dom");
    model.component("compt").cpl("genextXpYmZpAll").label("General Extrusion, All XpYmZp");
    model.component("compt").cpl("genextXpYmZpAll").set("opname", "geXpYmZpAll");
    model.component("compt").cpl("genextXpYmZpAll").set("dstmap", new String[]{"x", "-y", "z"});
    model.component("compt").cpl().create("genextXpYmZm", "GeneralExtrusion");
    model.component("compt").cpl("genextXpYmZm").selection().named("sel_NBdom");
    model.component("compt").cpl("genextXpYmZm").label("General Extrusion, NB XpYmZm");
    model.component("compt").cpl("genextXpYmZm").set("opname", "geXpYmZm");
    model.component("compt").cpl("genextXpYmZm").set("dstmap", new String[]{"x", "-y", "-z"});
    model.component("compt").cpl().create("genextXpYmZmAll", "GeneralExtrusion");
    model.component("compt").cpl("genextXpYmZmAll").selection().named("sel_dom");
    model.component("compt").cpl("genextXpYmZmAll").label("General Extrusion, All XpYmZm");
    model.component("compt").cpl("genextXpYmZmAll").set("opname", "geXpYmZmAll");
    model.component("compt").cpl("genextXpYmZmAll").set("dstmap", new String[]{"x", "-y", "-z"});
    model.component("compt").cpl().create("genextXmYpZp", "GeneralExtrusion");
    model.component("compt").cpl("genextXmYpZp").selection().named("sel_NBdom");
    model.component("compt").cpl("genextXmYpZp").label("General Extrusion, NB XmYpZp");
    model.component("compt").cpl("genextXmYpZp").set("opname", "geXmYpZp");
    model.component("compt").cpl("genextXmYpZp").set("dstmap", new String[]{"-x", "y", "z"});
    model.component("compt").cpl().create("genextXmYpZpAll", "GeneralExtrusion");
    model.component("compt").cpl("genextXmYpZpAll").selection().named("sel_dom");
    model.component("compt").cpl("genextXmYpZpAll").label("General Extrusion, All XmYpZp");
    model.component("compt").cpl("genextXmYpZpAll").set("opname", "geXmYpZpAll");
    model.component("compt").cpl("genextXmYpZpAll").set("dstmap", new String[]{"-x", "y", "z"});
    model.component("compt").cpl().create("genextXmYpZm", "GeneralExtrusion");
    model.component("compt").cpl("genextXmYpZm").selection().named("sel_NBdom");
    model.component("compt").cpl("genextXmYpZm").label("General Extrusion, NB XmYpZm");
    model.component("compt").cpl("genextXmYpZm").set("opname", "geXmYpZm");
    model.component("compt").cpl("genextXmYpZm").set("dstmap", new String[]{"-x", "y", "-z"});
    model.component("compt").cpl().create("genextXmYpZmAll", "GeneralExtrusion");
    model.component("compt").cpl("genextXmYpZmAll").selection().named("sel_dom");
    model.component("compt").cpl("genextXmYpZmAll").label("General Extrusion, All XmYpZm");
    model.component("compt").cpl("genextXmYpZmAll").set("opname", "geXmYpZmAll");
    model.component("compt").cpl("genextXmYpZmAll").set("dstmap", new String[]{"-x", "y", "-z"});
    model.component("compt").cpl().create("genextXmYmZp", "GeneralExtrusion");
    model.component("compt").cpl("genextXmYmZp").selection().named("sel_NBdom");
    model.component("compt").cpl("genextXmYmZp").label("General Extrusion, NB XmYmZp");
    model.component("compt").cpl("genextXmYmZp").set("opname", "geXmYmZp");
    model.component("compt").cpl("genextXmYmZp").set("dstmap", new String[]{"-x", "-y", "z"});
    model.component("compt").cpl().create("genextXmYmZpAll", "GeneralExtrusion");
    model.component("compt").cpl("genextXmYmZpAll").selection().named("sel_dom");
    model.component("compt").cpl("genextXmYmZpAll").label("General Extrusion, All XmYmZp");
    model.component("compt").cpl("genextXmYmZpAll").set("opname", "geXmYmZpAll");
    model.component("compt").cpl("genextXmYmZpAll").set("dstmap", new String[]{"-x", "-y", "z"});
    model.component("compt").cpl().create("genextXmYmZm", "GeneralExtrusion");
    model.component("compt").cpl("genextXmYmZm").selection().named("sel_NBdom");
    model.component("compt").cpl("genextXmYmZm").label("General Extrusion, NB XmYmZm");
    model.component("compt").cpl("genextXmYmZm").set("opname", "geXmYmZm");
    model.component("compt").cpl("genextXmYmZm").set("dstmap", new String[]{"-x", "-y", "-z"});
    model.component("compt").cpl().create("genextXmYmZmAll", "GeneralExtrusion");
    model.component("compt").cpl("genextXmYmZmAll").selection().named("sel_dom");
    model.component("compt").cpl("genextXmYmZmAll").label("General Extrusion, All XmYmZm");
    model.component("compt").cpl("genextXmYmZmAll").set("opname", "geXmYmZmAll");
    model.component("compt").cpl("genextXmYmZmAll").set("dstmap", new String[]{"-x", "-y", "-z"});

    model.component("compt1").mesh().create("compt1_mesh");
    model.component("compt1").mesh("compt1_mesh").automatic(true);
    model.component("compt1").mesh("compt1_mesh").autoMeshSize(3);
    model.component("compt1").mesh("compt1_mesh").run();

    model.component("compt1").view().create("viewNBPers", "geom1");
    model.component("compt1").view("viewNBPers").label("viewNBPers");
    model.component("compt1").view("viewNBPers").hideEntities().create("hide1");
    model.component("compt1").view("viewNBPers").hideEntities("hide1").named("sel_CylDom1");
    model.component("compt1").view("viewNBPers").camera().set("orthoscale", 1.5142487427510787E-5);
    model.component("compt1").view("viewNBPers").camera().set("zoomanglefull", 11.173565864562988);
    model.component("compt1").view("viewNBPers").camera()
         .set("position", new double[]{-3.982266935054213E-5, -5.3096893680049106E-5, 3.982266935054213E-5});
    model.component("compt1").view("viewNBPers").camera()
         .set("up", new double[]{0.3086974024772644, 0.4115965962409973, 0.8574929237365723});
    model.component("compt1").view("viewNBPers").camera()
         .set("viewoffset", new double[]{0.020316308364272118, 0.02666290474871358});
    model.component("compt1").view("viewNBPers").set("locked", true);
    model.component("compt1").view().create("viewNBXY", "geom1");
    model.component("compt1").view("viewNBXY").label("viewNBXY");
    model.component("compt1").view("viewNBXY").hideEntities().create("hide1");
    model.component("compt1").view("viewNBXY").hideEntities("hide1").named("sel_CylDom1");
    model.component("compt1").view("viewNBXY").camera().set("projection", "orthographic");
    model.component("compt1").view("viewNBXY").camera().set("orthoscale", 1.667222022661008E-5);
    model.component("compt1").view("viewNBXY").camera().set("zoomanglefull", 12.294098854064941);
    model.component("compt1").view("viewNBXY").camera().set("position", new double[]{0, 0, 7.740136061329395E-5});
    model.component("compt1").view("viewNBXY").camera().set("up", new double[]{0, 1, 4.371138828673793E-8});
    model.component("compt1").view("viewNBXY").camera().set("viewoffset", new double[]{0, -0.03157894655277854});
    model.component("compt1").view("viewNBXY").set("locked", true);
    model.component("compt1").view().create("viewNBYZ", "geom1");
    model.component("compt1").view("viewNBYZ").label("viewNBYZ");
    model.component("compt1").view("viewNBYZ").hideEntities().create("hide1");
    model.component("compt1").view("viewNBYZ").hideEntities("hide1").named("sel_CylDom1");
    model.component("compt1").view("viewNBYZ").camera().set("projection", "orthographic");
    model.component("compt1").view("viewNBYZ").camera().set("orthoscale", 2.8741840196744306E-6);
    model.component("compt1").view("viewNBYZ").camera().set("zoomanglefull", 2.1273488998413086);
    model.component("compt1").view("viewNBYZ").camera().set("position", new double[]{7.740136061329395E-5, 0, 0});
    model.component("compt1").view("viewNBYZ").camera().set("up", new double[]{4.371138828673793E-8, 0, 1});
    model.component("compt1").view("viewNBYZ").camera().set("viewoffset", new double[]{0, -0.031578892120405246});
    model.component("compt1").view("viewNBYZ").set("locked", true);
    model.component("compt1").view().create("viewAllPers", "geom1");
    model.component("compt1").view("viewAllPers").label("viewAllPers");
    model.component("compt1").view("viewAllPers").camera().set("orthoscale", 2.8267897505429573E-5);
    model.component("compt1").view("viewAllPers").camera().set("zoomanglefull", 18.334400177001953);
    model.component("compt1").view("viewAllPers").camera()
         .set("position", new double[]{-4.5061231503495947E-5, -6.008164200466126E-5, 4.5061231503495947E-5});
    model.component("compt1").view("viewAllPers").camera()
         .set("up", new double[]{0.3086974024772644, 0.4115965962409973, 0.8574929237365723});
    model.component("compt1").view("viewAllPers").camera()
         .set("viewoffset", new double[]{0.00626472570002079, 0.02564857597206975});
    model.component("compt1").view("viewAllPers").set("locked", true);
    model.component("compt1").view().create("viewAllXY", "geom1");
    model.component("compt1").view("viewAllXY").label("viewAllXY");
    model.component("compt1").view("viewAllXY").camera().set("projection", "orthographic");
    model.component("compt1").view("viewAllXY").camera().set("orthoscale", 1.7526896044728346E-5);
    model.component("compt1").view("viewAllXY").camera().set("zoomanglefull", 11.427816390991211);
    model.component("compt1").view("viewAllXY").camera().set("position", new double[]{0, 0, 8.758329204283655E-5});
    model.component("compt1").view("viewAllXY").camera().set("up", new double[]{0, 1, 4.371138828673793E-8});
    model.component("compt1").view("viewAllXY").set("locked", true);
    model.component("compt1").view().create("viewAllYZ", "geom1");
    model.component("compt1").view("viewAllYZ").label("viewAllYZ");
    model.component("compt1").view("viewAllYZ").camera().set("projection", "orthographic");
    model.component("compt1").view("viewAllYZ").camera().set("orthoscale", 1.5630144844180904E-5);
    model.component("compt1").view("viewAllYZ").camera().set("zoomanglefull", 10.198016166687012);
    model.component("compt1").view("viewAllYZ").camera().set("position", new double[]{8.758329204283655E-5, 0, 0});
    model.component("compt1").view("viewAllYZ").camera().set("up", new double[]{4.371138828673793E-8, 0, 1});
    model.component("compt1").view("viewAllYZ").set("locked", true);

    model.component("compt").material().create("diamond", "Common");
    model.component("compt").material("diamond").label("diamond");
    model.component("compt").material("diamond").propertyGroup("def").set("density", "rho_d");
    model.component("compt").material("diamond").propertyGroup("def").set("p11", "-0.25");
    model.component("compt").material("diamond").propertyGroup("def").set("p12", "0.043");
    model.component("compt").material("diamond").propertyGroup("def").set("p44", "-0.172");
    model.component("compt").material("diamond").propertyGroup("def")
         .set("P11", "p11-((p11-p12)/2-p44)*sin(2*rxtal)^2");
    model.component("compt").material("diamond").propertyGroup("def")
         .set("P12", "p12+((p11-p12)/2-p44)*sin(2*rxtal)^2");
    model.component("compt").material("diamond").propertyGroup("def").set("P13", "p12");
    model.component("compt").material("diamond").propertyGroup("def").set("P14", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("P15", "0");
    model.component("compt").material("diamond").propertyGroup("def")
         .set("P16", "-((p11-p12)/2-p44)*sin(2*rxtal)*cos(2*rxtal)");
    model.component("compt").material("diamond").propertyGroup("def").set("P22", "P11");
    model.component("compt").material("diamond").propertyGroup("def").set("P23", "p12");
    model.component("compt").material("diamond").propertyGroup("def").set("P24", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("P25", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("P26", "-P16");
    model.component("compt").material("diamond").propertyGroup("def").set("P33", "P11");
    model.component("compt").material("diamond").propertyGroup("def").set("P34", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("P35", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("P36", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("P44", "p44");
    model.component("compt").material("diamond").propertyGroup("def").set("P45", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("P46", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("P55", "p44");
    model.component("compt").material("diamond").propertyGroup("def").set("P56", "0");
    model.component("compt").material("diamond").propertyGroup("def")
         .set("P66", "p44+((p11-p12)/2-p44)*sin(2*rxtal)^2");
    model.component("compt").material("diamond").propertyGroup()
         .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c11", "1.076E12");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c12", "1.25E11");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c44", "5.78E11");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C11", "c11-((c11-c12)/2-c44)*sin(2*rxtal)^2");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C12", "c12+((c11-c12)/2-c44)*sin(2*rxtal)^2");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C13", "c12");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C14", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C15", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C16", "-((c11-c12)/2-c44)*sin(2*rxtal)*cos(2*rxtal)");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C22", "C11");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C23", "c12");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C24", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C25", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C26", "-C16");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C33", "c11");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C34", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C35", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C36", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C44", "c44");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C45", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C46", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C55", "c44");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("C56", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C66", "c44+((c11-c12)/2-c44)*sin(2*rxtal)^2");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("DVo", new String[]{"C11", "C12", "C13", "C14", "C15", "C16", "C12", "C22", "C23", "C24", 
         "C25", "C26", "C13", "C23", "C33", "C34", "C35", "C36", "C14", "C24", 
         "C34", "C44", "C45", "C46", "C15", "C25", "C35", "C45", "C55", "C56", 
         "C16", "C26", "C36", "C46", "C56", "C66"});
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("eta_DVo", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
         "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
         "0", "0", "0", "0", "0", "0", "0", "0", "0", "0", 
         "0", "0", "0", "0", "0", "0"});
    model.component("compt").material("diamond").selection().named("sel_NBdom");
    model.component("compt").material("diamond").propertyGroup("def").set("relpermittivity", new String[]{"n^2"});
    model.component("compt").material("diamond").propertyGroup("def").set("relpermeability", new String[]{"1"});
    model.component("compt").material("diamond").propertyGroup("def")
         .set("electricconductivity", new String[]{"1e-12"});
    model.component("compt").material("diamond").propertyGroup().create("RefractiveIndex", "RefractiveIndex");
    model.component("compt").material("diamond").propertyGroup("RefractiveIndex").set("n", new String[]{"n"});
    model.component("compt").material("diamond").selection().named("sel_NBdom");
    model.component("compt").material().create("air", "Common");
    model.component("compt").material("air").label("air");
    model.component("compt").material("air").propertyGroup("def").set("relpermittivity", new String[]{"1"});
    model.component("compt").material("air").propertyGroup("def").set("relpermeability", new String[]{"1"});
    model.component("compt").material("air").propertyGroup("def").set("electricconductivity", new String[]{"0"});
    model.component("compt").material("air").propertyGroup().create("RefractiveIndex", "RefractiveIndex");
    model.component("compt").material("air").propertyGroup("RefractiveIndex").set("n", new String[]{"1"});
    model.component("compt").material("air").selection().named("sel_CylDom");

    model.component("compt").physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", "geom");
    model.component("compt").physics("ewfd").feature("wee1").set("DisplacementFieldModel", "RelativePermittivity");
    model.component("compt").physics("ewfd").feature("wee1").set("epsilonr_mat", "from_mat");
    model.component("compt").physics("ewfd").create("pmc1", "PerfectMagneticConductor", 2);
    model.component("compt").physics("ewfd").feature("pmc1").label("PMC");
    model.component("compt").physics("ewfd").feature("pmc1").selection().named("sel_PMCBC");
    model.component("compt").physics("ewfd").create("sctr1", "Scattering", 2);
    model.component("compt").physics("ewfd").feature("sctr1").label("Scattering BC");
    model.component("compt").physics("ewfd").feature("sctr1").selection().named("sel_scatBC");
    model.component("compt").physics().create("smech", "SolidMechanics", "geom");
    model.component("compt").physics("smech").feature("lemm1").set("SolidModel", "Anisotropic");
    model.component("compt").physics("smech").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
    model.component("compt").physics("smech").feature("lemm1").set("DVo_mat", "from_mat");
    model.component("compt").physics("smech").feature("lemm1").set("rho_mat", "from_mat");
    model.component("compt").physics("smech").selection().named("sel_NBdom");
    model.component("compt").physics("smech").create("symBCs", "SymmetrySolid", 2);
    model.component("compt").physics("smech").feature("symBCs").label("Symmetric BC");
    model.component("compt").physics("smech").feature("symBCs").selection().named("sel_symBC");
    model.component("compt").physics("smech").create("fixedBCs", "Fixed", 2);
    model.component("compt").physics("smech").feature("fixedBCs").label("Fixed BC");
    model.component("compt").physics("smech").feature("fixedBCs").selection().named("sel_fixedBC");

    model.component("compt").mesh().create("compt_mesh");
    model.component("compt").mesh("compt_mesh").automatic(true);
    model.component("compt").mesh("compt_mesh").autoMeshSize(4);
    model.component("compt").mesh("compt_mesh").run();

    model.study().create("om");
    model.study("om").label("Eigenmode Study: om");
    model.study("om").create("om_oeig", "Eigenfrequency");
    model.study("om").feature("om_oeig").label("Eigenfrequency (opt)");
    model.study("om").feature("om_oeig").set("eigsolver", "arpack");
    model.study("om").feature("om_oeig").set("eigmethod", "manual");
    model.study("om").feature("om_oeig").set("neigsactive", true);
    model.study("om").feature("om_oeig").set("neigs", "neigsE");
    model.study("om").feature("om_oeig").set("shiftactive", true);
    model.study("om").feature("om_oeig").set("shift", "c_const/optWvl[m]");
    model.study("om").feature("om_oeig").set("eigwhich", "lm");
    model.study("om").feature("om_oeig").set("eigunit", "Hz");
    model.study("om").feature("om_oeig").setSolveFor("/physics/ewfd", true);
    model.study("om").feature("om_oeig").setSolveFor("/physics/smech", false);
    model.study("om").create("om_meig", "Eigenfrequency");
    model.study("om").feature("om_meig").label("Eigenfrequency (mech)");
    model.study("om").feature("om_meig").set("eigsolver", "arpack");
    model.study("om").feature("om_meig").set("eigmethod", "manual");
    model.study("om").feature("om_meig").set("neigsactive", true);
    model.study("om").feature("om_meig").set("neigs", "neigs");
    model.study("om").feature("om_meig").set("shiftactive", true);
    model.study("om").feature("om_meig").set("shift", "mechFreq");
    model.study("om").feature("om_meig").set("eigwhich", "lm");
    model.study("om").feature("om_meig").set("eigunit", "Hz");
    model.study("om").feature("om_meig").setSolveFor("/physics/ewfd", false);
    model.study("om").feature("om_meig").setSolveFor("/physics/smech", true);

    model.sol().create("sol1");
    model.sol("sol1").study("om");
    model.sol("sol1").attach("om");
    model.sol("sol1").label("Eigenmode Solver: om");
    model.sol("sol1").create("om_osol_st", "StudyStep");
    model.sol("sol1").feature("om_osol_st").set("study", "om");
    model.sol("sol1").feature("om_osol_st").set("studystep", "om_oeig");
    model.sol("sol1").create("om_osol_v", "Variables");
    model.sol("sol1").feature("om_osol_v").set("control", "om_oeig");
    model.sol("sol1").create("om_osol_e", "Eigenvalue");
    model.sol("sol1").feature("om_osol_e").set("control", "om_oeig");
    model.sol("sol1").feature("om_osol_e").set("eigref", "c_const/optWvl[m]");
    model.sol("sol1").feature("om_osol_e").feature("aDef").set("complexfun", true);
    model.sol("sol1").feature("om_osol_e").feature("aDef").set("cachepattern", false);
    model.sol("sol1").feature("om_osol_e").feature("dDef").active(true);
    model.sol("sol1").feature("om_osol_e").feature("dDef").set("linsolver", "pardiso");
    model.sol("sol1").create("su1", "StoreSolution");
    model.sol("sol1").study("om");
    model.sol("sol1").attach("om");
    model.sol("sol1").create("om_msol_st", "StudyStep");
    model.sol("sol1").feature("om_msol_st").set("study", "om");
    model.sol("sol1").feature("om_msol_st").set("studystep", "om_meig");
    model.sol("sol1").create("om_msol_v", "Variables");
    model.sol("sol1").feature("om_msol_v").set("control", "om_meig");
    model.sol("sol1").create("om_msol_e", "Eigenvalue");
    model.sol("sol1").feature("om_msol_e").set("control", "om_meig");
    model.sol("sol1").feature("om_msol_e").set("eigref", "mechFreq");
    model.sol("sol1").runAll();
    model.sol("sol2").tag("om_osol");
    model.sol("sol1").tag("om_msol");

    model.param().set("mecsol", "om_msol", "solver name for smech");
    model.param().set("optsol", "om_osol", "solver name for ewfd");

    model
         .label("omcrect_th344_a558_w763_hx190_hy591_nt18_nd8_hc1_md0.2044_ob2.1528_tn3_mx1my1mz1_wm8.00GHz_ox-1oy-1oz1_wo1550nm.mph");

    model.component("compt").geom("geom").run("rectBeamHoles");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature().duplicate("rect1", "rect");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature().move("rect1", 36);
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("rect1")
         .set("size", new String[]{"rPMLCyl", "w"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("rect1")
         .set("pos", new String[]{"beamLen", "-w/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().run("rect1");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature().duplicate("rect2", "rect1");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("rect2")
         .set("pos", new String[]{"-beamLen-rPMLCyl", "-w/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().run("rect2");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("RectMinHoles")
         .set("formula", "rect1+rect2+rect - h0 - h1 - hm1 - h2 - hm2 - h3 - hm3 - h4 - hm4 - h5 - hm5 - h6 - hm6 - h7 - hm7 - h8 - hm8 - h9 - hm9 - h10 - hm10 - h11 - hm11 - h12 - hm12 - h13 - hm13 - h14 - hm14 - h15 - hm15 - h16 - hm16 - h17 - hm17");
    model.component("compt").geom("geom").feature("inplaneWP").geom().run("RectMinHoles");
    model.component("compt").geom("geom").feature("inplaneWP").geom().run("RectMinHoles");
    model.component("compt").geom("geom").run("rectBeamHoles");

    model.component("compt").coordSystem().create("pml1", "PML");

    model.component("compt").geom("geom").run();
    model.component("compt").geom("geom").feature("cylWP").active(false);
    model.component("compt").geom("geom").feature("PMLCyl").active(false);
    model.component("compt").geom("geom").feature("fullBeamCyl").active(false);
    model.component("compt").geom("geom").feature("symblk").active(false);
    model.component("compt").geom("geom").feature("rectsymBeamHoles").active(false);
    model.component("compt").geom("geom").run();

    model.component("compt").coordSystem("pml1").selection().set(1, 3);
    model.component("compt").coordSystem("pml1").set("wavelengthSource", "smech");
    model.component("compt").coordSystem("pml1").set("wavelengthSourceType", "fromPhysics");

    model.component("compt").physics("ewfd").active(false);
    model.component("compt").physics("smech").selection().all();

    model.component("compt").mesh("compt_mesh").automatic(false);
    model.component("compt").mesh("compt_mesh").feature().remove("size1");
    model.component("compt").mesh("compt_mesh").feature("size").set("custom", false);
    model.component("compt").mesh("compt_mesh").feature("ftet1").selection().geom("geom", 3);
    model.component("compt").mesh("compt_mesh").feature("ftet1").selection().set(2);
    model.component("compt").mesh("compt_mesh").run("ftet1");
    model.component("compt").mesh("compt_mesh").create("swe1", "Sweep");
    model.component("compt").mesh("compt_mesh").feature("swe1").selection().geom("geom", 3);
    model.component("compt").mesh("compt_mesh").feature("swe1").selection().set(1, 3);
    model.component("compt").mesh("compt_mesh").feature("swe1").set("facemethod", "quad");
    model.component("compt").mesh("compt_mesh").run("swe1");
    model.component("compt").mesh("compt_mesh").feature("swe1").set("facemethod", "auto");
    model.component("compt").mesh("compt_mesh").run("swe1");
    model.component("compt").mesh("compt_mesh").run("swe1");
    model.component("compt").mesh("compt_mesh").feature("swe1").set("facemethod", "quad");
    model.component("compt").mesh("compt_mesh").run("swe1");

    model.component("compt").coordSystem("pml1").set("wavelengthSourceType", "userDefined");
    model.component("compt").coordSystem("pml1").set("typicalWavelength", "1.2E4/mechFreq");

    model.component("compt").mesh("compt_mesh").run("swe1");

    model.component("compt").coordSystem("pml1").set("PMLgamma", "3");

    model.component("compt").mesh("compt_mesh").run("swe1");
    model.component("compt").mesh("compt_mesh").run();
    model.component("compt").mesh("compt_mesh").feature("size").set("hauto", 3);
    model.component("compt").mesh("compt_mesh").run("size");
    model.component("compt").mesh("compt_mesh").run();
    model.component("compt").mesh("compt_mesh").feature("size").set("hauto", 2);
    model.component("compt").mesh("compt_mesh").run();

    model.component("compt").geom("geom").feature("cylWP").active(true);
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl")
         .set("size", new String[]{"(beamLen+rPMLCyl)*2", "rPMLCyl"});
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl")
         .set("pos", new String[]{"-beamLen-rPMLCyl", "0"});
    model.component("compt").geom("geom").feature("cylWP").geom().run("cylPl");
    model.component("compt").geom("geom").feature("PMLCyl").active(true);
    model.component("compt").geom("geom").run("PMLCyl");
    model.component("compt").geom("geom").run("fullBeamCyl");
    model.component("compt").geom("geom").feature("fullBeamCyl").active(true);
    model.component("compt").geom("geom").run("fullBeamCyl");
    model.component("compt").geom("geom").feature("symblk").active(true);
    model.component("compt").geom("geom").feature("symblk").setIndex("size", "2*(beamLen+rPMLCyl)", 0);
    model.component("compt").geom("geom").run("symblk");
    model.component("compt").geom("geom").feature("rectsymBeamHoles").active(true);
    model.component("compt").geom("geom").run("rectsymBeamHoles");

    model.component("compt").view("view1").hideObjects().create("hide1");
    model.component("compt").view("view1").hideObjects("hide1").init(3);
    model.component("compt").view("view1").hideObjects("hide1").add("rectsymBeamHoles", 1);

    model.component("compt").geom("geom").run();

    model.component("compt").physics("ewfd").active(true);

    model.component("compt").view("view1").hideObjects().clear();
    model.component("compt").view("view1").hideEntities().clear();

    model.component("compt").selection("sel_xend").set("xmin", "beamLen+rPMLCyl-stol");
    model.component("compt").selection("sel_xend").set("xmax", "beamLen+rPMLCyl+stol");
    model.component("compt").selection("sel_xend").set("xmin", "beamLen-stol");
    model.component("compt").selection("sel_xend").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_ysym").set("xmax", "beamLen+rPMLCyl+stol");
    model.component("compt").selection("sel_NBdom").set("xmax", "beamLen+rPMLCyl+stol");
    model.component("compt").selection("sel_xend").set("xmin", "beamLen+rPMLCyl-stol");
    model.component("compt").selection("sel_xend").set("xmax", "beamLen+rPMLCyl+stol");
    model.component("compt").selection("sel_zsym").set("xmax", "beamLen+rPMLCyl+stol");

    return model;
  }

  public static Model run4(Model model) {
    model.component("compt").selection("sel_cyl_xend").set("xmin", "beamLen+rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_xend").set("xmax", "beamLen+rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_ysym").set("xmax", "beamLen+rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_zsym").set("xmax", "beamLen+rPMLCyl+stol");

    model.component("compt").mesh("compt_mesh").feature("ftet1").problem("info").set("coordsel", "8");
    model.component("compt").mesh("compt_mesh").feature("size").set("hauto", 3);
    model.component("compt").mesh("compt_mesh").run();

    model.component("compt").physics("smech").feature("fixedBCs").active(false);

    model.study("om").feature("om_oeig").active(false);
    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result().create("pg1", "PlotGroup3D");
    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{5});
    model.result("pg1").create("vol1", "Volume");
    model.result("pg1").feature("vol1").set("expr", "solid.disp");
    model.result("pg1").feature("vol1").create("def1", "Deform");
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{1});
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepFirst(0);
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").feature("vol1").set("expr", "log(solid.disp)");
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepFirst(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepFirst(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").set("rangecoloractive", true);
    model.result("pg1").feature("vol1").set("rangecolormax", 2);
    model.result("pg1").feature("vol1").set("rangecolormin", -10);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepFirst(0);
    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{5});
    model.result("pg1").run();

    model.study("om").feature("om_meig").active(false);
    model.study("om").feature("om_oeig").active(true);
    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg1").run();

    model.component("compt").mesh("compt_mesh").feature("ftet1").selection().set(1, 2);

    model.component("compt").geom("geom").feature("cylWP").geom().feature().duplicate("cylPl1", "cylPl");
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl1")
         .set("size", new String[]{"(rPMLCyl)*2", "rPMLCyl"});
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl")
         .set("size", new String[]{"(beamLen)*2", "rPMLCyl"});
    model.component("compt").geom("geom").feature("cylWP").geom().run("cylPl1");
    model.component("compt").geom("geom").feature("cylWP").geom().create("co1", "Compose");
    model.component("compt").geom("geom").feature("cylWP").geom().run("cylPl1");
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl")
         .set("pos", new String[]{"-beamLen", "0"});
    model.component("compt").geom("geom").feature("cylWP").geom().run("cylPl");
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl1")
         .set("size", new String[]{"(rPMLCyl)", "rPMLCyl"});
    model.component("compt").geom("geom").feature("cylWP").geom().run("cylPl1");
    model.component("compt").geom("geom").feature("cylWP").geom().feature().duplicate("cylPl2", "cylPl1");
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl2")
         .set("pos", new String[]{"beamLen+rPMLCyl", "0"});
    model.component("compt").geom("geom").feature("cylWP").geom().run("cylPl2");
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl2")
         .set("pos", new String[]{"beamLen", "0"});
    model.component("compt").geom("geom").feature("cylWP").geom().run("cylPl2");
    model.component("compt").geom("geom").feature("cylWP").geom().feature("co1").selection("input")
         .set("cylPl", "cylPl1", "cylPl2");
    model.component("compt").geom("geom").feature("cylWP").geom().feature("co1")
         .set("formula", "cylPl+cylPl1+cylPl2");
    model.component("compt").geom("geom").feature("cylWP").geom().run("co1");
    model.component("compt").geom("geom").run("PMLCyl");
    model.component("compt").geom("geom").run("symblk");
    model.component("compt").geom("geom").run("rectsymBeamHoles");
    model.component("compt").geom("geom").run();

    model.component("compt").coordSystem("pml1").selection().set(3, 4);

    model.component("compt").physics("smech").selection().named("sel_NBdom");
    model.component("compt").physics("ewfd").feature("sctr1").selection().set(4);

    model.component("compt").mesh("compt_mesh").feature("swe1").selection().set(3, 4);
    model.component("compt").mesh("compt_mesh").feature("ftet1").selection().set(1, 2);
    model.component("compt").mesh("compt_mesh").run("ftet1");
    model.component("compt").mesh("compt_mesh").run("swe1");

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg1").run();
    model.result("pg1").active(false);
    model.result().create("pg2", "PlotGroup3D");
    model.result("pg2").run();
    model.result("pg2").set("data", "dset1");
    model.result("pg2").create("vol1", "Volume");
    model.result("pg2").feature().remove("vol1");
    model.result("pg2").run();
    model.result("pg2").create("mslc1", "Multislice");
    model.result("pg2").feature("mslc1").set("multiplanexmethod", "coord");
    model.result("pg2").feature("mslc1").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg2").feature("mslc1").set("multiplaneymethod", "coord");
    model.result("pg2").feature("mslc1").set("ycoord", 0);
    model.result("pg2").feature("mslc1").set("multiplanezmethod", "coord");
    model.result("pg2").feature("mslc1").set("zcoord", 0);
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("looplevel", new int[]{2});
    model.result("pg2").run();
    model.result("pg2").set("data", "dset2");
    model.result("pg2").run();
    model.result("pg2").set("looplevel", new int[]{1});
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("rangecoloractive", true);
    model.result("pg2").feature("mslc1").set("rangecolormax", "3.963661379269142E6");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("rangecolormax", 3.963661379269142E7);
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("rangecolormax", 2.0E65);

    model.component("compt").coordSystem("pml1").selection().set(3);
    model.component("compt").coordSystem().duplicate("pml2", "pml1");
    model.component("compt").coordSystem("pml2").selection().set(4);
    model.component("compt").coordSystem("pml2").set("typicalWavelength", "optWvl");
    model.component("compt").coordSystem("pml2").set("stretchingType", "userDefined");
    model.component("compt").coordSystem("pml2").set("wavelengthSourceType", "userDefined");
    model.component("compt").coordSystem("pml2").set("stretchingType", "polynomial");
    model.component("compt").coordSystem("pml1").active(false);
    model.component("compt").coordSystem("pml2").selection().set(3, 4);

    model.component("compt").mesh("compt_mesh").run();

    model.sol("om_msol").runAll();

    model.result("pg2").run();
    model.result("pg2").set("data", "dset1");
    model.result("pg2").run();

    model.component("compt").view("view1").hideEntities().create("hide1");
    model.component("compt").view("view1").hideEntities("hide1").geom(3);
    model.component("compt").view("view1").hideEntities("hide1").add(1);
    model.component("compt").view("view1").set("hidestatus", "showonlyhidden");
    model.component("compt").view("view1").hideObjects().clear();
    model.component("compt").view("view1").hideEntities().clear();
    model.component("compt").view("view1").set("hidestatus", "ignore");

    model.component("compt").mesh("compt_mesh").feature("swe1").set("facemethod", "auto");
    model.component("compt").mesh("compt_mesh").run("swe1");

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();

    model.component("compt").physics("ewfd").selection().set(1, 2);

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();

    model.component("compt").physics("smech").active(false);

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("rangecoloractive", false);
    model.result("pg2").feature("mslc1").set("expr", "log(ewfd.normE)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("rangecoloractive", true);
    model.result("pg2").feature("mslc1").set("rangecolormin", 0);
    model.result("pg2").feature("mslc1").set("rangecolormax", 15);
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("rangecolormax", 20);
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("rangecolormax", 60);
    model.result("pg2").run();

    model.component("compt").physics("ewfd").selection().all();
    model.component("compt").physics("ewfd").feature("sctr1").active(false);

    model.component("compt").mesh("compt_mesh").feature("swe1").set("facemethod", "quad");

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();

    model.component("compt").physics("ewfd").selection().set(1, 2);

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();
    model.result("pg2").set("looplevel", new int[]{2});
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("rangecoloractive", false);
    model.result("pg2").feature("mslc1").stepPrevious(0);
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "(ewfd.normE)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").stepNext(0);
    model.result("pg2").run();

    model.component("compt").physics("ewfd").feature("sctr1").active(true);

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();
    model.result("pg2").stepPrevious(0);
    model.result("pg2").run();

    model.component("compt").physics("ewfd").selection().set(1, 2, 3, 4);
    model.component("compt").physics("ewfd").feature("sctr1").selection().set(4, 86);

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();
    model.result("pg2").set("looplevel", new int[]{2});
    model.result("pg2").run();

    model.component("compt").view("view1").hideEntities().create("hide1");
    model.component("compt").view("view1").hideEntities("hide1").geom(2);
    model.component("compt").view("view1").hideEntities("hide1").add(4);
    model.component("compt").view("view1").hideEntities("hide1").add(4);
    model.component("compt").view("view1").hideEntities().create("hide2");
    model.component("compt").view("view1").hideEntities("hide2").geom(3);
    model.component("compt").view("view1").hideEntities("hide2").add(1);
    model.component("compt").view("view1").hideEntities("hide2").add(1);
    model.component("compt").view("view1").hideObjects().create("hide1");
    model.component("compt").view("view1").hideObjects("hide1").init(3);
    model.component("compt").view("view1").hideObjects("hide1").add("rectsymBeamHoles", 1);
    model.component("compt").view("view1").hideObjects("hide1").add("rectsymBeamHoles", 1);
    model.component("compt").view("view1").hideObjects("hide1").add("rectsymBeamHoles", 1);
    model.component("compt").view("view1").hideObjects("hide1").add("rectsymBeamHoles", 1);
    model.component("compt").view("view1").hideObjects().clear();
    model.component("compt").view("view1").set("hidestatus", "hide");
    model.component("compt").view("view1").hideObjects().create("hide1");
    model.component("compt").view("view1").hideObjects("hide1").init(3);
    model.component("compt").view("view1").hideObjects("hide1").add("rectsymBeamHoles", 1);

    model.label("omcrect_pml_ewfd.mph");

    model.component("compt").coordSystem("pml2").set("ScalingType", "Cylindrical");

    model.component("compt").mesh("compt_mesh").run();

    model.study("om").createAutoSequences("all");

    model.component("compt").coordSystem("pml2").set("ScalingType", "userDefined");
    model.component("compt").coordSystem("pml2").setIndex("d", "y", 0);

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();
    model.result("pg2").set("looplevel", new int[]{1});
    model.result("pg2").run();

    model.component("compt").coordSystem("pml2").set("directions", "2");
    model.component("compt").coordSystem("pml2").setIndex("d", "z", 1);
    model.component("compt").coordSystem("pml2").setIndex("dmax", "rPMLCyl", 0);
    model.component("compt").coordSystem("pml2").setIndex("dmax", "rPMLCyl", 1);

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();

    model.component("compt").coordSystem("pml2").set("wavelengthSourceType", "fromPhysics");
    model.component("compt").coordSystem("pml2").set("ScalingType", "Cartesian");
    model.component("compt").coordSystem("pml2").set("PMLgamma", "1");

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();

    model.component("compt").view("view1").hideObjects().clear();
    model.component("compt").view("view1").hideEntities().clear();

    model.component("compt").coordSystem("pml2").set("wavelengthSourceType", "userDefined");

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();

    model.component("compt").physics("ewfd").feature("sctr1").active(false);

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();
    model.result("pg2").set("looplevel", new int[]{2});
    model.result("pg2").run();

    model.component("compt").physics("ewfd").feature("sctr1").active(true);
    model.component("compt").physics("ewfd").feature("sctr1").selection().set(4);

    model.study("om").createAutoSequences("all");

    model.sol("om_msol").runAll();

    model.result("pg2").run();
    model.result("pg2").set("looplevel", new int[]{1});
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "(ewfd.Ey)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "log(ewfd.normE)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("rangecoloractive", true);
    model.result("pg2").feature("mslc1").set("rangecolormin", 0);
    model.result("pg2").feature("mslc1").set("rangecolormax", 40);

    model.label("omcrect_pml_ewfd.mph");

    model.result("pg2").run();

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    model = run3(model);
    run4(model);
  }

}
