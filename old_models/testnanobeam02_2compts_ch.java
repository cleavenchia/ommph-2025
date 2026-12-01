/*
 * testnanobeam02_2compts_ch.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Apr 3 2025, 15:39 by COMSOL 6.3.0.290. */
public class testnanobeam02_2compts_ch {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\testcomsoljava");

    model.label("testnanobeam02_2compts.mph");

    model.param().set("comptName", "compt", "Component name");
    model.param().set("geomName", "geom", "Geometry name");
    model.param().set("n_dims", "3", "No. of geometry dimensions");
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
    model.param().set("a", "5.8E-7", "Lattice constant");
    model.param().set("w", "9.29E-7", "Width");
    model.param().set("hx", "2.5E-7", "Hole x-diameter");
    model.param().set("hy", "5.9E-7", "Hole y-diameter");
    model.param().set("theta", "35", "Apex half-angle (for tri x-sect)");
    model.param().set("xsect", "tri", "Cross-section geometry");
    model.param().set("ntot", "14", "Total no. of holes");
    model.param().set("ndef", "7", "No. of defect holes");
    model.param().set("holeatctr", "1", "1/0 if hole/dielectric at center");
    model.param().set("maxdef", "0.2", "Maximum defect % of lattice constant");
    model.param().set("oblong", "2.2", "Oblong parameter for hole deformation");
    model.param().set("tapern", "2", "Taper function order");
    model.param().set("mecBCx", "1", "Mech BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
    model.param().set("mecBCy", "1", "Mech BC at y-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("mecBCz", "0", "Mech BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("mechFreq", "5.0E9", "Freq shift [Hz]");
    model.param().set("neigs", "10", "No. of eigenmodes to solve for");
    model.param().set("optBCx", "-1", "Opt BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
    model.param().set("optBCy", "-1", "Opt BC at y-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("optBCz", "0", "Opt BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("optWvl", "1.55E-6", "Resonance wavelength [m]");
    model.param().set("rPMLCyl", "1.5*optWvl + 0.5*w", "Radius of PML cylinder");
    model.param().set("neigsE", "1", "No. of EM eigenmodes  to solve for");
    model.param().set("oIdx", "1", "Optical eigenmode index");
    model.param().set("th", "w/(2*tan(theta*pi/180))");
    model.param().set("xsym", "1", "x-symmetry of geometry");
    model.param().set("ysym", "1", "y-symmetry of geometry");
    model.param().set("zsym", "0", "z-symmetry of geometry");
    model.param().set("symFac", "2^(xsym+ysym+zsym)", "Total no. of sectors in full structure");
    model.param().set("beamLen", "7.349428571428569E-6", "Total beam length");
    model.param().set("h0x", "0.0", "hole i = 0, x-position");
    model.param().set("h0y", "0.0", "hole i = 0, y-position");
    model.param().set("h0hx", "3.2676236018477286E-7", "hole i = 0, x-diameter");
    model.param().set("h0hy", "2.8889496313657437E-7", "hole i = 0, y-diameter");
    model.param().set("h1x", "4.663673469387755E-7", "hole i = 1, x-position");
    model.param().set("h1y", "0.0", "hole i = 1, y-position");
    model.param().set("h1hx", "3.247729413060407E-7", "hole i = 1, x-diameter");
    model.param().set("h1hy", "2.936381406408843E-7", "hole i = 1, y-diameter");
    model.param().set("h2x", "9.398367346938775E-7", "hole i = 2, x-position");
    model.param().set("h2y", "0.0", "hole i = 2, y-position");
    model.param().set("h2hx", "3.189358325461922E-7", "hole i = 2, x-diameter");
    model.param().set("h2hy", "3.0818857006769277E-7", "hole i = 2, y-diameter");
    model.param().set("h3x", "1.425142857142857E-6", "hole i = 3, x-position");
    model.param().set("h3y", "0.0", "hole i = 3, y-position");
    model.param().set("h3hx", "3.096240425605723E-7", "hole i = 3, x-diameter");
    model.param().set("h3hy", "3.335284591173353E-7", "hole i = 3, y-diameter");
    model.param().set("h4x", "1.927020408163265E-6", "hole i = 4, x-position");
    model.param().set("h4y", "0.0", "hole i = 4, y-position");
    model.param().set("h4hx", "2.9739679014446E-7", "hole i = 4, x-diameter");
    model.param().set("h4hy", "3.7136014838841174E-7", "hole i = 4, y-diameter");
    model.param().set("h5x", "2.450204081632653E-6", "hole i = 5, x-position");
    model.param().set("h5y", "0.0", "hole i = 5, y-position");
    model.param().set("h5hx", "2.82923213006814E-7", "hole i = 5, x-diameter");
    model.param().set("h5hy", "4.242050335373751E-7", "hole i = 5, y-diameter");
    model.param().set("h6x", "2.999428571428571E-6", "hole i = 6, x-position");
    model.param().set("h6y", "0.0", "hole i = 6, y-position");
    model.param().set("h6hx", "2.6690316761625304E-7", "hole i = 6, x-diameter");
    model.param().set("h6hy", "4.955438530556004E-7", "hole i = 6, y-diameter");
    model.param().set("h7x", "3.579428571428571E-6", "hole i = 7, x-position");
    model.param().set("h7y", "0.0", "hole i = 7, y-position");
    model.param().set("h7hx", "2.5E-7", "hole i = 7, x-diameter");
    model.param().set("h7hy", "5.9E-7", "hole i = 7, y-diameter");
    model.param().set("h8x", "4.1594285714285715E-6", "hole i = 8, x-position");
    model.param().set("h8y", "0.0", "hole i = 8, y-position");
    model.param().set("h8hx", "2.5E-7", "hole i = 8, x-diameter");
    model.param().set("h8hy", "5.9E-7", "hole i = 8, y-diameter");
    model.param().set("h9x", "4.739428571428571E-6", "hole i = 9, x-position");
    model.param().set("h9y", "0.0", "hole i = 9, y-position");
    model.param().set("h9hx", "2.5E-7", "hole i = 9, x-diameter");
    model.param().set("h9hy", "5.9E-7", "hole i = 9, y-diameter");
    model.param().set("h10x", "5.3194285714285705E-6", "hole i = 10, x-position");
    model.param().set("h10y", "0.0", "hole i = 10, y-position");
    model.param().set("h10hx", "2.5E-7", "hole i = 10, x-diameter");
    model.param().set("h10hy", "5.9E-7", "hole i = 10, y-diameter");
    model.param().set("h11x", "5.89942857142857E-6", "hole i = 11, x-position");
    model.param().set("h11y", "0.0", "hole i = 11, y-position");
    model.param().set("h11hx", "2.5E-7", "hole i = 11, x-diameter");
    model.param().set("h11hy", "5.9E-7", "hole i = 11, y-diameter");
    model.param().set("h12x", "6.47942857142857E-6", "hole i = 12, x-position");
    model.param().set("h12y", "0.0", "hole i = 12, y-position");
    model.param().set("h12hx", "2.5E-7", "hole i = 12, x-diameter");
    model.param().set("h12hy", "5.9E-7", "hole i = 12, y-diameter");
    model.param().set("h13x", "7.059428571428569E-6", "hole i = 13, x-position");
    model.param().set("h13y", "0.0", "hole i = 13, y-position");
    model.param().set("h13hx", "2.5E-7", "hole i = 13, x-diameter");
    model.param().set("h13hy", "5.9E-7", "hole i = 13, y-diameter");

    model.component().create("compt", true);

    model.component("compt").geom().create("geom", 3);

    model.component().create("compt1", true);

    model.component("compt1").geom().create("geom1", 3);

    model.component("compt").label("compt");
    model.component("compt1").label("compt 1");

    model.result().table().create("evl3", "Table");

    model.component("compt").mesh().create("mesh");
    model.component("compt1").mesh().create("mesh1");

    model.component("compt").geom("geom").geomRep("comsol");
    model.component("compt").geom("geom").create("beamWP", "WorkPlane");
    model.component("compt").geom("geom").feature("beamWP").set("quickz", "-th/2");
    model.component("compt").geom("geom").feature("beamWP").geom().create("rect", "Rectangle");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("rect")
         .set("size", new String[]{"beamLen", "w"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("rect")
         .set("pos", new String[]{"0", "-w/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h0", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h0")
         .set("semiaxes", new String[]{"h0hx/2", "h0hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h0")
         .set("pos", new String[]{"h0x", "h0y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h1", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h1")
         .set("semiaxes", new String[]{"h1hx/2", "h1hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h1")
         .set("pos", new String[]{"h1x", "h1y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h2", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h2")
         .set("semiaxes", new String[]{"h2hx/2", "h2hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h2")
         .set("pos", new String[]{"h2x", "h2y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h3", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h3")
         .set("semiaxes", new String[]{"h3hx/2", "h3hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h3")
         .set("pos", new String[]{"h3x", "h3y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h4", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h4")
         .set("semiaxes", new String[]{"h4hx/2", "h4hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h4")
         .set("pos", new String[]{"h4x", "h4y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h5", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h5")
         .set("semiaxes", new String[]{"h5hx/2", "h5hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h5")
         .set("pos", new String[]{"h5x", "h5y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h6", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h6")
         .set("semiaxes", new String[]{"h6hx/2", "h6hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h6")
         .set("pos", new String[]{"h6x", "h6y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h7", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h7")
         .set("semiaxes", new String[]{"h7hx/2", "h7hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h7")
         .set("pos", new String[]{"h7x", "h7y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h8", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h8")
         .set("semiaxes", new String[]{"h8hx/2", "h8hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h8")
         .set("pos", new String[]{"h8x", "h8y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h9", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h9")
         .set("semiaxes", new String[]{"h9hx/2", "h9hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h9")
         .set("pos", new String[]{"h9x", "h9y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h10", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h10")
         .set("semiaxes", new String[]{"h10hx/2", "h10hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h10")
         .set("pos", new String[]{"h10x", "h10y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h11", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h11")
         .set("semiaxes", new String[]{"h11hx/2", "h11hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h11")
         .set("pos", new String[]{"h11x", "h11y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h12", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h12")
         .set("semiaxes", new String[]{"h12hx/2", "h12hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h12")
         .set("pos", new String[]{"h12x", "h12y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h13", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h13")
         .set("semiaxes", new String[]{"h13hx/2", "h13hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h13")
         .set("pos", new String[]{"h13x", "h13y"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("beamWPComp", "Compose");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("beamWPComp")
         .set("formula", "rect - h0 - h1 - h2 - h3 - h4 - h5 - h6 - h7 - h8 - h9 - h10 - h11 - h12 - h13");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("beamWPComp").selection("input")
         .set("rect", "h0", "h1", "h2", "h3", "h4", "h5", "h6", "h7", "h8", "h9", "h10", "h11", "h12", "h13");
    model.component("compt").geom("geom").create("rectBeamHoles", "Extrude");
    model.component("compt").geom("geom").feature("rectBeamHoles").set("distance", "th");
    model.component("compt").geom("geom").feature("rectBeamHoles").selection("input").set("beamWP");
    model.component("compt").geom("geom").create("triWP", "WorkPlane");
    model.component("compt").geom("geom").feature("triWP").set("planetype", "coordinates");
    model.component("compt").geom("geom").feature("triWP")
         .set("genpoints", new double[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 1}});
    model.component("compt").geom("geom").feature("triWP").geom().create("tripoly", "Polygon");
    model.component("compt").geom("geom").feature("triWP").geom().feature("tripoly")
         .set("x", new String[]{"0", "-w/2", "w/2"});
    model.component("compt").geom("geom").feature("triWP").geom().feature("tripoly")
         .set("y", new String[]{"-th/2", "th/2", "th/2"});
    model.component("compt").geom("geom").create("triWPExt", "Extrude");
    model.component("compt").geom("geom").feature("triWPExt").set("distance", "beamLen");
    model.component("compt").geom("geom").feature("triWPExt").selection("input").set("triWP");
    model.component("compt").geom("geom").create("triBeamHoles", "Compose");
    model.component("compt").geom("geom").feature("triBeamHoles").set("formula", "triWPExt * rectBeamHoles");
    model.component("compt").geom("geom").feature("triBeamHoles").selection("input")
         .set("triWPExt", "rectBeamHoles");
    model.component("compt").geom("geom").create("cylWP", "WorkPlane");
    model.component("compt").geom("geom").feature("cylWP").set("quickplane", "xz");
    model.component("compt").geom("geom").feature("cylWP").geom().create("cylPl", "Rectangle");
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl")
         .set("size", new String[]{"beamLen", "rPMLCyl"});
    model.component("compt").geom("geom").feature("cylWP").geom().feature("cylPl").set("pos", new int[]{0, 0});
    model.component("compt").geom("geom").create("PMLCyl", "Revolve");
    model.component("compt").geom("geom").feature("PMLCyl").set("angtype", "full");
    model.component("compt").geom("geom").feature("PMLCyl").set("axis", new int[]{1, 0});
    model.component("compt").geom("geom").feature("PMLCyl").selection("input").set("cylWP");
    model.component("compt").geom("geom").create("fullBeamCyl", "Compose");
    model.component("compt").geom("geom").feature("fullBeamCyl").set("formula", "triBeamHoles + PMLCyl");
    model.component("compt").geom("geom").feature("fullBeamCyl").selection("input").set("triBeamHoles", "PMLCyl");
    model.component("compt").geom("geom").create("symblk", "Block");
    model.component("compt").geom("geom").feature("symblk")
         .set("size", new String[]{"beamLen", "2*rPMLCyl", "2*rPMLCyl"});
    model.component("compt").geom("geom").feature("symblk").set("pos", new String[]{"0", "0", "-rPMLCyl"});
    model.component("compt").geom("geom").create("trisymBeamHoles", "Compose");
    model.component("compt").geom("geom").feature("trisymBeamHoles").set("formula", "symblk * fullBeamCyl");
    model.component("compt").geom("geom").feature("trisymBeamHoles").selection("input").set("symblk", "fullBeamCyl");
    model.component("compt").geom("geom").run();
    model.component("compt1").geom("geom1").label("Geometry");
    model.component("compt1").geom("geom1").geomRep("comsol");
    model.component("compt1").geom("geom1").create("beamWP", "WorkPlane");
    model.component("compt1").geom("geom1").feature("beamWP").set("quickz", "-th/2");
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("rect", "Rectangle");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("rect")
         .set("size", new String[]{"beamLen", "w"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("rect")
         .set("pos", new String[]{"0", "-w/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h0", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h0")
         .set("semiaxes", new String[]{"h0hx/2", "h0hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h0")
         .set("pos", new String[]{"h0x", "h0y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h1", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h1")
         .set("semiaxes", new String[]{"h1hx/2", "h1hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h1")
         .set("pos", new String[]{"h1x", "h1y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h2", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h2")
         .set("semiaxes", new String[]{"h2hx/2", "h2hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h2")
         .set("pos", new String[]{"h2x", "h2y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h3", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h3")
         .set("semiaxes", new String[]{"h3hx/2", "h3hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h3")
         .set("pos", new String[]{"h3x", "h3y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h4", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h4")
         .set("semiaxes", new String[]{"h4hx/2", "h4hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h4")
         .set("pos", new String[]{"h4x", "h4y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h5", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h5")
         .set("semiaxes", new String[]{"h5hx/2", "h5hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h5")
         .set("pos", new String[]{"h5x", "h5y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h6", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h6")
         .set("semiaxes", new String[]{"h6hx/2", "h6hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h6")
         .set("pos", new String[]{"h6x", "h6y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h7", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h7")
         .set("semiaxes", new String[]{"h7hx/2", "h7hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h7")
         .set("pos", new String[]{"h7x", "h7y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h8", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h8")
         .set("semiaxes", new String[]{"h8hx/2", "h8hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h8")
         .set("pos", new String[]{"h8x", "h8y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h9", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h9")
         .set("semiaxes", new String[]{"h9hx/2", "h9hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h9")
         .set("pos", new String[]{"h9x", "h9y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h10", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h10")
         .set("semiaxes", new String[]{"h10hx/2", "h10hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h10")
         .set("pos", new String[]{"h10x", "h10y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h11", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h11")
         .set("semiaxes", new String[]{"h11hx/2", "h11hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h11")
         .set("pos", new String[]{"h11x", "h11y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h12", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h12")
         .set("semiaxes", new String[]{"h12hx/2", "h12hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h12")
         .set("pos", new String[]{"h12x", "h12y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("h13", "Ellipse");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h13")
         .set("semiaxes", new String[]{"h13hx/2", "h13hy/2"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("h13")
         .set("pos", new String[]{"h13x", "h13y"});
    model.component("compt1").geom("geom1").feature("beamWP").geom().create("beamWPComp", "Compose");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("beamWPComp")
         .set("formula", "rect - h0 - h1 - h2 - h3 - h4 - h5 - h6 - h7 - h8 - h9 - h10 - h11 - h12 - h13");
    model.component("compt1").geom("geom1").feature("beamWP").geom().feature("beamWPComp").selection("input")
         .set("rect", "h0", "h1", "h2", "h3", "h4", "h5", "h6", "h7", "h8", "h9", "h10", "h11", "h12", "h13");
    model.component("compt1").geom("geom1").create("rectBeamHoles", "Extrude");
    model.component("compt1").geom("geom1").feature("rectBeamHoles").set("distance", "th");
    model.component("compt1").geom("geom1").feature("rectBeamHoles").selection("input").set("beamWP");
    model.component("compt1").geom("geom1").create("triWP", "WorkPlane");
    model.component("compt1").geom("geom1").feature("triWP").set("planetype", "coordinates");
    model.component("compt1").geom("geom1").feature("triWP")
         .set("genpoints", new double[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 1}});
    model.component("compt1").geom("geom1").feature("triWP").geom().create("tripoly", "Polygon");
    model.component("compt1").geom("geom1").feature("triWP").geom().feature("tripoly")
         .set("x", new String[]{"0", "-w/2", "w/2"});
    model.component("compt1").geom("geom1").feature("triWP").geom().feature("tripoly")
         .set("y", new String[]{"-th/2", "th/2", "th/2"});
    model.component("compt1").geom("geom1").create("triWPExt", "Extrude");
    model.component("compt1").geom("geom1").feature("triWPExt").set("distance", "beamLen");
    model.component("compt1").geom("geom1").feature("triWPExt").selection("input").set("triWP");
    model.component("compt1").geom("geom1").create("triBeamHoles", "Compose");
    model.component("compt1").geom("geom1").feature("triBeamHoles").set("formula", "triWPExt * rectBeamHoles");
    model.component("compt1").geom("geom1").feature("triBeamHoles").selection("input")
         .set("triWPExt", "rectBeamHoles");
    model.component("compt1").geom("geom1").create("cylWP", "WorkPlane");
    model.component("compt1").geom("geom1").feature("cylWP").set("quickplane", "xz");
    model.component("compt1").geom("geom1").feature("cylWP").geom().create("cylPl", "Rectangle");
    model.component("compt1").geom("geom1").feature("cylWP").geom().feature("cylPl")
         .set("size", new String[]{"beamLen", "rPMLCyl"});
    model.component("compt1").geom("geom1").feature("cylWP").geom().feature("cylPl").set("pos", new int[]{0, 0});
    model.component("compt1").geom("geom1").create("PMLCyl", "Revolve");
    model.component("compt1").geom("geom1").feature("PMLCyl").set("angtype", "full");
    model.component("compt1").geom("geom1").feature("PMLCyl").set("axis", new int[]{1, 0});
    model.component("compt1").geom("geom1").feature("PMLCyl").selection("input").set("cylWP");
    model.component("compt1").geom("geom1").create("fullBeamCyl", "Compose");
    model.component("compt1").geom("geom1").feature("fullBeamCyl").set("formula", "triBeamHoles + PMLCyl");
    model.component("compt1").geom("geom1").feature("fullBeamCyl").selection("input").set("triBeamHoles", "PMLCyl");
    model.component("compt1").geom("geom1").create("symblk", "Block");
    model.component("compt1").geom("geom1").feature("symblk")
         .set("size", new String[]{"beamLen", "2*rPMLCyl", "2*rPMLCyl"});
    model.component("compt1").geom("geom1").feature("symblk").set("pos", new String[]{"0", "0", "-rPMLCyl"});
    model.component("compt1").geom("geom1").create("trisymBeamHoles", "Compose");
    model.component("compt1").geom("geom1").feature("trisymBeamHoles").set("formula", "symblk * fullBeamCyl");
    model.component("compt1").geom("geom1").feature("trisymBeamHoles").selection("input")
         .set("symblk", "fullBeamCyl");
    model.component("compt1").geom("geom1").create("mir1", "Mirror");
    model.component("compt1").geom("geom1").feature("mir1").set("keep", true);
    model.component("compt1").geom("geom1").feature("mir1").set("axis", new int[]{1, 0, 0});
    model.component("compt1").geom("geom1").feature("mir1").set("propagatesel", false);
    model.component("compt1").geom("geom1").feature("mir1").selection("input").set("trisymBeamHoles");
    model.component("compt1").geom("geom1").create("mir2", "Mirror");
    model.component("compt1").geom("geom1").feature("mir2").set("keep", true);
    model.component("compt1").geom("geom1").feature("mir2").set("axis", new int[]{0, 1, 0});
    model.component("compt1").geom("geom1").feature("mir2").set("propagatesel", false);
    model.component("compt1").geom("geom1").feature("mir2").selection("input").set("mir1", "trisymBeamHoles");
    model.component("compt1").geom("geom1").run();
    model.component("compt1").geom("geom1").run("fin");

    model.component("compt").selection().create("sel_dom", "Explicit");
    model.component("compt").selection("sel_dom").all();
    model.component("compt").selection().create("sel_bnd", "Adjacent");
    model.component("compt").selection().create("sel_NBdom", "Box");
    model.component("compt").selection().create("sel_NBbnd", "Adjacent");
    model.component("compt").selection().create("sel_xsym", "Box");
    model.component("compt").selection("sel_xsym").set("entitydim", 2);
    model.component("compt").selection().create("sel_xend", "Box");
    model.component("compt").selection("sel_xend").set("entitydim", 2);
    model.component("compt").selection().create("sel_ysym", "Box");
    model.component("compt").selection("sel_ysym").set("entitydim", 2);
    model.component("compt").selection().create("sel_zsym", "Box");
    model.component("compt").selection("sel_zsym").set("entitydim", 2);
    model.component("compt").selection().create("sel_CylDom", "Difference");
    model.component("compt").selection().create("sel_CylBnd", "Adjacent");
    model.component("compt").selection().create("sel_cyl_xsym", "Box");
    model.component("compt").selection("sel_cyl_xsym").set("entitydim", 2);
    model.component("compt").selection().create("sel_cyl_xend", "Box");
    model.component("compt").selection("sel_cyl_xend").set("entitydim", 2);
    model.component("compt").selection().create("sel_cyl_ysym", "Box");
    model.component("compt").selection("sel_cyl_ysym").set("entitydim", 2);
    model.component("compt").selection().create("sel_cyl_zsym", "Box");
    model.component("compt").selection("sel_cyl_zsym").set("entitydim", 2);
    model.component("compt").selection().create("sel_CylCurvBnd", "Difference");
    model.component("compt").selection("sel_CylCurvBnd").set("entitydim", 2);
    model.component("compt").selection().create("sel_symBC", "Union");
    model.component("compt").selection("sel_symBC").set("entitydim", 2);
    model.component("compt").selection().create("sel_fixedBC", "Union");
    model.component("compt").selection("sel_fixedBC").set("entitydim", 2);
    model.component("compt").selection().create("sel_PECBC", "Union");
    model.component("compt").selection("sel_PECBC").set("entitydim", 2);
    model.component("compt").selection().create("sel_scatBC", "Union");
    model.component("compt").selection("sel_scatBC").set("entitydim", 2);
    model.component("compt").selection().create("sel_MB", "Difference");
    model.component("compt").selection("sel_MB").set("entitydim", 2);
    model.component("compt1").selection().create("sel_dom1", "Explicit");
    model.component("compt1").selection("sel_dom1").all();
    model.component("compt1").selection().create("sel_bnd1", "Adjacent");
    model.component("compt1").selection().create("sel_NBdom1", "Box");
    model.component("compt1").selection().create("sel_NBbnd1", "Adjacent");
    model.component("compt1").selection().create("sel_xsym1", "Box");
    model.component("compt1").selection("sel_xsym1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_xend1", "Box");
    model.component("compt1").selection("sel_xend1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_ysym1", "Box");
    model.component("compt1").selection("sel_ysym1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_zsym1", "Box");
    model.component("compt1").selection("sel_zsym1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_CylDom1", "Difference");
    model.component("compt1").selection().create("sel_CylBnd1", "Adjacent");
    model.component("compt1").selection().create("sel_cyl_xsym1", "Box");
    model.component("compt1").selection("sel_cyl_xsym1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_cyl_xend1", "Box");
    model.component("compt1").selection("sel_cyl_xend1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_cyl_ysym1", "Box");
    model.component("compt1").selection("sel_cyl_ysym1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_cyl_zsym1", "Box");

    return model;
  }

  public static Model run2(Model model) {
    model.component("compt1").selection("sel_cyl_zsym1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_CylCurvBnd1", "Difference");
    model.component("compt1").selection("sel_CylCurvBnd1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_symBC1", "Union");
    model.component("compt1").selection("sel_symBC1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_fixedBC1", "Union");
    model.component("compt1").selection("sel_fixedBC1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_PECBC1", "Union");
    model.component("compt1").selection("sel_PECBC1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_scatBC1", "Union");
    model.component("compt1").selection("sel_scatBC1").set("entitydim", 2);
    model.component("compt1").selection().create("sel_MB1", "Difference");
    model.component("compt1").selection("sel_MB1").set("entitydim", 2);
    model.component("compt").selection("sel_dom").label("All domains");
    model.component("compt").selection("sel_bnd").label("All boundaries");
    model.component("compt").selection("sel_bnd").set("input", new String[]{"sel_dom"});
    model.component("compt").selection("sel_NBdom").label("Nanobeam domain");
    model.component("compt").selection("sel_NBdom").set("xmin", "-stol");
    model.component("compt").selection("sel_NBdom").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_NBdom").set("ymin", "-w/2-stol");
    model.component("compt").selection("sel_NBdom").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_NBdom").set("zmin", "-th/2-stol");
    model.component("compt").selection("sel_NBdom").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_NBdom").set("condition", "allvertices");
    model.component("compt").selection("sel_NBbnd").label("Nanobeam boundaries");
    model.component("compt").selection("sel_NBbnd").set("input", new String[]{"sel_NBdom"});
    model.component("compt").selection("sel_xsym").label("x-sym plane");
    model.component("compt").selection("sel_xsym").set("inputent", "selections");
    model.component("compt").selection("sel_xsym").set("input", new String[]{"sel_NBbnd"});
    model.component("compt").selection("sel_xsym").set("xmin", "-stol");
    model.component("compt").selection("sel_xsym").set("xmax", "stol");
    model.component("compt").selection("sel_xsym").set("ymin", "-w/2-stol");
    model.component("compt").selection("sel_xsym").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_xsym").set("zmin", "-th/2-stol");
    model.component("compt").selection("sel_xsym").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_xsym").set("condition", "allvertices");
    model.component("compt").selection("sel_xend").label("x-end plane");
    model.component("compt").selection("sel_xend").set("inputent", "selections");
    model.component("compt").selection("sel_xend").set("input", new String[]{"sel_NBbnd"});
    model.component("compt").selection("sel_xend").set("xmin", "beamLen-stol");
    model.component("compt").selection("sel_xend").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_xend").set("ymin", "-w/2-stol");
    model.component("compt").selection("sel_xend").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_xend").set("zmin", "-th/2-stol");
    model.component("compt").selection("sel_xend").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_xend").set("condition", "allvertices");
    model.component("compt").selection("sel_ysym").label("y-sym plane");
    model.component("compt").selection("sel_ysym").set("inputent", "selections");
    model.component("compt").selection("sel_ysym").set("input", new String[]{"sel_NBbnd"});
    model.component("compt").selection("sel_ysym").set("xmin", "-stol");
    model.component("compt").selection("sel_ysym").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_ysym").set("ymin", "-stol");
    model.component("compt").selection("sel_ysym").set("ymax", "stol");
    model.component("compt").selection("sel_ysym").set("zmin", "-th/2-stol");
    model.component("compt").selection("sel_ysym").set("zmax", "th/2+stol");
    model.component("compt").selection("sel_ysym").set("condition", "allvertices");
    model.component("compt").selection("sel_zsym").label("z-sym plane");
    model.component("compt").selection("sel_zsym").set("inputent", "selections");
    model.component("compt").selection("sel_zsym").set("input", new String[]{"sel_NBbnd"});
    model.component("compt").selection("sel_zsym").set("xmin", "-stol");
    model.component("compt").selection("sel_zsym").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_zsym").set("ymin", "-w/2-stol");
    model.component("compt").selection("sel_zsym").set("ymax", "w/2+stol");
    model.component("compt").selection("sel_zsym").set("zmin", "-stol");
    model.component("compt").selection("sel_zsym").set("zmax", "stol");
    model.component("compt").selection("sel_zsym").set("condition", "allvertices");
    model.component("compt").selection("sel_CylDom").label("PML Cylinder domain (excluding nanobeam)");
    model.component("compt").selection("sel_CylDom").set("add", new String[]{"sel_dom"});
    model.component("compt").selection("sel_CylDom").set("subtract", new String[]{"sel_NBdom"});
    model.component("compt").selection("sel_CylBnd").label("PML Cylinder boundaries (excluding nanobeam)");
    model.component("compt").selection("sel_CylBnd").set("input", new String[]{"sel_CylDom"});
    model.component("compt").selection("sel_cyl_xsym").label("x-sym PML cyl plane");
    model.component("compt").selection("sel_cyl_xsym").set("inputent", "selections");
    model.component("compt").selection("sel_cyl_xsym").set("input", new String[]{"sel_CylBnd"});
    model.component("compt").selection("sel_cyl_xsym").set("xmin", "-stol");
    model.component("compt").selection("sel_cyl_xsym").set("xmax", "stol");
    model.component("compt").selection("sel_cyl_xsym").set("ymin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_xsym").set("ymax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_xsym").set("zmin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_xsym").set("zmax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_xsym").set("condition", "allvertices");
    model.component("compt").selection("sel_cyl_xend").label("x-end PML cyl plane");
    model.component("compt").selection("sel_cyl_xend").set("inputent", "selections");
    model.component("compt").selection("sel_cyl_xend").set("input", new String[]{"sel_CylBnd"});
    model.component("compt").selection("sel_cyl_xend").set("xmin", "beamLen-stol");
    model.component("compt").selection("sel_cyl_xend").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_cyl_xend").set("ymin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_xend").set("ymax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_xend").set("zmin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_xend").set("zmax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_xend").set("condition", "allvertices");
    model.component("compt").selection("sel_cyl_ysym").label("y-sym PML cyl plane");
    model.component("compt").selection("sel_cyl_ysym").set("inputent", "selections");
    model.component("compt").selection("sel_cyl_ysym").set("input", new String[]{"sel_CylBnd"});
    model.component("compt").selection("sel_cyl_ysym").set("xmin", "-stol");
    model.component("compt").selection("sel_cyl_ysym").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_cyl_ysym").set("ymin", "-stol");
    model.component("compt").selection("sel_cyl_ysym").set("ymax", "stol");
    model.component("compt").selection("sel_cyl_ysym").set("zmin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_ysym").set("zmax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_ysym").set("condition", "allvertices");
    model.component("compt").selection("sel_cyl_zsym").label("z-sym PML cyl plane");
    model.component("compt").selection("sel_cyl_zsym").set("inputent", "selections");
    model.component("compt").selection("sel_cyl_zsym").set("input", new String[]{"sel_CylBnd"});
    model.component("compt").selection("sel_cyl_zsym").set("xmin", "-stol");
    model.component("compt").selection("sel_cyl_zsym").set("xmax", "beamLen+stol");
    model.component("compt").selection("sel_cyl_zsym").set("ymin", "-rPMLCyl-stol");
    model.component("compt").selection("sel_cyl_zsym").set("ymax", "rPMLCyl+stol");
    model.component("compt").selection("sel_cyl_zsym").set("zmin", "-stol");
    model.component("compt").selection("sel_cyl_zsym").set("zmax", "stol");
    model.component("compt").selection("sel_cyl_zsym").set("condition", "allvertices");
    model.component("compt").selection("sel_CylCurvBnd").label("PML Cylinder curved boundaries");
    model.component("compt").selection("sel_CylCurvBnd").set("add", new String[]{"sel_CylBnd"});
    model.component("compt").selection("sel_CylCurvBnd")
         .set("subtract", new String[]{"sel_NBbnd", "sel_cyl_xend", "sel_cyl_xsym", "sel_cyl_ysym", "sel_cyl_zsym"});
    model.component("compt").selection("sel_symBC").label("Symmetry BC planes");
    model.component("compt").selection("sel_symBC").set("input", new String[]{"sel_xsym", "sel_ysym"});
    model.component("compt").selection("sel_fixedBC").label("Fixed BC planes");
    model.component("compt").selection("sel_fixedBC").set("input", new String[]{"sel_xend"});
    model.component("compt").selection("sel_PECBC").label("PEC BC planes");
    model.component("compt").selection("sel_PECBC")
         .set("input", new String[]{"sel_xsym", "sel_cyl_xsym", "sel_ysym", "sel_cyl_ysym"});
    model.component("compt").selection("sel_scatBC").label("Scattering BC planes");
    model.component("compt").selection("sel_scatBC")
         .set("input", new String[]{"sel_xend", "sel_cyl_xend", "sel_CylCurvBnd"});
    model.component("compt").selection("sel_MB").label("Moving boundaries (OM)");
    model.component("compt").selection("sel_MB").set("add", new String[]{"sel_NBbnd"});
    model.component("compt").selection("sel_MB").set("subtract", new String[]{"sel_xsym", "sel_ysym", "sel_zsym"});
    model.component("compt1").selection("sel_dom1").label("All domains");
    model.component("compt1").selection("sel_bnd1").label("All boundaries");
    model.component("compt1").selection("sel_bnd1").set("input", new String[]{"sel_dom1"});
    model.component("compt1").selection("sel_NBdom1").label("Nanobeam domain");
    model.component("compt1").selection("sel_NBdom1").set("xmin", "-stol");
    model.component("compt1").selection("sel_NBdom1").set("xmax", "beamLen+stol");
    model.component("compt1").selection("sel_NBdom1").set("ymin", "-w/2-stol");
    model.component("compt1").selection("sel_NBdom1").set("ymax", "w/2+stol");
    model.component("compt1").selection("sel_NBdom1").set("zmin", "-th/2-stol");
    model.component("compt1").selection("sel_NBdom1").set("zmax", "th/2+stol");
    model.component("compt1").selection("sel_NBdom1").set("condition", "allvertices");
    model.component("compt1").selection("sel_NBbnd1").label("Nanobeam boundaries");
    model.component("compt1").selection("sel_NBbnd1").set("input", new String[]{"sel_NBdom1"});
    model.component("compt1").selection("sel_xsym1").label("x-sym plane");
    model.component("compt1").selection("sel_xsym1").set("inputent", "selections");
    model.component("compt1").selection("sel_xsym1").set("input", new String[]{"sel_NBbnd1"});
    model.component("compt1").selection("sel_xsym1").set("xmin", "-stol");
    model.component("compt1").selection("sel_xsym1").set("xmax", "stol");
    model.component("compt1").selection("sel_xsym1").set("ymin", "-w/2-stol");
    model.component("compt1").selection("sel_xsym1").set("ymax", "w/2+stol");
    model.component("compt1").selection("sel_xsym1").set("zmin", "-th/2-stol");
    model.component("compt1").selection("sel_xsym1").set("zmax", "th/2+stol");
    model.component("compt1").selection("sel_xsym1").set("condition", "allvertices");
    model.component("compt1").selection("sel_xend1").label("x-end plane");
    model.component("compt1").selection("sel_xend1").set("inputent", "selections");
    model.component("compt1").selection("sel_xend1").set("input", new String[]{"sel_NBbnd1"});
    model.component("compt1").selection("sel_xend1").set("xmin", "beamLen-stol");
    model.component("compt1").selection("sel_xend1").set("xmax", "beamLen+stol");
    model.component("compt1").selection("sel_xend1").set("ymin", "-w/2-stol");
    model.component("compt1").selection("sel_xend1").set("ymax", "w/2+stol");
    model.component("compt1").selection("sel_xend1").set("zmin", "-th/2-stol");
    model.component("compt1").selection("sel_xend1").set("zmax", "th/2+stol");
    model.component("compt1").selection("sel_xend1").set("condition", "allvertices");
    model.component("compt1").selection("sel_ysym1").label("y-sym plane");
    model.component("compt1").selection("sel_ysym1").set("inputent", "selections");
    model.component("compt1").selection("sel_ysym1").set("input", new String[]{"sel_NBbnd1"});
    model.component("compt1").selection("sel_ysym1").set("xmin", "-stol");
    model.component("compt1").selection("sel_ysym1").set("xmax", "beamLen+stol");
    model.component("compt1").selection("sel_ysym1").set("ymin", "-stol");
    model.component("compt1").selection("sel_ysym1").set("ymax", "stol");
    model.component("compt1").selection("sel_ysym1").set("zmin", "-th/2-stol");
    model.component("compt1").selection("sel_ysym1").set("zmax", "th/2+stol");
    model.component("compt1").selection("sel_ysym1").set("condition", "allvertices");
    model.component("compt1").selection("sel_zsym1").label("z-sym plane");
    model.component("compt1").selection("sel_zsym1").set("inputent", "selections");
    model.component("compt1").selection("sel_zsym1").set("input", new String[]{"sel_NBbnd1"});
    model.component("compt1").selection("sel_zsym1").set("xmin", "-stol");
    model.component("compt1").selection("sel_zsym1").set("xmax", "beamLen+stol");
    model.component("compt1").selection("sel_zsym1").set("ymin", "-w/2-stol");
    model.component("compt1").selection("sel_zsym1").set("ymax", "w/2+stol");
    model.component("compt1").selection("sel_zsym1").set("zmin", "-stol");
    model.component("compt1").selection("sel_zsym1").set("zmax", "stol");
    model.component("compt1").selection("sel_zsym1").set("condition", "allvertices");
    model.component("compt1").selection("sel_CylDom1").label("PML Cylinder domain (excluding nanobeam)");
    model.component("compt1").selection("sel_CylDom1").set("add", new String[]{"sel_dom1"});
    model.component("compt1").selection("sel_CylDom1").set("subtract", new String[]{"sel_NBdom1"});
    model.component("compt1").selection("sel_CylBnd1").label("PML Cylinder boundaries (excluding nanobeam)");
    model.component("compt1").selection("sel_CylBnd1").set("input", new String[]{"sel_CylDom1"});
    model.component("compt1").selection("sel_cyl_xsym1").label("x-sym PML cyl plane");
    model.component("compt1").selection("sel_cyl_xsym1").set("inputent", "selections");
    model.component("compt1").selection("sel_cyl_xsym1").set("input", new String[]{"sel_CylBnd1"});
    model.component("compt1").selection("sel_cyl_xsym1").set("xmin", "-stol");
    model.component("compt1").selection("sel_cyl_xsym1").set("xmax", "stol");
    model.component("compt1").selection("sel_cyl_xsym1").set("ymin", "-rPMLCyl-stol");
    model.component("compt1").selection("sel_cyl_xsym1").set("ymax", "rPMLCyl+stol");
    model.component("compt1").selection("sel_cyl_xsym1").set("zmin", "-rPMLCyl-stol");
    model.component("compt1").selection("sel_cyl_xsym1").set("zmax", "rPMLCyl+stol");
    model.component("compt1").selection("sel_cyl_xsym1").set("condition", "allvertices");
    model.component("compt1").selection("sel_cyl_xend1").label("x-end PML cyl plane");
    model.component("compt1").selection("sel_cyl_xend1").set("inputent", "selections");
    model.component("compt1").selection("sel_cyl_xend1").set("input", new String[]{"sel_CylBnd1"});
    model.component("compt1").selection("sel_cyl_xend1").set("xmin", "beamLen-stol");
    model.component("compt1").selection("sel_cyl_xend1").set("xmax", "beamLen+stol");
    model.component("compt1").selection("sel_cyl_xend1").set("ymin", "-rPMLCyl-stol");
    model.component("compt1").selection("sel_cyl_xend1").set("ymax", "rPMLCyl+stol");
    model.component("compt1").selection("sel_cyl_xend1").set("zmin", "-rPMLCyl-stol");
    model.component("compt1").selection("sel_cyl_xend1").set("zmax", "rPMLCyl+stol");
    model.component("compt1").selection("sel_cyl_xend1").set("condition", "allvertices");
    model.component("compt1").selection("sel_cyl_ysym1").label("y-sym PML cyl plane");
    model.component("compt1").selection("sel_cyl_ysym1").set("inputent", "selections");
    model.component("compt1").selection("sel_cyl_ysym1").set("input", new String[]{"sel_CylBnd1"});
    model.component("compt1").selection("sel_cyl_ysym1").set("xmin", "-stol");
    model.component("compt1").selection("sel_cyl_ysym1").set("xmax", "beamLen+stol");
    model.component("compt1").selection("sel_cyl_ysym1").set("ymin", "-stol");
    model.component("compt1").selection("sel_cyl_ysym1").set("ymax", "stol");
    model.component("compt1").selection("sel_cyl_ysym1").set("zmin", "-rPMLCyl-stol");
    model.component("compt1").selection("sel_cyl_ysym1").set("zmax", "rPMLCyl+stol");
    model.component("compt1").selection("sel_cyl_ysym1").set("condition", "allvertices");
    model.component("compt1").selection("sel_cyl_zsym1").label("z-sym PML cyl plane");
    model.component("compt1").selection("sel_cyl_zsym1").set("inputent", "selections");
    model.component("compt1").selection("sel_cyl_zsym1").set("input", new String[]{"sel_CylBnd1"});
    model.component("compt1").selection("sel_cyl_zsym1").set("xmin", "-stol");
    model.component("compt1").selection("sel_cyl_zsym1").set("xmax", "beamLen+stol");
    model.component("compt1").selection("sel_cyl_zsym1").set("ymin", "-rPMLCyl-stol");
    model.component("compt1").selection("sel_cyl_zsym1").set("ymax", "rPMLCyl+stol");
    model.component("compt1").selection("sel_cyl_zsym1").set("zmin", "-stol");
    model.component("compt1").selection("sel_cyl_zsym1").set("zmax", "stol");
    model.component("compt1").selection("sel_cyl_zsym1").set("condition", "allvertices");
    model.component("compt1").selection("sel_CylCurvBnd1").label("PML Cylinder curved boundaries");
    model.component("compt1").selection("sel_CylCurvBnd1").set("add", new String[]{"sel_CylBnd1"});
    model.component("compt1").selection("sel_CylCurvBnd1")
         .set("subtract", new String[]{"sel_NBbnd1", "sel_cyl_xend1", "sel_cyl_xsym1", "sel_cyl_ysym1", "sel_cyl_zsym1"});
    model.component("compt1").selection("sel_symBC1").label("Symmetry BC planes");
    model.component("compt1").selection("sel_symBC1").set("input", new String[]{"sel_xsym1", "sel_ysym1"});
    model.component("compt1").selection("sel_fixedBC1").label("Fixed BC planes");
    model.component("compt1").selection("sel_fixedBC1").set("input", new String[]{"sel_xend1"});
    model.component("compt1").selection("sel_PECBC1").label("PEC BC planes");
    model.component("compt1").selection("sel_PECBC1")
         .set("input", new String[]{"sel_xsym1", "sel_cyl_xsym1", "sel_ysym1", "sel_cyl_ysym1"});
    model.component("compt1").selection("sel_scatBC1").label("Scattering BC planes");
    model.component("compt1").selection("sel_scatBC1")
         .set("input", new String[]{"sel_xend1", "sel_cyl_xend1", "sel_CylCurvBnd1"});
    model.component("compt1").selection("sel_MB1").label("Moving boundaries (OM)");
    model.component("compt1").selection("sel_MB1").set("add", new String[]{"sel_NBbnd1"});
    model.component("compt1").selection("sel_MB1")
         .set("subtract", new String[]{"sel_xsym1", "sel_ysym1", "sel_zsym1"});

    model.component("compt").view("view5").tag("view51");
    model.component("compt1").view("view2").tag("view5");
    model.component("compt").view("view3").tag("view2");
    model.component("compt").view("view4").tag("view3");
    model.component("compt").view("view51").tag("view4");
    model.component("compt1").view().create("view9", "geom1");
    model.component("compt1").view("view9").hideObjects().create("hide1");
    model.component("compt").view().create("view10", "geom");
    model.component("compt").view("view10").hideEntities().create("hide1");
    model.component("compt").view("view10").hideEntities("hide1").set(1);

    model.component("compt").material().create("diamond", "Common");
    model.component("compt").material().create("air", "Common");
    model.component("compt1").material().create("diamond1", "Common");
    model.component("compt1").material().create("air1", "Common");
    model.component("compt").material("diamond").selection().named("sel_NBdom");
    model.component("compt").material("diamond").propertyGroup()
         .create("AnisotropicVoGrp", "AnisotropicVoGrp", "Anisotropic, Voigt notation");
    model.component("compt").material("diamond").propertyGroup()
         .create("RefractiveIndex", "RefractiveIndex", "Refractive index");
    model.component("compt").material("air").selection().named("sel_CylDom");
    model.component("compt").material("air").propertyGroup()
         .create("RefractiveIndex", "RefractiveIndex", "Refractive index");
    model.component("compt1").material("diamond1").selection().named("sel_NBdom1");
    model.component("compt1").material("diamond1").propertyGroup()
         .create("AnisotropicVoGrp", "AnisotropicVoGrp", "Anisotropic, Voigt notation");
    model.component("compt1").material("diamond1").propertyGroup()
         .create("RefractiveIndex", "RefractiveIndex", "Refractive index");
    model.component("compt1").material("air1").selection().named("sel_CylDom1");
    model.component("compt1").material("air1").propertyGroup()
         .create("RefractiveIndex", "RefractiveIndex", "Refractive index");

    model.component("compt").cpl().create("maxNB", "Maximum");
    model.component("compt").cpl().create("maxAll", "Maximum");
    model.component("compt").cpl().create("intdVNB", "Integration");
    model.component("compt").cpl().create("intdVAll", "Integration");
    model.component("compt").cpl().create("intdSMB", "Integration");
    model.component("compt1").cpl().create("maxNB1", "Maximum");
    model.component("compt1").cpl().create("maxAll1", "Maximum");
    model.component("compt1").cpl().create("intdVNB1", "Integration");
    model.component("compt1").cpl().create("intdVAll1", "Integration");
    model.component("compt1").cpl().create("intdSMB1", "Integration");
    model.component("compt").cpl().create("linext1", "LinearExtrusion");
    model.component("compt").cpl().create("linext2", "LinearExtrusion");
    model.component("compt").cpl().create("linext3", "LinearExtrusion");
    model.component("compt").cpl().create("linext4", "LinearExtrusion");
    model.component("compt").cpl().create("genext1", "GeneralExtrusion");
    model.component("compt").cpl().create("genext2", "GeneralExtrusion");
    model.component("compt").cpl().create("genext3", "GeneralExtrusion");
    model.component("compt").cpl("maxNB").selection().named("sel_NBdom");
    model.component("compt").cpl("maxAll").selection().named("sel_dom");
    model.component("compt").cpl("intdVNB").selection().named("sel_NBdom");
    model.component("compt").cpl("intdVAll").selection().named("sel_dom");
    model.component("compt").cpl("intdSMB").selection().named("sel_MB");
    model.component("compt1").cpl("maxNB1").selection().named("sel_NBdom1");
    model.component("compt1").cpl("maxAll1").selection().named("sel_dom1");
    model.component("compt1").cpl("intdVNB1").selection().named("sel_NBdom1");
    model.component("compt1").cpl("intdVAll1").selection().named("sel_dom1");
    model.component("compt1").cpl("intdSMB1").selection().named("sel_MB1");
    model.component("compt").cpl("linext1").selection().named("sel_NBdom");
    model.component("compt").cpl("linext2").selection().named("sel_NBdom");
    model.component("compt").cpl("linext3").selection().named("sel_NBdom");
    model.component("compt").cpl("linext4").selection().named("sel_NBdom");
    model.component("compt").cpl("genext1").selection().named("sel_NBdom");
    model.component("compt").cpl("genext2").selection().named("sel_NBdom");
    model.component("compt").cpl("genext3").selection().named("sel_NBdom");

    model.component("compt").physics().create("smech", "SolidMechanics", "geom");
    model.component("compt").physics("smech").selection().named("sel_NBdom");
    model.component("compt").physics("smech").create("symBCs", "SymmetrySolid", 2);
    model.component("compt").physics("smech").feature("symBCs").selection().named("sel_symBC");
    model.component("compt").physics("smech").create("fixedBCs", "Fixed", 2);
    model.component("compt").physics("smech").feature("fixedBCs").selection().named("sel_fixedBC");
    model.component("compt").physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", "geom");
    model.component("compt").physics("ewfd").create("sctr1", "Scattering", 2);
    model.component("compt").physics("ewfd").feature("sctr1").selection().named("sel_scatBC");
    model.component("compt1").physics().create("solid2", "SolidMechanics", "geom1");
    model.component("compt1").physics("solid2").field("displacement").field("u");
    model.component("compt1").physics("solid2").field("displacement").component(new String[]{"u", "v", "w"});
    model.component("compt1").physics("solid2").selection().named("sel_NBdom1");
    model.component("compt1").physics("solid2").create("symBCs", "SymmetrySolid", 2);
    model.component("compt1").physics("solid2").feature("symBCs").selection().named("sel_symBC1");
    model.component("compt1").physics("solid2").create("fixedBCs", "Fixed", 2);
    model.component("compt1").physics("solid2").feature("fixedBCs").selection().named("sel_fixedBC1");
    model.component("compt1").physics().create("ewfd2", "ElectromagneticWavesFrequencyDomain", "geom1");
    model.component("compt1").physics("ewfd2").field("electricfield").field("E");
    model.component("compt1").physics("ewfd2").field("electricfield").component(new String[]{"Ex", "Ey", "Ez"});
    model.component("compt1").physics("ewfd2").create("sctr1", "Scattering", 2);
    model.component("compt1").physics("ewfd2").feature("sctr1").selection().named("sel_scatBC1");

    model.result().table("evl3").label("Evaluation 3D");
    model.result().table("evl3").comments("Interactive 3D values");

    model.component("compt").view("view2").label("View 2");
    model.component("compt").view("view3").label("View 3");
    model.component("compt").view("view4").label("View 4");
    model.component("compt1").view("view5").label("View 1");
    model.component("compt1").view("view6").label("View 2");
    model.component("compt1").view("view7").label("View 3");
    model.component("compt1").view("view8").label("View 4");
    model.component("compt1").view("view9").hideObjects("hide1").init(3);
    model.component("compt1").view("view9").hideObjects("hide1").set("fin(1)", 1, 3, 5, 7);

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
    model.component("compt").material("diamond").propertyGroup("def")
         .set("relpermittivity", new String[]{"n^2", "0", "0", "0", "n^2", "0", "0", "0", "n^2"});
    model.component("compt").material("diamond").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("compt").material("diamond").propertyGroup("def")
         .set("electricconductivity", new String[]{"1e-12", "0", "0", "0", "1e-12", "0", "0", "0", "1e-12"});
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("DVo", new String[]{"C11", "C12", "C13", "C14", "C15", "C16", "C12", "C22", "C23", "C24", 
         "C25", "C26", "C13", "C23", "C33", "C34", "C35", "C36", "C14", "C24", 
         "C34", "C44", "C45", "C46", "C15", "C25", "C35", "C45", "C55", "C56", 
         "C16", "C26", "C36", "C46", "C56", "C66"});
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

    return model;
  }

  public static Model run3(Model model) {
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
    model.component("compt").material("diamond").propertyGroup("RefractiveIndex")
         .set("n", new String[]{"n", "0", "0", "0", "n", "0", "0", "0", "n"});
    model.component("compt").material("air").label("air");
    model.component("compt").material("air").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("compt").material("air").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("compt").material("air").propertyGroup("def")
         .set("electricconductivity", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0"});
    model.component("compt").material("air").propertyGroup("RefractiveIndex")
         .set("n", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("compt1").material("diamond1").label("diamond");
    model.component("compt1").material("diamond1").propertyGroup("def").set("density", "rho_d");
    model.component("compt1").material("diamond1").propertyGroup("def").set("p11", "-0.25");
    model.component("compt1").material("diamond1").propertyGroup("def").set("p12", "0.043");
    model.component("compt1").material("diamond1").propertyGroup("def").set("p44", "-0.172");
    model.component("compt1").material("diamond1").propertyGroup("def")
         .set("P11", "p11-((p11-p12)/2-p44)*sin(2*rxtal)^2");
    model.component("compt1").material("diamond1").propertyGroup("def")
         .set("P12", "p12+((p11-p12)/2-p44)*sin(2*rxtal)^2");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P13", "p12");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P14", "0");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P15", "0");
    model.component("compt1").material("diamond1").propertyGroup("def")
         .set("P16", "-((p11-p12)/2-p44)*sin(2*rxtal)*cos(2*rxtal)");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P22", "P11");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P23", "p12");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P24", "0");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P25", "0");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P26", "-P16");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P33", "P11");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P34", "0");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P35", "0");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P36", "0");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P44", "p44");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P45", "0");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P46", "0");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P55", "p44");
    model.component("compt1").material("diamond1").propertyGroup("def").set("P56", "0");
    model.component("compt1").material("diamond1").propertyGroup("def")
         .set("P66", "p44+((p11-p12)/2-p44)*sin(2*rxtal)^2");
    model.component("compt1").material("diamond1").propertyGroup("def")
         .set("relpermittivity", new String[]{"n^2", "0", "0", "0", "n^2", "0", "0", "0", "n^2"});
    model.component("compt1").material("diamond1").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("compt1").material("diamond1").propertyGroup("def")
         .set("electricconductivity", new String[]{"1e-12", "0", "0", "0", "1e-12", "0", "0", "0", "1e-12"});
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp")
         .set("DVo", new String[]{"C11", "C12", "C13", "C14", "C15", "C16", "C12", "C22", "C23", "C24", 
         "C25", "C26", "C13", "C23", "C33", "C34", "C35", "C36", "C14", "C24", 
         "C34", "C44", "C45", "C46", "C15", "C25", "C35", "C45", "C55", "C56", 
         "C16", "C26", "C36", "C46", "C56", "C66"});
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("c11", "1.076E12");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("c12", "1.25E11");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("c44", "5.78E11");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp")
         .set("C11", "c11-((c11-c12)/2-c44)*sin(2*rxtal)^2");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp")
         .set("C12", "c12+((c11-c12)/2-c44)*sin(2*rxtal)^2");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C13", "c12");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C14", "0[Pa]");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C15", "0[Pa]");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp")
         .set("C16", "-((c11-c12)/2-c44)*sin(2*rxtal)*cos(2*rxtal)");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C22", "C11");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C23", "c12");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C24", "0[Pa]");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C25", "0[Pa]");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C26", "-C16");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C33", "c11");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C34", "0[Pa]");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C35", "0[Pa]");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C36", "0[Pa]");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C44", "c44");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C45", "0[Pa]");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C46", "0[Pa]");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C55", "c44");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp").set("C56", "0[Pa]");
    model.component("compt1").material("diamond1").propertyGroup("AnisotropicVoGrp")
         .set("C66", "c44+((c11-c12)/2-c44)*sin(2*rxtal)^2");
    model.component("compt1").material("diamond1").propertyGroup("RefractiveIndex")
         .set("n", new String[]{"n", "0", "0", "0", "n", "0", "0", "0", "n"});
    model.component("compt1").material("air1").label("air");
    model.component("compt1").material("air1").propertyGroup("def")
         .set("relpermittivity", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("compt1").material("air1").propertyGroup("def")
         .set("relpermeability", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});
    model.component("compt1").material("air1").propertyGroup("def")
         .set("electricconductivity", new String[]{"0", "0", "0", "0", "0", "0", "0", "0", "0"});
    model.component("compt1").material("air1").propertyGroup("RefractiveIndex")
         .set("n", new String[]{"1", "0", "0", "0", "1", "0", "0", "0", "1"});

    model.component("compt").cpl("maxNB").label("Maximum over nanobeam");
    model.component("compt").cpl("maxAll").label("Maximum over all domains");
    model.component("compt").cpl("intdVNB").label("Integration (volume) over nanobeam");
    model.component("compt").cpl("intdVAll").label("Integration (volume) over all domains");
    model.component("compt").cpl("intdSMB").label("Integration (surface) over moving boundaries");
    model.component("compt1").cpl("maxNB1").active(false);
    model.component("compt1").cpl("maxNB1").label("Maximum over nanobeam");
    model.component("compt1").cpl("maxNB1").set("opname", "maxNB");
    model.component("compt1").cpl("maxAll1").active(false);
    model.component("compt1").cpl("maxAll1").label("Maximum over all domains");
    model.component("compt1").cpl("maxAll1").set("opname", "maxAll");
    model.component("compt1").cpl("intdVNB1").active(false);
    model.component("compt1").cpl("intdVNB1").label("Integration (volume) over nanobeam");
    model.component("compt1").cpl("intdVNB1").set("opname", "intdVNB");
    model.component("compt1").cpl("intdVAll1").active(false);
    model.component("compt1").cpl("intdVAll1").label("Integration (volume) over all domains");
    model.component("compt1").cpl("intdVAll1").set("opname", "intdVAll");
    model.component("compt1").cpl("intdSMB1").active(false);
    model.component("compt1").cpl("intdSMB1").label("Integration (surface) over moving boundaries");
    model.component("compt1").cpl("intdSMB1").set("opname", "intdSMB");
    model.component("compt").cpl("linext1").label("Linear Extrusion 1 XmYp");
    model.component("compt").cpl("linext1").set("dstgeom", "geom1");
    model.component("compt").cpl("linext1").selection("srcvertex1").set(8);
    model.component("compt").cpl("linext1").selection("srcvertex2").set(6);
    model.component("compt").cpl("linext1").selection("srcvertex3").set(120);
    model.component("compt").cpl("linext1").selection("srcvertex4").set(118);
    model.component("compt").cpl("linext1").selection("dstvertex1").set(158);
    model.component("compt").cpl("linext1").selection("dstvertex2").set(156);
    model.component("compt").cpl("linext1").selection("dstvertex3").set(7);
    model.component("compt").cpl("linext1").selection("dstvertex4").set(5);
    model.component("compt").cpl("linext2").label("Linear Extrusion 2 XpYm");
    model.component("compt").cpl("linext2").set("dstgeom", "geom1");
    model.component("compt").cpl("linext2").selection("srcvertex1").set(8);
    model.component("compt").cpl("linext2").selection("srcvertex2").set(6);
    model.component("compt").cpl("linext2").selection("srcvertex3").set(120);
    model.component("compt").cpl("linext2").selection("srcvertex4").set(118);
    model.component("compt").cpl("linext2").selection("dstvertex1").set(146);
    model.component("compt").cpl("linext2").selection("dstvertex2").set(150);
    model.component("compt").cpl("linext2").selection("dstvertex3").set(299);
    model.component("compt").cpl("linext2").selection("dstvertex4").set(297);
    model.component("compt").cpl("linext3").label("Linear Extrusion 3 XmYm");
    model.component("compt").cpl("linext3").set("dstgeom", "geom1");
    model.component("compt").cpl("linext3").selection("srcvertex1").set(8);
    model.component("compt").cpl("linext3").selection("srcvertex2").set(6);
    model.component("compt").cpl("linext3").selection("srcvertex3").set(120);
    model.component("compt").cpl("linext3").selection("srcvertex4").set(118);
    model.component("compt").cpl("linext3").selection("dstvertex1").set(146);
    model.component("compt").cpl("linext3").selection("dstvertex2").set(150);
    model.component("compt").cpl("linext3").selection("dstvertex3").set(7);
    model.component("compt").cpl("linext3").selection("dstvertex4").set(5);
    model.component("compt").cpl("linext4").label("Linear Extrusion 4 XpYp");
    model.component("compt").cpl("linext4").set("dstgeom", "geom1");
    model.component("compt").cpl("linext4").selection("srcvertex1").set(8);
    model.component("compt").cpl("linext4").selection("srcvertex2").set(6);
    model.component("compt").cpl("linext4").selection("srcvertex3").set(120);
    model.component("compt").cpl("linext4").selection("srcvertex4").set(118);
    model.component("compt").cpl("linext4").selection("dstvertex1").set(158);
    model.component("compt").cpl("linext4").selection("dstvertex2").set(156);
    model.component("compt").cpl("linext4").selection("dstvertex3").set(299);
    model.component("compt").cpl("linext4").selection("dstvertex4").set(297);
    model.component("compt").cpl("genext1").label("General Extrusion 1 (x,y,z) --> (-x,y,z)");
    model.component("compt").cpl("genext1").set("dstmap", new String[]{"-x", "y", "z"});
    model.component("compt").cpl("genext2").label("General Extrusion 2 (x,y,z) --> (x,-y,z)");
    model.component("compt").cpl("genext2").set("dstmap", new String[]{"x", "-y", "z"});
    model.component("compt").cpl("genext3").label("General Extrusion 3 (x,y,z) --> (-x,-y,z)");
    model.component("compt").cpl("genext3").set("dstmap", new String[]{"-x", "-y", "z"});
    model.component("compt1").cpl().remove("builder_integrate8");
    model.component("compt1").cpl().remove("builder_integrate9");
    model.component("compt1").cpl().remove("builder_integrate10");
    model.component("compt1").cpl().remove("builder_integrate11");
    model.component("compt1").cpl().remove("builder_integrate12");
    model.component("compt1").cpl().remove("builder_integrate13");
    model.component("compt1").cpl().remove("builder_integrate14");

    model.component("compt1").coordSystem("sys2").label("Boundary System 1");

    model.component("compt").physics("smech").feature("lemm1").set("SolidModel", "Anisotropic");
    model.component("compt").physics("smech").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
    model.component("compt").physics("smech").feature("symBCs").label("Symmetric BC");
    model.component("compt").physics("smech").feature("fixedBCs").label("Fixed BC");
    model.component("compt").physics("ewfd").feature("wee1").set("DisplacementFieldModel", "RelativePermittivity");
    model.component("compt").physics("ewfd").feature("sctr1").label("Scattering BC");
    model.component("compt1").physics("solid2").active(false);
    model.component("compt1").physics("solid2").label("Solid Mechanics");
    model.component("compt1").physics("solid2").feature("lemm1").set("SolidModel", "Anisotropic");
    model.component("compt1").physics("solid2").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
    model.component("compt1").physics("solid2").feature("symBCs").label("Symmetric BC");
    model.component("compt1").physics("solid2").feature("fixedBCs").label("Fixed BC");
    model.component("compt1").physics("ewfd2").active(false);
    model.component("compt1").physics("ewfd2").label("Electromagnetic Waves, Frequency Domain");
    model.component("compt1").physics("ewfd2").feature("wee1").set("DisplacementFieldModel", "RelativePermittivity");
    model.component("compt1").physics("ewfd2").feature("sctr1").label("Scattering BC");

    model.component("compt1").mesh("mesh1").label("Mesh");

    model.study().create("std1");
    model.study("std1").create("eig", "Eigenfrequency");
    model.study("std1").create("eig2", "Eigenfrequency");
    model.study("std1").feature("eig")
         .set("activate", new String[]{"smech", "off", "ewfd", "on", "solid2", "on", "ewfd2", "on", "frame:spatial1", "on", 
         "frame:spatial2", "on", "frame:material1", "on", "frame:material2", "on"});
    model.study("std1").feature("eig2")
         .set("activate", new String[]{"smech", "on", "ewfd", "off", "solid2", "on", "ewfd2", "on", "frame:spatial1", "on", 
         "frame:spatial2", "on", "frame:material1", "on", "frame:material2", "on"});

    model.sol().create("sol1");
    model.sol("sol1").attach("std1");
    model.sol("sol1").create("st1", "StudyStep");
    model.sol("sol1").create("v1", "Variables");
    model.sol("sol1").create("e1", "Eigenvalue");
    model.sol("sol1").create("su1", "StoreSolution");
    model.sol("sol1").create("st2", "StudyStep");
    model.sol("sol1").create("v2", "Variables");
    model.sol("sol1").create("e2", "Eigenvalue");

    model.result().dataset().create("dset3", "Solution");
    model.result().dataset("dset3").set("comp", "compt1");
    model.result().create("pg1", "PlotGroup3D");
    model.result().create("pg2", "PlotGroup3D");
    model.result().create("pg3", "PlotGroup3D");
    model.result().create("pg4", "PlotGroup3D");
    model.result().create("pg5", "PlotGroup3D");
    model.result().create("pg6", "PlotGroup3D");
    model.result().create("pg7", "PlotGroup3D");
    model.result().create("pg8", "PlotGroup3D");
    model.result("pg1").create("surf1", "Surface");
    model.result("pg1").feature("surf1").create("def", "Deform");
    model.result("pg2").set("data", "dset3");
    model.result("pg2").create("vol1", "Volume");
    model.result("pg2").create("vol2", "Volume");
    model.result("pg2").create("vol3", "Volume");
    model.result("pg2").create("vol4", "Volume");
    model.result("pg2").feature("vol1").set("expr", "compt.linext1(solid.disp)");
    model.result("pg2").feature("vol1").create("def1", "Deform");
    model.result("pg2").feature("vol1").feature("def1")
         .set("expr", new String[]{"compt.linext1(u)", "compt.linext1(v)", "compt.linext1(w)"});
    model.result("pg2").feature("vol2").set("expr", "compt.linext2(solid.disp)");
    model.result("pg2").feature("vol2").create("def1", "Deform");
    model.result("pg2").feature("vol2").feature("def1")
         .set("expr", new String[]{"compt.linext2(u)", "-compt.linext2(v)", "compt.linext2(w)"});
    model.result("pg2").feature("vol3").set("expr", "compt.linext3(solid.disp)");
    model.result("pg2").feature("vol3").create("def1", "Deform");
    model.result("pg2").feature("vol3").feature("def1")
         .set("expr", new String[]{"compt.linext3(u)", "-compt.linext3(v)", "compt.linext3(w)"});
    model.result("pg2").feature("vol4").set("expr", "compt.linext4(solid.disp)");
    model.result("pg2").feature("vol4").create("def1", "Deform");
    model.result("pg2").feature("vol4").feature("def1")
         .set("expr", new String[]{"compt.linext4(u)", "compt.linext4(v)", "compt.linext4(w)"});
    model.result("pg3").set("data", "dset3");
    model.result("pg3").create("vol1", "Volume");
    model.result("pg3").create("vol2", "Volume");
    model.result("pg3").create("vol3", "Volume");
    model.result("pg3").create("vol4", "Volume");
    model.result("pg3").feature("vol1").set("expr", "compt.linext1(solid.disp)");
    model.result("pg3").feature("vol1").create("def1", "Deform");
    model.result("pg3").feature("vol1").feature("def1")
         .set("expr", new String[]{"-compt.linext1(u)", "compt.linext1(v)", "compt.linext1(w)"});
    model.result("pg3").feature("vol2").set("expr", "compt.linext2(solid.disp)");
    model.result("pg3").feature("vol2").create("def1", "Deform");
    model.result("pg3").feature("vol2").feature("def1")
         .set("expr", new String[]{"compt.linext2(u)", "-compt.linext2(v)", "compt.linext2(w)"});
    model.result("pg3").feature("vol3").set("expr", "compt.linext3(solid.disp)");
    model.result("pg3").feature("vol3").create("def1", "Deform");
    model.result("pg3").feature("vol3").feature("def1")
         .set("expr", new String[]{"-compt.linext3(u)", "-compt.linext3(v)", "compt.linext3(w)"});
    model.result("pg3").feature("vol4").set("expr", "compt.linext4(solid.disp)");
    model.result("pg3").feature("vol4").create("def1", "Deform");
    model.result("pg3").feature("vol4").feature("def1")
         .set("expr", new String[]{"compt.linext4(u)", "compt.linext4(v)", "compt.linext4(w)"});
    model.result("pg4").set("data", "dset3");
    model.result("pg4").create("mslc2", "Multislice");
    model.result("pg4").create("mslc1", "Multislice");
    model.result("pg4").create("mslc3", "Multislice");
    model.result("pg4").create("mslc4", "Multislice");
    model.result("pg4").create("mslc5", "Multislice");
    model.result("pg4").feature("mslc2").set("data", "dset1");
    model.result("pg4").feature("mslc2").set("expr", "u/compt.maxNB(u)");
    model.result("pg4").feature("mslc1").set("expr", "compt.linext1(u)/compt.maxNB(u)");
    model.result("pg4").feature("mslc3").set("expr", "compt.linext2(u)/compt.maxNB(u)");
    model.result("pg4").feature("mslc4").set("expr", "compt.linext3(u)/compt.maxNB(u)");
    model.result("pg4").feature("mslc5").set("expr", "compt.linext4(u)/compt.maxNB(u)");
    model.result("pg5").set("data", "dset3");
    model.result("pg5").create("mslc2", "Multislice");
    model.result("pg5").create("mslc1", "Multislice");
    model.result("pg5").create("mslc3", "Multislice");
    model.result("pg5").create("mslc4", "Multislice");
    model.result("pg5").create("mslc5", "Multislice");
    model.result("pg5").feature("mslc2").set("data", "dset1");
    model.result("pg5").feature("mslc2").set("expr", "v/compt.maxNB(v)");
    model.result("pg5").feature("mslc1").set("expr", "compt.linext1(v)/compt.maxNB(v)");
    model.result("pg5").feature("mslc3").set("expr", "compt.linext2(v)/compt.maxNB(v)");
    model.result("pg5").feature("mslc4").set("expr", "compt.linext3(v)/compt.maxNB(v)");
    model.result("pg5").feature("mslc5").set("expr", "compt.linext4(v)/compt.maxNB(v)");
    model.result("pg6").set("data", "dset3");
    model.result("pg6").create("mslc2", "Multislice");
    model.result("pg6").create("mslc1", "Multislice");
    model.result("pg6").create("mslc3", "Multislice");
    model.result("pg6").create("mslc4", "Multislice");
    model.result("pg6").create("mslc5", "Multislice");
    model.result("pg6").feature("mslc2").set("data", "dset1");
    model.result("pg6").feature("mslc2").set("expr", "v/compt.maxNB(v)");
    model.result("pg6").feature("mslc1").set("expr", "compt.linext1(w)/compt.maxNB(w)");
    model.result("pg6").feature("mslc3").set("expr", "compt.linext2(w)/compt.maxNB(w)");
    model.result("pg6").feature("mslc4").set("expr", "compt.linext3(w)/compt.maxNB(w)");
    model.result("pg6").feature("mslc5").set("expr", "compt.linext4(w)/compt.maxNB(w)");
    model.result("pg7").set("data", "dset3");
    model.result("pg7").create("mslc2", "Multislice");
    model.result("pg7").create("mslc1", "Multislice");
    model.result("pg7").create("mslc3", "Multislice");
    model.result("pg7").create("mslc4", "Multislice");
    model.result("pg7").create("mslc5", "Multislice");
    model.result("pg7").feature("mslc2").set("data", "dset1");
    model.result("pg7").feature("mslc2").set("expr", "u/compt.maxNB(u)");
    model.result("pg7").feature("mslc1").set("expr", "compt.genext1(u)/compt.maxNB(u)");
    model.result("pg7").feature("mslc3").set("expr", "compt.genext2(u)/compt.maxNB(u)");
    model.result("pg7").feature("mslc4").set("expr", "compt.genext3(u)/compt.maxNB(u)");
    model.result("pg7").feature("mslc5").set("expr", "compt.linext4(u)/compt.maxNB(u)");
    model.result("pg8").set("data", "dset3");
    model.result("pg8").create("mslc2", "Multislice");
    model.result("pg8").create("mslc1", "Multislice");
    model.result("pg8").create("mslc3", "Multislice");
    model.result("pg8").create("mslc4", "Multislice");
    model.result("pg8").create("mslc5", "Multislice");
    model.result("pg8").feature("mslc2").set("data", "dset1");
    model.result("pg8").feature("mslc2").set("expr", "v/compt.maxNB(v)");
    model.result("pg8").feature("mslc1").set("expr", "compt.genext1(v)/compt.maxNB(v)");
    model.result("pg8").feature("mslc3").set("expr", "compt.genext2(v)/compt.maxNB(v)");
    model.result("pg8").feature("mslc4").set("expr", "compt.genext3(v)/compt.maxNB(v)");
    model.result("pg8").feature("mslc5").set("expr", "compt.linext4(v)/compt.maxNB(v)");

    model.study("std1").feature("eig").active(false);
    model.study("std1").feature("eig").label("Eigenfrequency (opt)");
    model.study("std1").feature("eig").set("neigs", "neigsE");
    model.study("std1").feature("eig").set("neigsactive", true);
    model.study("std1").feature("eig").set("eigunit", "Hz");
    model.study("std1").feature("eig").set("shift", "c_const/optWvl[m]");
    model.study("std1").feature("eig2").label("Eigenfrequency (mec)");
    model.study("std1").feature("eig2").set("neigs", "neigs");
    model.study("std1").feature("eig2").set("neigsactive", true);
    model.study("std1").feature("eig2").set("eigunit", "Hz");
    model.study("std1").feature("eig2").set("shift", "mechFreq");

    model.sol("sol1").feature("st1").label("Compile Equations: Eigenfrequency (opt)");
    model.sol("sol1").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol1").feature("e1").label("Eigenvalue Solver 1.1");
    model.sol("sol1").feature("e1").set("neigs", "neigsE");
    model.sol("sol1").feature("e1").set("eigunit", "Hz");
    model.sol("sol1").feature("e1").set("shift", "c_const/optWvl[m]");
    model.sol("sol1").feature("e1").set("eigref", "c_const/optWvl[m]");
    model.sol("sol1").feature("e1").set("filtereigexpression", new String[]{"real(freq)+1e-6>0"});
    model.sol("sol1").feature("e1").set("filtereigdescription", new String[]{"Damped natural frequency"});
    model.sol("sol1").feature("e1").feature("dDef").label("Direct 1");
    model.sol("sol1").feature("e1").feature("dDef").set("linsolver", "pardiso");
    model.sol("sol1").feature("e1").feature("aDef").label("Advanced 1");
    model.sol("sol1").feature("e1").feature("aDef").set("complexfun", true);
    model.sol("sol1").feature("su1").label("Solution Store 1.1");
    model.sol("sol1").feature("st2").active(true);
    model.sol("sol1").feature("st2").label("Compile Equations: Eigenfrequency (mec)");
    model.sol("sol1").feature("st2").set("studystep", "eig2");
    model.sol("sol1").feature("v2").label("Dependent Variables 2.1");
    model.sol("sol1").feature("e2").label("Eigenvalue Solver 2.1");
    model.sol("sol1").feature("e2").set("eigref", "mechFreq");
    model.sol("sol1").feature("e2").set("filtereigexpression", new String[]{"real(freq)+1e-6>0"});
    model.sol("sol1").feature("e2").set("filtereigdescription", new String[]{"Damped natural frequency"});
    model.sol("sol1").feature("e2").feature("dDef").label("Direct 1");
    model.sol("sol1").feature("e2").feature("aDef").label("Advanced 1");
    model.sol("sol1").feature("e2").feature("aDef").set("cachepattern", true);

    model.study("std1").runNoGen();

    model.result().dataset("dset3").label("Study 1/Solution 1/compt1");
    model.result("pg1").label("Mode Shape (smech)");
    model.result("pg1").set("looplevel", new int[]{16});
    model.result("pg1").set("showlegends", false);
    model.result("pg1").feature("surf1")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg1").feature("surf1").set("colortable", "AuroraBorealis");
    model.result("pg1").feature("surf1").set("threshold", "manual");
    model.result("pg1").feature("surf1").set("thresholdvalue", 0.2);
    model.result("pg1").feature("surf1").set("resolution", "normal");
    model.result("pg1").feature("surf1").feature("def").set("scale", 1.6407660371694086E-8);
    model.result("pg1").feature("surf1").feature("def").set("scaleactive", false);
    model.result("pg2").set("looplevel", new int[]{16});
    model.result("pg2").set("showlegends", false);
    model.result("pg2").feature("vol1").label("Sector XmYp linext1");
    model.result("pg2").feature("vol1").set("resolution", "normal");
    model.result("pg2").feature("vol1").feature("def1").set("scale", 1.640766037169409E-8);
    model.result("pg2").feature("vol1").feature("def1").set("scaleactive", false);
    model.result("pg2").feature("vol2").active(false);
    model.result("pg2").feature("vol2").label("Sector XpYm linext2");
    model.result("pg2").feature("vol2").set("resolution", "normal");
    model.result("pg2").feature("vol2").feature("def1").set("scale", 1.6407660371694086E-8);
    model.result("pg2").feature("vol2").feature("def1").set("scaleactive", false);
    model.result("pg2").feature("vol3").active(false);
    model.result("pg2").feature("vol3").label("Sector XmYm linext3");
    model.result("pg2").feature("vol3").set("resolution", "normal");
    model.result("pg2").feature("vol3").feature("def1").set("scale", 1.6439850459231213E-8);
    model.result("pg2").feature("vol3").feature("def1").set("scaleactive", false);
    model.result("pg2").feature("vol4").label("Sector XpYp linext4");
    model.result("pg2").feature("vol4").set("resolution", "normal");
    model.result("pg2").feature("vol4").feature("def1").set("scale", 1.6407660371694096E-8);
    model.result("pg2").feature("vol4").feature("def1").set("scaleactive", false);
    model.result("pg3").set("looplevel", new int[]{16});
    model.result("pg3").set("showlegends", false);
    model.result("pg3").feature("vol1").label("Sector XmYp");
    model.result("pg3").feature("vol1").set("resolution", "normal");
    model.result("pg3").feature("vol1").feature("def1").set("scale", 1.640766037169409E-8);
    model.result("pg3").feature("vol1").feature("def1").set("scaleactive", false);
    model.result("pg3").feature("vol2").label("Sector XpYm");
    model.result("pg3").feature("vol2").set("resolution", "normal");
    model.result("pg3").feature("vol2").feature("def1").set("scale", 1.6407660371694086E-8);
    model.result("pg3").feature("vol2").feature("def1").set("scaleactive", false);
    model.result("pg3").feature("vol3").label("Sector XmYm");
    model.result("pg3").feature("vol3").set("resolution", "normal");
    model.result("pg3").feature("vol3").feature("def1").set("scale", 1.6439850459231216E-8);
    model.result("pg3").feature("vol3").feature("def1").set("scaleactive", false);
    model.result("pg3").feature("vol4").label("Sector XpYp");
    model.result("pg3").feature("vol4").set("resolution", "normal");
    model.result("pg3").feature("vol4").feature("def1").set("scale", 1.6407660371694096E-8);
    model.result("pg3").feature("vol4").feature("def1").set("scaleactive", false);

    return model;
  }

  public static Model run4(Model model) {
    model.result("pg4").label("Multislice u");
    model.result("pg4").set("looplevel", new int[]{16});
    model.result("pg4").set("titletype", "manual");
    model.result("pg4")
         .set("title", "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("pg4").set("paramindicator", "Eigenfrequency=6.1045E9 Hz");
    model.result("pg4").set("showlegends", false);
    model.result("pg4").feature("mslc2").active(false);
    model.result("pg4").feature("mslc2").label("Slc Sector Orig");
    model.result("pg4").feature("mslc2").set("looplevel", new int[]{16});
    model.result("pg4").feature("mslc2")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg4").feature("mslc2").set("titletype", "none");
    model.result("pg4").feature("mslc2").set("multiplanexmethod", "coord");
    model.result("pg4").feature("mslc2").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg4").feature("mslc2").set("multiplaneymethod", "coord");
    model.result("pg4").feature("mslc2").set("ycoord", 0);
    model.result("pg4").feature("mslc2").set("multiplanezmethod", "coord");
    model.result("pg4").feature("mslc2").set("zcoord", "th/2");
    model.result("pg4").feature("mslc2").set("rangecoloractive", true);
    model.result("pg4").feature("mslc2").set("rangecolormin", -0.09404002817670228);
    model.result("pg4").feature("mslc2").set("rangecolormax", 0.0777925072171763);
    model.result("pg4").feature("mslc2").set("colortable", "WaveLightClassic");
    model.result("pg4").feature("mslc2").set("resolution", "normal");
    model.result("pg4").feature("mslc1").label("Slc Sector Xm Yp linext1(u)");
    model.result("pg4").feature("mslc1").set("titletype", "none");
    model.result("pg4").feature("mslc1").set("multiplanexmethod", "coord");
    model.result("pg4").feature("mslc1").set("xcoord", "-a/2*(1-maxdef)");
    model.result("pg4").feature("mslc1").set("multiplaneymethod", "coord");
    model.result("pg4").feature("mslc1").set("ycoord", 0);
    model.result("pg4").feature("mslc1").set("multiplanezmethod", "coord");
    model.result("pg4").feature("mslc1").set("zcoord", "th/2");
    model.result("pg4").feature("mslc1").set("rangecoloractive", true);
    model.result("pg4").feature("mslc1").set("rangecolormin", -1);
    model.result("pg4").feature("mslc1").set("rangecolormax", 1);
    model.result("pg4").feature("mslc1").set("colortable", "WaveLightClassic");
    model.result("pg4").feature("mslc1").set("resolution", "normal");
    model.result("pg4").feature("mslc3").label("Slc Sector Xp Ym linext2(u)");
    model.result("pg4").feature("mslc3").set("titletype", "none");
    model.result("pg4").feature("mslc3").set("multiplanexmethod", "coord");
    model.result("pg4").feature("mslc3").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg4").feature("mslc3").set("multiplaneymethod", "coord");
    model.result("pg4").feature("mslc3").set("ycoord", 0);
    model.result("pg4").feature("mslc3").set("multiplanezmethod", "coord");
    model.result("pg4").feature("mslc3").set("zcoord", "th/2");
    model.result("pg4").feature("mslc3").set("rangecoloractive", true);
    model.result("pg4").feature("mslc3").set("rangecolormin", -1);
    model.result("pg4").feature("mslc3").set("rangecolormax", 1);
    model.result("pg4").feature("mslc3").set("colortable", "WaveLightClassic");
    model.result("pg4").feature("mslc3").set("resolution", "normal");
    model.result("pg4").feature("mslc4").label("Slc Sector Xm Ym linext3(u)");
    model.result("pg4").feature("mslc4").set("titletype", "none");
    model.result("pg4").feature("mslc4").set("multiplanexmethod", "coord");
    model.result("pg4").feature("mslc4").set("xcoord", "-a/2*(1-maxdef)");
    model.result("pg4").feature("mslc4").set("multiplaneymethod", "coord");
    model.result("pg4").feature("mslc4").set("ycoord", 0);
    model.result("pg4").feature("mslc4").set("multiplanezmethod", "coord");
    model.result("pg4").feature("mslc4").set("zcoord", "th/2");
    model.result("pg4").feature("mslc4").set("rangecoloractive", true);
    model.result("pg4").feature("mslc4").set("rangecolormin", -1);
    model.result("pg4").feature("mslc4").set("rangecolormax", 1);
    model.result("pg4").feature("mslc4").set("colortable", "WaveLightClassic");
    model.result("pg4").feature("mslc4").set("resolution", "normal");
    model.result("pg4").feature("mslc5").label("Slc Sector Xp Yp linext4(u)");
    model.result("pg4").feature("mslc5").set("titletype", "none");
    model.result("pg4").feature("mslc5").set("multiplanexmethod", "coord");
    model.result("pg4").feature("mslc5").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg4").feature("mslc5").set("multiplaneymethod", "coord");
    model.result("pg4").feature("mslc5").set("ycoord", 0);
    model.result("pg4").feature("mslc5").set("multiplanezmethod", "coord");
    model.result("pg4").feature("mslc5").set("zcoord", "th/2");
    model.result("pg4").feature("mslc5").set("rangecoloractive", true);
    model.result("pg4").feature("mslc5").set("rangecolormin", -1);
    model.result("pg4").feature("mslc5").set("rangecolormax", 1);
    model.result("pg4").feature("mslc5").set("colortable", "WaveLightClassic");
    model.result("pg4").feature("mslc5").set("resolution", "normal");
    model.result("pg5").label("Multislice v");
    model.result("pg5").set("looplevel", new int[]{16});
    model.result("pg5").set("titletype", "manual");
    model.result("pg5")
         .set("title", "v/max(v), max(v) = eval(compt.maxNB(v)), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("pg5").set("paramindicator", "Eigenfrequency=6.1045E9 Hz");
    model.result("pg5").set("showlegends", false);
    model.result("pg5").feature("mslc2").active(false);
    model.result("pg5").feature("mslc2").label("Slc Sector Orig");
    model.result("pg5").feature("mslc2").set("looplevel", new int[]{16});
    model.result("pg5").feature("mslc2")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg5").feature("mslc2").set("titletype", "none");
    model.result("pg5").feature("mslc2").set("multiplanexmethod", "coord");
    model.result("pg5").feature("mslc2").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg5").feature("mslc2").set("multiplaneymethod", "coord");
    model.result("pg5").feature("mslc2").set("ycoord", 0);
    model.result("pg5").feature("mslc2").set("multiplanezmethod", "coord");
    model.result("pg5").feature("mslc2").set("zcoord", "th/2");
    model.result("pg5").feature("mslc2").set("rangecoloractive", true);
    model.result("pg5").feature("mslc2").set("rangecolormin", -1);
    model.result("pg5").feature("mslc2").set("rangecolormax", 1);
    model.result("pg5").feature("mslc2").set("colortable", "WaveLightClassic");
    model.result("pg5").feature("mslc2").set("resolution", "normal");
    model.result("pg5").feature("mslc1").label("Slc Sector Xm Yp linext1(v)");
    model.result("pg5").feature("mslc1").set("titletype", "none");
    model.result("pg5").feature("mslc1").set("multiplanexmethod", "coord");
    model.result("pg5").feature("mslc1").set("xcoord", "-a/2*(1-maxdef)");
    model.result("pg5").feature("mslc1").set("multiplaneymethod", "coord");
    model.result("pg5").feature("mslc1").set("ycoord", 0);
    model.result("pg5").feature("mslc1").set("multiplanezmethod", "coord");
    model.result("pg5").feature("mslc1").set("zcoord", "th/2");
    model.result("pg5").feature("mslc1").set("rangecoloractive", true);
    model.result("pg5").feature("mslc1").set("rangecolormin", -1);
    model.result("pg5").feature("mslc1").set("rangecolormax", 1);
    model.result("pg5").feature("mslc1").set("colortable", "WaveLightClassic");
    model.result("pg5").feature("mslc1").set("resolution", "normal");
    model.result("pg5").feature("mslc3").label("Slc Sector Xp Ym linext2(v)");
    model.result("pg5").feature("mslc3").set("titletype", "none");
    model.result("pg5").feature("mslc3").set("multiplanexmethod", "coord");
    model.result("pg5").feature("mslc3").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg5").feature("mslc3").set("multiplaneymethod", "coord");
    model.result("pg5").feature("mslc3").set("ycoord", 0);
    model.result("pg5").feature("mslc3").set("multiplanezmethod", "coord");
    model.result("pg5").feature("mslc3").set("zcoord", "th/2");
    model.result("pg5").feature("mslc3").set("rangecoloractive", true);
    model.result("pg5").feature("mslc3").set("rangecolormin", -1);
    model.result("pg5").feature("mslc3").set("rangecolormax", 1);
    model.result("pg5").feature("mslc3").set("colortable", "WaveLightClassic");
    model.result("pg5").feature("mslc3").set("resolution", "normal");
    model.result("pg5").feature("mslc4").label("Slc Sector Xm Ym linext3(v)");
    model.result("pg5").feature("mslc4").set("titletype", "none");
    model.result("pg5").feature("mslc4").set("multiplanexmethod", "coord");
    model.result("pg5").feature("mslc4").set("xcoord", "-a/2*(1-maxdef)");
    model.result("pg5").feature("mslc4").set("multiplaneymethod", "coord");
    model.result("pg5").feature("mslc4").set("ycoord", 0);
    model.result("pg5").feature("mslc4").set("multiplanezmethod", "coord");
    model.result("pg5").feature("mslc4").set("zcoord", "th/2");
    model.result("pg5").feature("mslc4").set("rangecoloractive", true);
    model.result("pg5").feature("mslc4").set("rangecolormin", -1);
    model.result("pg5").feature("mslc4").set("rangecolormax", 1);
    model.result("pg5").feature("mslc4").set("colortable", "WaveLightClassic");
    model.result("pg5").feature("mslc4").set("resolution", "normal");
    model.result("pg5").feature("mslc5").label("Slc Sector Xp Yp linext4(v)");
    model.result("pg5").feature("mslc5").set("titletype", "none");
    model.result("pg5").feature("mslc5").set("multiplanexmethod", "coord");
    model.result("pg5").feature("mslc5").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg5").feature("mslc5").set("multiplaneymethod", "coord");
    model.result("pg5").feature("mslc5").set("ycoord", 0);
    model.result("pg5").feature("mslc5").set("multiplanezmethod", "coord");
    model.result("pg5").feature("mslc5").set("zcoord", "th/2");
    model.result("pg5").feature("mslc5").set("rangecoloractive", true);
    model.result("pg5").feature("mslc5").set("rangecolormin", -1);
    model.result("pg5").feature("mslc5").set("rangecolormax", 1);
    model.result("pg5").feature("mslc5").set("colortable", "WaveLightClassic");
    model.result("pg5").feature("mslc5").set("resolution", "normal");
    model.result("pg6").label("Multislice w");
    model.result("pg6").set("looplevel", new int[]{16});
    model.result("pg6").set("titletype", "manual");
    model.result("pg6")
         .set("title", "w/max(w), max(w) = eval(compt.maxNB(w)), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("pg6").set("paramindicator", "Eigenfrequency=6.1045E9 Hz");
    model.result("pg6").set("showlegends", false);
    model.result("pg6").feature("mslc2").active(false);
    model.result("pg6").feature("mslc2").label("Slc Sector Orig");
    model.result("pg6").feature("mslc2").set("looplevel", new int[]{16});
    model.result("pg6").feature("mslc2")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg6").feature("mslc2").set("titletype", "none");
    model.result("pg6").feature("mslc2").set("multiplanexmethod", "coord");
    model.result("pg6").feature("mslc2").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg6").feature("mslc2").set("multiplaneymethod", "coord");
    model.result("pg6").feature("mslc2").set("ycoord", 0);
    model.result("pg6").feature("mslc2").set("multiplanezmethod", "coord");
    model.result("pg6").feature("mslc2").set("zcoord", "th/2");
    model.result("pg6").feature("mslc2").set("rangecoloractive", true);
    model.result("pg6").feature("mslc2").set("rangecolormin", -1);
    model.result("pg6").feature("mslc2").set("rangecolormax", 1);
    model.result("pg6").feature("mslc2").set("colortable", "WaveLightClassic");
    model.result("pg6").feature("mslc2").set("resolution", "normal");
    model.result("pg6").feature("mslc1").label("Slc Sector Xm Yp linext1(w)");
    model.result("pg6").feature("mslc1").set("titletype", "none");
    model.result("pg6").feature("mslc1").set("multiplanexmethod", "coord");
    model.result("pg6").feature("mslc1").set("xcoord", "-a/2*(1-maxdef)");
    model.result("pg6").feature("mslc1").set("multiplaneymethod", "coord");
    model.result("pg6").feature("mslc1").set("ycoord", 0);
    model.result("pg6").feature("mslc1").set("multiplanezmethod", "coord");
    model.result("pg6").feature("mslc1").set("zcoord", "th/2");
    model.result("pg6").feature("mslc1").set("rangecoloractive", true);
    model.result("pg6").feature("mslc1").set("rangecolormin", -1);
    model.result("pg6").feature("mslc1").set("rangecolormax", 1);
    model.result("pg6").feature("mslc1").set("colortable", "WaveLightClassic");
    model.result("pg6").feature("mslc1").set("resolution", "normal");
    model.result("pg6").feature("mslc3").label("Slc Sector Xp Ym linext2(w)");
    model.result("pg6").feature("mslc3").set("titletype", "none");
    model.result("pg6").feature("mslc3").set("multiplanexmethod", "coord");
    model.result("pg6").feature("mslc3").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg6").feature("mslc3").set("multiplaneymethod", "coord");
    model.result("pg6").feature("mslc3").set("ycoord", 0);
    model.result("pg6").feature("mslc3").set("multiplanezmethod", "coord");
    model.result("pg6").feature("mslc3").set("zcoord", "th/2");
    model.result("pg6").feature("mslc3").set("rangecoloractive", true);
    model.result("pg6").feature("mslc3").set("rangecolormin", -1);
    model.result("pg6").feature("mslc3").set("rangecolormax", 1);
    model.result("pg6").feature("mslc3").set("colortable", "WaveLightClassic");
    model.result("pg6").feature("mslc3").set("resolution", "normal");
    model.result("pg6").feature("mslc4").label("Slc Sector Xm Ym linext3(w)");
    model.result("pg6").feature("mslc4").set("titletype", "none");
    model.result("pg6").feature("mslc4").set("multiplanexmethod", "coord");
    model.result("pg6").feature("mslc4").set("xcoord", "-a/2*(1-maxdef)");
    model.result("pg6").feature("mslc4").set("multiplaneymethod", "coord");
    model.result("pg6").feature("mslc4").set("ycoord", 0);
    model.result("pg6").feature("mslc4").set("multiplanezmethod", "coord");
    model.result("pg6").feature("mslc4").set("zcoord", "th/2");
    model.result("pg6").feature("mslc4").set("rangecoloractive", true);
    model.result("pg6").feature("mslc4").set("rangecolormin", -1);
    model.result("pg6").feature("mslc4").set("rangecolormax", 1);
    model.result("pg6").feature("mslc4").set("colortable", "WaveLightClassic");
    model.result("pg6").feature("mslc4").set("resolution", "normal");
    model.result("pg6").feature("mslc5").label("Slc Sector Xp Yp linext4(w)");
    model.result("pg6").feature("mslc5").set("titletype", "none");
    model.result("pg6").feature("mslc5").set("multiplanexmethod", "coord");
    model.result("pg6").feature("mslc5").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg6").feature("mslc5").set("multiplaneymethod", "coord");
    model.result("pg6").feature("mslc5").set("ycoord", 0);
    model.result("pg6").feature("mslc5").set("multiplanezmethod", "coord");
    model.result("pg6").feature("mslc5").set("zcoord", "th/2");
    model.result("pg6").feature("mslc5").set("rangecoloractive", true);
    model.result("pg6").feature("mslc5").set("rangecolormin", -1);
    model.result("pg6").feature("mslc5").set("rangecolormax", 1);
    model.result("pg6").feature("mslc5").set("colortable", "WaveLightClassic");
    model.result("pg6").feature("mslc5").set("resolution", "normal");
    model.result("pg7").label("Multislice u genext");
    model.result("pg7").set("looplevel", new int[]{16});
    model.result("pg7").set("titletype", "manual");
    model.result("pg7")
         .set("title", "u/max(u), max(u) = eval(compt.maxNB(u)), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("pg7").set("paramindicator", "Eigenfrequency=6.1045E9 Hz");
    model.result("pg7").set("showlegends", false);
    model.result("pg7").feature("mslc2").label("Slc Sector Orig");
    model.result("pg7").feature("mslc2").set("looplevel", new int[]{16});
    model.result("pg7").feature("mslc2")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg7").feature("mslc2").set("titletype", "none");
    model.result("pg7").feature("mslc2").set("multiplanexmethod", "coord");
    model.result("pg7").feature("mslc2").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg7").feature("mslc2").set("multiplaneymethod", "coord");
    model.result("pg7").feature("mslc2").set("ycoord", 0);
    model.result("pg7").feature("mslc2").set("multiplanezmethod", "coord");
    model.result("pg7").feature("mslc2").set("zcoord", "th/2");
    model.result("pg7").feature("mslc2").set("rangecoloractive", true);
    model.result("pg7").feature("mslc2").set("rangecolormin", -1);
    model.result("pg7").feature("mslc2").set("rangecolormax", 1);
    model.result("pg7").feature("mslc2").set("colortable", "WaveLightClassic");
    model.result("pg7").feature("mslc2").set("resolution", "normal");
    model.result("pg7").feature("mslc1").label("Slc Sector Xm Yp");
    model.result("pg7").feature("mslc1").set("titletype", "none");
    model.result("pg7").feature("mslc1").set("multiplanexmethod", "coord");
    model.result("pg7").feature("mslc1").set("xcoord", "-a/2*(1-maxdef)");
    model.result("pg7").feature("mslc1").set("multiplaneymethod", "coord");
    model.result("pg7").feature("mslc1").set("ycoord", 0);
    model.result("pg7").feature("mslc1").set("multiplanezmethod", "coord");
    model.result("pg7").feature("mslc1").set("zcoord", "th/2");
    model.result("pg7").feature("mslc1").set("rangecoloractive", true);
    model.result("pg7").feature("mslc1").set("rangecolormin", -1);
    model.result("pg7").feature("mslc1").set("rangecolormax", 1);
    model.result("pg7").feature("mslc1").set("colortable", "WaveLightClassic");
    model.result("pg7").feature("mslc1").set("resolution", "normal");
    model.result("pg7").feature("mslc3").label("Slc Sector Xp Ym");
    model.result("pg7").feature("mslc3").set("titletype", "none");
    model.result("pg7").feature("mslc3").set("multiplanexmethod", "coord");
    model.result("pg7").feature("mslc3").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg7").feature("mslc3").set("multiplaneymethod", "coord");
    model.result("pg7").feature("mslc3").set("ycoord", 0);
    model.result("pg7").feature("mslc3").set("multiplanezmethod", "coord");
    model.result("pg7").feature("mslc3").set("zcoord", "th/2");
    model.result("pg7").feature("mslc3").set("rangecoloractive", true);
    model.result("pg7").feature("mslc3").set("rangecolormin", -1);
    model.result("pg7").feature("mslc3").set("rangecolormax", 1);
    model.result("pg7").feature("mslc3").set("colortable", "WaveLightClassic");
    model.result("pg7").feature("mslc3").set("resolution", "normal");
    model.result("pg7").feature("mslc4").label("Slc Sector Xm Ym");
    model.result("pg7").feature("mslc4").set("titletype", "none");
    model.result("pg7").feature("mslc4").set("multiplanexmethod", "coord");
    model.result("pg7").feature("mslc4").set("xcoord", "-a/2*(1-maxdef)");
    model.result("pg7").feature("mslc4").set("multiplaneymethod", "coord");
    model.result("pg7").feature("mslc4").set("ycoord", 0);
    model.result("pg7").feature("mslc4").set("multiplanezmethod", "coord");
    model.result("pg7").feature("mslc4").set("zcoord", "th/2");
    model.result("pg7").feature("mslc4").set("rangecoloractive", true);
    model.result("pg7").feature("mslc4").set("rangecolormin", -1);
    model.result("pg7").feature("mslc4").set("rangecolormax", 1);
    model.result("pg7").feature("mslc4").set("colortable", "WaveLightClassic");
    model.result("pg7").feature("mslc4").set("resolution", "normal");
    model.result("pg7").feature("mslc5").active(false);
    model.result("pg7").feature("mslc5").label("Slc Sector Xp Yp");
    model.result("pg7").feature("mslc5").set("titletype", "none");
    model.result("pg7").feature("mslc5").set("multiplanexmethod", "coord");
    model.result("pg7").feature("mslc5").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg7").feature("mslc5").set("multiplaneymethod", "coord");
    model.result("pg7").feature("mslc5").set("ycoord", 0);
    model.result("pg7").feature("mslc5").set("multiplanezmethod", "coord");
    model.result("pg7").feature("mslc5").set("zcoord", "th/2");
    model.result("pg7").feature("mslc5").set("rangecoloractive", true);
    model.result("pg7").feature("mslc5").set("rangecolormin", -1);
    model.result("pg7").feature("mslc5").set("rangecolormax", 1);
    model.result("pg7").feature("mslc5").set("colortable", "WaveLightClassic");
    model.result("pg7").feature("mslc5").set("resolution", "normal");
    model.result("pg8").label("Multislice v genext");
    model.result("pg8").set("looplevel", new int[]{16});
    model.result("pg8").set("titletype", "manual");
    model.result("pg8")
         .set("title", "v/max(v), max(v) = eval(compt.maxNB(v)), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("pg8").set("paramindicator", "Eigenfrequency=6.1045E9 Hz");
    model.result("pg8").set("showlegends", false);
    model.result("pg8").feature("mslc2").label("Slc Sector Orig");
    model.result("pg8").feature("mslc2").set("looplevel", new int[]{16});
    model.result("pg8").feature("mslc2")
         .set("const", new String[][]{{"solid.refpntx", "0", "Reference point for moment computation, x-coordinate"}, {"solid.refpnty", "0", "Reference point for moment computation, y-coordinate"}, {"solid.refpntz", "0", "Reference point for moment computation, z-coordinate"}});
    model.result("pg8").feature("mslc2").set("titletype", "none");
    model.result("pg8").feature("mslc2").set("multiplanexmethod", "coord");
    model.result("pg8").feature("mslc2").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg8").feature("mslc2").set("multiplaneymethod", "coord");
    model.result("pg8").feature("mslc2").set("ycoord", 0);
    model.result("pg8").feature("mslc2").set("multiplanezmethod", "coord");
    model.result("pg8").feature("mslc2").set("zcoord", "th/2");
    model.result("pg8").feature("mslc2").set("rangecoloractive", true);
    model.result("pg8").feature("mslc2").set("rangecolormin", -1);
    model.result("pg8").feature("mslc2").set("rangecolormax", 1);
    model.result("pg8").feature("mslc2").set("colortable", "WaveLightClassic");
    model.result("pg8").feature("mslc2").set("resolution", "normal");
    model.result("pg8").feature("mslc1").label("Slc Sector Xm Yp");
    model.result("pg8").feature("mslc1").set("titletype", "none");
    model.result("pg8").feature("mslc1").set("multiplanexmethod", "coord");
    model.result("pg8").feature("mslc1").set("xcoord", "-a/2*(1-maxdef)");
    model.result("pg8").feature("mslc1").set("multiplaneymethod", "coord");
    model.result("pg8").feature("mslc1").set("ycoord", 0);
    model.result("pg8").feature("mslc1").set("multiplanezmethod", "coord");
    model.result("pg8").feature("mslc1").set("zcoord", "th/2");
    model.result("pg8").feature("mslc1").set("rangecoloractive", true);
    model.result("pg8").feature("mslc1").set("rangecolormin", -1);
    model.result("pg8").feature("mslc1").set("rangecolormax", 1);
    model.result("pg8").feature("mslc1").set("colortable", "WaveLightClassic");
    model.result("pg8").feature("mslc1").set("resolution", "normal");
    model.result("pg8").feature("mslc3").label("Slc Sector Xp Ym");
    model.result("pg8").feature("mslc3").set("titletype", "none");
    model.result("pg8").feature("mslc3").set("multiplanexmethod", "coord");
    model.result("pg8").feature("mslc3").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg8").feature("mslc3").set("multiplaneymethod", "coord");
    model.result("pg8").feature("mslc3").set("ycoord", 0);
    model.result("pg8").feature("mslc3").set("multiplanezmethod", "coord");
    model.result("pg8").feature("mslc3").set("zcoord", "th/2");
    model.result("pg8").feature("mslc3").set("rangecoloractive", true);
    model.result("pg8").feature("mslc3").set("rangecolormin", -1);
    model.result("pg8").feature("mslc3").set("rangecolormax", 1);
    model.result("pg8").feature("mslc3").set("colortable", "WaveLightClassic");
    model.result("pg8").feature("mslc3").set("resolution", "normal");
    model.result("pg8").feature("mslc4").label("Slc Sector Xm Ym");
    model.result("pg8").feature("mslc4").set("titletype", "none");
    model.result("pg8").feature("mslc4").set("multiplanexmethod", "coord");
    model.result("pg8").feature("mslc4").set("xcoord", "-a/2*(1-maxdef)");
    model.result("pg8").feature("mslc4").set("multiplaneymethod", "coord");
    model.result("pg8").feature("mslc4").set("ycoord", 0);
    model.result("pg8").feature("mslc4").set("multiplanezmethod", "coord");
    model.result("pg8").feature("mslc4").set("zcoord", "th/2");
    model.result("pg8").feature("mslc4").set("rangecoloractive", true);
    model.result("pg8").feature("mslc4").set("rangecolormin", -1);
    model.result("pg8").feature("mslc4").set("rangecolormax", 1);
    model.result("pg8").feature("mslc4").set("colortable", "WaveLightClassic");
    model.result("pg8").feature("mslc4").set("resolution", "normal");
    model.result("pg8").feature("mslc5").active(false);
    model.result("pg8").feature("mslc5").label("Slc Sector Xp Yp");
    model.result("pg8").feature("mslc5").set("titletype", "none");
    model.result("pg8").feature("mslc5").set("multiplanexmethod", "coord");
    model.result("pg8").feature("mslc5").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg8").feature("mslc5").set("multiplaneymethod", "coord");
    model.result("pg8").feature("mslc5").set("ycoord", 0);
    model.result("pg8").feature("mslc5").set("multiplanezmethod", "coord");
    model.result("pg8").feature("mslc5").set("zcoord", "th/2");
    model.result("pg8").feature("mslc5").set("rangecoloractive", true);
    model.result("pg8").feature("mslc5").set("rangecolormin", -1);
    model.result("pg8").feature("mslc5").set("rangecolormax", 1);
    model.result("pg8").feature("mslc5").set("colortable", "WaveLightClassic");
    model.result("pg8").feature("mslc5").set("resolution", "normal");

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    model = run3(model);
    run4(model);
  }

}
