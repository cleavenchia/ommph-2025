import java.util.*;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class Study {
    // 20250529 new ver of param sweep
    public static void paramSweep(Model model, String physics, String solverType, boolean toRun) {
        System.out.println("paramsweep init");
        // generate param lists
        String aStr = model.param().get("a");
        String n_kptsStr = model.param().get("n_kpts");
        Double a = Double.parseDouble(aStr);
        Integer n_kpts = Integer.parseInt(n_kptsStr);
        String plistarrStr = genPlistarr(a, n_kpts);
        String[] paramStrArr = genParamStrArr(a, n_kpts);

        // create parametric sweep step
        String stdName = "";
        if (physics.equals("smech")) {
            stdName = "mec";
        } else if (physics.equals("ewfd") || physics.equals("emw")) {
            stdName = "opt";
        }
        String solName = stdName + "_sol";

        String std_param = "std_param"; 
        boolean stdExists = Utils.chkItemInStrArr(model.study().tags(), stdName);
        if (!stdExists) {
            model.study().create(stdName);
        }
        model.study(stdName).create(std_param, "Parametric");
        model.study(stdName).feature(std_param)
            .set("pname", "kx")
            .set("plistarr", plistarrStr)
            .set("punit", "");

        // create eigfreq study here
        // as per non-param sweep case
        
        eigStudy(model, physics, solverType, false);

        model.sol().create("psolv");
        model.sol("psolv").study(stdName);

        model.batch().create("pbatch", "Parametric");
        model.batch("pbatch").create("pbatch_solseq", "Solutionseq");
        model.batch("pbatch").study(stdName);
        model.batch("pbatch").attach(stdName);
        model.batch("pbatch")
            .set("pname", "kx")
            .set("plistarr", plistarrStr)
            .set("punit", "")
            .set("err", true)
            .set("control", std_param);
        model.batch("pbatch").feature("pbatch_solseq")
            .set("psol", "psolv")
            .set("param", paramStrArr)
            .set("seq", solName);
        System.out.println("batch created");

        if (toRun) {
            ModelUtil.showProgress(null);
            // model.sol("solv").runAll();
            // System.out.println("solver run");
            // model.batch("pbatch").run();
            model.batch("pbatch").run("compute");
            ModelUtil.showProgress(false);
            System.out.println("pbatch run");
        }
        

        // add names to params
        Params.setParam(model, stdName + "sol", "psolv", "solver name for " + physics);
        // model.result().param().set(stdName + "sol", "psolv", "solver name for " + physics);
    }

    public static void eigStudy(Model model, String physics, String solverType, boolean toRun) {
        String stdName = "";
        String neigs = "";
        String shift = "";
        String[] physTags = model.component("compt").physics().tags();
        boolean physIsMec = physics.equals("smech");
        boolean physIsOpt = physics.equals("ewfd") || physics.equals("emw");
        boolean solvIsDirect = solverType.equals("direct") || solverType.isBlank();
        boolean solvIsIterative = solverType.equals("iterative");

        if (physics.equals("smech")) {
            stdName = "mec";
            neigs = "neigs";
            shift = "mechFreq";
        } else if (physics.equals("ewfd") || physics.equals("emw")) {
            stdName = "opt";
            neigs = "neigsE";
            shift = "c_const/optWvl[m]";
        }
        String eigName = stdName + "_eig";
        String solName = stdName + "_sol";

        String stName = solName + "_st";
        String vName = solName + "_v";
        String eName = solName + "_e";

        // model.study().create(stdName);
        boolean stdExists = Utils.chkItemInStrArr(model.study().tags(), stdName);
        if (!stdExists) {
            model.study().create(stdName);
        }
        model.study(stdName).label("Eigenmode Study: " + stdName);
        model.study(stdName).create(eigName,"Eigenfrequency");
        model.study(stdName).feature(eigName)
            .set("eigsolver", "arpack")
            .set("eigmethod", "manual")    
            .set("neigsactive",true)
            .set("neigs",neigs)
            .set("shiftactive",true)
            .set("shift",shift)
            .set("eigwhich", "lm")
            .set("eigunit", "Hz");
        model.study(stdName).feature(eigName).setSolveFor("/physics/"+physics, true);
        // disable other physics
        for (String phTag : physTags) {
            if (!phTag.equals(physics)) {
                model.study(stdName).feature(eigName).setSolveFor("/physics/"+phTag, false);
            }
        }

        System.out.println("Study " + stdName + ": added " + eigName + " for " + physics);
        

        model.sol().create(solName);
        model.sol(solName).study(stdName);
        model.sol(solName).attach(stdName);
        model.sol(solName).label("Eigenmode Solver: " + stdName);
        model.sol(solName).create(stName, "StudyStep");
        model.sol(solName).feature(stName)
            .set("study",stdName)
            .set("studystep",eigName);
        model.sol(solName).create(vName, "Variables");
        model.sol(solName).feature(vName).set("control",eigName);
        model.sol(solName).create(eName, "Eigenvalue");
        model.sol(solName).feature(eName)
            .set("control",eigName)
            .set("eigref",shift);
        if (physIsMec) {
            model.sol(solName).feature(eName).feature("dDef").set("linsolver", "mumps");
            model.sol(solName).feature(eName).feature("aDef").set("complexfun", "off");
            model.sol(solName).feature(eName).feature("aDef").set("cachepattern", true);
        } else if (physIsOpt && solvIsDirect) {
            model.sol(solName).feature(eName).feature("aDef").set("complexfun", true);
            model.sol(solName).feature(eName).feature("aDef").set("cachepattern", false);
            model.sol(solName).feature(eName).feature("dDef").active(true);
            model.sol(solName).feature(eName).feature("dDef").set("linsolver", "pardiso");
        } else if (physIsOpt && solvIsIterative) {
            model.sol(solName).feature(eName).feature("aDef").set("complexfun", true);
            model.sol(solName).feature(eName).create("d1", "Direct");
            model.sol(solName).feature(eName).feature("d1").set("linsolver", "mumps");
            model.sol(solName).feature(eName).feature("d1").label("Suggested Direct Solver (ewfd)");
            model.sol(solName).feature(eName).create("i1", "Iterative");
            model.sol(solName).feature(eName).feature("i1").set("linsolver", "bicgstab");
            model.sol(solName).feature(eName).feature("i1").set("prefuntype", "left");
            model.sol(solName).feature(eName).feature("i1").label("Suggested Iterative Solver (ewfd)");
            model.sol(solName).feature(eName).feature("i1").create("mg1", "Multigrid");
            model.sol(solName).feature(eName).feature("i1").feature("mg1").feature("pr").create("sv1", "SORVector");
            model.sol(solName).feature(eName).feature("i1").feature("mg1").feature("pr").feature("sv1")
            .set("prefun", "sorvec");
            model.sol(solName).feature(eName).feature("i1").feature("mg1").feature("pr").feature("sv1").set("iter", 2);
            model.sol(solName).feature(eName).feature("i1").feature("mg1").feature("pr").feature("sv1").set("relax", 1);
            model.sol(solName).feature(eName).feature("i1").feature("mg1").feature("pr").feature("sv1")
            .set("sorvecdof", new String[]{"compt_E"});
            model.sol(solName).feature(eName).feature("i1").feature("mg1").feature("po").create("sv1", "SORVector");
            model.sol(solName).feature(eName).feature("i1").feature("mg1").feature("po").feature("sv1")
            .set("prefun", "soruvec");
            model.sol(solName).feature(eName).feature("i1").feature("mg1").feature("po").feature("sv1").set("iter", 2);
            model.sol(solName).feature(eName).feature("i1").feature("mg1").feature("po").feature("sv1").set("relax", 1);
            model.sol(solName).feature(eName).feature("i1").feature("mg1").feature("po").feature("sv1")
            .set("sorvecdof", new String[]{"compt_E"});
            model.sol(solName).feature(eName).feature("i1").active(true);
            model.sol(solName).feature(eName).feature("i1").feature("mg1").set("geomuse", new String[]{"geom"});
        }

        System.out.println("Solver: added " + solName + " for study step " + eigName);

        
        if (toRun) {
            ModelUtil.showProgress(null);
            model.sol(solName).runAll();
            ModelUtil.showProgress(false);
            System.out.println("Solver: run " + solName);
        }

        // add names to params
        Params.setParam(model, stdName + "sol", solName, "solver name for " + physics);
        // model.result().param().set(stdName + "sol", solName, "solver name for " + physics);
    }

    public static void eigStudyOM(Model model, String oSolvType, boolean toRun) {
        String stdName = "om";
        // String neigs = "";
        // String shift = "";
        // boolean physIsMec = physics.equals("smech");
        // boolean physIsOpt = physics.equals("ewfd") || physics.equals("emw");
        boolean solvIsDirect = oSolvType.equals("direct") || oSolvType.isBlank();
        boolean solvIsIterative = oSolvType.equals("iterative");


        boolean stdExists = Utils.chkItemInStrArr(model.study().tags(), stdName);
        if (!stdExists) {
            model.study().create(stdName);
        }

        // solver sol1 solves for opt modes, which are stored in StoreSolution node --> sol2
        // then solver solves for mech modes --> sol1
        // sol2 renamed --> mec_sol
        // sol1 renamed --> opt_sol
        String solName = "sol1";

        String oshift = "c_const/optWvl[m]";
        String oeigName = stdName + "_oeig";
        String osolName = stdName + "_osol";
        String ostName = osolName + "_st";
        String ovName = osolName + "_v";
        String oeName = osolName + "_e";

        String mshift = "mechFreq";
        String meigName = stdName + "_meig";
        String msolName = stdName + "_msol";
        String mstName = msolName + "_st";
        String mvName = msolName + "_v";
        String meName = msolName + "_e";

        model.study(stdName).label("Eigenmode Study: " + stdName);
        
        // eig - opt
        model.study(stdName).create(oeigName,"Eigenfrequency");
        model.study(stdName).feature(oeigName).label("Eigenfrequency (opt)");
        model.study(stdName).feature(oeigName)
            .set("eigsolver", "arpack")
            .set("eigmethod", "manual")    
            .set("neigsactive",true)
            .set("neigs", "neigsE")
            .set("shiftactive",true)
            .set("shift", oshift)
            .set("eigwhich", "lm")
            .set("eigunit", "Hz");
        model.study(stdName).feature(oeigName).setSolveFor("/physics/ewfd", true);
        model.study(stdName).feature(oeigName).setSolveFor("/physics/smech", false);
        System.out.println("Study " + stdName + ": added " + oeigName + " for ewfd");

        // eig2 - mec
        model.study(stdName).create(meigName,"Eigenfrequency");
        model.study(stdName).feature(meigName).label("Eigenfrequency (mech)");
        model.study(stdName).feature(meigName)
            .set("eigsolver", "arpack")
            .set("eigmethod", "manual")    
            .set("neigsactive",true)
            .set("neigs", "neigs")
            .set("shiftactive",true)
            .set("shift", mshift)
            .set("eigwhich", "lm")
            .set("eigunit", "Hz");
        model.study(stdName).feature(meigName).setSolveFor("/physics/ewfd", false);
        model.study(stdName).feature(meigName).setSolveFor("/physics/smech", true);
        System.out.println("Study " + stdName + ": added " + meigName + " for smech");
        System.out.println(Arrays.toString(model.sol().tags()));
        System.out.println(Arrays.toString(model.result().dataset().tags()));

        // solver - opt 
        // dataset created when solver created
        // sol1 --> 
        // dset1 --> 
        model.sol().create(solName);
        model.sol(solName).study(stdName);
        model.sol(solName).attach(stdName);
        model.sol(solName).label("Eigenmode Solver: " + stdName);
        model.sol(solName).create(ostName, "StudyStep");
        model.sol(solName).feature(ostName)
            .set("study",stdName)
            .set("studystep",oeigName);
        model.sol(solName).create(ovName, "Variables");
        model.sol(solName).feature(ovName).set("control",oeigName);
        model.sol(solName).create(oeName, "Eigenvalue");
        model.sol(solName).feature(oeName)
            .set("control",oeigName)
            .set("eigref",oshift);
        if (solvIsDirect) {
            model.sol(solName).feature(oeName).feature("aDef").set("complexfun", true);
            model.sol(solName).feature(oeName).feature("aDef").set("cachepattern", false);
            model.sol(solName).feature(oeName).feature("dDef").active(true);
            model.sol(solName).feature(oeName).feature("dDef").set("linsolver", "pardiso");
        } else if (solvIsIterative) {
            model.sol(solName).feature(oeName).feature("aDef").set("complexfun", true);
            model.sol(solName).feature(oeName).create("d1", "Direct");
            model.sol(solName).feature(oeName).feature("d1").set("linsolver", "mumps");
            model.sol(solName).feature(oeName).feature("d1").label("Suggested Direct Solver (ewfd)");
            model.sol(solName).feature(oeName).create("i1", "Iterative");
            model.sol(solName).feature(oeName).feature("i1").set("linsolver", "bicgstab");
            model.sol(solName).feature(oeName).feature("i1").set("prefuntype", "left");
            model.sol(solName).feature(oeName).feature("i1").label("Suggested Iterative Solver (ewfd)");
            model.sol(solName).feature(oeName).feature("i1").create("mg1", "Multigrid");
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").feature("pr").create("sv1", "SORVector");
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").feature("pr").feature("sv1")
            .set("prefun", "sorvec");
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").feature("pr").feature("sv1").set("iter", 2);
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").feature("pr").feature("sv1").set("relax", 1);
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").feature("pr").feature("sv1")
            .set("sorvecdof", new String[]{"compt_E"});
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").feature("po").create("sv1", "SORVector");
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").feature("po").feature("sv1")
            .set("prefun", "soruvec");
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").feature("po").feature("sv1").set("iter", 2);
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").feature("po").feature("sv1").set("relax", 1);
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").feature("po").feature("sv1")
            .set("sorvecdof", new String[]{"compt_E"});
            model.sol(solName).feature(oeName).feature("i1").active(true);
            model.sol(solName).feature(oeName).feature("i1").feature("mg1").set("geomuse", new String[]{"geom"});
        }
        System.out.println("Solver: added " + solName + " for study step " + oeigName);
        System.out.println(Arrays.toString(model.sol().tags()));
        System.out.println(Arrays.toString(model.result().dataset().tags()));

        model.sol(solName).create("su1", "StoreSolution");
        System.out.println("Study: added study step 1 for eig ewfd, solution store 1 --> sol2");
        System.out.println(Arrays.toString(model.sol().tags()));
        System.out.println(Arrays.toString(model.result().dataset().tags()));

        // solver - mech
        // model.sol().create(msolName);
        model.sol(solName).study(stdName);
        model.sol(solName).attach(stdName);
        // model.sol(msolName).label("Eigenmode Solver (mec): " + stdName);
        model.sol(solName).create(mstName, "StudyStep");
        model.sol(solName).feature(mstName)
            .set("study",stdName)
            .set("studystep",meigName);
        model.sol(solName).create(mvName, "Variables");
        model.sol(solName).feature(mvName).set("control",meigName);
        model.sol(solName).create(meName, "Eigenvalue");
        model.sol(solName).feature(meName)
            .set("control",meigName)
            .set("eigref",mshift);
        System.out.println("Solver: added " + solName + " for study step " + meigName);
        System.out.println(Arrays.toString(model.sol().tags()));
        System.out.println(Arrays.toString(model.result().dataset().tags()));

        if (toRun) {
            ModelUtil.showProgress(null);
            model.sol(solName).runAll();
            ModelUtil.showProgress(false);
            System.out.println("Solver: run " + solName);
        }

        System.out.println(Arrays.toString(model.sol().tags()));
        System.out.println(Arrays.toString(model.result().dataset().tags()));

        model.sol("sol2").tag(osolName);
        System.out.println(Arrays.toString(model.sol().tags()));
        System.out.println(Arrays.toString(model.result().dataset().tags()));

        model.sol("sol1").tag(msolName);
        System.out.println(Arrays.toString(model.sol().tags()));
        System.out.println(Arrays.toString(model.result().dataset().tags()));


        // add names to params
        Params.setParam(model, "mecsol", msolName, "solver name for smech");
        Params.setParam(model, "optsol", osolName, "solver name for ewfd");
        // model.result().param().set(stdName + "sol", solName, "solver name for " + physics);

    }

    private static List<Double> genParams(Double a, Integer n_kpts) {
        List<Double> kList = new ArrayList<>();
        for (Integer i = 0; i <= n_kpts; i++) {
            // for division to eval to Double, make sure first Integer is followed by Double
            kList.add(i*Math.PI/n_kpts/a);
        }
        return kList;
    }

    private static String genPlistarr(Double a, Integer n_kpts) {
        List<Double> kList = genParams(a, n_kpts);
        String plistarrString = ""; 
        for (Double k : kList) {
            plistarrString += Double.toString(k) + ", ";
        }
        // remove ", " at end of string
        plistarrString = plistarrString.substring(0, plistarrString.length()-2);
        return plistarrString;
    }

    private static String[] genParamStrArr(Double a, Integer n_kpts) {
        List<Double> kList = genParams(a, n_kpts);
        List<String> kStr = new ArrayList<String>();
        for (Double k : kList) {
            kStr.add("\"k\", \"" + Double.toString(k) + "\"");
        }
        String[] paramStrArr = kStr.toArray(new String[0]);
        return paramStrArr;
    }

}
