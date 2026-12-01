import com.comsol.model.*;

public class CalcBands {
    public static void saveFreqs(Model model, String outdir) {
        // exprs = string array:
        // exprs[i][0] = expression, exprs[i][1] = description
        boolean optsolExists = Params.doesParamExists(model, "optsol");
        boolean mecsolExists = Params.doesParamExists(model, "mecsol");
        String dset = "";
        String solIn = "";
        if (mecsolExists) {
            solIn = model.param().get("mecsol");
        } else if (optsolExists) {
            solIn = model.param().get("optsol");
        }
        System.out.println("solIn = " + solIn);
        dset = solIn + "_dset";

        String gev = "bands";
        String tbl = "tbl" + gev;

        System.out.println("adding eval "+gev);

        model.result().numerical().create(gev, "EvalGlobal");
        model.result().numerical(gev).set("data", dset);
        model.result().numerical(gev).label("Global - " + gev);
        model.result().numerical(gev).setIndex("looplevelinput", "all", 1);
        model.result().numerical(gev).setIndex("looplevelinput", "all", 0);
        model.result().numerical(gev).set("tablecols", "inner");
        model.result().table().create(tbl, "Table");
        model.result().table(tbl).comments("Global Evaluation "+gev);
        model.result().numerical(gev).set("table", tbl);
        model.result().numerical(gev)
            .setIndex("expr", "real(freq)", 0)
            .setIndex("descr", "frequency", 0);
        // for (int i=0; i<exprs.length; i++) {
            
        //     System.out.println("EvalGlobal: added expr " + exprs[i][0]);
        // }
        model.result().numerical(gev).setResult();
        if (!outdir.isEmpty()) {
            Utils.createDir(outdir);
            model.result().table(tbl).save(outdir+"_"+gev+".csv");
            System.out.println("freqs exported to "+outdir);
        }
    }
}
