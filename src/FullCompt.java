import java.util.*;

import com.comsol.model.*;

public class FullCompt {

    // added 20250530
    // takes full cmpt and geom names as arguments, uses functionalized geom creation
    public static void createFullGeom(Model model, String cmpt1, String geom1) {
        GeomNB.createWgHoleNB(model, cmpt1, geom1, false);
    }

    // selections in full compt
    public static void selectDoms(Model model, String cmpt1) {
        // create selections for full compt
        // TODO: add code to check if compt1 exists

        // String cmpt1 = "compt1";

        model.component(cmpt1).selection().create("sel_dom1", "Explicit");
        model.component(cmpt1).selection("sel_dom1").label("All domains (full geometry)");
        model.component(cmpt1).selection("sel_dom1").all();
        // System.out.println("sel_dom1");

        model.component(cmpt1).selection().create("sel_NBdom1", "Box");
        model.component(cmpt1).selection("sel_NBdom1").label("Nanobeam domain (full geometry)");
        model.component(cmpt1).selection("sel_NBdom1").set("xmin", "-beamLen-stol");
        model.component(cmpt1).selection("sel_NBdom1").set("xmax", "beamLen+stol");
        model.component(cmpt1).selection("sel_NBdom1").set("ymin", "-w/2-stol");
        model.component(cmpt1).selection("sel_NBdom1").set("ymax", "w/2+stol");
        model.component(cmpt1).selection("sel_NBdom1").set("zmin", "-th/2-stol");
        model.component(cmpt1).selection("sel_NBdom1").set("zmax", "th/2+stol");
        model.component(cmpt1).selection("sel_NBdom1").set("condition", "allvertices");
        // System.out.println("sel_NBdom1");

        model.component(cmpt1).selection().create("sel_CylDom1", "Difference");
        model.component(cmpt1).selection("sel_CylDom1").label("PML Cylinder domain (excluding nanobeam)  (full geometry)");
        model.component(cmpt1).selection("sel_CylDom1").set("add", new String[]{"sel_dom1"});
        model.component(cmpt1).selection("sel_CylDom1").set("subtract", new String[]{"sel_NBdom1"});
        // System.out.println("sel_CylDom1");
        System.out.println("FullCompt.selectDoms: created sel_dom1, sel_NBdom1, sel_CylDom1");
    }

    // create general extrusion operators in reduced compt for full geom
    public static void createGenExtOprs(Model model, String cmpt) {

        // String cmpt = "compt";
        int xsymInt = Params.getParamEvalInt(model, "xsym");
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");
        int[] secIdxList = SymOps.getSecIdxs(xsymInt, ysymInt, zsymInt);
        System.out.println("createGenExtOprs: for sector nos.: " + Arrays.toString(secIdxList));

        for (int si : secIdxList) {
            String sec = SymOps.secLblLUT()[si];
            String[] sgn = SymOps.secSgnStrLUT()[si];
            String[] dstMap = new String[] {sgn[0]+"x", sgn[1]+"y", sgn[2]+"z"};
            String geName = "genext"+sec;
            String geOpName = "ge"+sec;
            String geAName = geName + "All";
            String geAOpName = geOpName  + "All";
            
            model.component(cmpt).cpl().create(geName, "GeneralExtrusion");
            model.component(cmpt).cpl(geName).selection().named("sel_NBdom");
            model.component(cmpt).cpl(geName).label("General Extrusion, NB " + sec);
            model.component(cmpt).cpl(geName)
            .set("opname", geOpName)
            .set("dstmap", dstMap);

            model.component(cmpt).cpl().create(geAName, "GeneralExtrusion");
            model.component(cmpt).cpl(geAName).selection().named("sel_dom");
            model.component(cmpt).cpl(geAName).label("General Extrusion, All " + sec);
            model.component(cmpt).cpl(geAName)
            .set("opname", geAOpName)
            .set("dstmap", dstMap);

            System.out.println("createGenExtOprs: for sector " + sec + ", map: " + Arrays.toString(dstMap));
            
        }
        // System.out.println("created general extrusion oprs");
    }

    // create views in full compt
    public static void createViews(Model model, String cmpt1, String geom1) {
        // String cmpt1 = "compt1";
        // String geom1 = "geom1";
        String view = "view";
        
        // nanobeam
        // perspective
        view = "viewNBPers";
        model.component(cmpt1).view().create(view, geom1);
        model.component(cmpt1).view(view).label(view);
        model.component(cmpt1).view(view).hideEntities().create("hide1");
        model.component(cmpt1).view(view).hideEntities("hide1").named("sel_CylDom1");
        model.component(cmpt1).view(view).camera().set("orthoscale", 1.5142487427510787E-5);
        model.component(cmpt1).view(view).camera().set("zoomanglefull", 11.173565864562988);
        model.component(cmpt1).view(view).camera()
            .set("position", new double[]{-3.982266935054213E-5, -5.3096893680049106E-5, 3.982266935054213E-5});
        model.component(cmpt1).view(view).camera()
            .set("up", new double[]{0.3086974024772644, 0.4115965962409973, 0.8574929237365723});
        model.component(cmpt1).view(view).camera()
            .set("viewoffset", new double[]{0.020316308364272118, 0.02666290474871358});
        model.component(cmpt1).view(view).set("locked", true);

        // xy-view
        view = "viewNBXY";
        model.component(cmpt1).view().create(view, geom1);
        model.component(cmpt1).view(view).label(view);
        model.component(cmpt1).view(view).hideEntities().create("hide1");
        model.component(cmpt1).view(view).hideEntities("hide1").named("sel_CylDom1");
        model.component(cmpt1).view(view).camera().set("projection", "orthographic");
        model.component(cmpt1).view(view).camera().set("orthoscale", 1.667222022661008E-5);
        model.component(cmpt1).view(view).camera().set("zoomanglefull", 12.294098854064941);
        model.component(cmpt1).view(view).camera().set("position", new double[]{0, 0, 7.740136061329395E-5});
        model.component(cmpt1).view(view).camera().set("up", new double[]{0, 1, 4.371138828673793E-8});
        model.component(cmpt1).view(view).camera().set("viewoffset", new double[]{0, -0.03157894655277854});
        model.component(cmpt1).view(view).set("locked", true);

        // yz-view
        view = "viewNBYZ";
        model.component(cmpt1).view().create(view, geom1);
        model.component(cmpt1).view(view).label(view);
        model.component(cmpt1).view(view).hideEntities().create("hide1");
        model.component(cmpt1).view(view).hideEntities("hide1").named("sel_CylDom1");
        model.component(cmpt1).view(view).camera().set("projection", "orthographic");
        model.component(cmpt1).view(view).camera().set("orthoscale", 2.8741840196744306E-6);
        model.component(cmpt1).view(view).camera().set("zoomanglefull", 2.1273488998413086);
        model.component(cmpt1).view(view).camera().set("position", new double[]{7.740136061329395E-5, 0, 0});
        model.component(cmpt1).view(view).camera().set("up", new double[]{4.371138828673793E-8, 0, 1});
        model.component(cmpt1).view(view).camera().set("viewoffset", new double[]{0, -0.031578892120405246});
        model.component(cmpt1).view(view).set("locked", true);

        // nanobeam + cyl
        // perspective
        view = "viewAllPers";
        model.component(cmpt1).view().create(view, geom1);
        model.component(cmpt1).view(view).label(view);
        model.component(cmpt1).view(view).camera().set("orthoscale", 2.8267897505429573E-5);
        model.component(cmpt1).view(view).camera().set("zoomanglefull", 18.334400177001953);
        model.component(cmpt1).view(view).camera()
        .set("position", new double[]{-4.5061231503495947E-5, -6.008164200466126E-5, 4.5061231503495947E-5});
        model.component(cmpt1).view(view).camera()
        .set("up", new double[]{0.3086974024772644, 0.4115965962409973, 0.8574929237365723});
        model.component(cmpt1).view(view).camera()
        .set("viewoffset", new double[]{0.00626472570002079, 0.02564857597206975});
        model.component(cmpt1).view(view).set("locked", true);

        // xy-view
        view = "viewAllXY";
        model.component(cmpt1).view().create(view, geom1);
        model.component(cmpt1).view(view).label(view);
        model.component(cmpt1).view(view).camera().set("projection", "orthographic");
        model.component(cmpt1).view(view).camera().set("orthoscale", 1.7526896044728346E-5);
        model.component(cmpt1).view(view).camera().set("zoomanglefull", 11.427816390991211);
        model.component(cmpt1).view(view).camera().set("position", new double[]{0, 0, 8.758329204283655E-5});
        model.component(cmpt1).view(view).camera().set("up", new double[]{0, 1, 4.371138828673793E-8});
        model.component(cmpt1).view(view).set("locked", true);


        // yz-view
        view = "viewAllYZ";
        model.component(cmpt1).view().create(view, geom1);
        model.component(cmpt1).view(view).label(view);
        model.component(cmpt1).view(view).camera().set("projection", "orthographic");
        model.component(cmpt1).view(view).camera().set("orthoscale", 1.5630144844180904E-5);
        model.component(cmpt1).view(view).camera().set("zoomanglefull", 10.198016166687012);
        model.component(cmpt1).view(view).camera().set("position", new double[]{8.758329204283655E-5, 0, 0});
        model.component(cmpt1).view(view).camera().set("up", new double[]{4.371138828673793E-8, 0, 1});
        model.component(cmpt1).view(view).set("locked", true);

        System.out.println("FullCompt.createViews: done");
    }

}
