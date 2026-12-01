/*
 * testnanobeam01_1std2sol_solved.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Mar 21 2025, 11:56 by COMSOL 6.3.0.290. */
public class testnanobeam01_1std2sol_solved {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("D:\\chiac\\testcomsoljava");

    model.label("model");

    model.param().set("comptName", "compt", "Component name");
    model.param().set("geomName", "geom", "Geometry name");
    model.param().set("n_dims", 3, "No. of geometry dimensions");
    model.param().set("stol", "1E-8", "Tolerance for selections");
    model.param().set("rho_d", "3500", "Diamond material density [kg m^-3]");
    model.param().set("rxtal", "45.0", "Crystal rotation about <001> axis");
    model.param().set("D11", "1.1785E12", "Elasticity tensor, Voigt, 11-component [Pa]");
    model.param().set("D12", "2.25E10", "Elasticity tensor, Voigt, 12-component [Pa]");
    model.param().set("D13", "1.25E11", "Elasticity tensor, Voigt, 13-component [Pa]");
    model.param().set("D33", "1.076E12", "Elasticity tensor, Voigt, 33-component [Pa]");
    model.param().set("D44", "5.78E11", "Elasticity tensor, Voigt, 44-component [Pa]");
    model.param().set("D66", "4.755E11", "Elasticity tensor, Voigt, 66-component [Pa]");
    model.param().set("n", "2.386", "Diamond refractive index");
    model.param().set("Delta_n2", "n^2-1", "n_dia^2 - n_air^2");
    model.param().set("Delta_n2_1", "1/n^2-1", "1/n_dia^2 - 1/n_air^2");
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

    model.component("compt").cpl().create("maxopNB", "Maximum");
    model.component("compt").cpl("maxopNB").set("opname", "maxopNB");
    model.component("compt").cpl("maxopNB").label("Maximum over nanobeam");
    model.component("compt").cpl("maxopNB").selection().named("sel_NBdom");
    model.component("compt").cpl("maxopNB").set("points", "node");
    model.component("compt").cpl().create("maxopAll", "Maximum");
    model.component("compt").cpl("maxopAll").set("opname", "maxopAll");
    model.component("compt").cpl("maxopAll").label("Maximum over all domains");
    model.component("compt").cpl("maxopAll").selection().named("sel_dom");
    model.component("compt").cpl("maxopAll").set("points", "node");
    model.component("compt").cpl().create("intopNB", "Integration");
    model.component("compt").cpl("intopNB").set("opname", "intopNB");
    model.component("compt").cpl("intopNB").label("Integration (volume) over nanobeam");
    model.component("compt").cpl("intopNB").selection().named("sel_NBdom");
    model.component("compt").cpl().create("intopAll", "Integration");
    model.component("compt").cpl("intopAll").set("opname", "intopAll");
    model.component("compt").cpl("intopAll").label("Integration (volume) over all domains");
    model.component("compt").cpl("intopAll").selection().named("sel_dom");
    model.component("compt").cpl().create("intopMB", "Integration");
    model.component("compt").cpl("intopMB").set("opname", "intopMB");
    model.component("compt").cpl("intopMB").label("Integration (surface) over moving boundaries");
    model.component("compt").cpl("intopMB").selection().named("sel_MB");

    model.component("compt").material().create("diamond", "Common");
    model.component("compt").material("diamond").label("diamond");

    return model;
  }

  public static Model run2(Model model) {
    model.component("compt").material("diamond").propertyGroup("def").set("density", "rho_d");
    model.component("compt").material("diamond").propertyGroup()
         .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("DVo", new String[]{"D11", "D12", "D13", "0", "0", "0", "D12", "D11", "D13", "0", 
         "0", "0", "D13", "D13", "D33", "0", "0", "0", "0", "0", 
         "0", "D44", "0", "0", "0", "0", "0", "0", "D44", "0", 
         "0", "0", "0", "0", "0", "D66"});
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

    model.label("testnanobeam01_nostd.mph");

    model.study().create("std1");
    model.study().remove("std1");
    model.study().create("std1");
    model.study("std1").setStoreCompleteHistory(true);
    model.study("std1").create("eig", "Eigenfrequency");
    model.study("std1").feature("eig").set("neigsactive", true);
    model.study("std1").feature("eig").set("neigs", "neigsE");
    model.study("std1").feature("eig").set("eigunit", "Hz");
    model.study("std1").feature("eig").set("shift", "c_const/optWvl[m]");
    model.study("std1").feature("eig").setSolveFor("/physics/smech", false);
    model.study("std1").create("eig2", "Eigenfrequency");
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
    model.sol("sol1").feature("e1").create("d1", "Direct");
    model.sol("sol1").feature("e1").feature("d1").set("linsolver", "mumps");
    model.sol("sol1").feature("e1").feature("d1").label("Suggested Direct Solver (ewfd)");
    model.sol("sol1").feature("e1").create("i1", "Iterative");
    model.sol("sol1").feature("e1").feature("i1").set("linsolver", "bicgstab");
    model.sol("sol1").feature("e1").feature("i1").set("prefuntype", "left");
    model.sol("sol1").feature("e1").feature("i1").label("Suggested Iterative Solver (ewfd)");
    model.sol("sol1").feature("e1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").create("sv1", "SORVector");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
         .set("prefun", "sorvec");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1").set("iter", 2);
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1").set("relax", 1);
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("pr").feature("sv1")
         .set("sorvecdof", new String[]{"compt_E"});
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").create("sv1", "SORVector");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
         .set("prefun", "soruvec");
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1").set("iter", 2);
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1").set("relax", 1);
    model.sol("sol1").feature("e1").feature("i1").feature("mg1").feature("po").feature("sv1")
         .set("sorvecdof", new String[]{"compt_E"});
    model.sol("sol1").feature("e1").feature("d1").active(true);
    model.sol("sol1").create("su1", "StoreSolution");
    model.sol("sol1").create("st2", "StudyStep");
    model.sol("sol1").feature("st2").set("study", "std1");
    model.sol("sol1").feature("st2").set("studystep", "eig2");
    model.sol("sol1").create("v2", "Variables");
    model.sol("sol1").feature("v2").set("initmethod", "sol");
    model.sol("sol1").feature("v2").set("initsol", "sol1");
    model.sol("sol1").feature("v2").set("notsolmethod", "sol");
    model.sol("sol1").feature("v2").set("notsol", "sol1");
    model.sol("sol1").feature("v2").set("control", "eig2");
    model.sol("sol1").create("e2", "Eigenvalue");
    model.sol("sol1").feature("e2").set("eigvfunscale", "maximum");
    model.sol("sol1").feature("e2").set("eigvfunscaleparam", "9.639999999999999E-12");
    model.sol("sol1").feature("e2").set("control", "eig2");
    model.sol("sol1").feature("e2").set("linpmethod", "sol");
    model.sol("sol1").feature("e2").set("linpsol", "sol1");
    model.sol("sol1").feature("e2").set("control", "eig2");
    model.sol("sol1").feature("e2").feature("aDef").set("cachepattern", true);
    model.sol("sol1").feature("e2").set("linpsolnum", "auto");
    model.sol("sol1").feature("e2").set("linpsolvertype", "solnum");
    model.sol("sol1").feature("v2").set("notsolnum", "auto");
    model.sol("sol1").feature("v2").set("notsolvertype", "solnum");
    model.sol("sol1").feature("v2").set("solnum", "auto");
    model.sol("sol1").feature("v2").set("solvertype", "solnum");
    model.sol("sol1").attach("std1");

    model.study("std1").feature("eig").label("Eigenfrequency (opt)");
    model.study("std1").feature("eig2").label("Eigenfrequency (mec)");

    model.sol("sol1").feature("e1").feature("dDef").active(true);
    model.sol("sol1").feature("e1").feature("dDef").set("linsolver", "pardiso");
    model.sol("sol1").feature("e2").set("eigref", "mechFreq");
    model.sol("sol1").runAll();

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
    model.result().evaluationGroup("std1EvgFrq").run();
    model.result().create("pg2", "PlotGroup3D");
    model.result("pg2").label("Electric Field (ewfd)");
    model.result("pg2").set("frametype", "spatial");
    model.result("pg2").feature().create("mslc1", "Multislice");
    model.result("pg2").feature("mslc1").set("expr", "ewfd.normE");
    model.result("pg2").feature("mslc1").set("colortable", "RainbowLight");
    model.result("pg2").feature("mslc1").set("smooth", "internal");
    model.result("pg2").feature("mslc1").set("data", "parent");
    model.result().numerical().create("gev1", "EvalGlobal");
    model.result().numerical("gev1").label("Eigenfrequencies (ewfd)");
    model.result().numerical("gev1").set("data", "dset1");
    model.result().numerical("gev1").set("expr", new String[]{"ewfd.freq", "ewfd.Qfactor"});
    model.result().numerical("gev1").set("unit", new String[]{"Hz", "1"});
    model.result().table().create("tbl1", "Table");
    model.result().numerical("gev1").set("table", "tbl1");
    model.result().numerical("gev1").run();
    model.result().numerical("gev1").setResult();
    model.result("pg1").run();

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    run2(model);
  }

}
