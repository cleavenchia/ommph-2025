/*
 * bandsmec_rect_th70_diamond_rxZ45p0o_rxX0p0o_rxY0p0o_a130_w90_hx96_hy20_nt1_my1mz1_solved.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Jan 14 2026, 16:21 by COMSOL 6.2.0.290. */
public class bandsmec_rect_th70_diamond_rxZ45p0o_rxX0p0o_rxY0p0o_a130_w90_hx96_hy20_nt1_my1mz1_solved {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("C:\\Users\\cleav\\ommph\\old_models");

    model.label("model");

    model.param().set("comptName", "compt", "Component name");
    model.param().set("geomName", "geom", "Geometry name");
    model.param().set("n_dims", 3, "No. of geometry dimensions");
    model.param().set("stol", "1E-9", "Tolerance for selections");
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
    model.param().set("rxtal_deg", "45.0", "Crystal rotation about <001> axis, degrees");
    model.param().set("rxtal", "rxtal_deg/180*pi", "Crystal rotation about <001> axis, radians");
    model.param().set("rxtalX_deg", "0.0", "Crystal rotation about <100> axis, degrees");
    model.param().set("rxtalX", "rxtalX_deg/180*pi", "Crystal rotation about <100> axis, radians");
    model.param().set("rxtalY_deg", "0.0", "Crystal rotation about <010> axis, degrees");
    model.param().set("rxtalY", "rxtalY_deg/180*pi", "Crystal rotation about <010> axis, radians");
    model.param().set("a", "1.3E-7", "Lattice constant");
    model.param().set("w", "9.0E-8", "Width");
    model.param().set("hx", "9.6E-8", "Hole x-diameter");
    model.param().set("hy", "2.0E-8", "Hole y-diameter");
    model.param().set("th", "7.0E-8", "Thickness");
    model.param().set("xsect", "rect", "Cross-section geometry");
    model.param().set("ntot", "1", "Total no. of holes");
    model.param().set("ndef", "0", "No. of defect holes");
    model.param().set("holeatctr", "0", "1/0 if hole/dielectric at center");
    model.param().set("n_kpts", "10", "No. of k-points (excluding gamma-point)");
    model.param().set("kx", "0", "Floquet wavevector");
    model.param().set("mecBCx", "9", "Mech BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
    model.param().set("mecBCy", "1", "Mech BC at y-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("mecBCz", "1", "Mech BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
    model.param().set("mechFreq", "0.0", "Freq shift [Hz]");
    model.param().set("neigs", "10", "No. of eigenmodes to solve for");
    model.param().set("beamLen", "1.3E-7", "Total beam length");
    model.param().set("ntot", "2", "Total no. of holes");
    model.param().set("maxdef", "0", "Maximum defect % of lattice constant");
    model.param().set("oblong", "0", "Oblong parameter for hole deformation");
    model.param().set("h0x", "6.5E-8", "hole i = 0, x-position");
    model.param().set("h0y", "0.0", "hole i = 0, y-position");
    model.param().set("h0hx", "9.6E-8", "hole i = 0, x-diameter");
    model.param().set("h0hy", "2.0E-8", "hole i = 0, y-diameter");
    model.param().set("h1x", "1.9499999999999999E-7", "hole i = 1, x-position");
    model.param().set("h1y", "0.0", "hole i = 1, y-position");
    model.param().set("h1hx", "9.6E-8", "hole i = 1, x-diameter");
    model.param().set("h1hy", "2.0E-8", "hole i = 1, y-diameter");
    model.param().set("xsym", "0", "x-symmetry of geometry");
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
         .set("pos", new String[]{"0", "-hy/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("rect")
         .set("size", new String[]{"beamLen", "hy"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("blk", "Rectangle");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("blk").set("base", "corner");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("blk")
         .set("pos", new String[]{"(a-hx)/2", "-w/2"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("blk")
         .set("size", new String[]{"hx", "w"});
    model.component("compt").geom("geom").feature("inplaneWP").geom().create("RectMinHoles", "Compose");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("RectMinHoles")
         .set("formula", "rect + blk");
    model.component("compt").geom("geom").feature("inplaneWP").geom().feature("RectMinHoles").selection("input")
         .set("rect", "blk");
    model.component("compt").geom("geom").create("rectBeamHoles", "Extrude");
    model.component("compt").geom("geom").feature("rectBeamHoles").set("distance", "th");
    model.component("compt").geom("geom").feature("rectBeamHoles").selection("input").set("inplaneWP");
    model.component("compt").geom("geom").run("rectBeamHoles");

    model.param().set("fullBeamTag", "rectBeamHoles", "Final beam tag");

    model.component("compt").geom("geom").create("symblk", "Block");
    model.component("compt").geom("geom").feature("symblk").set("base", "corner");
    model.component("compt").geom("geom").feature("symblk").set("pos", new String[]{"-beamLen", "0", "0"});
    model.component("compt").geom("geom").feature("symblk").set("size", new String[]{"2*beamLen", "w", "th"});
    model.component("compt").geom("geom").run("symblk");
    model.component("compt").geom("geom").create("rectsymBeamHoles", "Compose");
    model.component("compt").geom("geom").feature("rectsymBeamHoles").set("formula", "symblk * rectBeamHoles");
    model.component("compt").geom("geom").feature("rectsymBeamHoles").selection("input")
         .set("symblk", "rectBeamHoles");
    model.component("compt").geom("geom").run("rectsymBeamHoles");

    model.param().set("fullBeamTag", "rectsymBeamHoles", "Final beam tag");
    model.param().set("beamLen", "1.3E-7", "Total beam length");
    model.param().set("ntot", "2", "Total no. of holes");
    model.param().set("maxdef", "0", "Maximum defect % of lattice constant");
    model.param().set("oblong", "0", "Oblong parameter for hole deformation");
    model.param().set("h0x", "6.5E-8", "hole i = 0, x-position");
    model.param().set("h0y", "0.0", "hole i = 0, y-position");
    model.param().set("h0hx", "9.6E-8", "hole i = 0, x-diameter");
    model.param().set("h0hy", "2.0E-8", "hole i = 0, y-diameter");
    model.param().set("h1x", "1.9499999999999999E-7", "hole i = 1, x-position");
    model.param().set("h1y", "0.0", "hole i = 1, y-position");
    model.param().set("h1hx", "9.6E-8", "hole i = 1, x-diameter");
    model.param().set("h1hy", "2.0E-8", "hole i = 1, y-diameter");
    model.param().set("xsym", "0", "x-symmetry of geometry");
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
         .set("pos", new String[]{"0", "-hy/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("rect")
         .set("size", new String[]{"beamLen", "hy"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("blk", "Rectangle");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("blk").set("base", "corner");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("blk")
         .set("pos", new String[]{"(a-hx)/2", "-w/2"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("blk")
         .set("size", new String[]{"hx", "w"});
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().create("RectMinHoles", "Compose");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("RectMinHoles")
         .set("formula", "rect + blk");
    model.component("compt1").geom("geom1").feature("inplaneWP").geom().feature("RectMinHoles").selection("input")
         .set("rect", "blk");
    model.component("compt1").geom("geom1").create("rectBeamHoles", "Extrude");
    model.component("compt1").geom("geom1").feature("rectBeamHoles").set("distance", "th");
    model.component("compt1").geom("geom1").feature("rectBeamHoles").selection("input").set("inplaneWP");
    model.component("compt1").geom("geom1").run("rectBeamHoles");

    model.param().set("fullBeamTag", "rectBeamHoles", "Final beam tag");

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
    model.component("compt").selection().create("sel_mecPBCx", "Union");
    model.component("compt").selection("sel_mecPBCx").label("Periodic BC x-planes (mech)");
    model.component("compt").selection("sel_mecPBCx").set("entitydim", 2);
    model.component("compt").selection("sel_mecPBCx").set("input", new String[]{"sel_xend", "sel_xsym"});
    model.component("compt").selection().create("sel_symBC", "Union");
    model.component("compt").selection("sel_symBC").label("Symmetry BC planes");
    model.component("compt").selection("sel_symBC").set("entitydim", 2);
    model.component("compt").selection("sel_symBC").set("input", new String[]{"sel_ysym", "sel_zsym"});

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

    model.component("compt1").mesh().create("compt1_mesh");
    model.component("compt1").mesh("compt1_mesh").automatic(true);
    model.component("compt1").mesh("compt1_mesh").autoMeshSize(4);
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
    model.component("compt").material("diamond").selection().named("sel_NBdom");
    model.component("compt").material("diamond").propertyGroup()
         .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
    model.component("compt").material("diamond").propertyGroup("def").set("p23D", "p12D");
    model.component("compt").material("diamond").propertyGroup("def").set("p45D", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("p13D", "p12D");
    model.component("compt").material("diamond").propertyGroup("def").set("p35D", "0");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c15V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("def").set("p25D", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("p15D", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("p11D", "-0.25");
    model.component("compt").material("diamond").propertyGroup("def").set("p33D", "p11D");
    model.component("compt").material("diamond").propertyGroup("def").set("p55D", "p44D");
    model.component("compt").material("diamond").propertyGroup("def").set("sigmaD", "1e-12");
    model.component("compt").material("diamond").propertyGroup("def").set("nD", "2.386");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c13V", "c12V");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c35V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("def").set("muD", "1");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c25V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("def").set("rhoD", "3500.0");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c11V", "1.076E12");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c33V", "c11V");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c55V", "c44V");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c23V", "c12V");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c45V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("def").set("p12D", "0.043");
    model.component("compt").material("diamond").propertyGroup("def").set("p34D", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("p56D", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("p24D", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("p46D", "0");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c26V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("def").set("p14D", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("p36D", "0");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c16V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("def").set("p26D", "0");
    model.component("compt").material("diamond").propertyGroup("def").set("p44D", "-0.172");
    model.component("compt").material("diamond").propertyGroup("def").set("p22D", "p11D");
    model.component("compt").material("diamond").propertyGroup("def").set("p66D", "p44D");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c24V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c46V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("def").set("p16D", "0");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c14V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c36V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c44V", "5.78E11");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c22V", "c11V");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c66V", "c44V");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c12V", "1.25E11");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c34V", "0[Pa]");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("c56V", "0[Pa]");

    return model;
  }

  public static Model run2(Model model) {
    model.component("compt").material("diamond").propertyGroup("def").set("density", "rhoD");
    model.component("compt").material("diamond").propertyGroup("def").set("relpermittivity", new String[]{"nD^2"});
    model.component("compt").material("diamond").propertyGroup("def").set("relpermeability", new String[]{"muD"});
    model.component("compt").material("diamond").propertyGroup("def")
         .set("electricconductivity", new String[]{"sigmaD"});
    model.component("compt").material("diamond").propertyGroup().create("RefractiveIndex", "RefractiveIndex");
    model.component("compt").material("diamond").propertyGroup("RefractiveIndex").set("n", new String[]{"nD"});
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C11", "((((cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*cos(rxtalY)^2 + (cos(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + sin(rxtalY)^2*((c33V)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)^2 + (cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + sin(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*2*sin(rxtalY)*cos(rxtalY))))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C22", "((cos(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)))) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*sin(rxtal)^2 + (c23V)*cos(rxtal)^2 + (c36V)*-2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*sin(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*cos(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)))) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*sin(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*cos(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*-2*sin(rxtal)*cos(rxtal)))))*cos(rxtalX)^2 + (cos(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*cos(rxtalY)^2 + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*cos(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*cos(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)))*sin(rxtalX)^2 + (cos(rxtalX)^2*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*cos(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)))*-2*sin(rxtalX)*cos(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C33", "((sin(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)))) + cos(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*sin(rxtal)^2 + (c23V)*cos(rxtal)^2 + (c36V)*-2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*sin(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*cos(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)))) + 2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*sin(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*cos(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*-2*sin(rxtal)*cos(rxtal)))))*sin(rxtalX)^2 + (sin(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*cos(rxtalY)^2 + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + cos(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*cos(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + 2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*cos(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)))*cos(rxtalX)^2 + (sin(rxtalX)^2*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*cos(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + cos(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + 2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)))*2*sin(rxtalX)*cos(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C44", "((sin(rxtalX)*cos(rxtalX)*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)))) + -sin(rxtalX)*cos(rxtalX)*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*sin(rxtal)^2 + (c23V)*cos(rxtal)^2 + (c36V)*-2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*sin(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*cos(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)))) + cos(rxtalX)^2-sin(rxtalX)^2*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*sin(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*cos(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*-2*sin(rxtal)*cos(rxtal)))))*sin(rxtalX)*cos(rxtalX) + (sin(rxtalX)*cos(rxtalX)*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*cos(rxtalY)^2 + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + -sin(rxtalX)*cos(rxtalX)*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*cos(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + cos(rxtalX)^2-sin(rxtalX)^2*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*cos(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)))*-sin(rxtalX)*cos(rxtalX) + (sin(rxtalX)*cos(rxtalX)*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*cos(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + -sin(rxtalX)*cos(rxtalX)*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + cos(rxtalX)^2-sin(rxtalX)^2*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)))*cos(rxtalX)^2-sin(rxtalX)^2)");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C55", "((cos(rxtalX)*((-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)*cos(rxtalY)*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + sin(rxtalY)*cos(rxtalY)*((c33V)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + sin(rxtalY)*cos(rxtalY)*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + sin(rxtalX)*((sin(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*cos(rxtalX) + (cos(rxtalX)*((-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + sin(rxtalY)*cos(rxtalY)*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + sin(rxtalY)*cos(rxtalY)*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + sin(rxtalX)*((sin(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*sin(rxtalY) + (sin(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*sin(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C66", "((-sin(rxtalX)*((-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)*cos(rxtalY)*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + sin(rxtalY)*cos(rxtalY)*((c33V)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + sin(rxtalY)*cos(rxtalY)*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + cos(rxtalX)*((sin(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*-sin(rxtalX) + (-sin(rxtalX)*((-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + sin(rxtalY)*cos(rxtalY)*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + sin(rxtalY)*cos(rxtalY)*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + cos(rxtalX)*((sin(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*sin(rxtalY) + (sin(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*cos(rxtalX))");

    return model;
  }

  public static Model run3(Model model) {
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C13", "((((cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)^2*((c13V)*sin(rxtal)^2 + (c23V)*cos(rxtal)^2 + (c36V)*-2*sin(rxtal)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*sin(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*cos(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)))))*sin(rxtalX)^2 + (((cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (cos(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + sin(rxtalY)^2*((c33V)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*cos(rxtalY)^2 + (cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + sin(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)))*cos(rxtalX)^2 + (((cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + sin(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*cos(rxtalY) + (cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + sin(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)))*2*sin(rxtalX)*cos(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C24", "((cos(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)))) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*sin(rxtal)^2 + (c23V)*cos(rxtal)^2 + (c36V)*-2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*sin(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*cos(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)))) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*sin(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*cos(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*-2*sin(rxtal)*cos(rxtal)))))*sin(rxtalX)*cos(rxtalX) + (cos(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*cos(rxtalY)^2 + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*cos(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*cos(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)))*-sin(rxtalX)*cos(rxtalX) + (cos(rxtalX)^2*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*cos(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)))*cos(rxtalX)^2-sin(rxtalX)^2)");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C35", "((sin(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + cos(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + 2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*cos(rxtalX) + (sin(rxtalX)^2*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*sin(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + cos(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + 2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*sin(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*sin(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C46", "((sin(rxtalX)*cos(rxtalX)*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + -sin(rxtalX)*cos(rxtalX)*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + cos(rxtalX)^2-sin(rxtalX)^2*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*-sin(rxtalX) + (sin(rxtalX)*cos(rxtalX)*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*sin(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + -sin(rxtalX)*cos(rxtalX)*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + cos(rxtalX)^2-sin(rxtalX)^2*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*sin(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*cos(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C12", "((((cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)^2*((c13V)*sin(rxtal)^2 + (c23V)*cos(rxtal)^2 + (c36V)*-2*sin(rxtal)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*sin(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*cos(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)))))*cos(rxtalX)^2 + (((cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (cos(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + sin(rxtalY)^2*((c33V)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*cos(rxtalY)^2 + (cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + sin(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)))*sin(rxtalX)^2 + (((cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + sin(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*cos(rxtalY) + (cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + sin(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)))*-2*sin(rxtalX)*cos(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C23", "((cos(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)))) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*sin(rxtal)^2 + (c23V)*cos(rxtal)^2 + (c36V)*-2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*sin(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*cos(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)))) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*sin(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*cos(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*-2*sin(rxtal)*cos(rxtal)))))*sin(rxtalX)^2 + (cos(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*cos(rxtalY)^2 + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*cos(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*cos(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)))*cos(rxtalX)^2 + (cos(rxtalX)^2*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*cos(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)))*2*sin(rxtalX)*cos(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C34", "((sin(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)))) + cos(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*sin(rxtal)^2 + (c23V)*cos(rxtal)^2 + (c36V)*-2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*sin(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*cos(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)))) + 2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*sin(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*cos(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*-2*sin(rxtal)*cos(rxtal)))))*sin(rxtalX)*cos(rxtalX) + (sin(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*cos(rxtalY)^2 + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + cos(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*cos(rxtalY)^2 + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)) + 2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*cos(rxtalY)^2 + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)))*-sin(rxtalX)*cos(rxtalX) + (sin(rxtalX)^2*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*cos(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + cos(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)) + 2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)))*cos(rxtalX)^2-sin(rxtalX)^2)");

    return model;
  }

  public static Model run4(Model model) {
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C45", "((sin(rxtalX)*cos(rxtalX)*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + -sin(rxtalX)*cos(rxtalX)*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + cos(rxtalX)^2-sin(rxtalX)^2*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*cos(rxtalX) + (sin(rxtalX)*cos(rxtalX)*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*sin(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + -sin(rxtalX)*cos(rxtalX)*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + cos(rxtalX)^2-sin(rxtalX)^2*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*sin(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*sin(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C56", "((cos(rxtalX)*((-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)*cos(rxtalY)*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + sin(rxtalY)*cos(rxtalY)*((c33V)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + sin(rxtalY)*cos(rxtalY)*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + sin(rxtalX)*((sin(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*-sin(rxtalX) + (cos(rxtalX)*((-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + sin(rxtalY)*cos(rxtalY)*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (-sin(rxtalY)*cos(rxtalY)*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + sin(rxtalY)*cos(rxtalY)*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2-sin(rxtalY)^2*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + sin(rxtalX)*((sin(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*sin(rxtalY) + (sin(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*cos(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C15", "((((cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + sin(rxtalY)^2*((c33V)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + sin(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*cos(rxtalX) + (((cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + sin(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + sin(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*sin(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C26", "((cos(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*-sin(rxtalX) + (cos(rxtalX)^2*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*sin(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*sin(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*cos(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C14", "((((cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*sin(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*cos(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*-2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)^2*((c13V)*sin(rxtal)^2 + (c23V)*cos(rxtal)^2 + (c36V)*-2*sin(rxtal)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*sin(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*cos(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*-2*sin(rxtal)*cos(rxtal)))))*sin(rxtalX)*cos(rxtalX) + (((cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*sin(rxtalY)^2 + (cos(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + sin(rxtalY)^2*((c33V)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*cos(rxtalY)^2 + (cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + sin(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*-2*sin(rxtalY)*cos(rxtalY)))*-sin(rxtalX)*cos(rxtalX) + (((cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + sin(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*cos(rxtalY) + (cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + sin(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*-sin(rxtalY)))*cos(rxtalX)^2-sin(rxtalX)^2)");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C25", "((cos(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*cos(rxtalX) + (cos(rxtalX)^2*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*sin(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + sin(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + -2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*sin(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*sin(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C36", "((sin(rxtalX)^2*((((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c13V + cos(rxtal)^2*c23V + -2*sin(rxtal)*cos(rxtal)*c36V)))*sin(rxtalY)*cos(rxtalY) + (((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + cos(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + cos(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + cos(rxtalY)^2*((c33V)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + cos(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2) + 2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*cos(rxtal)^2 + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)^2 + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*cos(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)^2 + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c34V + -sin(rxtal)*c35V)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c13V + sin(rxtal)*cos(rxtal)*c23V + (cos(rxtal)^2-sin(rxtal)^2)*c36V)))*sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*sin(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*cos(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*sin(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*-sin(rxtalX) + (sin(rxtalX)^2*((((sin(rxtal)^2*c14V + cos(rxtal)^2*c24V + -2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (sin(rxtal)^2*c15V + cos(rxtal)^2*c25V + -2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)))*sin(rxtalY) + (((sin(rxtal)^2*c11V + cos(rxtal)^2*c12V + -2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c12V + cos(rxtal)^2*c22V + -2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)^2*c16V + cos(rxtal)^2*c26V + -2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + cos(rxtalX)^2*((sin(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + cos(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (sin(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + cos(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + -2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)) + 2*sin(rxtalX)*cos(rxtalX)*((cos(rxtalY)*((cos(rxtal)*c44V + -sin(rxtal)*c45V)*cos(rxtal) + (cos(rxtal)*c45V + -sin(rxtal)*c55V)*-sin(rxtal)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c14V + sin(rxtal)*cos(rxtal)*c24V + (cos(rxtal)^2-sin(rxtal)^2)*c46V)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c15V + sin(rxtal)*cos(rxtal)*c25V + (cos(rxtal)^2-sin(rxtal)^2)*c56V)*-sin(rxtal)))*sin(rxtalY) + (cos(rxtalY)*((cos(rxtal)*c14V + -sin(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)*c24V + -sin(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)*c46V + -sin(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)) + -sin(rxtalY)*((-sin(rxtal)*cos(rxtal)*c11V + sin(rxtal)*cos(rxtal)*c12V + (cos(rxtal)^2-sin(rxtal)^2)*c16V)*-sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c12V + sin(rxtal)*cos(rxtal)*c22V + (cos(rxtal)^2-sin(rxtal)^2)*c26V)*sin(rxtal)*cos(rxtal) + (-sin(rxtal)*cos(rxtal)*c16V + sin(rxtal)*cos(rxtal)*c26V + (cos(rxtal)^2-sin(rxtal)^2)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*cos(rxtalX))");

    return model;
  }

  public static Model run5(Model model) {
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("C16", "((((cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*cos(rxtal)^2 + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)^2 + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*2*sin(rxtal)*cos(rxtal)) + sin(rxtalY)^2*((c13V)*cos(rxtal)^2 + (c23V)*sin(rxtal)^2 + (c36V)*2*sin(rxtal)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*cos(rxtal)^2 + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)^2 + (sin(rxtal)*c46V + cos(rxtal)*c56V)*2*sin(rxtal)*cos(rxtal)))*-sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)^2*((cos(rxtal)^2*c13V + sin(rxtal)^2*c23V + 2*sin(rxtal)*cos(rxtal)*c36V)) + sin(rxtalY)^2*((c33V)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c34V + cos(rxtal)*c35V)))*sin(rxtalY)*cos(rxtalY) + (cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*sin(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*cos(rxtal)) + sin(rxtalY)^2*((c34V)*sin(rxtal) + (c35V)*cos(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*sin(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*cos(rxtal)))*cos(rxtalY)^2-sin(rxtalY)^2))*-sin(rxtalX) + (((cos(rxtalY)^2*((cos(rxtal)^2*c14V + sin(rxtal)^2*c24V + 2*sin(rxtal)*cos(rxtal)*c46V)*cos(rxtal) + (cos(rxtal)^2*c15V + sin(rxtal)^2*c25V + 2*sin(rxtal)*cos(rxtal)*c56V)*-sin(rxtal)) + sin(rxtalY)^2*((c34V)*cos(rxtal) + (c35V)*-sin(rxtal)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c44V + cos(rxtal)*c45V)*cos(rxtal) + (sin(rxtal)*c45V + cos(rxtal)*c55V)*-sin(rxtal)))*sin(rxtalY) + (cos(rxtalY)^2*((cos(rxtal)^2*c11V + sin(rxtal)^2*c12V + 2*sin(rxtal)*cos(rxtal)*c16V)*-sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c12V + sin(rxtal)^2*c22V + 2*sin(rxtal)*cos(rxtal)*c26V)*sin(rxtal)*cos(rxtal) + (cos(rxtal)^2*c16V + sin(rxtal)^2*c26V + 2*sin(rxtal)*cos(rxtal)*c66V)*(cos(rxtal)^2-sin(rxtal)^2)) + sin(rxtalY)^2*((c13V)*-sin(rxtal)*cos(rxtal) + (c23V)*sin(rxtal)*cos(rxtal) + (c36V)*(cos(rxtal)^2-sin(rxtal)^2)) + 2*sin(rxtalY)*cos(rxtalY)*((sin(rxtal)*c14V + cos(rxtal)*c15V)*-sin(rxtal)*cos(rxtal) + (sin(rxtal)*c24V + cos(rxtal)*c25V)*sin(rxtal)*cos(rxtal) + (sin(rxtal)*c46V + cos(rxtal)*c56V)*(cos(rxtal)^2-sin(rxtal)^2)))*cos(rxtalY)))*cos(rxtalX))");
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp").set("matName", "diamond");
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

    model.component("compt").physics().create("smech", "SolidMechanics", "geom");
    model.component("compt").physics("smech").feature("lemm1").set("SolidModel", "Anisotropic");
    model.component("compt").physics("smech").feature("lemm1").set("AnisotropicOption", "AnisotropicVo");
    model.component("compt").physics("smech").feature("lemm1").set("DVo_mat", "from_mat");
    model.component("compt").physics("smech").feature("lemm1").set("rho_mat", "from_mat");
    model.component("compt").physics("smech").selection().named("sel_NBdom");
    model.component("compt").physics("smech").create("symBCs", "SymmetrySolid", 2);
    model.component("compt").physics("smech").feature("symBCs").label("Symmetric BC");
    model.component("compt").physics("smech").feature("symBCs").selection().named("sel_symBC");
    model.component("compt").physics("smech").create("mecPBC", "PeriodicCondition", 2);
    model.component("compt").physics("smech").feature("mecPBC").label("Periodic BC");
    model.component("compt").physics("smech").feature("mecPBC").set("PeriodicType", "Floquet");
    model.component("compt").physics("smech").feature("mecPBC").set("kFloquet", new String[]{"kx", "0", "0"});
    model.component("compt").physics("smech").feature("mecPBC").selection().named("sel_mecPBCx");

    model.component("compt").mesh().create("compt_mesh");
    model.component("compt").mesh("compt_mesh").automatic(true);
    model.component("compt").mesh("compt_mesh").autoMeshSize(5);
    model.component("compt").mesh("compt_mesh").run();

    model.study().create("mec");
    model.study("mec").create("std_param", "Parametric");
    model.study("mec").feature("std_param").set("pname", "kx");
    model.study("mec").feature("std_param")
         .set("plistarr", "0.0, 2416609.73353061, 4833219.46706122, 7249829.200591831, 9666438.93412244, 1.208304866765305E7, 1.4499658401183661E7, 1.6916268134714272E7, 1.933287786824488E7, 2.174948760177549E7, 2.41660973353061E7");
    model.study("mec").feature("std_param").set("punit", "");
    model.study("mec").label("Eigenmode Study: mec");
    model.study("mec").create("mec_eig", "Eigenfrequency");
    model.study("mec").feature("mec_eig").set("eigsolver", "arpack");
    model.study("mec").feature("mec_eig").set("eigmethod", "manual");
    model.study("mec").feature("mec_eig").set("neigsactive", true);
    model.study("mec").feature("mec_eig").set("neigs", "neigs");
    model.study("mec").feature("mec_eig").set("shiftactive", true);
    model.study("mec").feature("mec_eig").set("shift", "mechFreq");
    model.study("mec").feature("mec_eig").set("eigwhich", "lm");
    model.study("mec").feature("mec_eig").set("eigunit", "Hz");
    model.study("mec").feature("mec_eig").setSolveFor("/physics/smech", true);

    model.sol().create("mec_sol");
    model.sol("mec_sol").study("mec");
    model.sol("mec_sol").attach("mec");
    model.sol("mec_sol").label("Eigenmode Solver: mec");
    model.sol("mec_sol").create("mec_sol_st", "StudyStep");
    model.sol("mec_sol").feature("mec_sol_st").set("study", "mec");
    model.sol("mec_sol").feature("mec_sol_st").set("studystep", "mec_eig");
    model.sol("mec_sol").create("mec_sol_v", "Variables");
    model.sol("mec_sol").feature("mec_sol_v").set("control", "mec_eig");
    model.sol("mec_sol").create("mec_sol_e", "Eigenvalue");
    model.sol("mec_sol").feature("mec_sol_e").set("control", "mec_eig");
    model.sol("mec_sol").feature("mec_sol_e").set("eigref", "mechFreq");
    model.sol("mec_sol").feature("mec_sol_e").feature("dDef").set("linsolver", "mumps");
    model.sol("mec_sol").feature("mec_sol_e").feature("aDef").set("complexfun", "off");
    model.sol("mec_sol").feature("mec_sol_e").feature("aDef").set("cachepattern", true);

    model.param().set("mecsol", "mec_sol", "solver name for smech");

    model.sol().create("psolv");
    model.sol("psolv").study("mec");

    model.batch().create("pbatch", "Parametric");
    model.batch("pbatch").create("pbatch_solseq", "Solutionseq");
    model.batch("pbatch").study("mec");
    model.batch("pbatch").attach("mec");
    model.batch("pbatch").set("pname", "kx");
    model.batch("pbatch")
         .set("plistarr", "0.0, 2416609.73353061, 4833219.46706122, 7249829.200591831, 9666438.93412244, 1.208304866765305E7, 1.4499658401183661E7, 1.6916268134714272E7, 1.933287786824488E7, 2.174948760177549E7, 2.41660973353061E7");
    model.batch("pbatch").set("punit", "");
    model.batch("pbatch").set("err", true);
    model.batch("pbatch").set("control", "std_param");
    model.batch("pbatch").feature("pbatch_solseq").set("psol", "psolv");
    model.batch("pbatch").feature("pbatch_solseq")
         .set("param", new String[]{"\"k\", \"0.0\"", "\"k\", \"2416609.73353061\"", "\"k\", \"4833219.46706122\"", "\"k\", \"7249829.200591831\"", "\"k\", \"9666438.93412244\"", "\"k\", \"1.208304866765305E7\"", "\"k\", \"1.4499658401183661E7\"", "\"k\", \"1.6916268134714272E7\"", "\"k\", \"1.933287786824488E7\"", "\"k\", \"2.174948760177549E7\"", 
         "\"k\", \"2.41660973353061E7\""});
    model.batch("pbatch").feature("pbatch_solseq").set("seq", "mec_sol");
    model.batch("pbatch").run("compute");

    model.param().set("mecsol", "psolv", "solver name for smech");

    model.result().dataset("dset1").tag("mec_sol_dset");
    model.result().dataset("dset2").tag("psolv_dset");
    model.result().dataset().create("mdsetFull", "Solution");
    model.result().dataset("mdsetFull").label("Mech sol dset, full geom");
    model.result().dataset("mdsetFull").set("solution", "psolv");
    model.result().dataset("mdsetFull").set("comp", "compt1");
    model.result().dataset("mdsetFull").set("frametype", "material");
    model.result().dataset("mdsetFull").selection().named("sel_NBdom1");
    model.result().dataset().create("mdsetcpXY", "CutPlane");
    model.result().dataset("mdsetcpXY").label("Mech sol dset, full geom, top cut");
    model.result().dataset("mdsetcpXY").set("data", "mdsetFull");
    model.result().dataset("mdsetcpXY").set("quickplane", "xy");
    model.result().dataset("mdsetcpXY").set("quickz", "th/2");
    model.result().dataset().create("mdsetcpYZ", "CutPlane");
    model.result().dataset("mdsetcpYZ").set("data", "mdsetFull");
    model.result().dataset("mdsetcpYZ").label("Mech sol dset, full geom, cross-section cut");
    model.result().dataset("mdsetcpYZ").set("quickx", "-a/2*(1-maxdef)*holeatctr");
    model.result().dataset("mdsetcpYZ").set("genparaactive", true);
    model.result().dataset("mdsetcpYZ").set("genparadist", "a*(1-maxdef)");
    model.result().dataset().create("miry", "Mirror3D");
    model.result().dataset("miry").label("Mirror dataset, Y-symmetry");
    model.result().dataset("miry").set("data", "psolv_dset");
    model.result().dataset("miry").set("quickplane", "xz");
    model.result().dataset("miry").set("quicky", 0);
    model.result().dataset("miry").set("vectortrans", "symmetric");
    model.result().dataset("miry").selection().geom("geom", 3);
    model.result().dataset("miry").selection().named("sel_NBdom");
    model.result().param().set("mirdsetname", "miry");
    model.result().dataset().create("mirz", "Mirror3D");
    model.result().dataset("mirz").label("Mirror dataset, Z-symmetry");
    model.result().dataset("mirz").set("data", "miry");
    model.result().dataset("mirz").set("quickplane", "xy");
    model.result().dataset("mirz").set("quickz", 0);
    model.result().dataset("mirz").set("vectortrans", "symmetric");
    model.result().dataset("mirz").selection().geom("geom", 3);
    model.result().dataset("mirz").selection().named("sel_NBdom");
    model.result().param().set("mirdsetname", "mirz");
    model.result().param().set("px", "(mecBCx==0)*1 + (abs(mecBCx)==1)*mecBCx");
    model.result().param().set("py", "(mecBCy==0)*1 + (abs(mecBCy)==1)*mecBCy");
    model.result().param().set("pz", "(mecBCz==0)*1 + (abs(mecBCz)==1)*mecBCz");
    model.result().numerical().create("bands", "EvalGlobal");
    model.result().numerical("bands").set("data", "psolv_dset");
    model.result().numerical("bands").label("Global - bands");
    model.result().numerical("bands").setIndex("looplevelinput", "all", 1);
    model.result().numerical("bands").setIndex("looplevelinput", "all", 0);
    model.result().numerical("bands").set("tablecols", "inner");
    model.result().table().create("tblbands", "Table");
    model.result().table("tblbands").comments("Global Evaluation bands");
    model.result().numerical("bands").set("table", "tblbands");
    model.result().numerical("bands").setIndex("expr", "real(freq)", 0);
    model.result().numerical("bands").setIndex("descr", "frequency", 0);
    model.result().numerical("bands").setResult();
    model.result().table("tblbands")
         .save("C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1_bands.csv");
    model.result().create("dispDef", "PlotGroup3D");
    model.result("dispDef").label("dispDef");
    model.result("dispDef").set("data", "mirz");
    model.result("dispDef").create("vol", "Volume");
    model.result("dispDef").feature("vol").label("Volume");
    model.result("dispDef").feature("vol").create("def", "Deform");
    model.result().export().create("imgdispDef", "dispDef", "Image");
    model.result().export("imgdispDef").set("size", "manualweb");
    model.result().export("imgdispDef").set("unit", "px");
    model.result().export("imgdispDef").set("height", "600");
    model.result().export("imgdispDef").set("width", "800");
    model.result().export("imgdispDef").set("lockratio", "off");
    model.result().export("imgdispDef").set("resolution", 150);
    model.result().export("imgdispDef").set("antialias", "on");
    model.result().export("imgdispDef").set("zoomextents", "on");
    model.result().export("imgdispDef").set("fontsize", 6);
    model.result().export("imgdispDef").set("colortheme", "globaltheme");
    model.result().export("imgdispDef").set("background", "transparent");
    model.result().export("imgdispDef").set("options1d", "off");
    model.result().export("imgdispDef").set("options2d", "off");
    model.result().export("imgdispDef").set("options3d", "on");
    model.result().export("imgdispDef").set("title3d", false);
    model.result().export("imgdispDef").set("legend3d", false);
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef").set("axisorientation", false);
    model.result().export("imgdispDef").set("logo3d", false);
    model.result().export("imgdispDef").set("title3d", true);
    model.result().export("imgdispDef").set("axisorientation", true);
    model.result().export("imgdispDef").set("legend3d", false);
    model.result().export("imgdispDef").set("target", "file");
    model.result().export("imgdispDef").set("imagetype", "png");
    model.result().export("imgdispDef").set("addsuffix", "off");
    model.result().export("imgdispDef").set("sourceobject", "dispDef");
    model.result().export("imgdispDef").set("legend3d", true);
    model.result("dispDef").set("titletype", "manual");
    model.result("dispDef").set("title", "");
    model.result("dispDef").set("paramindicator", "");
    model.result("dispDef").set("showlegends", true);
    model.result("dispDef").set("legendpos", "right");
    model.result("dispDef").set("edges", false);
    model.result("dispDef").feature("vol").set("expr", "solid.disp/compt.maxNB(solid.disp)");
    model.result("dispDef").feature("vol").set("colortable", "Rainbow");
    model.result("dispDef").feature("vol").set("rangecoloractive", true);
    model.result("dispDef").feature("vol").set("rangecolormin", 0);
    model.result("dispDef").feature("vol").set("rangecolormax", 1);
    model.result("dispDef").feature("vol").set("resolution", "normal");
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{1, 1});
    model.result("dispDef").set("paramindicator", "kx = G, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm-0.00GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm-0.00GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm-0.00GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{2, 1});
    model.result("dispDef").set("paramindicator", "kx = G, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm0.00GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm0.00GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm0.00GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{3, 1});
    model.result("dispDef").set("paramindicator", "kx = G, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm0.00GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm0.00GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm0.00GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{4, 1});
    model.result("dispDef").set("paramindicator", "kx = G, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm19.39GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm19.39GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm19.39GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{5, 1});
    model.result("dispDef").set("paramindicator", "kx = G, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm46.74GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm46.74GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm46.74GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{6, 1});
    model.result("dispDef").set("paramindicator", "kx = G, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm84.10GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm84.10GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm84.10GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{7, 1});
    model.result("dispDef").set("paramindicator", "kx = G, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm84.65GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm84.65GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm84.65GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{8, 1});
    model.result("dispDef").set("paramindicator", "kx = G, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm85.80GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm85.80GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm85.80GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{9, 1});
    model.result("dispDef").set("paramindicator", "kx = G, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm94.59GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm94.59GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm94.59GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{10, 1});
    model.result("dispDef").set("paramindicator", "kx = G, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm96.87GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm96.87GHz_XY.png");
    model.result().export("imgdispDef").run();

    return model;
  }

  public static Model run6(Model model) {
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_G_wm96.87GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{1, 11});
    model.result("dispDef").set("paramindicator", "kx = X, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm32.91GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm32.91GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm32.91GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{2, 11});
    model.result("dispDef").set("paramindicator", "kx = X, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm32.98GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm32.98GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm32.98GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{3, 11});
    model.result("dispDef").set("paramindicator", "kx = X, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm33.28GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm33.28GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm33.28GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{4, 11});
    model.result("dispDef").set("paramindicator", "kx = X, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm39.26GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm39.26GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm39.26GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{5, 11});
    model.result("dispDef").set("paramindicator", "kx = X, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm57.90GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm57.90GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm57.90GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{6, 11});
    model.result("dispDef").set("paramindicator", "kx = X, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm83.29GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm83.29GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm83.29GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{7, 11});
    model.result("dispDef").set("paramindicator", "kx = X, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm83.63GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm83.63GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm83.63GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{8, 11});
    model.result("dispDef").set("paramindicator", "kx = X, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm84.16GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm84.16GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm84.16GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{9, 11});
    model.result("dispDef").set("paramindicator", "kx = X, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm90.46GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm90.46GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm90.46GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{10, 11});
    model.result("dispDef").set("paramindicator", "kx = X, freq = eval(compt.solid.omega/2/pi/1E9) GHz");
    model.result("dispDef").set("title", "solid.disp/max(solid.disp), max(disp) = eval(compt.maxNB(solid.disp))");
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBPers");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm91.17GHz_Pers.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBXY");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm91.17GHz_XY.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").set("view", "viewNBYZ");
    model.result("dispDef").run();
    model.result().export("imgdispDef").set("grid", false);
    model.result().export("imgdispDef")
         .set("pngfilename", "C:\\Users\\cleav\\comsol\\swpBTUC20251218_test1newmat\\bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1\\disp_X_wm91.17GHz_YZ.png");
    model.result().export("imgdispDef").run();
    model.result("dispDef").run();

    model.label("bandsmec_rect_th70_diamond_rxZ45.0o_rxX0.0o_rxY0.0o_a130_w90_hx96_hy20_nt1_my1mz1_solved.mph");

    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{1, 1});
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();


    // debugging: run for C along <100>
    model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
         .set("DVo", new String[]{"c11V", "c12V", "c22V", "c13V", "c23V", "c33V", "c14V", "c24V", "c34V", "c44V", 
         "c15V", "c25V", "c35V", "c45V", "c55V", "c16V", "c26V", "c36V", "c46V", "c56V", 
         "c66V"});

    model.batch("pbatch").run("compute");

    model.result("dispDef").run();
    model.result("dispDef").set("looplevel", new int[]{1, 1});
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();
    model.result("dispDef").stepNext(0);
    model.result("dispDef").run();
    model.result("dispDef").run();
    model.result("dispDef").run();
    model.result().numerical("bands").set("table", "tblbands");
    model.result().numerical("bands").appendResult();
    model.result().numerical("bands").set("table", "tblbands");
    model.result().numerical("bands").appendResult();
    model.result().table("tblbands").clearTableData();
    model.result().numerical("bands").set("table", "tblbands");
    model.result().numerical("bands").setResult();

    // create rotated system: alpha = pi/4 to <110>
    model.component("compt").coordSystem().create("sys3", "Rotated");
    model.component("compt").coordSystem("sys3").set("angle", new String[]{"pi/4", "0", "0"});

    model.batch("pbatch").run("compute");

    model.result("dispDef").run();
    model.result().table().create("tbl1", "Table");
    model.result().table("tbl1").comments("Global - bands {bands}");
    model.result().numerical("bands").set("table", "tbl1");
    model.result().numerical("bands").setResult();

    model.component("compt").physics("smech").prop("ShapeProperty").set("order_displacement", "2s");

    // set coordinate sys to rotated sys
    model.component("compt").physics("smech").feature("lemm1").set("coordinateSystem", "sys3");

    // from recording method
     model.component("compt").coordSystem("sys3").set("rotationSequence", "ZXZ");
     model.component("compt").coordSystem("sys3").set("frametype", "spatial");
     model.component("compt").coordSystem("sys3").set("workplane", "xyplane");


    model.batch("pbatch").run("compute");

    model.result("dispDef").run();
    model.result().table().create("tbl2", "Table");
    model.result().table("tbl2").comments("Global - bands {bands}");
    model.result().numerical("bands").set("table", "tbl2");
    model.result().numerical("bands").setResult();

    model.component("compt").coordSystem("sys3").set("angle", new String[]{"-pi/4", "0", "0"});

    model.batch("pbatch").run("compute");

    model.result("dispDef").run();
    model.result().table().create("tbl3", "Table");
    model.result().table("tbl3").comments("Global - bands {bands}");
    model.result().numerical("bands").set("table", "tbl3");
    model.result().numerical("bands").setResult();

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    model = run3(model);
    model = run4(model);
    model = run5(model);
    run6(model);
  }

}
