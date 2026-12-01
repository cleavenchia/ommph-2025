import com.comsol.model.*;


public class Results {
    public static void prepFullGeomDsets(Model model) {
        // check if mec and opt sol exists
        boolean optsolExists = Params.doesParamExists(model, "optsol");
        boolean mecsolExists = Params.doesParamExists(model, "mecsol");

        String dset = "";
        String cpdset = "";
        String solIn = "";

        // rename solution datasets
        String[] dsettags = model.result().dataset().tags();
        for (String dt : dsettags) {
            String solType = model.result().dataset(dt).getType();
            if (solType.equals("Solution") && !dt.contains("_dset")) {
                System.out.println(dt);
                String soln = model.result().dataset(dt).getString("solution");
                model.result().dataset(dt).tag(soln+"_dset");
                System.out.println("prepFullGeomDsets: updated dataset name: " + dt + "-->" + soln+"_dset");
                // System.out.println(Arrays.toString(model.result().dataset().tags()));
            }
        }

        if (mecsolExists) {
            solIn = model.param().get("mecsol");
            // mech sol dset, full geom
            dset = "mdsetFull";
            model.result().dataset().create(dset, "Solution");
            model.result().dataset(dset).label("Mech sol dset, full geom");
            model.result().dataset(dset).set("solution", solIn);
            model.result().dataset(dset).set("comp", "compt1");
            model.result().dataset(dset).set("frametype", "material");
            model.result().dataset(dset).selection().named("sel_NBdom1");
            System.out.println("prepFullGeomDsets: created dataset "+dset);

            // mech sol dset, full geom, cut plane at top
            cpdset = "mdsetcpXY";
            model.result().dataset().create(cpdset, "CutPlane");
            model.result().dataset(cpdset).label("Mech sol dset, full geom, top cut");
            model.result().dataset(cpdset).set("data", dset);
            model.result().dataset(cpdset).set("quickplane", "xy");
            model.result().dataset(cpdset).set("quickz", "th/2");
            System.out.println("prepFullGeomDsets: created dataset "+cpdset);

            cpdset = "mdsetcpYZ";
            model.result().dataset().create(cpdset, "CutPlane");
            model.result().dataset(cpdset).set("data", dset);
            model.result().dataset(cpdset).label("Mech sol dset, full geom, cross-section cut");
            // -  create planes at +/- x0, in between center two holes
            model.result().dataset(cpdset).set("quickx", "-a/2*(1-maxdef)*holeatctr");
            model.result().dataset(cpdset).set("genparaactive", true);
            model.result().dataset(cpdset).set("genparadist", "a*(1-maxdef)");
            System.out.println(cpdset);
            System.out.println("prepFullGeomDsets: created dataset "+cpdset);

            // mirror dset, mech
            // dset = "dset1";
            int mecBCx = Params.getParamEvalInt(model, "mecBCx");
            int mecBCy = Params.getParamEvalInt(model, "mecBCy");
            int mecBCz = Params.getParamEvalInt(model, "mecBCz");

            String mir = "";
            Boolean mirxExists = (Math.abs(mecBCx) == 1);
            Boolean miryExists = (Math.abs(mecBCy) == 1);
            Boolean mirzExists = (Math.abs(mecBCz) == 1);
            System.out.println(mirxExists);
            System.out.println(miryExists);
            System.out.println(mirzExists);
            
            dset = solIn + "_dset";
            // x-sym
            if (mirxExists) {
                mir = "mirx";
                model.result().dataset().create(mir, "Mirror3D");
                model.result().dataset(mir).label("Mirror dataset, X-symmetry");
                model.result().dataset(mir).set("data", dset);
                model.result().dataset(mir).set("quickplane", "yz");
                model.result().dataset(mir).set("quickx", 0);
                if (mecBCx == 1) {
                    model.result().dataset(mir).set("vectortrans", "symmetric");
                } else if (mecBCx == -1) {
                    model.result().dataset(mir).set("vectortrans", "antisymmetric");
                }
                model.result().dataset(mir).selection().geom("geom", 3);
                model.result().dataset(mir).selection().named("sel_NBdom");
                // model.result().param().set("mirdsetname", "'" + mir + "'");
                model.result().param().set("mirdsetname", mir);
                // mirxExists = true;
                System.out.println("prepFullGeomDsets: created dataset "+mir);
            }

            if (miryExists) {
                mir = "miry";
                model.result().dataset().create(mir, "Mirror3D");
                model.result().dataset(mir).label("Mirror dataset, Y-symmetry");
                if (mirxExists) {
                    model.result().dataset(mir).set("data", "mirx");
                } else {
                    model.result().dataset(mir).set("data", dset);
                }
                model.result().dataset(mir).set("quickplane", "xz");
                model.result().dataset(mir).set("quicky", 0);
                if (mecBCy == 1) {
                    model.result().dataset(mir).set("vectortrans", "symmetric");
                } else if (mecBCy == -1) {
                    model.result().dataset(mir).set("vectortrans", "antisymmetric");
                }
                model.result().dataset(mir).selection().geom("geom", 3);
                model.result().dataset(mir).selection().named("sel_NBdom");
                // model.result().param().set("mirdsetname", "'" + mir + "'");
                model.result().param().set("mirdsetname", mir);
                System.out.println("prepFullGeomDsets: created dataset "+mir);
            }

            if (mirzExists) {
                mir = "mirz";
                model.result().dataset().create(mir, "Mirror3D");
                model.result().dataset(mir).label("Mirror dataset, Z-symmetry");
                if (miryExists) {
                    model.result().dataset(mir).set("data", "miry");
                } else if (mirxExists && !miryExists) {
                    model.result().dataset(mir).set("data", "mirx");
                } else {
                    model.result().dataset(mir).set("data", dset);
                }
                model.result().dataset(mir).set("quickplane", "xy");
                model.result().dataset(mir).set("quickz", 0);
                if (mecBCz == 1) {
                    model.result().dataset(mir).set("vectortrans", "symmetric");
                } else if (mecBCz == -1) {
                    model.result().dataset(mir).set("vectortrans", "antisymmetric");
                }
                model.result().dataset(mir).selection().geom("geom", 3);
                model.result().dataset(mir).selection().named("sel_NBdom");
                // model.result().param().set("mirdsetname", "'" + mir + "'");
                model.result().param().set("mirdsetname", mir);
                System.out.println("prepFullGeomDsets: created dataset "+mir);
            }
            

            // add result params for parity operators
            // - convert to 1 if no sym present
            // mech
            model.result().param().set("px", "(mecBCx==0)*1 + (abs(mecBCx)==1)*mecBCx");
            model.result().param().set("py", "(mecBCy==0)*1 + (abs(mecBCy)==1)*mecBCy");
            model.result().param().set("pz", "(mecBCz==0)*1 + (abs(mecBCz)==1)*mecBCz");
            // model.result().param().set("msoltag", "sol1");

            System.out.println("prepFullGeomDsets: created datasets for mec");
        }
        
        if (optsolExists) {
            solIn = model.param().get("optsol");
            // opt sol dset, full geom
            dset = "odsetFull";
            model.result().dataset().create(dset, "Solution");
            model.result().dataset(dset).label("Opt sol dset, full geom");
            model.result().dataset(dset).set("solution", solIn);
            model.result().dataset(dset).set("comp", "compt1");
            model.result().dataset(dset).set("frametype", "material");
            System.out.println("prepFullGeomDsets: created dataset "+dset);

            // opt sol dset, full geom, cut plane at top
            cpdset = "odsetcpXY";
            model.result().dataset().create(cpdset, "CutPlane");
            model.result().dataset(cpdset).label("Opt sol dset, full geom, top cut");
            model.result().dataset(cpdset).set("data", dset);
            model.result().dataset(cpdset).set("quickplane", "xy");
            model.result().dataset(cpdset).set("quickz", "th/2");
            System.out.println("prepFullGeomDsets: created dataset "+cpdset);

            cpdset = "odsetcpYZ";
            model.result().dataset().create(cpdset, "CutPlane");
            model.result().dataset(cpdset).set("data", dset);
            model.result().dataset(cpdset).label("Opt sol dset, full geom, cross-section cut");
            // -  create planes at +/- x0, in between center two holes
            model.result().dataset(cpdset).set("quickx", "-a/2*(1-maxdef)*holeatctr");
            model.result().dataset(cpdset).set("genparaactive", true);
            model.result().dataset(cpdset).set("genparadist", "a*(1-maxdef)");
            System.out.println("prepFullGeomDsets: created dataset "+cpdset);

            // opt
            model.result().param().set("ox", "(optBCx==0)*1 + (abs(optBCx)==1)*optBCx");
            model.result().param().set("oy", "(optBCy==0)*1 + (abs(optBCy)==1)*optBCy");
            model.result().param().set("oz", "(optBCz==0)*1 + (abs(optBCz)==1)*optBCz");
            // model.result().param().set("osoltag", "sol2");

            System.out.println("prepFullGeomDsets: created datasets for opt");
        }

        

        
    }

    

    
}
