import java.util.*;
import com.comsol.model.*;

public class GeomNB {
    //
    public static void initGeom(Model model, String cmpt, String geom) {
        Params.checkParams(model);
        Integer N_DIMS = Integer.parseInt(model.param().get("n_dims"));

        // TODO: check existence of compt
        model.component().create(cmpt, true);
        model.component(cmpt).label("Component - " + cmpt);

        // TODO: check existence of geom
        model.component(cmpt).geom().create(geom, N_DIMS);
        System.out.println("initGeom: cmpt = " + cmpt + ", geom = " + geom);
    }

    // create default xy-workplane at z = -th/2
    public static void createWP(Model model, String cmpt, String geom, String wpTag,
                                String quickplane, String quickpos) {
        
        // quickplane = "xy", "yz", "xz", "yx", "zy", "zx"
        // quickpos = z-, x-, y-, z-, x-, y-pos
        String ax = "";
        if (quickplane.equals("xy") || quickplane.equals("yx")) {ax="z";}
        if (quickplane.equals("yz") || quickplane.equals("zy")) {ax="x";}
        if (quickplane.equals("xz") || quickplane.equals("zx")) {ax="y";}
        model.component(cmpt).geom(geom).create(wpTag, "WorkPlane");
        model.component(cmpt).geom(geom).feature(wpTag).set("quick"+ax, quickpos);
        System.out.println("createWP: " + wpTag);
    }

    public static void addRectToWP(Model model, String cmpt, String geom, String wpTag,
                                        String fTag, String base,
                                        String[] pos, String[] size) {
        // ftag = feature tag
        // base = "center" or "corner"
        // pos = new String[]{"xpos", "ypos"} (at base, i.e. center or corner)
        // size = new String[]{"xsize", "ysize"}
        model.component(cmpt).geom(geom).feature(wpTag).geom()
            .create(fTag, "Rectangle");
        model.component(cmpt).geom(geom).feature(wpTag).geom().feature(fTag)
            .set("base", base).set("pos", pos).set("size", size);     
        System.out.println("addRectToWP: " + fTag);       
    }

    public static void addEllipseToWP(Model model, String cmpt, String geom, String wpTag,
                                        String fTag,
                                        String[] pos, String[] semiaxes) {
        // ftag = feature tag
        // pos = new String[]{"xpos", "ypos"} (at base, i.e. center or corner)
        // semiaxes = new String[]{"xdiameter/2", "ydiameter/2"}
        model.component(cmpt).geom(geom).feature(wpTag).geom()
            .create(fTag, "Ellipse");
        model.component(cmpt).geom(geom).feature(wpTag).geom().feature(fTag)
            .set("pos", pos).set("semiaxes", semiaxes); 
        System.out.println("addEllipseToWP: " + fTag);    
    }

    public static void composeInWP(Model model, String cmpt, String geom, String wpTag,
                                    String fTag, String formula, String[] selInput) {
        // ftag = feature tag
        // formula = formula string to compose objects of ftags in selInput
        // selInput = selection of object ftags to be composed
        model.component(cmpt).geom(geom).feature(wpTag).geom()
            .create(fTag, "Compose");
        model.component(cmpt).geom(geom).feature(wpTag).geom().feature(fTag)
            .set("formula", formula);
        model.component(cmpt).geom(geom).feature(wpTag).geom().feature(fTag)
            .selection("input").set(selInput);     
        System.out.println("ComposeInWP: " + fTag);    
    }

    public static void extrudeWP(Model model, String cmpt, String geom, String fTag, 
                                    String wpTag, String distance) {
        model.component(cmpt).geom(geom).create(fTag, "Extrude");
        model.component(cmpt).geom(geom).feature(fTag)
            .set("distance", distance);
        model.component(cmpt).geom(geom).feature(fTag)
            .selection("input").set(wpTag);
        model.component(cmpt).geom(geom).run(fTag);
        System.out.println("extrudeWP: " + fTag);   
    }

    public static void composeTriXSect(Model model, String cmpt, String geom, 
                                        String inputBeamTag, String outputBeamTag) {
        // compose with triangular cross section
        // String cmpt = model.param().get("comptName");
        // String geom = model.param().get("geomName");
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
        System.out.println("composeTriXSect: triWPExt * " + inputBeamTag + " --> " + outputBeamTag);
        
    }

    public static void composePMLCyl(Model model, String cmpt, String geom, 
                                        String inputBeamTag, String outputBeamTag) {
        // check if wavelength present as parameter
        if (Params.doesParamExists(model, "optWvl")) {
            int xsymInt = Params.getParamEvalInt(model, "xsym"); // added 20250414
            String xposStr = "-beamLen";
            String xsizeStr = "beamLen*2";
            if (Math.abs(xsymInt) == 0) {
                xposStr = "0";
                xsizeStr = "beamLen";
            }
            // String cmpt = model.param().get("comptName");
            // String geom = model.param().get("geomName");
            model.component(cmpt).geom(geom).create("cylWP", "WorkPlane");
            model.component(cmpt).geom(geom).feature("cylWP").set("quickplane", "xz");
            model.component(cmpt).geom(geom).feature("cylWP").geom().create("cylPl", "Rectangle");
            model.component(cmpt).geom(geom).feature("cylWP").geom().feature("cylPl")
                .set("size", new String[]{xsizeStr, "rPMLCyl"})  // added 20250414
                .set("pos", new String[]{xposStr, "0"});         // added 20250414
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
            System.out.println("composePMLCyl: " + inputBeamTag + " + PMLCyl --> " + outputBeamTag);
        }
    }

    public static void composeSym(Model model, String cmpt, String geom, String beamTag) {
        // compose with symmetry block
        // String cmpt = model.param().get("comptName");
        // String geom = model.param().get("geomName");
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
        

        System.out.println("composeSym: xsym="+xsymInt+", ysym="+ysymInt+", zsym="+zsymInt+
                            ", symblk * " + beamTag + " --> "+outBeamTag);
        Params.setParam(model, "fullBeamTag", outBeamTag, "Final beam tag");
    }

    public static void createWgHoleNB(Model model, String cmpt, String geom, boolean applySym) {
        GeomCalc.addHoleParams(model);
        int ntot = Params.getParamEvalInt(model, "ntot");

        String fullBeamTag = "";

        // String cmpt = "compt";
        // String geom = "geom";
        initGeom(model, cmpt, geom);

        // create workplane for in-plane geometry
        String wpTag = "inplaneWP";
        createWP(model, cmpt, geom, wpTag, "xy", "-th/2");

        // - wp: rect
        // - also prep list of objects for selection input and formula
        String rectTag = "rect";
        String[] rectPos = {"-beamLen", "-w/2"};
        String[] rectSize = {"2*beamLen", "w"};
        addRectToWP(model, cmpt, geom, wpTag, rectTag, "corner", rectPos, rectSize);

        List<String> compInputList = new ArrayList<>();
        compInputList.add(rectTag);
        String formulaStr = rectTag;

        // - wp: ellipse holes
        String allHolesStr = "";
        
        for (Integer i = 0; i < ntot; i++) {
            // Strings for input in pos, semiaxes, input formula
            // String iStr = Integer.toString(i);
            String hStr = "h" + i;       // h0, h1, ...
            String xStr = hStr + "x";       // h0x, h1x, ...
            String yStr = hStr + "y";       // h0y, h1y, ...
            String hxStr = hStr + "hx/2";   // h0hx/2, h1hx/2, ...
            String hyStr = hStr + "hy/2";   // h0hy/2, h1hy/2, ...
            String[] elpsPos = {xStr, yStr};
            String[] elpsSemiAx = {hxStr, hyStr};
            addEllipseToWP(model, cmpt, geom, wpTag, hStr, elpsPos, elpsSemiAx);

            
            // modify compose formula, update list of input selection
            allHolesStr = allHolesStr + " - " + hStr;
            compInputList.add(hStr);

            // mirror holes
            if (i>0) {
                String hmStr = "hm" + i;       // h0, h1, ...
                xStr = "-" + hStr + "x";       // h0x, h1x, ...
                yStr = hStr + "y";       // h0y, h1y, ...
                hxStr = hStr + "hx/2";   // h0hx/2, h1hx/2, ...
                hyStr = hStr + "hy/2";   // h0hy/2, h1hy/2, ...
                String[] elpsPos1 = {xStr, yStr};
                String[] elpsSemiAx1 = {hxStr, hyStr};
                addEllipseToWP(model, cmpt, geom, wpTag, hmStr, elpsPos1, elpsSemiAx1);
                
                // modify compose formula, update list of input selection
                allHolesStr = allHolesStr + " - " + hmStr;
                compInputList.add(hmStr);
            }

        }

        // - wp: compose - rect - holes
        String[] compInputArr = compInputList.toArray(new String[0]);
        formulaStr += allHolesStr; 
        composeInWP(model, cmpt, geom, wpTag, "RectMinHoles", formulaStr, compInputArr);

        // - extrude wp
        String rectBeamHoles = "rectBeamHoles";
        fullBeamTag = rectBeamHoles;
        extrudeWP(model, cmpt, geom, rectBeamHoles, wpTag, "th");
        Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");

        // - compose if tri
        /* geometry - if tri x-sect, compose with tri prism */
        String xsectStr = model.param().get("xsect");
        if (xsectStr.equals("tri")){
            String triBeamHoles = "triBeamHoles";
            composeTriXSect(model, cmpt, geom, rectBeamHoles, triBeamHoles);
            fullBeamTag = triBeamHoles;
            Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");
        }

        // - add cyl
        if (Params.doesParamExists(model, "optWvl")) {
            String fullBeamCylTag = "fullBeamCyl";
            composePMLCyl(model, cmpt, geom, fullBeamTag, fullBeamCylTag);
            fullBeamTag = fullBeamCylTag;
            Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");
        }

        // compose sym
        // symmetry checks done in this method
        if (applySym) {
            composeSym(model, cmpt, geom, fullBeamTag);
        }
        
        System.out.println("createWgHoleNB: done, final beam tag = "+fullBeamTag);

        
    }

    public static void createWgHoleUC(Model model, String cmpt, String geom, boolean applySym) {
        GeomCalc.addHolesUnitCellParams(model);
        int ntot = Params.getParamEvalInt(model, "ntot");

        String fullBeamTag = "";

        // String cmpt = "compt";
        // String geom = "geom";
        initGeom(model, cmpt, geom);

        // create workplane for in-plane geometry
        String wpTag = "inplaneWP";
        createWP(model, cmpt, geom, wpTag, "xy", "-th/2");

        // - wp: rect
        // - also prep list of objects for selection input and formula
        String rectTag = "rect";
        String[] rectPos = {"0", "-w/2"};
        String[] rectSize = {"beamLen", "w"};
        addRectToWP(model, cmpt, geom, wpTag, rectTag, "corner", rectPos, rectSize);

        List<String> compInputList = new ArrayList<>();
        compInputList.add(rectTag);
        String formulaStr = rectTag;

        // - wp: ellipse holes
        String allHolesStr = "";
        
        for (Integer i = 0; i < ntot; i++) {
            // Strings for input in pos, semiaxes, input formula
            // String iStr = Integer.toString(i);
            String hStr = "h" + i;       // h0, h1, ...
            String xStr = hStr + "x";       // h0x, h1x, ...
            String yStr = hStr + "y";       // h0y, h1y, ...
            String hxStr = hStr + "hx/2";   // h0hx/2, h1hx/2, ...
            String hyStr = hStr + "hy/2";   // h0hy/2, h1hy/2, ...
            String[] elpsPos = {xStr, yStr};
            String[] elpsSemiAx = {hxStr, hyStr};
            addEllipseToWP(model, cmpt, geom, wpTag, hStr, elpsPos, elpsSemiAx);

            
            // modify compose formula, update list of input selection
            allHolesStr = allHolesStr + " - " + hStr;
            compInputList.add(hStr);

            // mirror holes
            if (i>0) {
                String hmStr = "hm" + i;       // h0, h1, ...
                xStr = "-" + hStr + "x";       // h0x, h1x, ...
                yStr = hStr + "y";       // h0y, h1y, ...
                hxStr = hStr + "hx/2";   // h0hx/2, h1hx/2, ...
                hyStr = hStr + "hy/2";   // h0hy/2, h1hy/2, ...
                String[] elpsPos1 = {xStr, yStr};
                String[] elpsSemiAx1 = {hxStr, hyStr};
                addEllipseToWP(model, cmpt, geom, wpTag, hmStr, elpsPos1, elpsSemiAx1);
                
                // modify compose formula, update list of input selection
                allHolesStr = allHolesStr + " - " + hmStr;
                compInputList.add(hmStr);
            }

        }

        // - wp: compose - rect - holes
        String[] compInputArr = compInputList.toArray(new String[0]);
        formulaStr += allHolesStr; 
        composeInWP(model, cmpt, geom, wpTag, "RectMinHoles", formulaStr, compInputArr);

        // - extrude wp
        String rectBeamHoles = "rectBeamHoles";
        fullBeamTag = rectBeamHoles;
        extrudeWP(model, cmpt, geom, rectBeamHoles, wpTag, "th");
        Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");

        // - compose if tri
        /* geometry - if tri x-sect, compose with tri prism */
        String xsectStr = model.param().get("xsect");
        if (xsectStr.equals("tri")){
            String triBeamHoles = "triBeamHoles";
            composeTriXSect(model, cmpt, geom, rectBeamHoles, triBeamHoles);
            fullBeamTag = triBeamHoles;
            Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");
        }

        // - add cyl
        if (Params.doesParamExists(model, "optWvl")) {
            String fullBeamCylTag = "fullBeamCyl";
            composePMLCyl(model, cmpt, geom, fullBeamTag, fullBeamCylTag);
            fullBeamTag = fullBeamCylTag;
            Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");
        }
        
        // compose sym
        // symmetry checks done in this method
        if (applySym) {
            composeSym(model, cmpt, geom, fullBeamTag);
        }
        
        System.out.println("createWgHoleUC: done, final beam tag = "+fullBeamTag);

        
    }

    public static void createBlkTetUC(Model model, String cmpt, String geom, boolean applySym) {
        /* create block-tether unit cell: 
            a = lattice constant
            w = width
            th = thickness
            hx = length of block (in x)
            hy = width of tether (in y)
            
            - in future: think about how to chain blocks together (if different tether widths)
        */
        
        // to replace
        GeomCalc.addBTUnitCellParams(model);
        int ntot = Params.getParamEvalInt(model, "ntot");

        String fullBeamTag = "";

        // String cmpt = "compt";
        // String geom = "geom";
        initGeom(model, cmpt, geom);

        // create workplane for in-plane geometry
        String wpTag = "inplaneWP";
        createWP(model, cmpt, geom, wpTag, "xy", "-th/2");

        // - wp: tether
        // - also prep list of objects for selection input and formula
        String rectTag = "rect";
        String[] rectPos = {"0", "-hy/2"};
        String[] rectSize = {"beamLen", "hy"};
        addRectToWP(model, cmpt, geom, wpTag, rectTag, "corner", rectPos, rectSize);

        List<String> compInputList = new ArrayList<>();
        compInputList.add(rectTag);
        String formulaStr = rectTag;

        // - wp: blocks
        String allHolesStr = "";
        String hStr = "blk";
        String[] elpsPos = {"(a-hx)/2", "-w/2"};
        String[] elpsSemiAx = {"hx", "w"};
        addRectToWP(model, cmpt, geom, wpTag, hStr, "corner", elpsPos, elpsSemiAx);
        allHolesStr = allHolesStr + " + " + hStr;
        compInputList.add(hStr);
        
        // for (Integer i = 0; i < ntot; i++) {
        //     // Strings for input in pos, semiaxes, input formula
        //     // String iStr = Integer.toString(i);
        //     String hStr = "h" + i;       // h0, h1, ...
        //     String xStr = hStr + "x";       // h0x, h1x, ...
        //     String yStr = hStr + "y";       // h0y, h1y, ...
        //     String hxStr = hStr + "hx";   // h0hx/2, h1hx/2, ...
        //     String hyStr = hStr + "hy";   // h0hy/2, h1hy/2, ...
        //     String[] elpsPos = {xStr, yStr};
        //     String[] elpsSemiAx = {hxStr, hyStr};
        //     addRectToWP(model, cmpt, geom, wpTag, hStr, "center", elpsPos, elpsSemiAx);

            
        //     // modify compose formula, update list of input selection
        //     allHolesStr = allHolesStr + " + " + hStr;
        //     compInputList.add(hStr);

        //     // mirror holes
        //     if (i>0) {
        //         String hmStr = "hm" + i;       // h0, h1, ...
        //         xStr = "-" + hStr + "x";       // h0x, h1x, ...
        //         yStr = hStr + "y";       // h0y, h1y, ...
        //         hxStr = hStr + "hx";   // h0hx/2, h1hx/2, ...
        //         hyStr = hStr + "hy";   // h0hy/2, h1hy/2, ...
        //         String[] elpsPos1 = {xStr, yStr};
        //         String[] elpsSemiAx1 = {hxStr, hyStr};
        //         addRectToWP(model, cmpt, geom, wpTag, hmStr, "center", elpsPos1, elpsSemiAx1);
                
        //         // modify compose formula, update list of input selection
        //         allHolesStr = allHolesStr + " + " + hmStr;
        //         compInputList.add(hmStr);
        //     }

        // }

        // - wp: compose - blk + tet
        String[] compInputArr = compInputList.toArray(new String[0]);
        formulaStr += allHolesStr; 
        composeInWP(model, cmpt, geom, wpTag, "RectMinHoles", formulaStr, compInputArr);

        // - extrude wp
        String rectBeamHoles = "rectBeamHoles";
        fullBeamTag = rectBeamHoles;
        extrudeWP(model, cmpt, geom, rectBeamHoles, wpTag, "th");
        Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");

        // - compose if tri
        /* geometry - if tri x-sect, compose with tri prism */
        String xsectStr = model.param().get("xsect");
        if (xsectStr.equals("tri")){
            String triBeamHoles = "triBeamHoles";
            composeTriXSect(model, cmpt, geom, rectBeamHoles, triBeamHoles);
            fullBeamTag = triBeamHoles;
            Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");
        }

        // // - add cyl
        // if (Params.doesParamExists(model, "optWvl")) {
        //     String fullBeamCylTag = "fullBeamCyl";
        //     composePMLCyl(model, cmpt, geom, fullBeamTag, fullBeamCylTag);
        //     fullBeamTag = fullBeamCylTag;
        //     Params.setParam(model, "fullBeamTag", fullBeamTag, "Final beam tag");
        // }
        
        // compose sym
        // symmetry checks done in this method
        if (applySym) {
            composeSym(model, cmpt, geom, fullBeamTag);
        }
        
        System.out.println("createBlkTetUC: done, final beam tag = "+fullBeamTag);

        
    }

    

        
}