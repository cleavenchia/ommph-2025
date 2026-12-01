/*
 * testnanobeam02_onlyxsym.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Mar 29 2025, 01:08 by COMSOL 6.3.0.290. */
public class testnanobeam02_onlyxsym {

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

    model.label("testnanobeam02_onlyxsym.mph");

    model.component("compt").geom("geom").run("trisymBeamHoles");
    model.component("compt").geom("geom").create("mir1", "Mirror");
    model.component("compt").geom("geom").feature("mir1").selection("input").set("trisymBeamHoles");
    model.component("compt").geom("geom").feature("mir1").set("keep", true);
    model.component("compt").geom("geom").feature("mir1").set("axis", new int[]{0, 1, 0});
    model.component("compt").geom("geom").run("mir1");
    model.component("compt").geom("geom").run();

    model.component("compt").coordSystem().create("sys2", "Rotated");
    model.component("compt").coordSystem("sys2").set("angle", new String[]{"0", "0", "35.3/180*pi"});

    model.component("compt").physics("smech").create("lsr1", "LocalSystemResults", 3);
    model.component("compt").physics("smech").feature("lsr1").set("coordinateSystem", "sys2");

    model.component("compt").coordSystem().duplicate("sys3", "sys2");
    model.component("compt").coordSystem("sys3").setIndex("angle", "pi", 1);

    model.study("std1").createAutoSequences("all");

    model.result().create("pg1", "PlotGroup3D");
    model.result("pg1").set("data", "dset1");
    model.result("pg1").setIndex("looplevel", 1, 0);
    model.result("pg1").label("Mode Shape (smech)");
    model.result("pg1").set("showlegends", false);
    model.result("pg1").create("surf1", "Surface");
    model.result("pg1").feature("surf1").set("expr", new String[]{"solid.disp"});
    model.result("pg1").feature("surf1").set("threshold", "manual");
    model.result("pg1").feature("surf1").set("thresholdvalue", 0.2);
    model.result("pg1").feature("surf1").set("colortable", "Rainbow");
    model.result("pg1").feature("surf1").set("colortabletrans", "none");
    model.result("pg1").feature("surf1").set("colorscalemode", "linear");
    model.result("pg1").feature("surf1").set("colortable", "AuroraBorealis");
    model.result("pg1").feature("surf1").create("def", "Deform");
    model.result("pg1").feature("surf1").feature("def").set("expr", new String[]{"u", "v", "w"});
    model.result("pg1").feature("surf1").feature("def").set("descr", "Displacement field");
    model.result().evaluationGroup().create("std1EvgFrq", "EvaluationGroup");
    model.result().evaluationGroup("std1EvgFrq").set("data", "dset1");
    model.result().evaluationGroup("std1EvgFrq").label("Eigenfrequencies (Study 1)");
    model.result().evaluationGroup("std1EvgFrq").create("gev1", "EvalGlobal");
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("expr", "2*pi*freq", 0);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("unit", "rad/s", 0);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("descr", "Angular frequency", 0);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("expr", "imag(freq)/abs(freq)", 1);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("unit", "1", 1);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("descr", "Damping ratio", 1);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("expr", "abs(freq)/imag(freq)/2", 2);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("unit", "1", 2);
    model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("descr", "Quality factor", 2);

    model.component("compt").physics("smech").feature().duplicate("lsr2", "lsr1");
    model.component("compt").physics("smech").feature("lsr2").set("coordinateSystem", "sys3");
    model.component("compt").physics("ewfd").active(false);

    model.study("std1").feature("eig").active(false);
    model.study("std1").createAutoSequences("all");

    model.sol("sol1").runAll();

    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{20});
    model.result("pg1").run();

    model.param().set("mechFreq", "6.1E9");

    model.study("std1").createAutoSequences("all");

    model.sol("sol1").runAll();

    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{6});
    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{7});
    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{8});
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{5});
    model.result("pg1").run();

    model.component("compt").geom("geom").run("fin");
    model.component("compt").geom("geom").run("fin");

    model.sol("sol1").feature("st2").set("useent", "selected");
    model.sol("sol1").feature("st2").set("entsel", new String[]{"sel_NBdom"});

    model.study("std1").createAutoSequences("all");

    model.sol("sol1").runAll();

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
    model.result("pg1").stepFirst(0);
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
    model.result("pg1").create("vol1", "Volume");
    model.result("pg1").feature().remove("vol1");
    model.result("pg1").run();
    model.result().create("pg2", "PlotGroup3D");
    model.result("pg2").run();
    model.result("pg2").set("looplevel", new int[]{8});
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg2").run();
    model.result("pg2").create("slc1", "Slice");
    model.result("pg2").feature("slc1").set("quickxmethod", "coord");
    model.result("pg2").feature("slc1").set("quickx", "a/2*(1-maxdef)");
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepPrevious(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepPrevious(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepPrevious(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepNext(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepNext(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("expr", "solid.eXX+solid.eYY+solid.eZZ");
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepNext(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepPrevious(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepPrevious(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepPrevious(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepNext(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").stepNext(0);
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("colortable", "WaveLightClassic");
    model.result("pg2").feature("slc1").set("rangecoloractive", true);
    model.result("pg2").feature("slc1").set("rangecolormax", 2.964764438922293E7);
    model.result("pg2").run();
    model.result("pg2").run();
    model.result().duplicate("pg3", "pg2");
    model.result("pg3").run();
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("expr", "solid.lsr1.el11");
    model.result("pg3").feature("slc1").set("descr", "Strain tensor, local system, 11-component");
    model.result("pg3").feature("slc1").set("expr", "solid.lsr1.el11+solid.lsr1.el22+solid.lsr1.el33");
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("expr", "solid.lsr1.el11");
    model.result("pg3").run();
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("expr", "solid.eXX");
    model.result("pg2").run();
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("expr", "solid.lsr1.el22");
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("rangecolormin", "-1E7");
    model.result("pg3").feature("slc1").set("rangecolormax", "1E7");
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("rangecolormin", "-1E7");
    model.result("pg2").feature("slc1").set("rangecolormax", "1E7");
    model.result("pg3").run();
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("expr", "solid.eYY");
    model.result("pg2").run();
    model.result("pg3").run();
    model.result("pg2").run();
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("expr", "solid.lsr1.el33");
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("expr", "solid.eZZ");
    model.result("pg2").run();
    model.result("pg3").run();
    model.result("pg3").run();
    model.result().duplicate("pg4", "pg3");
    model.result("pg4").run();
    model.result("pg4").run();
    model.result("pg4").feature("slc1").set("expr", "solid.lsr2.el33");
    model.result("pg4").run();
    model.result("pg4").feature("slc1").set("expr", "solid.lsr2.el22");
    model.result("pg4").run();
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("expr", "solid.lsr1.el22");
    model.result("pg3").run();
    model.result("pg4").run();
    model.result("pg4").feature("slc1").set("expr", "solid.lsr2.el11");
    model.result("pg4").run();
    model.result("pg3").run();
    model.result("pg3").feature("slc1").set("expr", "solid.lsr1.el11");
    model.result("pg3").run();
    model.result("pg4").run();
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("expr", "solid.eXX");
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("expr", "solid.eYY");
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("expr", "solid.eZZ");
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("expr", "solid.eXY");
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("expr", "solid.eXZ");
    model.result("pg2").run();
    model.result("pg2").feature("slc1").set("expr", "solid.eYZ");
    model.result("pg2").run();

    model.component("compt").geom("geom").create("pard1", "PartitionDomains");
    model.component("compt").geom("geom").feature("pard1").set("partitionwith", "workplane");
    model.component("compt").geom("geom").feature("pard1").set("workplane", "cylWP");
    model.component("compt").geom("geom").run("fin");
    model.component("compt").geom("geom").feature("pard1").selection("domain").set("fin", 1, 2, 3, 4);
    model.component("compt").geom("geom").run("pard1");
    model.component("compt").geom("geom").feature().move("pard1", 11);
    model.component("compt").geom("geom").run("pard1");
    model.component("compt").geom("geom").run("fin");

    model.component("compt").physics("smech").selection().set(4);

    model.component("compt").view("view1").hideObjects().create("hide1");
    model.component("compt").view("view1").hideObjects("hide1").init(3);
    model.component("compt").view("view1").hideObjects("hide1").add("fin", 1);
    model.component("compt").view("view1").hideObjects("hide1").add("fin", 3);
    model.component("compt").view("view1").hideObjects("hide1").add("fin", 2);

    model.study("std1").createAutoSequences("all");

    model.sol("sol1").runAll();

    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{7});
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
    model.result("pg1").set("looplevel", new int[]{6});
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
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

    model.component("compt").physics("smech").feature("symBCs").selection()
         .set(5, 8, 16, 19, 21, 22, 27, 28, 33, 34, 39, 40);
    model.component("compt").physics("smech").feature("symBCs").selection().named("sel_ysym");
    model.component("compt").physics("smech").feature("symBCs").selection().named("sel_symBC");
    model.component("compt").physics("smech").feature("symBCs").selection()
         .set(5, 8, 16, 19, 21, 22, 27, 28, 33, 34, 39, 40, 45, 46, 51, 52, 57, 58, 63, 64, 69, 70, 75, 76, 81, 82, 87, 88, 93, 94, 99, 100);

    model.sol("sol1").feature("st2").set("useent", "selected");
    model.sol("sol1").feature("st2").set("entsel", new String[]{"sel_NBdom"});

    model.study("std1").createAutoSequences("all");

    model.sol("sol1").runAll();

    model.result("pg1").run();
    model.result("pg1").set("looplevel", new int[]{8});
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
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();
    model.result("pg1").stepPrevious(0);
    model.result("pg1").run();
    model.result("pg1").stepNext(0);
    model.result("pg1").run();

    model.component("compt").cpl().create("genext1", "GeneralExtrusion");
    model.component("compt").cpl("genext1").selection().set(4);
    model.component("compt").cpl("genext1").set("dstmap", new String[]{"x", "-y", "z"});

    model.sol("sol1").updateSolution();

    model.result("pg1").run();
    model.result().duplicate("pg5", "pg1");
    model.result("pg5").run();
    model.result().remove("pg5");
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").feature().duplicate("surf2", "surf1");
    model.result("pg1").run();
    model.result("pg1").feature("surf2").set("expr", "genext1(solid.disp)");
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").feature("surf1").active(false);
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").feature("surf1").active(true);
    model.result("pg1").run();

    model.component("compt").view("view1").hideObjects().clear();
    model.component("compt").view("view1").hideObjects().create("hide1");
    model.component("compt").view("view1").hideObjects("hide1").init(3);
    model.component("compt").view("view1").hideObjects("hide1").add("fin", 1);
    model.component("compt").view("view1").hideObjects("hide1").add("fin", 3);

    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").set("plotarrayenable", true);
    model.result("pg1").set("arrayaxis", "y");
    model.result("pg1").set("plotarrayenable", false);
    model.result("pg1").run();
    model.result("pg1").run();
    model.result().dataset().create("part1", "Partition");
    model.result("pg1").run();
    model.result("pg1").set("data", "part1");
    model.result("pg1").run();
    model.result().dataset().create("tran1", "Transformation3D");
    model.result().dataset().create("arr1", "Array3D");
    model.result().dataset().create("af1", "ArrayFactor");
    model.result().dataset("af1").set("absolutevalue", true);
    model.result().dataset().create("mir1", "Mirror3D");

    model.sol("sol1").feature("st2").set("useent", "all");

    model.study("std1").feature("eig2").set("useadvanceddisable", false);

    model.component("compt").selection().create("sel1", "Explicit");
    model.component("compt").selection("sel1").set(4);

    model.sol("sol1").feature("st2").set("useent", "selected");

    return model;
  }

  public static Model run3(Model model) {
    model.sol("sol1").feature("st2").set("entsel", new String[]{"sel1"});
    model.sol("sol1").runAll();

    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").run();
    model.result("pg1").feature("surf2").create("trn1", "Transformation");
    model.result("pg1").run();
    model.result("pg1").feature("surf2").feature("trn1").set("move", new String[]{"1E-6", "0", "0"});
    model.result("pg1").run();
    model.result("pg1").feature("surf2").feature("trn1").active(false);
    model.result("pg1").run();
    model.result("pg1").feature("surf2").create("sel1", "Selection");
    model.result("pg1").feature("surf2").feature().remove("sel1");
    model.result("pg1").run();
    model.result("pg1").run();

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    run3(model);
  }

}
