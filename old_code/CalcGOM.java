import java.util.*;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class CalcGOM {
    public static void prepJoinDatasets(Model model) {
        // dset1 --> odset, dset2 --> mdset
        // dif1 = selection for MB

        // duplicate dsets, select on moving bnds (MB)
        String odsetMB = "odsetMB";
        String mdsetMB = "mdsetMB";
        model.result().dataset().duplicate(odsetMB, "odset");
        model.result().dataset(odsetMB).label("Optical Solution (Moving Boundaries)");
        model.result().dataset(odsetMB).selection().geom("geom", 2);
        model.result().dataset(odsetMB).selection().named("sel_MB");
        
        model.result().dataset().duplicate(mdsetMB, "mdset");
        model.result().dataset(mdsetMB).label("Mechanical Solution (Moving Boundaries)");
        model.result().dataset(mdsetMB).selection().geom("geom", 2);
        model.result().dataset(mdsetMB).selection().named("sel_MB");
        
        // join datasets - MB
        // TODO: to loop over solnum, solnum2
        String jdsetMB = "jdsetMB";
        model.result().dataset().create(jdsetMB, "Join");
        model.result().dataset(jdsetMB).label("Join dset for MB");
        model.result().dataset(jdsetMB)
            .set("data", odsetMB).set("solutions", "one").set("solnum", 1)
            .set("data2", mdsetMB).set("solutions2", "one").set("solnum2", 1)
            .set("method", "explicit");
        
        // duplicate dsets, select on nanobeam for photoelastic (PE)
        String odsetPE = "odsetPE";
        String mdsetPE = "mdsetPE";
        model.result().dataset().duplicate(odsetPE, "odset");
        model.result().dataset(odsetPE).label("Optical Solution (Photoelastic domain)");
        model.result().dataset(odsetPE).selection().geom("geom", 3);
        model.result().dataset(odsetPE).selection().named("sel_NBdom");
        
        model.result().dataset().duplicate(mdsetPE, "mdset");
        model.result().dataset(mdsetPE).label("Mechanical Solution (Photoelastic domain)");
        model.result().dataset(mdsetPE).selection().geom("geom", 3);
        model.result().dataset(mdsetPE).selection().named("sel_NBdom");
        
        // join datasets - PE
        // TODO: to loop over solnum, solnum2
        String jdsetPE = "jdsetPE";
        model.result().dataset().create(jdsetPE, "Join");
        model.result().dataset(jdsetPE).label("Join dset for PE");
        model.result().dataset(jdsetPE)
            .set("data", odsetPE).set("solutions", "one").set("solnum", 1)
            .set("data2", mdsetPE).set("solutions2", "one").set("solnum2", 1)
            .set("method", "explicit");
        
    }

    public static void evalGOM() {
        // MB integral
        String intMB = "symFac * data1(oPreMB/oNorm) * data2(mNorm) * " + 
                        "intopMB( data1((epsEt - invepsEn)) * data2(uDotn) )";
        System.out.println(intMB);
        System.out.println("");
        // TODO: add to global eval
        // TODO: populate strings in string array, then use another method to add to model

        // PE integral
        // do symbolic times here
        String[][] PSstr = {{"PS0", "PS5", "PS4"},
                            {"PS5", "PS1", "PS3"},
                            {"PS4", "PS3", "PS2"}};
        SymbMat PS0 = new SymbMat(PSstr);
        SymbMat PS = PS0.encap("data2");
        PS.show();

        // E-field
        SymbMat E = new SymbMat(3,1);
        E.withVector("ewfd.Ex", "ewfd.Ey", "ewfd.Ez");

        // E-field, complex conjugate
        SymbMat Ec = E.encap("conj");

        SymbMat PSxE = PS.times(E.encap("data1"),true);
        PSxE.show();
        System.out.println("");

        SymbMat EcxPSxE = Ec.encap("data1").transpose().times(PSxE,true);
        EcxPSxE.show();
        System.out.println("");

        String peint = EcxPSxE.getString();
        System.out.println("peint");
        System.out.println(peint);

        String intPE = "symFac * data1(oPrePE/oNorm) * data2(mNorm) * intopNB( " + 
                        EcxPSxE.getString() + " )";

    }


    public static void calcMEff(Model model) {
        String intTag = "meff";
        String tblTag = intTag + "_tbl";
        String integrand = "solid.rho*(solid.disp)^2";
        int symfac = 4; // to edit based on symmetries

        model.result().numerical().create(intTag, "IntVolume");
        model.result().numerical(intTag).set("data", "mdset");
        model.result().numerical(intTag).selection().named("sel_NBdom");
        model.result().numerical(intTag).setIndex("expr", integrand, 0);
        model.result().table().create(tblTag, "Table");
        model.result().table(tblTag).comments("Volume Integration 1 {int1}");
        model.result().numerical(intTag).set("table", tblTag);
        model.result().numerical(intTag).setResult();
        double[][] res = model.result().numerical(intTag).computeResult()[0];
        // extract result: res[idx][0], idx = solnum-1

        // old code for getting max using numerical().computeResult
        // // get max disp
        // String maxdispStr = "maxDisp";
        // model.result().numerical().create(maxdispStr, "MaxVolume");
        // model.result().numerical(maxdispStr).selection().named("sel_dom");
        // model.result().numerical(maxdispStr)
        //     .set("data", "pdset")
        //     .setIndex("expr", "solid.disp", 0)
        //     .setIndex("looplevelinput", "all", 1)
        //     .setIndex("looplevelinput", "all", 0)
        //     .set("tablecols", "inner"); // needed to cast into matrix form

        // // returns double matrix
        // // index: dispmax[kx_idx][freq_index]
        // double[][] dispmax = model.result().numerical(maxdispStr).computeResult()[0];
        // double dispmax02 = dispmax[0][2];
        // System.out.println(dispmax02);
    }

    public static void calcVo(Model model) {
        String intTag = "Vo";
        String tblTag = intTag + "_tbl";
        int symfac = 4; // to edit based on symmetries
        String epsE2 = "abs(ewfd.normE)^2*ewfd.epsrAv*epsilon0_const";
        String l3 = "(ewfd.lambda0/(2*n))^3";
        String integrand = epsE2+"*"+symfac+"/maxop_opt("+epsE2+")/"+l3;
        

        model.result().numerical().create(intTag, "IntVolume");
        model.result().numerical(intTag).set("data", "odset");
        model.result().numerical(intTag).selection().named("sel_dom");
        model.result().numerical(intTag).setIndex("expr", integrand, 0);
        model.result().table().create(tblTag, "Table");
        model.result().table(tblTag).comments("Volume Integration 1 {int1}");
        model.result().numerical(intTag).set("table", tblTag);
        model.result().numerical(intTag).setResult();
        double[][] res = model.result().numerical(intTag).computeResult()[0];
    }

    // public static void integrateOverNBDom(Model model, String )
    // ((lambdaAll(oModes)./(2*n)).^3)
    // Dn2 = n^2 - 1;
    // Dn2_1 = 1/n^2 - 1;
    // epsE2Str = 'abs(emw.normE)^2*emw.epsrAv*epsilon0_const';
    // LV = symFac*mphint2(model,epsE2Str,'volume','dataset','odset','selection','all','solnum',oModes);
    // LVmax = mphmax(model,epsE2Str,'volume','dataset','odset','selection','all','solnum',oModes);
    // cpl.Veff = (LV./LVmax)./((lambdaAll(oModes)./(2*n)).^3);   %norm to cubic eff wavelength

    public static void main(String[] args) {
        evalGOM();
    }

}
