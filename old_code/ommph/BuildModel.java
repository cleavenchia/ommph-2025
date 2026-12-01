package ommph;

import com.comsol.model.*;
import com.comsol.model.util.*;
import java.util.*;

public class BuildModel {
    /* variables */
    public Model model;
    public String modelName = "model";
    public String comptName = "compt";
    public String geomName = "geom";
    public Integer N_DIM = 3;

    /* constructor */
    public BuildModel() {

        model = ModelUtil.create(modelName);
        model.component().create(comptName, true);
        model.component(comptName).label(comptName);
        
        /* geometry */
        model.component(comptName).geom().create(geomName, N_DIM);


    }

    /* TO ADD METHOD FOR PARAMETERS */

    public void createUnitCellGeometry() {
        
        /* geometry - workplane */
        String ucwpName = "ucwp";
        model.component(comptName).geom(geomName).create(ucwpName, "WorkPlane");
        model.component(comptName).geom(geomName).feature(ucwpName).set("quickz", "-th/2");

        /* geometry - workplane - rect */
        model.component(comptName).geom(geomName).feature(ucwpName).geom()
            .create("rect", "Rectangle");
        model.component(comptName).geom(geomName).feature(ucwpName).geom().feature("rect")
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
            String holeStr = "h" + iStr;
            
            model.component(comptName).geom(geomName).feature(ucwpName).geom()
                .create(holeStr, "Ellipse");
            model.component(comptName).geom(geomName).feature(ucwpName).geom().feature(holeStr)
                .set("pos", new String[]{iStr + "*a", "0"})
                .set("semiaxes", new String[]{"hx/2", "hy/2"});

            // modify compose formula, update list of input selection
            allHolesStr = allHolesStr + " - " + holeStr;
            compInputList.add(holeStr);
        }

        /* geometry - workplane - compose (rect - holes) */
        model.component(comptName).geom(geomName).feature(ucwpName).geom()
            .create("ucwpComp", "Compose");
        model.component(comptName).geom(geomName).feature(ucwpName).geom().feature("ucwpComp")
            .set("formula", "rect" + allHolesStr);
        
        // convert list to array for input selection
        String[] compInputArr = compInputList.toArray(new String[0]);
        model.component(comptName).geom(geomName).feature(ucwpName).geom().feature("ucwpComp")
            .selection("input").set(compInputArr);

        /* geometry - workplane - extrude (rect - holes) */
        model.component(comptName).geom(geomName).create("ucwpExt", "Extrude");
        model.component(comptName).geom(geomName).feature("ucwpExt")
            .set("distance", "th");
        model.component(comptName).geom(geomName).feature("ucwpExt")
            .selection("input").set(ucwpName);
        model.component(comptName).geom(geomName).run("ucwpExt");

        /* geometry - symmetry block */
        // to implement if condition
        // using getter/setter methods in constructor?
        // cf https://digma.ai/clean-code-java/#Restrict-the-number-of-method-parameters, point 7
        String symzwpName = "symzwp";
        model.component(comptName).geom(geomName).create(symzwpName, "WorkPlane");
        model.component(comptName).geom(geomName).feature(symzwpName).set("quickz", "-th/2");
        model.component(comptName).geom(geomName).feature(symzwpName).geom().create("symzrect", "Rectangle");
        model.component(comptName).geom(geomName).feature(symzwpName).geom().feature("symzrect")
            .set("pos", new String[]{"0", "0"})
            .set("size", new String[]{"a", "w/2"});
        model.component(comptName).geom(geomName).create("symzwpExt", "Extrude");
        model.component(comptName).geom(geomName).feature("symzwpExt")
            .set("distance", "th/2");
        model.component(comptName).geom(geomName).feature("symzwpExt")
            .selection("input").set(symzwpName);
        model.component(comptName).geom(geomName).create("symzComp", "Compose");
        model.component(comptName).geom(geomName).feature("symzComp")
            .set("formula", "ucwpExt - symzwpExt");
        
        /* geometry - run final */
        model.component(comptName).geom(geomName).run("fin");
        

        
    }

    public void createUnitCellSelections() {
        /* create selections */

        /* z-symmetry plane */
        String sel_zsymName = "sel_zsym";
        model.component(comptName).selection().create(sel_zsymName, "Box");
        model.component(comptName).selection(sel_zsymName).label("Z-symmetry plane");
        model.component(comptName).selection(sel_zsymName)
            .set("entitydim", 2)
            .set("xmin", "-stol").set("xmax", "a+stol")
            .set("ymin", "-stol").set("ymax", "w/2+stol")
            .set("zmin", "-stol").set("zmax", "stol")
            .set("condition", "allvertices");
        
        /* x-symmetry plane */
        String sel_xsymName = "sel_xsym";
        model.component(comptName).selection().create(sel_xsymName, "Box");
        model.component(comptName).selection(sel_xsymName).label("X-symmetry plane");
        model.component(comptName).selection(sel_xsymName)
            .set("entitydim", 2)
            .set("xmin", "-stol").set("xmax", "stol")
            .set("ymin", "-stol").set("ymax", "w/2+stol")
            .set("zmin", "-stol").set("zmax", "th/2+stol")
            .set("condition", "allvertices");

        /* x-end plane */
        String sel_xendName = "sel_xend";
        model.component(comptName).selection().create(sel_xendName, "Box");
        model.component(comptName).selection(sel_xendName).label("X-end plane");
        model.component(comptName).selection(sel_xendName)
            .set("entitydim", 2)
            .set("xmin", "a-stol").set("xmax", "a+stol")
            .set("ymin", "-stol").set("ymax", "w/2+stol")
            .set("zmin", "-stol").set("zmax", "th/2+stol")
            .set("condition", "allvertices");

        /* y-symmetry plane */
        String sel_ysymName = "sel_ysym";
        model.component(comptName).selection().create(sel_ysymName, "Box");
        model.component(comptName).selection(sel_ysymName).label("Y-symmetry plane");
        model.component(comptName).selection(sel_ysymName)
            .set("entitydim", 2)
            .set("xmin", "-stol").set("xmax", "a+stol")
            .set("ymin", "-stol").set("ymax", "stol")
            .set("zmin", "-stol").set("zmax", "th/2+stol")
            .set("condition", "allvertices");
    }


}