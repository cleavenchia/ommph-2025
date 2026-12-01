/*
 * testnanobeam02Res_testmirdset_rxtal0.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Apr 2 2025, 16:34 by COMSOL 6.3.0.290. */
public class testnanobeam02Res_testmirdset_rxtal0 {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\testcomsoljava");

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
    model.param().set("a", "5.8E-7", "Lattice constant");
    model.param().set("w", "9.29E-7", "Width");
    model.param().set("hx", "2.5E-7", "Hole x-diameter");
    model.param().set("hy", "5.9E-7", "Hole y-diameter");
    model.param().set("theta", "35.0", "Apex half-angle (for tri x-sect)");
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
    model.param().set("theta", "35", "Apex half-angle (for tri x-sect)");
    model.param().set("th", "w/(2*tan(theta*pi/180))", "");
    model.param().set("optBCz", "0", "Opt BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("mecBCz", "0", "Mech BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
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

    model.component("compt").label("compt");

    model.component("compt").geom().create("geom", 3);
    model.component("compt").geom("geom").create("beamWP", "WorkPlane");
    model.component("compt").geom("geom").feature("beamWP").set("quickz", "-th/2");
    model.component("compt").geom("geom").feature("beamWP").geom().create("rect", "Rectangle");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("rect")
         .set("pos", new String[]{"0", "-w/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("rect")
         .set("size", new String[]{"beamLen", "w"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h0", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h0")
         .set("pos", new String[]{"h0x", "h0y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h0")
         .set("semiaxes", new String[]{"h0hx/2", "h0hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h1", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h1")
         .set("pos", new String[]{"h1x", "h1y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h1")
         .set("semiaxes", new String[]{"h1hx/2", "h1hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h2", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h2")
         .set("pos", new String[]{"h2x", "h2y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h2")
         .set("semiaxes", new String[]{"h2hx/2", "h2hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h3", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h3")
         .set("pos", new String[]{"h3x", "h3y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h3")
         .set("semiaxes", new String[]{"h3hx/2", "h3hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h4", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h4")
         .set("pos", new String[]{"h4x", "h4y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h4")
         .set("semiaxes", new String[]{"h4hx/2", "h4hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h5", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h5")
         .set("pos", new String[]{"h5x", "h5y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h5")
         .set("semiaxes", new String[]{"h5hx/2", "h5hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h6", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h6")
         .set("pos", new String[]{"h6x", "h6y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h6")
         .set("semiaxes", new String[]{"h6hx/2", "h6hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h7", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h7")
         .set("pos", new String[]{"h7x", "h7y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h7")
         .set("semiaxes", new String[]{"h7hx/2", "h7hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h8", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h8")
         .set("pos", new String[]{"h8x", "h8y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h8")
         .set("semiaxes", new String[]{"h8hx/2", "h8hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h9", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h9")
         .set("pos", new String[]{"h9x", "h9y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h9")
         .set("semiaxes", new String[]{"h9hx/2", "h9hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h10", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h10")
         .set("pos", new String[]{"h10x", "h10y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h10")
         .set("semiaxes", new String[]{"h10hx/2", "h10hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h11", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h11")
         .set("pos", new String[]{"h11x", "h11y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h11")
         .set("semiaxes", new String[]{"h11hx/2", "h11hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h12", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h12")
         .set("pos", new String[]{"h12x", "h12y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h12")
         .set("semiaxes", new String[]{"h12hx/2", "h12hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("h13", "Ellipse");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h13")
         .set("pos", new String[]{"h13x", "h13y"});
    model.component("compt").geom("geom").feature("beamWP").geom().feature("h13")
         .set("semiaxes", new String[]{"h13hx/2", "h13hy/2"});
    model.component("compt").geom("geom").feature("beamWP").geom().create("beamWPComp", "Compose");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("beamWPComp")
         .set("formula", "rect - h0 - h1 - h2 - h3 - h4 - h5 - h6 - h7 - h8 - h9 - h10 - h11 - h12 - h13");
    model.component("compt").geom("geom").feature("beamWP").geom().feature("beamWPComp").selection("input")
         .set("rect", "h0", "h1", "h2", "h3", "h4", "h5", "h6", "h7", "h8", "h9", "h10", "h11", "h12", "h13");
    model.component("compt").geom("geom").create("rectBeamHoles", "Extrude");
    model.component("compt").geom("geom").feature("rectBeamHoles").set("distance", "th");
    model.component("compt").geom("geom").feature("rectBeamHoles").selection("input").set("beamWP");
    model.component("compt").geom("geom").run("rectBeamHoles");
    model.component("compt").geom("geom").create("triWP", "WorkPlane");
    model.component("compt").geom("geom").feature("triWP").set("planetype", "coordinates");
    model.component("compt").geom("geom").feature("triWP")
         .set("genpoints", new double[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 1}});
    model.component("compt").geom("geom").feature("triWP").geom().feature().create("tripoly", "Polygon");
    model.component("compt").geom("geom").feature("triWP").geom().feature("tripoly").set("type", "solid");
    model.component("compt").geom("geom").feature("triWP").geom().feature("tripoly")
         .set("x", new String[]{"0", "-w/2", "w/2"});
    model.component("compt").geom("geom").feature("triWP").geom().feature("tripoly")
         .set("y", new String[]{"-th/2", "th/2", "th/2"});
    model.component("compt").geom("geom").run("triWP");
    model.component("compt").geom("geom").create("triWPExt", "Extrude");
    model.component("compt").geom("geom").feature("triWPExt").set("distance", "beamLen");
    model.component("compt").geom("geom").feature("triWPExt").selection("input").set("triWP");
    model.component("compt").geom("geom").run("triWPExt");
    model.component("compt").geom("geom").create("triBeamHoles", "Compose");
    model.component("compt").geom("geom").feature("triBeamHoles").set("formula", "triWPExt * rectBeamHoles");
    model.component("compt").geom("geom").feature("triBeamHoles").selection("input")
         .set("triWPExt", "rectBeamHoles");
    model.component("compt").geom("geom").run("triBeamHoles");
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
    model.component("compt").geom("geom").run("PMLCyl");
    model.component("compt").geom("geom").create("fullBeamCyl", "Compose");
    model.component("compt").geom("geom").feature("fullBeamCyl").set("formula", "triBeamHoles + PMLCyl");
    model.component("compt").geom("geom").feature("fullBeamCyl").selection("input").set("triBeamHoles", "PMLCyl");
    model.component("compt").geom("geom").create("symblk", "Block");
    model.component("compt").geom("geom").feature("symblk").set("base", "corner");
    model.component("compt").geom("geom").feature("symblk").set("pos", new String[]{"0", "0", "-rPMLCyl"});
    model.component("compt").geom("geom").feature("symblk")
         .set("size", new String[]{"beamLen", "2*rPMLCyl", "2*rPMLCyl"});
    model.component("compt").geom("geom").run("symblk");
    model.component("compt").geom("geom").create("trisymBeamHoles", "Compose");
    model.component("compt").geom("geom").feature("trisymBeamHoles").set("formula", "symblk * fullBeamCyl");
    model.component("compt").geom("geom").feature("trisymBeamHoles").selection("input").set("symblk", "fullBeamCyl");
    model.component("compt").geom("geom").run("trisymBeamHoles");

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
    model.component("compt").selection().create("sel_symBC", "Union");
    model.component("compt").selection("sel_symBC").label("Symmetry BC planes");
    model.component("compt").selection("sel_symBC").set("entitydim", 2);
    model.component("compt").selection("sel_symBC").set("input", new String[]{"sel_xsym", "sel_ysym"});
    model.component("compt").selection().create("sel_fixedBC", "Union");
    model.component("compt").selection("sel_fixedBC").label("Fixed BC planes");
    model.component("compt").selection("sel_fixedBC").set("entitydim", 2);
    model.component("compt").selection("sel_fixedBC").set("input", new String[]{"sel_xend"});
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

    model.component("compt").material().create("diamond", "Common");
    model.component("compt").material("diamond").label("diamond");
    model.component("compt").material("diamond").propertyGroup("def").set("density", "rho_d");

    return model;
  }

  public static Model run2(Model model) {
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
    model.component("compt").physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", "geom");
    model.component("compt").physics("ewfd").feature("wee1").set("DisplacementFieldModel", "RelativePermittivity");
    model.component("compt").physics("ewfd").feature("wee1").set("epsilonr_mat", "from_mat");
    model.component("compt").physics("ewfd").create("sctr1", "Scattering", 2);
    model.component("compt").physics("ewfd").feature("sctr1").label("Scattering BC");
    model.component("compt").physics("ewfd").feature("sctr1").selection().named("sel_scatBC");

    model.component("compt").mesh().create("mesh");
    model.component("compt").mesh("mesh").automatic(true);
    model.component("compt").mesh("mesh").autoMeshSize(5);
    model.component("compt").mesh("mesh").run();

    model.study().create("std1");
    model.study("std1").create("eig", "Eigenfrequency");
    model.study("std1").feature("eig").label("Eigenfrequency (opt)");
    model.study("std1").feature("eig").set("neigsactive", true);
    model.study("std1").feature("eig").set("neigs", "neigsE");
    model.study("std1").feature("eig").set("eigunit", "Hz");
    model.study("std1").feature("eig").set("shift", "c_const/optWvl[m]");
    model.study("std1").feature("eig").setSolveFor("/physics/smech", false);
    model.study("std1").create("eig2", "Eigenfrequency");
    model.study("std1").feature("eig2").label("Eigenfrequency (mec)");
    model.study("std1").feature("eig2").set("neigsactive", true);
    model.study("std1").feature("eig2").set("neigs", "neigs");
    model.study("std1").feature("eig2").set("eigunit", "Hz");
    model.study("std1").feature("eig2").set("shift", "mechFreq");
    model.study("std1").feature("eig2").setSolveFor("/physics/ewfd", false);

    model.sol().create("sol1");
    model.sol("sol1").study("std1");
    model.sol("sol1").create("st1", "StudyStep");
    model.sol("sol1").feature("st1").set("study", "std1");
    model.sol("sol1").feature("st1").set("studystep", "eig");
    model.sol("sol1").create("v1", "Variables");
    model.sol("sol1").feature("v1").set("control", "eig");
    model.sol("sol1").create("e1", "Eigenvalue");
    model.sol("sol1").feature("e1").set("eigref", "c_const/optWvl[m]");
    model.sol("sol1").feature("e1").set("control", "eig");
    model.sol("sol1").feature("e1").feature("aDef").set("complexfun", true);
    model.sol("sol1").feature("e1").feature("aDef").set("cachepattern", false);
    model.sol("sol1").feature("e1").feature("dDef").active(true);
    model.sol("sol1").feature("e1").feature("dDef").set("linsolver", "pardiso");
    model.sol("sol1").create("su1", "StoreSolution");
    model.sol("sol1").create("st2", "StudyStep");
    model.sol("sol1").feature("st2").set("study", "std1");
    model.sol("sol1").feature("st2").set("studystep", "eig2");
    model.sol("sol1").create("v2", "Variables");
    model.sol("sol1").create("e2", "Eigenvalue");
    model.sol("sol1").feature("e2").set("eigref", "mechFreq");
    model.sol("sol1").feature("e2").set("control", "eig2");
    model.sol("sol1").feature("e2").feature("aDef").set("cachepattern", true);
    model.sol("sol1").attach("std1");
    model.sol("sol1").runAll();

    model.label("testnanobeam02.mph");

    model.component("compt").variable().create("vars");
    model.component("compt").variable("vars")
         .set("E1", "withsol('sol2', ewfd.Ex, setind(lambda,oIdx))", "E-field, x-component");
    model.component("compt").variable("vars")
         .set("E2", "withsol('sol2', ewfd.Ey, setind(lambda,oIdx))", "E-field, y-component");
    model.component("compt").variable("vars")
         .set("E3", "withsol('sol2', ewfd.Ez, setind(lambda,oIdx))", "E-field, z-component");
    model.component("compt").variable("vars")
         .set("E1c", "withsol('sol2', conj( ewfd.Ex ), setind(lambda,oIdx))", "E-field, complex conjugate, x-component");
    model.component("compt").variable("vars")
         .set("E2c", "withsol('sol2', conj( ewfd.Ey ), setind(lambda,oIdx))", "E-field, complex conjugate, y-component");
    model.component("compt").variable("vars")
         .set("E3c", "withsol('sol2', conj( ewfd.Ez ), setind(lambda,oIdx))", "E-field, complex conjugate, z-component");
    model.component("compt").variable("vars")
         .set("D1", "withsol('sol2', ewfd.Dx, setind(lambda,oIdx))", "Electric D-field, x-component");
    model.component("compt").variable("vars")
         .set("D2", "withsol('sol2', ewfd.Dy, setind(lambda,oIdx))", "Electric D-field, y-component");
    model.component("compt").variable("vars")
         .set("D3", "withsol('sol2', ewfd.Dz, setind(lambda,oIdx))", "Electric D-field, z-component");
    model.component("compt").variable("vars").set("Dn2", "n^2 - 1", "n_dia^2 - n_air^2");
    model.component("compt").variable("vars").set("Dn2_1", "1/n^2 - 1", "1/n_dia^2 - 1/n_air^2");
    model.component("compt").variable("vars")
         .set("Enorm", "withsol('sol2', ewfd.normE, setind(lambda,oIdx))", "normalized E-field");
    model.component("compt").variable("vars")
         .set("Enorm2", "withsol('sol2', abs(ewfd.normE)^2, setind(lambda,oIdx))", "squared normalized E-field");
    model.component("compt").variable("vars")
         .set("lambdao", "withsol('sol2', ewfd.lambda0, setind(lambda,oIdx))", "optical mode wavelength");
    model.component("compt").variable("vars")
         .set("oEigFreq", "withsol('sol2', abs(real(ewfd.omega/2/pi)), setind(lambda,oIdx))", "optical mode angular frequency");
    model.component("compt").variable("vars").set("eps0", "epsilon0_const", "eps0");
    model.component("compt").variable("vars").set("epsr", "material.def.epsilonr_iso", "epsr = n^2");
    model.component("compt").variable("vars")
         .set("inteE2", "intdVAll( eps0 * epsr * Enorm2 * symFac )", "integral of eps*|E|^2");
    model.component("compt").variable("vars")
         .set("Vmodeo", "intdVAll( eps0 * epsr * Enorm2 * symFac ) / maxAll( eps0 * epsr * Enorm2 ) / (lambdao/n)^3", "optical mode volume");
    model.component("compt").variable("vars")
         .set("uMaxAbs", "maxNB(abs(solid.disp))", "Max displacement max(abs(u))");
    model.component("compt").variable("vars").set("uSq", "abs(solid.disp)^2", "Squared displacement u^2");
    model.component("compt").variable("vars")
         .set("meff", "symFac*intdVNB(material.def.rho*uSq)/uMaxAbs^2", "Effective mass");
    model.component("compt").variable("vars")
         .set("xzpf", "sqrt(hbar_const/(2*meff*abs(real(solid.omega))))", "Zero-point mechanical displacement");
    model.component("compt").variable("vars").set("S1", "solid.eXX", "Strain tensor, 1st Voigt (xx) component");
    model.component("compt").variable("vars").set("S2", "solid.eYY", "Strain tensor, 2nd Voigt (yy) component");
    model.component("compt").variable("vars").set("S3", "solid.eZZ", "Strain tensor, 3rd Voigt (zz) component");
    model.component("compt").variable("vars").set("S4", "2*solid.eYZ", "Strain tensor, 4th Voigt (yz) component");
    model.component("compt").variable("vars").set("S5", "2*solid.eXZ", "Strain tensor, 5th Voigt (xz) component");
    model.component("compt").variable("vars").set("S6", "2*solid.eXY", "Strain tensor, 6th Voigt (xy) component");
    model.component("compt").variable("vars").set("mNorm", "xzpf/uMaxAbs", "Mech normalization: xzpf/max(abs(u))");
    model.component("compt").variable("vars").set("oNorm", "inteE2", "Opt normalization: int(epsE2)");
    model.component("compt").variable("vars").set("oPreMB", "-0.5*oEigFreq", "Opt prefactor for MB: -0.5*omega_o");
    model.component("compt").variable("vars").set("uDotn", "(u*nX + v*nY + w*nZ)", "Mech term for MB: u dot n");
    model.component("compt").variable("vars")
         .set("epsEt", "Dn2 * eps0 * ( Enorm2 - abs(nx*E1+ny*E2+nz*E3)^2 )", "Opt term for MB: D_n2 * eps0 * E_//^2");
    model.component("compt").variable("vars")
         .set("invepsDn", "Dn2_1 / eps0 * ( abs(nx*D1)^2 + abs(ny*D2)^2 + abs(nz*D3)^2 )", "Opt term for MB: D_invn2 / eps0 * D_perp^2");
    model.component("compt").variable("vars")
         .set("oPrePE", "0.5*oEigFreq*eps0*n^4", "Prefactor for PE: 0.5*omega_o*eps_0*n^4");
    model.component("compt").variable("vars")
         .set("PS1", "(material.def.P11*S1 + material.def.P12*S2 + material.def.P13*S3 + material.def.P14*S4 + material.def.P15*S5 + material.def.P16*S6)", "1st Voigt (xx-) component of PE-strain tensor product");
    model.component("compt").variable("vars")
         .set("PS2", "(material.def.P12*S1 + material.def.P22*S2 + material.def.P23*S3 + material.def.P24*S4 + material.def.P25*S5 + material.def.P26*S6)", "2nd Voigt (yy-) component of PE-strain tensor product");
    model.component("compt").variable("vars")
         .set("PS3", "(material.def.P13*S1 + material.def.P23*S2 + material.def.P33*S3 + material.def.P34*S4 + material.def.P35*S5 + material.def.P36*S6)", "3rd Voigt (zz-) component of PE-strain tensor product");
    model.component("compt").variable("vars")
         .set("PS4", "(material.def.P14*S1 + material.def.P24*S2 + material.def.P34*S3 + material.def.P44*S4 + material.def.P45*S5 + material.def.P46*S6)", "4th Voigt (yz-) component of PE-strain tensor product");
    model.component("compt").variable("vars")
         .set("PS5", "(material.def.P15*S1 + material.def.P25*S2 + material.def.P35*S3 + material.def.P45*S4 + material.def.P55*S5 + material.def.P56*S6)", "5th Voigt (xz-) component of PE-strain tensor product");
    model.component("compt").variable("vars")
         .set("PS6", "(material.def.P16*S1 + material.def.P26*S2 + material.def.P36*S3 + material.def.P46*S4 + material.def.P56*S5 + material.def.P66*S6)", "6th Voigt (xy-) component of PE-strain tensor product");
    model.component("compt").variable("vars")
         .set("gMB", "symFac * ( mNorm ) * ( oPreMB / oNorm ) * intdSMB( ( epsEt - invepsDn ) * ( uDotn ) )", "optomechanical coupling rate integrand, moving boundaries contribution");
    model.component("compt").variable("vars")
         .set("gPE", "symFac * ( oPrePE / oNorm ) * ( mNorm ) * intdVNB( (E1c*(PS1*E1 + PS6*E2 + PS5*E3) + E2c*(PS6*E1 + PS2*E2 + PS4*E3) + E3c*(PS5*E1 + PS4*E2 + PS3*E3)) )", "optomechanical coupling rate integrand, photoelastic contribution");

    model.result().param().set("oIdx", 2, "Opttical eigenmode index");

    model.label("testnanobeam02Res_testmirdset.mph");

    model.result().dataset().create("mir1", "Mirror3D");
    model.result().dataset().create("mir2", "Mirror3D");
    model.result().dataset("mir2").set("data", "mir1");
    model.result().dataset("mir2").set("quickplane", "xz");
    model.result().create("pg1", "PlotGroup3D");
    model.result("pg1").run();
    model.result("pg1").set("data", "dset2");
    model.result().dataset().remove("mir1");
    model.result().dataset().create("dset3", "Solution");
    model.result().dataset("dset3").label("Soln 1");
    model.result().dataset("dset3").tag("sol1dset");
    model.result().dataset().create("dset3", "Solution");
    model.result().dataset("dset3").label("Soln 2");
    model.result().dataset("dset3").set("solution", "sol2");
    model.result().dataset("dset3").tag("sol2dset");
    model.result().dataset("sol1dset").label("Mech soln");
    model.result().dataset("sol1dset").tag("msoldset");
    model.result().dataset("sol2dset").label("Opt soln");
    model.result().dataset("sol2dset").tag("osoldset");
    model.result().dataset().create("mir1", "Mirror3D");
    model.result().dataset("mir1").label("Mech sol mir x");
    model.result().dataset("mir1").set("data", "msoldset");
    model.result().dataset().create("mir2", "Mirror3D");
    model.result().dataset("mir2").label("Mec sol mir y");
    model.result().dataset("mir2").set("data", "mir1");
    model.result().dataset("mir2").set("quickplane", "xz");
    model.result().dataset().create("mir3", "Mirror3D");
    model.result().dataset("mir3").label("Opt sol mir x");
    model.result().dataset("mir3").set("data", "osoldset");
    model.result().dataset("mir3").set("vectortrans", "antisymmetric");
    model.result().dataset().create("mir4", "Mirror3D");
    model.result().dataset("mir4").label("Opt sol mir y");
    model.result().dataset("mir4").set("data", "mir3");
    model.result().dataset("mir4").set("quickplane", "xz");
    model.result().dataset("mir4").set("vectortrans", "antisymmetric");
    model.result("pg1").run();
    model.result("pg1").set("data", "msoldset");
    model.result("pg1").set("looplevel", new int[]{16});
    model.result("pg1").create("vol1", "Volume");
    model.result("pg1").run();
    model.result("pg1").feature("vol1").set("filteractive", false);
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").feature("vol1").create("filt1", "Filter");
    model.result("pg1").run();
    model.result("pg1").feature("vol1").feature("filt1").set("expr", "dom");
    model.result("pg1").run();
    model.result("pg1").feature("vol1").feature("filt1").set("expr", "dom==2");
    model.result("pg1").run();
    model.result("pg1").feature("vol1").feature("filt1").set("expr", "dom==1");
    model.result("pg1").run();
    model.result("pg1").feature("vol1").feature().remove("filt1");
    model.result("pg1").run();

    model.study("std1").feature("eig").set("useadvanceddisable", false);

    model.sol("sol1").feature("st2").set("useent", "selected");
    model.sol("sol1").feature("st2").set("entsel", new String[]{"sel_NBdom"});
    model.sol("sol1").updateSolution();

    model.result("pg1").run();
    model.result("pg1").selection().geom("geom", 3);
    model.result("pg1").selection().named("sel_NBdom");
    model.result("pg1").run();
    model.result("pg1").selection().inherit(false);
    model.result("pg1").run();
    model.result("pg1").selection().inherit(true);
    model.result("pg1").set("showhiddenobjects", false);
    model.result("pg1").run();
    model.result("pg1").feature("vol1").create("sel1", "Selection");
    model.result("pg1").feature("vol1").feature("sel1").selection().named("sel_NBdom");
    model.result("pg1").run();
    model.result("pg1").feature("vol1").feature().remove("sel1");
    model.result("pg1").run();
    model.result("pg1").feature("vol1").create("def1", "Deform");
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").set("data", "mir1");
    model.result("pg1").run();
    model.result("pg1").set("data", "mir2");
    model.result("pg1").run();

    model.component("compt").view().duplicate("view7", "view1");
    model.component("compt").view("view7").hideObjects().create("hide1");
    model.component("compt").view("view7").hideObjects("hide1").init(3);
    model.component("compt").view("view7").hideObjects("hide1").set("trisymBeamHoles", 1);

    model.result("pg1").run();
    model.result("pg1").set("view", "view7");
    model.result("pg1").run();
    model.result("pg1").set("edges", false);
    model.result("pg1").run();
    model.result().create("pg2", "PlotGroup3D");
    model.result("pg2").run();
    model.result("pg2").create("mslc1", "Multislice");
    model.result("pg2").run();
    model.result("pg2").set("data", "osoldset");
    model.result("pg2").set("looplevel", new int[]{2});
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.normE");
    model.result("pg2").feature("mslc1").set("multiplanexmethod", "coord");
    model.result("pg2").feature("mslc1").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg2").feature("mslc1").set("multiplaneymethod", "coord");
    model.result("pg2").feature("mslc1").set("ycoord", 0);
    model.result("pg2").feature("mslc1").set("multiplanezmethod", "coord");
    model.result("pg2").feature("mslc1").set("zcoord", "th/2");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("view", "view1");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("data", "mir3");
    model.result("pg2").run();
    model.result("pg2").set("data", "mir4");
    model.result("pg2").run();
    model.result("pg2").set("edges", false);
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result().dataset("mir3").set("vectortrans", "antisymmetric");
    model.result("pg1").run();
    model.result("pg2").run();
    model.result("pg2").set("edges", true);
    model.result("pg2").run();
    model.result().dataset("mir3").set("vectortrans", "symmetric");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("data", "mir3");
    model.result("pg2").run();
    model.result("pg2").set("data", "mir4");
    model.result("pg2").run();
    model.result().dataset("mir3").set("vectortrans", "antisymmetric");
    model.result().dataset("mir4").set("vectortrans", "symmetric");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("data", "mir3");
    model.result("pg2").run();
    model.result("pg2").set("data", "mir4");
    model.result("pg2").run();
    model.result().dataset("mir4").set("vectortrans", "antisymmetric");
    model.result("pg2").run();
    model.result().dataset().create("sec1", "Sector3D");
    model.result().dataset("sec1").set("data", "osoldset");
    model.result().dataset("sec1").set("method", "pointdir");
    model.result().dataset("sec1").label("opt sec dset");
    model.result().dataset("sec1").set("method", "twopoint");
    model.result().dataset("sec1").set("include", "all");
    model.result().dataset("sec1").set("trans", "rotrefl");
    model.result().dataset("sec1").set("sectors", 4);
    model.result().dataset("sec1").set("rotinv", true);
    model.result().dataset("sec1").set("reflinv", true);
    model.result("pg2").run();
    model.result("pg2").set("data", "sec1");
    model.result("pg2").run();
    model.result().dataset("sec1").set("rotinv", false);
    model.result("pg2").run();
    model.result().dataset("sec1").set("reflinv", false);
    model.result("pg2").run();
    model.result().dataset("sec1").set("reflinv", true);
    model.result("pg2").run();
    model.result().dataset("sec1").set("rotinv", true);
    model.result().dataset("sec1").set("reflinv", false);
    model.result("pg2").run();
    model.result().dataset("mir4").set("quickplane", "zx");
    model.result("pg2").run();
    model.result("pg2").set("data", "mir4");
    model.result("pg2").run();
    model.result().dataset("mir3").set("quickplane", "zy");
    model.result("pg2").run();
    model.result().dataset("mir3").set("vectortrans", "symmetric");
    model.result("pg2").run();
    model.result().dataset("mir4").set("vectortrans", "symmetric");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result().dataset("mir3").set("vectortrans", "antisymmetric");
    model.result("pg2").run();
    model.result().dataset("sec1").set("sectors", 2);
    model.result("pg2").run();
    model.result("pg2").set("data", "sec1");
    model.result("pg2").run();
    model.result().dataset("sec1").label("opt sec dset y");
    model.result().dataset().create("sec2", "Sector3D");
    model.result().dataset("sec2").label("opt sec dset ");
    model.result().dataset("sec1").label("opt sec dset x");
    model.result().dataset("sec2").label("opt sec dset y");
    model.result().dataset("sec1").set("method", "pointdir");
    model.result().dataset("sec1").set("trans", "rotrefl");
    model.result().dataset("sec1").set("reflaxis", new int[]{0, 1, 0});
    model.result().dataset("sec2").set("data", "sec1");
    model.result().dataset("sec2").set("trans", "rotrefl");
    model.result().dataset("sec2").set("method", "pointdir");
    model.result("pg2").run();
    model.result().dataset("sec1").set("reflinv", true);
    model.result("pg2").run();
    model.result("pg2").set("data", "sec2");
    model.result("pg2").run();
    model.result().dataset("sec2").set("reflinv", true);
    model.result("pg2").run();
    model.result().dataset("sec2").set("reflinv", false);
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez");
    model.result("pg2").run();
    model.result().dataset("sec1").set("sectors", 4);
    model.result("pg2").run();
    model.result("pg2").set("data", "sec1");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
    model.result("pg2").run();
    model.result().dataset("sec1").set("rotinv", false);
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").run();
    model.result().dataset("mir3").set("planetype", "general");
    model.result().dataset("mir3").set("genmethod", "pointnormal");
    model.result().dataset("mir3").set("genpnvec", new int[]{-1, 0, 0});
    model.result().dataset("mir4").set("planetype", "general");
    model.result().dataset("mir4").set("genmethod", "pointnormal");
    model.result().dataset("mir4").set("genpnvec", new int[]{0, -1, 0});
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("data", "mir4");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
    model.result("pg2").run();
    model.result().dataset("mir4").set("genpnvec", new int[]{0, 1, 0});
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result().dataset("mir4").set("vectortrans", "antisymmetric");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("data", "mir3");
    model.result("pg2").run();
    model.result("pg2").set("data", "mir4");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez");
    model.result("pg2").run();
    model.result().dataset("mir4").set("vectortrans", "symmetric");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.normE");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("looplevel", new int[]{1});
    model.result("pg2").run();
    model.result("pg2").set("looplevel", new int[]{2});
    model.result("pg2").run();
    model.result("pg2").run();
    model.result().dataset("sec1").set("method", "twopoint");
    model.result().dataset("sec1").set("reflaxis", new int[]{1, 0, 0});
    model.result().dataset("sec1").set("reflinv", false);
    model.result().dataset("sec1").set("rotinv", true);
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("data", "sec1");

    return model;
  }

  public static Model run3(Model model) {
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("colortable", "WaveLightClassic");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("data", "mir4");
    model.result("pg2").run();
    model.result().dataset("mir4").set("vectortrans", "antisymmetric");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
    model.result("pg2").run();
    model.result().dataset("mir4").set("genpnvec", new int[]{0, -1, 0});
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result().dataset("mir4").set("data", "osoldset");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("data", "sec1");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez");
    model.result("pg2").run();

    model.label("testnanobeam02Res_testmirdset.mph");

    model.result("pg2").run();
    model.result().create("pg3", "PlotGroup3D");
    model.result("pg3").run();
    model.result("pg3").set("data", "mir3");
    model.result("pg3").set("looplevel", new int[]{2});
    model.result("pg3").run();
    model.result("pg3").create("vol1", "Volume");
    model.result("pg3").feature("vol1").set("expr", "mir1side");
    model.result("pg3").run();
    model.result("pg3").run();
    model.result("pg3").run();
    model.result("pg3").run();
    model.result("pg3").feature("vol1").set("expr", "mir3side");
    model.result("pg3").run();
    model.result("pg3").create("slc1", "Slice");
    model.result("pg3").feature("slc1").set("quickplane", "xy");
    model.result("pg3").feature("slc1").set("quickzmethod", "coord");
    model.result("pg3").feature("slc1").set("quickz", "th/2");
    model.result("pg3").run();
    model.result("pg3").run();
    model.result("pg3").feature("vol1").active(false);
    model.result("pg3").run();
    model.result("pg3").run();
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("expr", "mir3side");
    model.result("pg3").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
    model.result("pg2").run();
    model.result().dataset("sec2").set("hasspacevars", false);
    model.result("pg3").run();
    model.result("pg2").run();
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("expr", "2*mir3side - 1");
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("expr", "(2*mir3side - 1)/abs(2*mir3side - 1)");
    model.result("pg3").run();
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("smooth", "none");
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("smooth", "internal");
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("smooth", "material");
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("smooth", "none");
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("expr", "(2*mir3side - 1)");
    model.result("pg3").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex*(2*mir3side - 1)");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("data", "mir4");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex*(2*mir4side - 1)");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result().dataset("mir4").set("data", "mir3");
    model.result().dataset("osoldset").set("frametype", "spatial");
    model.result().dataset("mir4").set("hasvar", false);
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey*(2*mir4side - 1)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey*(2*mir3side - 1)");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey/maxAll(ewfd.Ey)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("rangecoloractive", true);
    model.result("pg2").feature("mslc1").set("rangecolormin", -1);
    model.result("pg2").feature("mslc1").set("rangecolormax", 1);
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex/maxAll(ewfd.Ex)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez/maxAll(ewfd.Ez)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey/maxAll(ewfd.Ey)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex/maxAll(ewfd.Ex)");
    model.result("pg2").run();
    model.result().dataset("mir3").set("genpnvec", new int[]{1, 0, 0});
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey/maxAll(ewfd.Ey)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez/maxAll(ewfd.Ez)");
    model.result("pg2").run();
    model.result().dataset("mir3").set("genpnvec", new int[]{-1, 0, 0});
    model.result().dataset("mir4").set("genpnvec", new int[]{0, 1, 0});
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey/maxAll(ewfd.Ey)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex/maxAll(ewfd.Ex)");
    model.result("pg2").run();
    model.result().dataset("mir3").set("vectortrans", "symmetric");
    model.result().dataset("mir4").set("genpnvec", new int[]{0, -1, 0});
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey/maxAll(ewfd.Ey)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez/maxAll(ewfd.Ez)");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey/maxAll(ewfd.Ey)");
    model.result("pg2").run();
    model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex/maxAll(ewfd.Ex)");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").label("Ex");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result().duplicate("pg4", "pg2");
    model.result("pg4").run();
    model.result("pg4").label("Ey");
    model.result("pg4").run();
    model.result("pg2").run();
    model.result().move("pg2", 2);
    model.result("pg4").run();
    model.result("pg4").feature("mslc1").set("expr", "ewfd.Ey/maxAll(ewfd.Ey)");
    model.result("pg4").run();
    model.result("pg4").run();
    model.result("pg4").run();
    model.result().duplicate("pg5", "pg4");
    model.result("pg5").run();
    model.result("pg5").label("Ez");
    model.result("pg5").run();
    model.result("pg5").feature("mslc1").set("expr", "ewfd.Ez/maxAll(ewfd.Ez)");
    model.result("pg5").run();
    model.result().dataset("mir3").set("vectortrans", "antisymmetric");
    model.result().dataset("mir4").set("vectortrans", "symmetric");
    model.result("pg2").run();
    model.result("pg4").run();
    model.result("pg5").run();
    model.result("pg5").run();
    model.result("pg5").run();
    model.result().dataset("mir3").set("vectortrans", "symmetric");
    model.result("pg2").run();
    model.result("pg4").run();
    model.result("pg5").run();
    model.result().dataset("mir4").set("data", "osoldset");
    model.result().dataset("mir3").set("data", "mir4");
    model.result().dataset("mir3").set("vectortrans", "antisymmetric");
    model.result().dataset("mir4").set("vectortrans", "antisymmetric");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg2").set("data", "mir3");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg4").run();
    model.result("pg4").set("data", "mir3");
    model.result("pg4").run();
    model.result("pg5").run();
    model.result("pg5").set("data", "mir3");
    model.result("pg5").run();
    model.result("pg4").run();
    model.result("pg2").run();
    model.result().dataset("mir3").set("vectortrans", "symmetric");
    model.result("pg2").run();
    model.result("pg4").run();
    model.result("pg5").run();
    model.result().dataset("mir4").set("vectortrans", "symmetric");
    model.result("pg2").run();
    model.result("pg4").run();
    model.result("pg5").run();
    model.result().dataset("mir3").set("vectortrans", "antisymmetric");
    model.result("pg2").run();
    model.result("pg4").run();
    model.result("pg5").run();
    model.result("pg1").run();
    model.result().dataset("mir2").set("vectortrans", "antisymmetric");
    model.result("pg1").run();
    model.result().dataset("mir1").set("vectortrans", "antisymmetric");
    model.result().dataset("mir2").set("vectortrans", "symmetric");
    model.result("pg1").run();
    model.result().dataset("mir1").set("vectortrans", "symmetric");
    model.result().dataset("mir4").set("vectortrans", "antisymmetric");
    model.result().dataset("mir4").set("data", "mir1");
    model.result().dataset("mir3").set("data", "osoldset");
    model.result("pg2").run();
    model.result("pg2").set("data", "mir4");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result().dataset("mir4").set("data", "mir3");
    model.result("pg2").run();
    model.result("pg4").run();
    model.result("pg2").run();
    model.result("pg4").run();
    model.result("pg4").run();
    model.result("pg4").set("data", "mir4");
    model.result("pg4").run();
    model.result("pg5").run();
    model.result("pg5").run();
    model.result("pg5").set("data", "mir4");
    model.result("pg5").run();
    model.result("pg5").run();
    model.result().dataset("mir3").set("hasvar", true);
    model.result().dataset("mir3").set("sidevar", "mir3side1");
    model.result().dataset("mir3").set("spacevars", new String[]{"mir3x1", "mir3y", "mir3z"});
    model.result().dataset("mir3").setIndex("spacevars", "mir3y1", 1);
    model.result().dataset("mir3").setIndex("spacevars", "mir3z1", 2);
    model.result().dataset("mir3").set("removesymelem", false);
    model.result().dataset("mir3").setIndex("spacevars", "mir3z", 2);
    model.result().dataset("mir3").setIndex("spacevars", "mir3y", 1);
    model.result().dataset("mir3").set("spacevars", new String[]{"mir3x", "mir3y", "mir3z"});
    model.result().dataset("mir3").set("sidevar", "mir3side");
    model.result().dataset("mir3").set("hasvar", true);
    model.result("pg1").run();
    model.result("pg3").run();
    model.result("pg1").run();
    model.result("pg1").label("Displacement mech");
    model.result("pg1").run();
    model.result("pg1").feature("vol1").set("expr", "solid.disp/maxNB(solid.disp)");
    model.result("pg2").run();
    model.result("pg2").run();
    model.result("pg1").run();

    model.component("compt").func().create("an1", "Analytic");

    model.component("compt").probe().create("pdom1", "DomainPoint");

    model.result("pg1").run();
    model.result().create("pg6", "PlotGroup3D");
    model.result("pg6").run();
    model.result("pg6").set("looplevel", new int[]{16});
    model.result("pg6").set("data", "mir2");
    model.result("pg6").label("Strain");
    model.result("pg6").create("mslc1", "Multislice");
    model.result().create("pg7", "PlotGroup3D");
    model.result("pg7").run();
    model.result("pg7").create("pt1", "Point");
    model.result("pg7").run();
    model.result("pg7").feature().remove("pt1");
    model.result("pg7").run();
    model.result("pg7").create("arwv1", "ArrowVolume");
    model.result("pg7").run();
    model.result("pg7").feature().remove("arwv1");
    model.result("pg7").run();
    model.result("pg7").create("fun1", "Function3D");
    model.result("pg7").run();
    model.result("pg7").set("data", "mir2");
    model.result("pg7").create("syss1", "CoordSysSurface");
    model.result("pg7").run();
    model.result("pg7").feature().remove("fun1");
    model.result("pg7").feature().remove("syss1");
    model.result("pg7").run();
    model.result("pg7").create("rp1", "RadiationPattern");
    model.result("pg7").feature().remove("rp1");
    model.result("pg7").run();
    model.result("pg7").create("mmv1", "MaxMinVolume");
    model.result("pg7").run();
    model.result("pg7").feature().remove("mmv1");
    model.result("pg7").run();
    model.result("pg7").create("fun1", "Function3D");
    model.result("pg7").feature("fun1").set("expr", "x");
    model.result("pg7").run();
    model.result("pg7").run();
    model.result("pg7").feature().remove("fun1");
    model.result("pg7").run();
    model.result("pg6").run();
    model.result("pg6").feature("mslc1").set("expr", "solid.eXX");
    model.result("pg6").feature("mslc1").set("multiplanexmethod", "coord");
    model.result("pg6").feature("mslc1").set("xcoord", "a/2*(1-maxdef)");
    model.result("pg6").feature("mslc1").set("multiplaneymethod", "coord");
    model.result("pg6").feature("mslc1").set("ycoord", 0);
    model.result("pg6").feature("mslc1").set("multiplanezmethod", "coord");
    model.result("pg6").feature("mslc1").set("zcoord", "th/2");
    model.result("pg6").feature("mslc1").set("expr", "solid.eXX/maxNB(solid.eXX)");
    model.result("pg6").run();
    model.result("pg6").feature("mslc1").set("colortable", "WaveLightClassic");
    model.result("pg6").run();
    model.result("pg6").set("view", "view7");
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg6").feature("mslc1").set("expr", "solid.eXX/maxNB(solid.disp)");
    model.result("pg6").run();
    model.result("pg6").feature("mslc1").set("expr", "solid.eXX/maxNB(solid.eXX)");
    model.result("pg6").run();
    model.result("pg6").feature("mslc1").set("rangecoloractive", true);
    model.result("pg6").feature("mslc1").set("rangecolormin", -1);
    model.result("pg6").feature("mslc1").set("rangecolormax", 1);
    model.result("pg6").run();
    model.result("pg6").label("Strain XX");
    model.result("pg5").run();
    model.result("pg7").run();
    model.result().remove("pg7");
    model.result("pg6").run();
    model.result().duplicate("pg7", "pg6");
    model.result("pg7").run();
    model.result("pg7").label("Strain YY");
    model.result("pg7").run();
    model.result("pg7").feature("mslc1").set("expr", "solid.eYY/maxNB(solid.eYY)");
    model.result("pg7").run();
    model.result("pg7").run();
    model.result().duplicate("pg8", "pg7");
    model.result("pg8").run();
    model.result("pg8").label("Strain ZZ");
    model.result("pg8").run();
    model.result("pg8").feature("mslc1").set("expr", "solid.eZZ/maxNB(solid.eZZ)");
    model.result("pg8").run();
    model.result().duplicate("pg9", "pg8");
    model.result("pg9").run();
    model.result("pg9").label("Strain YZ");
    model.result("pg8").run();
    model.result("pg9").run();
    model.result("pg9").run();
    model.result("pg9").feature("mslc1").set("expr", "solid.eYZ/maxNB(solid.eYZ)");
    model.result("pg9").run();
    model.result("pg9").run();
    model.result().duplicate("pg10", "pg9");
    model.result("pg10").run();
    model.result("pg10").label("Strain XZ");
    model.result("pg10").run();
    model.result("pg10").feature("mslc1").set("expr", "solid.eXZ/maxNB(solid.eXZ)");
    model.result("pg10").run();
    model.result("pg10").run();
    model.result().duplicate("pg11", "pg10");
    model.result("pg11").run();
    model.result("pg11").label("Strain XY");
    model.result("pg11").run();
    model.result("pg11").feature("mslc1").set("expr", "solid.eXY/maxNB(solid.eXY)");
    model.result("pg11").run();
    model.result("pg6").run();
    model.result("pg1").run();
    model.result("pg11").run();
    model.result("pg6").run();
    model.result().duplicate("pg12", "pg6");
    model.result().duplicate("pg13", "pg7");
    model.result().duplicate("pg14", "pg8");
    model.result("pg12").run();
    model.result("pg12").label("Displ X");
    model.result("pg12").run();
    model.result("pg12").feature("mslc1").set("descr", "solid.eXX/maxNB(solid.eXX) Displacement field, X-component");
    model.result("pg12").feature("mslc1").set("expr", "u/maxNB(u)");
    model.result("pg12").run();
    model.result("pg13").run();
    model.result("pg13").label("Displ Y");
    model.result("pg13").run();
    model.result("pg13").feature("mslc1").set("expr", "v/maxNB(v)");
    model.result("pg13").run();
    model.result("pg14").run();
    model.result("pg14").label("Displ Z");
    model.result("pg14").run();
    model.result("pg14").feature("mslc1").set("expr", "w/maxNB(w)");
    model.result("pg14").run();

    model.label("testnanobeam02Res_testmirdset.mph");

    model.result("pg14").run();

    model.param().set("rxtal_deg", "0");

    model.study("std1").createAutoSequences("all");

    model.component("compt").probe("pdom1").genResult("none");

    model.sol("sol1").runAll();

    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{15});
    model.result("pg1").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg7").run();
    model.result("pg8").run();
    model.result("pg9").run();
    model.result("pg10").run();
    model.result("pg11").run();
    model.result("pg12").run();
    model.result("pg13").run();
    model.result("pg14").run();

    model.component("compt").coordSystem().create("sys2", "Rotated");
    model.component("compt").coordSystem("sys2").label("rxtal45");
    model.component("compt").coordSystem("sys2").set("name", "rxt45");
    model.component("compt").coordSystem("sys2").set("angle", new String[]{"pi/4", "0", "0"});
    model.component("compt").coordSystem("sys2").set("frametype", "spatial");

    model.component("compt").physics("smech").create("lsr1", "LocalSystemResults", 3);
    model.component("compt").physics("smech").feature("lsr1").set("coordinateSystem", "sys2");

    model.component("compt").probe("pdom1").genResult("none");

    model.sol("sol1").updateSolution();

    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").feature("vol1")
         .set("descr", "solid.disp/maxNB(solid.disp) Displacement field, local system, x1-component");
    model.result("pg1").feature("vol1")
         .set("expr", "sqrt(solid.lsr1.u1^2+solid.lsr1.u2^2+solid.lsr1.u3^2)/maxNB(sqrt(solid.lsr1.u1^2+solid.lsr1.u2^2+solid.lsr1.u3^2))");
    model.result("pg1").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg15").set("window", "window1");
    model.result("pg15").run();
    model.result().remove("pg15");
    model.result("pg6").run();
    model.result().duplicate("pg15", "pg6");
    model.result().duplicate("pg16", "pg7");
    model.result().duplicate("pg17", "pg8");
    model.result().duplicate("pg18", "pg9");
    model.result().duplicate("pg19", "pg10");
    model.result().duplicate("pg20", "pg11");
    model.result().duplicate("pg21", "pg12");
    model.result().duplicate("pg22", "pg13");
    model.result().duplicate("pg23", "pg14");
    model.result("pg15").run();
    model.result("pg15").run();
    model.result("pg15").feature("mslc1")
         .set("descr", "solid.eXX/maxNB(solid.eXX) Strain tensor, local system, 11-component");
    model.result("pg15").feature("mslc1").set("expr", "solid.lsr1.el11/maxNB(solid.lsr1.el11)");
    model.result("pg15").run();
    model.result("pg16").run();
    model.result("pg16").run();
    model.result("pg16").feature("mslc1").set("expr", "solid.lsr1.el22/maxNB(solid.lsr1.el22)");
    model.result("pg16").run();
    model.result("pg16").run();
    model.result("pg15").run();
    model.result("pg15").set("looplevel", new int[]{15});
    model.result("pg15").run();
    model.result("pg15").run();
    model.result("pg16").run();
    model.result("pg16").set("looplevel", new int[]{15});
    model.result("pg16").run();
    model.result("pg15").run();
    model.result("pg15").run();
    model.result("pg16").run();
    model.result("pg16").run();
    model.result("pg16").run();
    model.result("pg15").run();
    model.result("pg16").run();
    model.result("pg1").run();
    model.result("pg15").run();
    model.result("pg17").run();
    model.result("pg17").set("looplevel", new int[]{15});
    model.result("pg17").run();
    model.result("pg17").run();
    model.result("pg17").feature("mslc1").set("expr", "solid.lsr1.el33/maxNB(solid.lsr1.el33)");
    model.result("pg17").run();

    model.component("compt").coordSystem("sys2").set("frametype", "material");

    model.component("compt").physics("smech").feature("lsr1").label("Rot45");

    model.component("compt").probe("pdom1").genResult("none");

    model.sol("sol1").updateSolution();

    model.result("pg1").run();
    model.result("pg15").run();
    model.result("pg15").run();
    model.result("pg15").run();
    model.result("pg16").run();
    model.result("pg7").run();
    model.result("pg16").run();
    model.result("pg17").run();
    model.result("pg17").run();
    model.result("pg18").run();
    model.result("pg18").set("looplevel", new int[]{15});
    model.result("pg18").run();
    model.result("pg18").feature("mslc1").set("expr", "solid.lsr1.el23/maxNB(solid.lsr1.el23)");
    model.result("pg18").run();
    model.result("pg19").run();
    model.result("pg19").run();
    model.result("pg19").set("looplevel", new int[]{15});
    model.result("pg19").run();
    model.result("pg19").feature("mslc1").set("expr", "solid.lsr1.el13/maxNB(solid.lsr1.el13)");
    model.result("pg19").run();
    model.result("pg18").run();
    model.result("pg20").run();
    model.result("pg20").feature("mslc1").set("expr", "solid.lsr1.el12/maxNB(solid.lsr1.el12)");
    model.result("pg20").run();
    model.result("pg20").run();
    model.result("pg20").set("looplevel", new int[]{15});
    model.result("pg20").run();
    model.result("pg21").run();
    model.result("pg21").set("looplevel", new int[]{15});
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg6").set("looplevel", new int[]{15});
    model.result("pg6").run();
    model.result("pg1").run();
    model.result("pg15").run();
    model.result("pg15").run();
    model.result("pg16").run();
    model.result("pg16").run();
    model.result("pg17").run();
    model.result("pg17").run();
    model.result("pg18").run();
    model.result("pg18").run();
    model.result("pg19").run();
    model.result("pg19").run();
    model.result("pg20").run();
    model.result("pg20").run();
    model.result("pg21").run();
    model.result("pg21").run();
    model.result("pg21").feature("mslc1").set("descr", "u/maxNB(u) Displacement field, local system, x1-component");
    model.result("pg21").feature("mslc1").set("expr", "solid.lsr1.u1/maxNB(solid.lsr1.u1)");
    model.result("pg21").run();
    model.result("pg22").run();
    model.result("pg22").feature("mslc1").set("expr", "solid.lsr1.u2/maxNB(solid.lsr1.u2)");
    model.result("pg22").run();
    model.result("pg23").run();
    model.result("pg23").set("looplevel", new int[]{15});
    model.result("pg22").run();
    model.result("pg22").set("looplevel", new int[]{15});
    model.result("pg22").run();
    model.result("pg21").run();
    model.result("pg22").run();
    model.result("pg23").run();
    model.result("pg23").run();
    model.result("pg23").feature("mslc1").set("expr", "solid.lsr1.u3/maxNB(solid.lsr1.u3)");
    model.result("pg23").run();
    model.result("pg7").run();
    model.result("pg6").run();
    model.result("pg7").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{16});
    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{15});
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg7").run();
    model.result("pg7").stepPrevious(0);
    model.result("pg7").run();
    model.result("pg7").run();
    model.result("pg6").run();
    model.result("pg7").run();
    model.result("pg8").run();
    model.result("pg8").stepPrevious(0);
    model.result("pg8").run();
    model.result("pg8").run();
    model.result("pg8").run();
    model.result("pg9").run();
    model.result("pg8").run();
    model.result("pg9").run();
    model.result("pg9").stepPrevious(0);
    model.result("pg9").run();
    model.result("pg9").run();
    model.result("pg10").run();
    model.result("pg10").stepPrevious(0);
    model.result("pg10").run();
    model.result("pg10").run();
    model.result("pg11").run();
    model.result("pg11").stepPrevious(0);
    model.result("pg11").run();
    model.result("pg11").run();
    model.result("pg12").run();
    model.result("pg12").stepPrevious(0);
    model.result("pg12").run();
    model.result("pg12").run();
    model.result("pg13").run();
    model.result("pg13").stepPrevious(0);
    model.result("pg13").run();
    model.result("pg12").run();
    model.result("pg13").run();
    model.result("pg14").run();
    model.result("pg14").stepPrevious(0);
    model.result("pg14").run();
    model.result("pg14").run();
    model.result("pg15").run();
    model.result("pg15").run();
    model.result("pg16").run();
    model.result("pg16").run();
    model.result("pg17").run();
    model.result("pg17").run();
    model.result("pg18").run();
    model.result("pg19").run();
    model.result("pg18").run();
    model.result("pg19").run();
    model.result("pg19").run();
    model.result("pg20").run();
    model.result("pg19").run();
    model.result("pg20").run();
    model.result("pg21").run();
    model.result("pg21").run();
    model.result("pg22").run();
    model.result("pg22").run();
    model.result("pg23").run();
    model.result("pg23").run();

    model.component("compt").coordSystem("sys2").set("frametype", "spatial");

    model.component("compt").probe("pdom1").genResult("none");

    model.sol("sol1").updateSolution();

    model.result("pg1").run();
    model.result("pg23").run();
    model.result("pg22").run();
    model.result("pg22").run();
    model.result("pg21").run();
    model.result("pg21").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg6").run();
    model.result("pg15").run();
    model.result("pg6").run();
    model.result("pg7").run();

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    run3(model);
  }

}
