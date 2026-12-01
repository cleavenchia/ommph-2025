import java.util.*;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class Geom20250717 {
    public static void addWgHoleUnitCell(Model model) {
        Params.checkParams(model);
        Params.setParam(model, "beamLen", "a", "Total beam length");

        String cmpt = model.param().get("comptName");
        String geom = model.param().get("geomName");
        Integer N_DIMS = Integer.parseInt(model.param().get("n_dims"));

        model.component().create(cmpt, true);
        model.component(cmpt).label(cmpt);
        
        /* geometry - create */
        model.component(cmpt).geom().create(geom, N_DIMS);

        /* geometry - workplane */
        String ucellWP = "ucellWP";
        model.component(cmpt).geom(geom).create(ucellWP, "WorkPlane");
        model.component(cmpt).geom(geom).feature(ucellWP).set("quickz", "-th/2");

        /* geometry - workplane - rect */
        model.component(cmpt).geom(geom).feature(ucellWP).geom()
            .create("rect", "Rectangle");
        model.component(cmpt).geom(geom).feature(ucellWP).geom().feature("rect")
            .set("pos", new int[]{0, 0})
            .set("size", new String[]{"a", "w/2"});
        
        // list for input for compose formula
        List<String> compInputList = new ArrayList<>();
        compInputList.add("rect");
        
        /* geometry - workplane - elliptical holes */
        // string for compose formula
        String allHolesStr = "";
        
        for (Integer i = 0; i <= 1; i++) {
            String iStr = Integer.toString(i);
            String hStr = "h" + iStr;
            
            model.component(cmpt).geom(geom).feature(ucellWP).geom()
                .create(hStr, "Ellipse");
            model.component(cmpt).geom(geom).feature(ucellWP).geom().feature(hStr)
                .set("pos", new String[]{iStr + "*a", "0"})
                .set("semiaxes", new String[]{"hx/2", "hy/2"});

            // modify compose formula, update list of input selection
            allHolesStr = allHolesStr + " - " + hStr;
            compInputList.add(hStr);
        }

        /* geometry - workplane - compose (rect - holes) */
        model.component(cmpt).geom(geom).feature(ucellWP).geom()
            .create("ucwpComp", "Compose");
        model.component(cmpt).geom(geom).feature(ucellWP).geom().feature("ucwpComp")
            .set("formula", "rect" + allHolesStr);
        
        // convert list to array for input selection
        String[] compInputArr = compInputList.toArray(new String[0]);
        model.component(cmpt).geom(geom).feature(ucellWP).geom().feature("ucwpComp")
            .selection("input").set(compInputArr);

        /* geometry - workplane - extrude (rect - holes) */
        model.component(cmpt).geom(geom).create("ucwpExt", "Extrude");
        model.component(cmpt).geom(geom).feature("ucwpExt")
            .set("distance", "th");
        model.component(cmpt).geom(geom).feature("ucwpExt")
            .selection("input").set(ucellWP);
        model.component(cmpt).geom(geom).run("ucwpExt");

        /* geometry - if tri x-sect, compose with tri prism */
        // 20250304: to test new compose function
        String xsectStr = model.param().get("xsect");
        if (xsectStr.equals("tri")){
            composeTriXSect(model, "ucwpExt", "ucTri");
            // String triwpName = "triwp";

            // // create tri x-sect in wp
            // model.component(cmpt).geom(geom).create(triwpName, "WorkPlane");
            // model.component(cmpt).geom(geom).feature(triwpName)
            //     .set("planetype", "coordinates")
            //     .set("genpoints", new double[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 1}});
            // model.component(cmpt).geom(geom).feature(triwpName)
            //     .geom().feature().create("tripoly", "Polygon");
            // model.component(cmpt).geom(geom).feature(triwpName)
            //     .geom().feature("tripoly")
            //     .set("type", "solid")
            //     .set("x", new String[]{"0", "0", "w/2"})
            //     .set("y", new String[]{"-th/2", "th/2", "th/2"});
            // model.component(cmpt).geom(geom).run(triwpName);

            // // extrude tri x-sect
            // model.component(cmpt).geom(geom).create("triwpExt", "Extrude");
            // model.component(cmpt).geom(geom).feature("triwpExt")
            //     .set("distance", "a");
            // model.component(cmpt).geom(geom).feature("triwpExt")
            //     .selection("input").set(triwpName);
            // model.component(cmpt).geom(geom).run("triwpExt");

            // // compose tri x-sect with (rect - holes)
            // model.component(cmpt).geom(geom).create("triucComp", "Compose");
            // model.component(cmpt).geom(geom).feature("triucComp")
            //     .set("formula", "triwpExt * ucwpExt");
            // model.component(cmpt).geom(geom).feature("triucComp")
            //     .selection("input").set(new String[]{"triwpExt", "ucwpExt"});
            // // to check if above selection works
            // model.component(cmpt).geom(geom).run("triucComp");
        }

        /* geometry - symmetry block */
        // to implement if condition
        // using getter/setter methods in constructor?
        // cf https://digma.ai/clean-code-java/#Restrict-the-number-of-method-parameters, point 7
        // 20250304: test new compose function
        // method checks for symmetry
        composeSym(model, "ucTri");
        // if (xsectStr.equals("rect")) {
            // String symzWP = "symzWP";
            // model.component(cmpt).geom(geom).create(symzWP, "WorkPlane");
            // model.component(cmpt).geom(geom).feature(symzWP).set("quickz", "-th/2");
            // model.component(cmpt).geom(geom).feature(symzWP).geom().create("symzrect", "Rectangle");
            // model.component(cmpt).geom(geom).feature(symzWP).geom().feature("symzrect")
            //     .set("pos", new String[]{"0", "0"})
            //     .set("size", new String[]{"a", "w/2"});
            // model.component(cmpt).geom(geom).create("symzwpExt", "Extrude");
            // model.component(cmpt).geom(geom).feature("symzwpExt")
            //     .set("distance", "th/2");
            // model.component(cmpt).geom(geom).feature("symzwpExt")
            //     .selection("input").set(symzWP);
            // model.component(cmpt).geom(geom).create("symzComp", "Compose");
            // model.component(cmpt).geom(geom).feature("symzComp")
            //     .set("formula", "ucwpExt - symzwpExt");
            // model.component(cmpt).geom(geom).run("symzComp");
        // }
        
        /* geometry - run final */
        model.component(cmpt).geom(geom).run("fin");
        

        System.out.println("addWgHoleUnitCell: done");
    }

    public static void addWgHoleNanobeam(Model model) {
        Params.checkParams(model);
        String cmpt = model.param().get("comptName");
        String geom = model.param().get("geomName");
        Integer N_DIMS = Integer.parseInt(model.param().get("n_dims"));

        int ntot = Params.getParamEvalInt(model, "ntot");

        GeomCalc.addHoleParams(model);

        model.component().create(cmpt, true);
        model.component(cmpt).label(cmpt);
        
        /* geometry - create */
        model.component(cmpt).geom().create(geom, N_DIMS);

        /* geometry - workplane */
        String beamWP = "beamWP";
        model.component(cmpt).geom(geom).create(beamWP, "WorkPlane");
        model.component(cmpt).geom(geom).feature(beamWP).set("quickz", "-th/2");

        /* geometry - workplane - rect */
        model.component(cmpt).geom(geom).feature(beamWP).geom()
            .create("rect", "Rectangle");
        model.component(cmpt).geom(geom).feature(beamWP).geom().feature("rect")
            .set("pos", new String[]{"0", "-w/2"})
            .set("size", new String[]{"beamLen", "w"});
        // need to define beamLen in params

        // list for input for compose formula
        List<String> compInputList = new ArrayList<>();
        compInputList.add("rect");
        
        /* geometry - workplane - elliptical holes */
        // string for compose formula
        String allHolesStr = "";
        
        for (Integer i = 0; i < ntot; i++) {
            // Strings for input in pos, semiaxes, input formula
            String iStr = Integer.toString(i);
            String hStr = "h" + iStr;       // h0, h1, ...
            String xStr = hStr + "x";       // h0x, h1x, ...
            String yStr = hStr + "y";       // h0y, h1y, ...
            String hxStr = hStr + "hx/2";   // h0hx/2, h1hx/2, ...
            String hyStr = hStr + "hy/2";   // h0hy/2, h1hy/2, ...
            
            model.component(cmpt).geom(geom).feature(beamWP).geom()
                .create(hStr, "Ellipse");
            model.component(cmpt).geom(geom).feature(beamWP).geom().feature(hStr)
                .set("pos", new String[]{xStr, yStr})
                .set("semiaxes", new String[]{hxStr, hyStr});

            // modify compose formula, update list of input selection
            allHolesStr = allHolesStr + " - " + hStr;
            compInputList.add(hStr);
        }

        /* geometry - workplane - compose (rect - holes) */
        model.component(cmpt).geom(geom).feature(beamWP).geom()
            .create("beamWPComp", "Compose");
        model.component(cmpt).geom(geom).feature(beamWP).geom().feature("beamWPComp")
            .set("formula", "rect" + allHolesStr);
        
        // convert list to array for input selection
        String[] compInputArr = compInputList.toArray(new String[0]);
        model.component(cmpt).geom(geom).feature(beamWP).geom().feature("beamWPComp")
            .selection("input").set(compInputArr);

        /* geometry - workplane - extrude (rect - holes) */
        String rectBeamHoles = "rectBeamHoles";
        model.component(cmpt).geom(geom).create(rectBeamHoles, "Extrude");
        model.component(cmpt).geom(geom).feature(rectBeamHoles)
            .set("distance", "th");
        model.component(cmpt).geom(geom).feature(rectBeamHoles)
            .selection("input").set(beamWP);
        model.component(cmpt).geom(geom).run(rectBeamHoles);
        String fullBeamTag = rectBeamHoles;
        Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");

        /* geometry - if tri x-sect, compose with tri prism */
        String xsectStr = model.param().get("xsect");
        if (xsectStr.equals("tri")){
            String triBeamHoles = "triBeamHoles";
            composeTriXSect(model, rectBeamHoles, triBeamHoles);
            fullBeamTag = triBeamHoles;
            Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");
        }

        // 20250306: add cyl
        String fullBeamCylTag = "fullBeamCyl";
        composePMLCyl(model, fullBeamTag, fullBeamCylTag);
        fullBeamTag = fullBeamCylTag;
        Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");

        // 20250304: test new compose function
        // method checks for symmetry
        
        composeSym(model, fullBeamTag);
        
        System.out.println("addWgHoleNanobeam: done");
    }

    public static void composeTriXSect(Model model, String inputBeamTag, String outputBeamTag) {
        // compose with triangular cross section
        String cmpt = model.param().get("comptName");
        String geom = model.param().get("geomName");
        String triWP = "triWP";

        // create tri x-sect in wp
        model.component(cmpt).geom(geom).create(triWP, "WorkPlane");
        model.component(cmpt).geom(geom).feature(triWP)
            .set("planetype", "coordinates")
            .set("genpoints", new double[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 1}});

        // added 20250414
        model.component(cmpt).geom(geom).feature(triWP)
            .setIndex("genpoints", "-beamLen", 0, 0)
            .setIndex("genpoints", "-beamLen", 1, 0)
            .setIndex("genpoints", "-beamLen", 2, 0);

        model.component(cmpt).geom(geom).feature(triWP)
            .geom().feature().create("tripoly", "Polygon");
        model.component(cmpt).geom(geom).feature(triWP)
            .geom().feature("tripoly")
            .set("type", "solid")
            .set("x", new String[]{"0", "-w/2", "w/2"})
            .set("y", new String[]{"-th/2", "th/2", "th/2"});
        model.component(cmpt).geom(geom).run(triWP);

        // extrude tri x-sect
        model.component(cmpt).geom(geom).create("triWPExt", "Extrude");
        model.component(cmpt).geom(geom).feature("triWPExt")
            .set("distance", "beamLen*2"); // added 20250414: factor of 2
        model.component(cmpt).geom(geom).feature("triWPExt")
            .selection("input").set(triWP);
        model.component(cmpt).geom(geom).run("triWPExt");

        // compose tri x-sect with (rect - holes)
        model.component(cmpt).geom(geom).create(outputBeamTag, "Compose");
        model.component(cmpt).geom(geom).feature(outputBeamTag)
            .set("formula", "triWPExt * " + inputBeamTag);
        model.component(cmpt).geom(geom).feature(outputBeamTag)
            .selection("input").set(new String[]{"triWPExt", inputBeamTag});
        // to check if above selection works
        model.component(cmpt).geom(geom).run(outputBeamTag);
        
    }

    public static void composePMLCyl(Model model, String inputBeamTag, String outputBeamTag) {
        // check if wavelength present as parameter
        if (Params.doesParamExists(model, "optWvl")) {
            String cmpt = model.param().get("comptName");
            String geom = model.param().get("geomName");
            model.component(cmpt).geom(geom).create("cylWP", "WorkPlane");
            model.component(cmpt).geom(geom).feature("cylWP").set("quickplane", "xz");
            model.component(cmpt).geom(geom).feature("cylWP").geom().create("cylPl", "Rectangle");
            model.component(cmpt).geom(geom).feature("cylWP").geom().feature("cylPl")
                .set("size", new String[]{"beamLen*2", "rPMLCyl"})  // added 20250414
                .set("pos", new String[]{"-beamLen", "0"});         // added 20250414
                // .set("size", new String[]{"beamLen", "rPMLCyl"})
                // .set("pos", new int[]{0, 0});
            
            model.component(cmpt).geom(geom).create("PMLCyl", "Revolve");
            // model.component(cmpt).geom(geom).feature("PMLCyl").set("angle1", -180);
            // model.component(cmpt).geom(geom).feature("PMLCyl").set("angle2", 0);
            model.component(cmpt).geom(geom).feature("PMLCyl").set("angtype", "full");
            model.component(cmpt).geom(geom).feature("PMLCyl").set("axis", new int[]{1, 0});
            model.component(cmpt).geom(geom).feature("PMLCyl").selection("input").set("cylWP");
            model.component(cmpt).geom(geom).run("PMLCyl");
            model.component(cmpt).geom(geom).create(outputBeamTag, "Compose");
            model.component(cmpt).geom(geom).feature(outputBeamTag).set("formula", inputBeamTag + " + PMLCyl");
            model.component(cmpt).geom(geom).feature(outputBeamTag)
                .selection("input").set(new String[]{inputBeamTag, "PMLCyl"});
        }
    }

    public static void composeSym(Model model, String beamTag) {
        // compose with symmetry block
        String cmpt = model.param().get("comptName");
        String geom = model.param().get("geomName");
        String xsectStr = model.param().get("xsect");
        String outBeamTag = xsectStr + "symBeamHoles";
        int xsymInt = Params.getParamEvalInt(model, "xsym"); // added 20250414
        int ysymInt = Params.getParamEvalInt(model, "ysym");
        int zsymInt = Params.getParamEvalInt(model, "zsym");

        String xposStr = "-beamLen";
        if (Math.abs(xsymInt) == 1) {
            xposStr = "0";
        }

        
        String yposStr = "-w/2";
        if (Math.abs(ysymInt) == 1) {
            yposStr = "0";
        }

        String zposStr = "-th/2";
        if (Params.doesParamExists(model, "optWvl")) {
            zposStr = "-rPMLCyl";
        }
        if (Math.abs(zsymInt) == 1) {
            zposStr = "0";
        }
        String ySizeStr = "w";
        String zSizeStr = "th";
        if (Params.doesParamExists(model, "optWvl")) {
            ySizeStr = "2*rPMLCyl";
            zSizeStr = "2*rPMLCyl";
            
        }


        model.component(cmpt).geom(geom).create("symblk", "Block");
        model.component(cmpt).geom(geom).feature("symblk")
            .set("base", "corner")
            .set("pos", new String[]{xposStr, yposStr, zposStr})
            .set("size", new String[]{"2*beamLen", ySizeStr, zSizeStr});
        model.component(cmpt).geom(geom).run("symblk");


        model.component(cmpt).geom(geom).create(outBeamTag, "Compose");
        model.component(cmpt).geom(geom).feature(outBeamTag)
            .set("formula", "symblk * " + beamTag);
        model.component(cmpt).geom(geom).feature(outBeamTag)
            .selection("input").set(new String[]{"symblk", beamTag});
        // to check if above selection works
        model.component(cmpt).geom(geom).run(outBeamTag);
        Params.setParam(model, "fullBeamTag", outBeamTag, "Final beam tag");
    }

        
}