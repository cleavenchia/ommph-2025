import java.util.Arrays;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestSiRectUCMec20251202Res {
    /**
     * TestNanobeam03: to test 2 compts
     * 
     * to run
     * 
     */
    
    public static void main(String[] args) {
        try {
            long startTime = System.nanoTime();
            // params
            double a = 4.36E-7;
            double w = 5.29E-7;
            double hx = 1.65E-7;
            double hy = 3.66E-7;

            // tri
            // int theta = 35;
            // String xsect = "tri";

            // rect
            double th = 2.20E-7;
            String xsect = "rect";

            int ntot = 1;
            int ndef = 0;
            int holeatctr = 0;
            // double maxdef = 0.2;
            // double oblong = 2.2;
            // int tapern = 2;
            double mechFreq = 0;
            int ysym = -1;
            int zsym = 1;

            String physics = "smech";
            String solverType = "direct";

            // String basedir = "D:\\chiac\\test20250527NewNBUC";
            String basedir = "C:\\Users\\cleav\\comsol\\testSi110Bands20251212";
            String basefmt = "UC%s_%s_%s_y%d_z%d";
            String basename = String.format(basefmt, xsect, physics, solverType, ysym, zsym);
            // String basefmt = "omc%s%d_a%.0f_w%.0f_hx%.0f_hy%.0f_" + 
            //                 "nt%d_nd%d_hc%d_md%.4f_ob%.4f_tn%d_" + 
            //                 "wm%.2fGHz";
            // String basename = String.format(basefmt, 
            //                                 xsect, theta, a*1E9, w*1E9, hx*1E9, hy*1E9,
            //                                 ntot, ndef, holeatctr, maxdef, oblong, tapern,
            //                                 mechFreq*1E-9);
            String outdir = basedir + "\\" + basename;

            long tstartModel = System.nanoTime();
            ModelUtil.initStandalone(false);
            ModelUtil.clear();
            // ModelUtil.showProgress(null);

            // Model model = ModelTools.initModel();
            // long tendModel = System.nanoTime();

            // // to replace with variables above
            // long tstartParams = System.nanoTime();
            // Params.setDefaultModelParams(model);
            // Params.setDiamondMaterialParams(model, 45);
            // Params.setGeom_a_w_hx_hy(model, a, w, hx, hy);
            // // Params.setGeom_theta(model, theta);
            // Params.setGeom_th(model, th);
            // Params.setGeom_ntot_ndef_holeatctr(model, ntot, ndef, holeatctr);
            // // Params.setGeom_maxdef_oblong_taperfn(model, maxdef, oblong, tapern);
            // // Params.setMecBCs(model, 9, 1, 1);
            // // Params.setMec_neigs_freq(model, 10, mechFreq);
            // Params.setBands_nkpts(model, 2);
            // Params.setOptBCs(model, 9, -1, 1);
            // Params.setOpt_neigs_wvl(model, 3, optWvl); // search around 100 THz
            
            // long tendParams = System.nanoTime();
            // ModelTools.saveModel(model, basedir, basename+".mph");

            // long tstartGeom = System.nanoTime();
            // // Geom.addWgHoleNanobeam(model);
            // GeomNB.createWgHoleUC(model, "compt", "geom", true);
            // long tendGeom = System.nanoTime();

            // long tstartFullGeom = System.nanoTime();
            // // FullCompt.createFullGeom(model);
            // GeomNB.createWgHoleUC(model, "compt1", "geom1", false);
            // long tendFullGeom = System.nanoTime();
            

            // long tstartDefs = System.nanoTime();
            // Definitions.selectAllDomsBnds(model);
            // Definitions.selectNanobeamDomsBnds(model);
            // Definitions.selectCylDomsBnds(model);
            
            // Definitions.genMecBCSelections(model);
            // Definitions.genOptBCSelections(model);
            // // Definitions.genMovingBndsSelection(model);
            // // Definitions.createOprs(model);
            // long tendDefs = System.nanoTime();
            
            // long tstartFullCompt = System.nanoTime();
            // FullCompt.selectDoms(model, "compt1");
            // FullCompt.createGenExtOprs(model, "compt");
            // Mesh.addMesh(model, "compt1", 4);
            // FullCompt.createViews(model, "compt1", "geom1");
            // long tendFullCompt = System.nanoTime();
            
            // long tstartMatPhys = System.nanoTime();
            // Material.addDiamondCPE(model);
            // Material.addAirMat(model);
            // SMech.addSmech(model);
            // Ewfd.addEwfd(model);
            // long tendMatPhys = System.nanoTime();

            // long tstartMesh = System.nanoTime();
            // Mesh.addMesh(model, "compt", 5);
            // long tendMesh = System.nanoTime();

            // long tstartStudy = System.nanoTime();
            // // Study.paramSweep(model);
            // // Study.omstudy(model);

            // // test eigstudy
            // // Study.eigStudy(model, "smech", "");
            // // String[] physTags = model.component("compt").physics().tags();
            // // System.out.println(Arrays.deepToString(physTags));
            // // Study.eigStudy(model, "ewfd", "direct");
            // Study.paramSweep1(model, physics, solverType, true);

            // long tendStudy = System.nanoTime();
            // // // ModelTools.saveModel(model, basedir, basename+".mph");
            // // // ModelUtil.showProgress(null);
            // // // model.sol("sol1").runAll();
            // // // ModelUtil.showProgress(false);
            // ModelTools.saveModel(model, basedir, basename+".mph");
            
            Model model = ModelTools.loadModel(outdir+".mph");

            long tstartDset = System.nanoTime();
            Results.prepFullGeomDsets(model);
            CalcBands.saveFreqs(model, outdir);
            long tendDset = System.nanoTime();
            ModelTools.saveModel(model, basedir, basename+"_solved.mph");
            

            // long tstartGOM = System.nanoTime();
            // Calc.addOMVars(model, "sol2", "oIdx", "omvars");
            // model.sol("sol1").updateSolution();
            // model.sol("sol2").updateSolution();
            // ModelTools.saveModel(model, basedir, basename+".mph");
            // Calc.addOMEval(model, "dset2", "dset1", 
            //                         1, 6, outdir);
            // long tendGOM = System.nanoTime();
            
            // long tstartSiV = System.nanoTime();
            // CalcSiV.addCalcSiVVars(model);
            // model.sol("sol1").updateSolution();

            // CalcSiV.addgSiVEval(model, outdir);
            // long tendSiV = System.nanoTime();

            // ModelTools.saveModel(model, basedir, basename+".mph");
                        
            
            // plots
            long tstartDispSurf = System.nanoTime();
            // Plot.setMPltGrp(model, "v");
            // Plot.initSurfPltGrp(model, "m", "v");
            // Plot.savePlotsMBands(model, "v", outdir);
            // Plot.setMPltGrp(model, "eYY");
            // Plot.initSurfPltGrp(model, "m", "eYY");
            // Plot.savePlotsMBands(model, "eYY", outdir);
            // Plot.initDefPltGrp(model);
            // Plot.saveDefPlotsMBands(model, outdir);
            Plot.saveDefPlots(model, "bands", outdir);
            // Plot.saveSurfPlots(model, "m", "v", "bands", outdir);
            // Plot.saveSurfPlots(model, "m", new String[] {"eYY"}, "UC", outdir);
            long tendDispSurf = System.nanoTime();

            // long tstartDispDef = System.nanoTime();
            // Plot.dispDeformation(model, outdir);
            // long tendDispDef = System.nanoTime();

            // long tstartStrainSurf = System.nanoTime();
            // Plot.strainSurfSlc(model, outdir);
            // long tendStrainSurf = System.nanoTime();

            // long tstartEnormSurf = System.nanoTime();
            // Plot.setEPltGrp(model, "normE");  
            // Plot.savePlotsEBands(model, "normE", outdir);
            // Plot.setEPltGrp(model, "Ex"); 
            // Plot.savePlotsEBands(model, "Ex", outdir);
            // Plot.setEPltGrp(model, "Ey"); 
            // Plot.savePlotsEBands(model, "Ey", outdir);
            // Plot.setEPltGrp(model, "Ez"); 
            // Plot.savePlotsEBands(model, "Ez", outdir);
            // long tendEnormSurf = System.nanoTime();
            // ModelTools.saveModel(model, basedir, basename+"_solved.mph");

            // long tstartExyzSurf = System.nanoTime();
            // Plot.exyzSurfSlc(model, outdir);
            // long tendExyzSurf = System.nanoTime();

            // long tstartgSiVSurf = System.nanoTime();
            // Plot.gSiVSurfSlc(model, outdir);
            // long tendgSiVSurf = System.nanoTime();

            ModelTools.saveModel(model, basedir, basename+"_solved.mph");

            long endTime = System.nanoTime();
            long duration = endTime - startTime;
            // convert to min
            double durMin = (double) Math.floor(duration*1E-9/60.0);
            double durSec = (double) (duration*1E-9)%60;
            System.out.println(String.format("main finished running! Total runtime %.0f mins %.2f sec", durMin, durSec));

            // report
            // duration = (tendModel-tstartModel);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Model: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendParams-tstartParams);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Params: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendGeom-tstartGeom);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Geom: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendFullGeom-tstartFullGeom);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Full Compt(Geom): %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendDefs-tstartDefs);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Definitions: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendFullCompt-tstartFullCompt);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Full Compt(Defs, Mesh, Views): %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendMatPhys-tstartMatPhys);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Material, Physics: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendMesh-tstartMesh);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Mesh: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendStudy-tstartStudy);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Study: %.0f mins %.2f sec", durMin, durSec));

            duration = (tendDset-tstartDset);
            durMin = (double) Math.floor(duration*1E-9/60.0);
            durSec = (double) (duration*1E-9)%60;
            System.out.println(String.format("- Dataset: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendGOM-tstartGOM);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- CalcGOM: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendSiV-tstartSiV);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- CalcSiV: %.0f mins %.2f sec", durMin, durSec));

            duration = (tendDispSurf-tstartDispSurf);
            durMin = (double) Math.floor(duration*1E-9/60.0);
            durSec = (double) (duration*1E-9)%60;
            System.out.println(String.format("- Plot DispSurf: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendDispDef-tstartDispDef);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Plot DispDef: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendStrainSurf-tstartStrainSurf);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Plot StrainSurf: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendEnormSurf-tstartEnormSurf);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Plot EnormSurf: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendExyzSurf-tstartExyzSurf);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Plot ExyzSurf: %.0f mins %.2f sec", durMin, durSec));

            // duration = (tendgSiVSurf-tstartgSiVSurf);
            // durMin = (double) Math.floor(duration*1E-9/60.0);
            // durSec = (double) (duration*1E-9)%60;
            // System.out.println(String.format("- Plot gSiVSurf: %.0f mins %.2f sec", durMin, durSec));





            // System.out.println("main finished running!");
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        

    }

}
