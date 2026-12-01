import java.util.*;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class Calc1 {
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

    public static void createEvalGlobal(Model model, String gev, String dset, String[][] exprs) {
        // exprs = string array:
        // exprs[i][0] = name, exprs[i][1] = expression, exprs[i][2] = description
        // set: .set(exprs[i][0], exprs[i][1], exprs[i][2])

        String tbl = "tbl" + gev;

        System.out.println("adding eval "+gev);

        model.result().numerical().create(gev, "EvalGlobal");
        model.result().numerical(gev).set("data", dset);
        model.result().table().create(tbl, "Table");
        model.result().table(tbl).comments("Global Evaluation "+gev);
        model.result().numerical(gev).set("table", tbl);
        for (int i=0; i<exprs.length; i++) {
            model.result().numerical(gev)
            .setIndex("expr", exprs[i][1], i)
            .setIndex("descr", exprs[i][2], i);
            System.out.println("EvalGlobal: added expr " + exprs[i][1]);
        }
        // model.result().numerical(gev).setResult();
    }

    public static void addVars(Model model, String vars, String[][] exprs) {
        String cmpt = model.param().get("comptName");
        String[] varTags = model.component(cmpt).variable().tags();
        String[] solTags = model.sol().tags();
        boolean varsExists = Arrays.asList(varTags).contains(vars);
        if (!varsExists) {
            model.component(cmpt).variable().create(vars);
        }

        for (int i=0; i<exprs.length; i++) {
            model.component(cmpt).variable(vars).set(exprs[i][0], exprs[i][1], exprs[i][2]);
            System.out.println("var: added " + exprs[i][0] + " with expr " + exprs[i][1]);
        }

        // if solver present, update solution to include variables
        boolean osolvExists = Arrays.asList(solTags).contains("osolv");
        if (osolvExists) {
            model.sol("osolv").updateSolution();
            System.out.println("osolv updated");
        }

        boolean msolvExists = Arrays.asList(solTags).contains("msolv");
        if (msolvExists) {
            model.sol("msolv").updateSolution();
            System.out.println("msolv updated");
        }

    }

    public static void calcOpt(Model model) {
        String cmpt = model.param().get("comptName");
        String vars = "vars";
        String[] solTags = model.sol().tags();
        String[] varTags = model.component(cmpt).variable().tags();

        String[][] exprs = {{"epsE2", "epsilon0_const*material.def.epsilonr_iso*abs(ewfd.normE)^2", "eps*|E|^2"},
                            {"Vl", "(ewfd.lambda0/n)^3", "standard mode volume"},
                            {"Vo", "symFac*intopAll(epsE2)/maxopAll(epsE2)/Vl", "mode volume, normalized"}};

        addVars(model, vars, exprs);
        // model.component(cmpt).variable(vars)
            // .set("epsE2", "epsilon0_const*material.def.epsilonr_iso*abs(ewfd.normE)^2", "eps*|E|^2")
            // .set("Vl", "(ewfd.lambda0/n)^3")
            // .set("Vnorm", "symFac*intopAll(epsE2)/maxopAll(epsE2)/Vl", "mode volume, normalized");
        
    }
    
    public static void calcMec(Model model) {
        String cmpt = model.param().get("comptName");
        String vars = "vars";
        String[] solTags = model.sol().tags();
        String[] varTags = model.component(cmpt).variable().tags();

        String[][] exprs = {{"uMaxAbs", "maxopNB(abs(solid.disp))", "Max displacement max(abs(u))"},
                            {"uSq", "solid.disp^2", "Squared displacement u^2"},
                            {"meff", "symFac*rho_d*intopNB(uSq)/maxopNB(uSq)", "Effective mass"},
                            {"xzpf", "sqrt(hbar_const/(2*meff*solid.omega))", "Zero-point mechanical displacement"}};

        addVars(model, vars, exprs);
        
        
        // model.component(cmpt).variable(vars)
        // .set("uMaxAbs", "maxopNB(abs(solid.disp))", "Max displacement max(abs(u))")
        // .set("uSq", "solid.disp^2", "Squared displacement u^2")
        // .set("meff", "symFac*rho_d*intopNB(uSq)/maxopNB(uSq)", "Effective mass")
        // .set("xzpf", "sqrt(hbar_const/(2*meff*solid.omega))", "Zero-point mechanical displacement");
        
    }

    public static String[][] genGOMvars() {
        // E-field
        SymbMat E = new SymbMat(3,1);
        E.withVector("ewfd.Ex", "ewfd.Ey", "ewfd.Ez");
        
        // E-field, complex conjugate
        SymbMat Ec = E.encap("conj");
        
        // Electric D-field
        SymbMat D = new SymbMat(3,1);
        D.withVector("ewfd.Dx", "ewfd.Dy", "ewfd.Dz");
        
        // normal vector
        SymbMat nvec = new SymbMat(3,1);
        nvec.withVector("nx", "ny", "nz");
        
        // displacement vector
        SymbMat u = new SymbMat(3,1);
        u.withVector("u", "v", "w");

        // MB: u dot n term
        SymbMat uDotnM = u.vecDot(nvec);

        // MB: \Delta\eps * E_//^2
        SymbExp epsEt = new SymbExp("Delta_n2 * epsilon0_const " + 
                                    "* ( abs(ewfd.normE)^2 " + 
                                        "- abs(nx*ewfd.Ex+ny*ewfd.Ey+nz*ewfd.Ez)^2 )");

        // MB: (\Delta\eps)^-1 * D_perp^2
        SymbExp invepsDn = new SymbExp("Delta_n2_1 / epsilon0_const " + 
                                        "* ( abs(nx*ewfd.Dx+ny*ewfd.Dy+nz*ewfd.Dz)^2 )");

        // PE: strain tensor, Voigt notation
        String[][] eij = new String[6][1];
        eij[0][0] = "solid.eXX";
        eij[1][0] = "solid.eYY";
        eij[2][0] = "solid.eZZ";
        eij[3][0] = "2*solid.eYZ";
        eij[4][0] = "2*solid.eXZ";
        eij[5][0] = "2*solid.eXY";
        SymbMat SVo = new SymbMat(eij);

        // PE: PE matrix
        // TODO: to call from material
        String[][] Pstr = { {"P11", "P12", "P13", "0", "0", "0"}, 
                            {"P12", "P11", "P13", "0", "0", "0"}, 
                            {"P13", "P13", "P33", "0", "0", "0"}, 
                            {"0", "0", "0", "P44", "0", "0"}, 
                            {"0", "0", "0", "0", "P44", "0"}, 
                            {"0", "0", "0", "0", "0", "P66"}};
        SymbMat PVo = new SymbMat(Pstr);

        SymbMat PSVo = PVo.times(SVo,true);
        // PSVo.show();
        // System.out.println("");

        String[][] PSdat = PSVo.getData();

        


        // expression array
        String[][] vars =  {{"mNorm", "xzpf/uMaxAbs", "Mech normalization: xzpf/max(abs(u))"},
                            {"oNorm", "intopAll(epsE2)", "Opt normalization: int(epsE2)"},
                            {"oPreMB", "-0.5*ewfd.omega", "Opt prefactor for MB: -0.5*omega_o"},
                            {"uDotn", uDotnM.getString(), "Mech term for MB: u dot n"},
                            {"epsEt", epsEt.getString(), "Opt term for MB: D_n2 * eps0 * E_//^2"},
                            {"invepsDn", invepsDn.getString(), "Opt term for MB: D_invn2 / eps0 * D_perp^2"},
                            {"oPrePE", "0.5*ewfd.omega*epsilon0_const*n^4", "Prefactor for PE: 0.5*omega_o*eps_0*n^4"},
                            {"PS0", PSdat[0][0], "1st Voigt (xx-) component of PE-strain tensor product"},
                            {"PS1", PSdat[1][0], "2nd Voigt (yy-) component of PE-strain tensor product"},
                            {"PS2", PSdat[2][0], "3rd Voigt (zz-) component of PE-strain tensor product"},
                            {"PS3", PSdat[3][0], "4th Voigt (yz-) component of PE-strain tensor product"},
                            {"PS4", PSdat[4][0], "5th Voigt (xz-) component of PE-strain tensor product"},
                            {"PS5", PSdat[5][0], "6th Voigt (xy-) component of PE-strain tensor product"}};
        
        return vars;
    }

    public static String[][] genGOMexprs() {
        // constants
        SymbExp symFac = new SymbExp("symFac");

        // normalization factors
        SymbExp mNorm = new SymbExp("mNorm");
        SymbExp oNorm = new SymbExp("oNorm");

        // MB terms
        SymbExp oPreMB = new SymbExp("oPreMB");
        SymbExp uDotnN = new SymbExp("uDotn");
        SymbExp epsEtN = new SymbExp("epsEt");
        SymbExp invepsDnN = new SymbExp("invepsDn");

        // MB integral assembly for use in global evaluation node
        SymbExp mTermMB = mNorm.brac("data2");
        SymbExp oTermMB = oPreMB.div(oNorm).brac("data1");
        SymbExp omTermMB = epsEtN.minus(invepsDnN).brac("data1").times(uDotnN.brac("data2")).brac("intopMB");
        
        mTermMB.show();
        oTermMB.show();
        omTermMB.show();

        String integrandMB = symFac.times(mTermMB).times(oTermMB).times(omTermMB).getString();
        // return integrandMB;

        // PE terms
        SymbExp oPrePE = new SymbExp("oPrePE");

        // E-field
        SymbMat E = new SymbMat(3,1);
        E.withVector("ewfd.Ex", "ewfd.Ey", "ewfd.Ez");
        
        // E-field, complex conjugate
        SymbMat Ec = E.encap("conj");

        // convert PS tensor product to cartesian form
        // do symbolic times here
        String[][] PSstr = {{"PS0", "PS5", "PS4"},
                            {"PS5", "PS1", "PS3"},
                            {"PS4", "PS3", "PS2"}};
        SymbMat PS0 = new SymbMat(PSstr);
        SymbMat PS = PS0.encap("data2");
        PS.show();
        System.out.println("");

        SymbMat PSE = PS.times(E.encap("data1"),true);
        PSE.show();
        System.out.println("");

        SymbMat EcPSE = Ec.encap("data1").transpose().times(PSE,true);
        EcPSE.show();
        System.out.println("");

        SymbExp EcPSEStr = new SymbExp(EcPSE.getString());
        SymbExp intEcPSE = EcPSEStr.brac("intopNB");

        SymbExp oTermPE = oPrePE.div(oNorm).brac("data1");
        SymbExp mTermPE = mNorm.brac("data2");

        oTermPE.show();
        mTermPE.show();

        String integrandPE = symFac.times(oTermPE).times(mTermPE).times(intEcPSE).getString();

        String[][] exprs = {{"gMB", integrandMB, "optomechanical coupling rate integrand, moving boundaries contribution"},
                            {"gPE", integrandPE, "optomechanical coupling rate integrand, photoelastic contribution"}};
        return exprs;

    }

    // public static String genGPEintegrand() {
    //     // constants
    //     SymbExp symFac = new SymbExp("symFac");

    //     // normalization factors
    //     SymbExp mNorm = new SymbExp("mNorm");
    //     SymbExp oNorm = new SymbExp("oNorm");

    //     SymbExp oPrePE = new SymbExp("oPrePE");

    //     // E-field
    //     SymbMat E = new SymbMat(3,1);
    //     E.withVector("ewfd.Ex", "ewfd.Ey", "ewfd.Ez");
        
    //     // E-field, complex conjugate
    //     SymbMat Ec = E.encap("conj");

    //     // convert PS tensor product to cartesian form
    //     // do symbolic times here
    //     String[][] PSstr = {{"PS0", "PS5", "PS4"},
    //                         {"PS5", "PS1", "PS3"},
    //                         {"PS4", "PS3", "PS2"}};
    //     SymbMat PS0 = new SymbMat(PSstr);
    //     SymbMat PS = PS0.encap("data2");
    //     PS.show();

    //     SymbMat PSE = PS.times(E.encap("data1"),true);
    //     PSE.show();
    //     System.out.println("");

    //     SymbMat EcPSE = Ec.encap("data1").transpose().times(PSE,true);
    //     EcPSE.show();
    //     System.out.println("");

    //     SymbExp EcPSEStr = new SymbExp(EcPSE.getString());
    //     SymbExp intEcPSE = EcPSEStr.brac("intopNB");


    //     // String peint = EcxPSxE.getString();
    //     // System.out.println("peint");
    //     // System.out.println(peint);

    //     SymbExp oTermPE = oPrePE.div(oNorm).brac("data1");
    //     SymbExp mTermPE = mNorm.brac("data2");

    //     String integrandPE = symFac.times(oTermPE).times(mTermPE).times(intEcPSE).getString();
    //     // String integrandPE = "symFac * data1(oPrePE/oNorm) * data2(mNorm) * intopNB( " + 
    //     //                 EcxPSxE.getString() + " )";
    //     return integrandPE;
    // }

    // TODO - do gMB and gPE as part of eval group, then add both
    // model.result().evaluationGroup().create("eg2", "EvaluationGroup");
    // model.result().evaluationGroup("eg2").set("data", "jdsetPE");
    // model.result().evaluationGroup("eg2").set("type", "general");
    // model.result().evaluationGroup("eg2").set("keepchildnodes", true);
    // model.result().evaluationGroup("eg2").create("gev1", "EvalGlobal");
    // model.result().evaluationGroup("eg2").feature("gev1").setIndex("expr", "data1(Vnorm)", 0);
    // model.result().evaluationGroup("eg2").create("gev2", "EvalGlobal");
    // model.result().evaluationGroup("eg2").feature("gev2").setIndex("expr", "data2(meff)", 0);
    // model.result().evaluationGroup("eg2").set("generalexpr", "gev1 * gev2");
    // model.result().evaluationGroup("eg2").run();
    // model.result().evaluationGroup("eg2").getReal()[0][0]
    // // eval as 1.0433834021074767E-16
    // model.result().evaluationGroup("eg2").getReal()
    // eval as {{1.0433834021074767E-16, 0.46984536571441915, 2.2206953143423463E-16}}
    // i.e. eg2, gev1, gev2

    public static void calcGOM(Model model) {
        // add variables
        String[][] omVars = genGOMvars();
        addVars(model, "vars", omVars);

        // // add global eval with integrands
        String[][] omExprs = genGOMexprs();
        String[][] gMBexpr = {omExprs[0]};
        String[][] gPEexpr = {omExprs[1]};
        createEvalGlobal(model, "gMB", "jdsetMB", gMBexpr);
        createEvalGlobal(model, "gPE", "jdsetPE", gPEexpr);


        // TODO: DOES NOT EVALUATE
        // seems like cannot do e.g. intopNB(data1(...), data2(...))
        // must define separate surface integral node
        // model.result().numerical().create("int1", "IntSurface");
        // model.result().numerical("int1").set("data", "jdsetMB");
        // model.result().numerical("int1").set("table", "tbl2");
        // model.result().numerical("int1").setIndex("expr", "data1(epsEt - invepsDn)  * data2( uDotn *  1)", 0);
        // model.result().numerical("int1").set("method", "integration");
        // model.result().numerical("int1").set("intorderactive", true);
        // model.result().numerical("int1").computeResult()[0][0][0]
        


        
    }

    public static void main(String[] args) {
        String[][] gomVars = genGOMvars();
        for (int i=0; i<gomVars.length; i++) {
            System.out.println(gomVars[i][0] + " " + gomVars[i][1] + " " + gomVars[i][2]);
        }

        String[][] omExprs = genGOMexprs();
        String[][] gMBexpr = {omExprs[0]};
        String[][] gPEexpr = {omExprs[1]};
        System.out.println(gMBexpr[0][1]);
        System.out.println(gPEexpr[0][1]);

        // String gmbInt = genGMBintegrand();
        // System.out.println(gmbInt);

        // String gpeInt = genGPEintegrand();
        // System.out.println(gpeInt);
    }
}

