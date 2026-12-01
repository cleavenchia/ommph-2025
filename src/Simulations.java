import com.comsol.model.*;
import com.comsol.model.util.*;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;


public class Simulations {
    public static void RunNanobeam(Map<String, DynamicTypeValue> paramMap, String basedir) {
        
        Model model = null;
        LocalDateTime currentDT = LocalDateTime.now();
        String pattern = "yyyyMMddHHmmss";
        DateTimeFormatter dtFmt = DateTimeFormatter.ofPattern(pattern);
        String formattedDT = currentDT.format(dtFmt);
        String logPath = "";
        String basename = "";
        
        try {
            long startMainTime = System.nanoTime();
            long startTime = System.nanoTime();
            String timeChkptStr = "";

            // collect params
            double a = (double) paramMap.get("a").getValue();
            double w = (double) paramMap.get("w").getValue();
            double hx = (double) paramMap.get("hx").getValue();
            double hy = (double) paramMap.get("hy").getValue();
            
            String xsect = (String) paramMap.get("xsect").getValue();
            String fname_xsect = "";
            double th = 0.0;
            double theta = 0.0;
            if (xsect.equals("rect")) {
                th = (double) paramMap.get("th").getValue();
                fname_xsect = String.format("%s_th%.0f_", xsect, th*1E9);
            } else if (xsect.equals("tri")) {
                theta = (double) paramMap.get("theta").getValue();
                if (theta % 1 == 0) {
                    fname_xsect = String.format("%s_%do_", xsect, (int) theta);
                } else {
                    fname_xsect = String.format("%s_%.1fo_", xsect, theta);
                }
            } else {
                String errmsg = "Specified cross-section (xsect): " + xsect + " should be one of {rect, tri}";
                throw new RuntimeException(errmsg);
            }

            int ntot = (int) paramMap.get("ntot").getValue();
            int ndef = (int) paramMap.get("ndef").getValue();
            int holeatctr = (int) paramMap.get("holeatctr").getValue();
            
            double maxdef = (double) paramMap.get("maxdef").getValue();
            double oblong = (double) paramMap.get("oblong").getValue();
            int tapern = (int) paramMap.get("tapern").getValue();
            
            int meshSize = (int) paramMap.get("meshSize").getValue();
            String oSolvType = (String) paramMap.get("oSolvType").getValue();
            boolean solveMec = (boolean) paramMap.get("solveMec").getValue();
            boolean solveOpt = (boolean) paramMap.get("solveOpt").getValue();
            boolean calcGOMVal = (boolean) paramMap.get("calcGOM").getValue();
            boolean calcSiVVal = (boolean) paramMap.get("calcSiV").getValue();
            boolean plotMecVal = (boolean) paramMap.get("plotMec").getValue();
            boolean plotOptVal = (boolean) paramMap.get("plotOpt").getValue();
            boolean plotSiVVal = (boolean) paramMap.get("plotSiV").getValue();

            boolean solveOM = solveMec && solveOpt;
            boolean calcGOM = solveOM  && calcGOMVal;
            boolean calcSiV = solveMec && calcSiVVal;
            boolean plotMec = solveMec && plotMecVal;
            boolean plotOpt = solveOpt && plotOptVal;
            boolean plotSiV = solveMec && plotSiVVal;

            String fname_om = "";
            double mechFreq = 0.0;
            int mecBCx = 0;
            int mecBCy = 0;
            int mecBCz = 0;
            int neigs = 0;
            if (solveMec) {
                mechFreq = (double) paramMap.get("mechFreq").getValue();
                mecBCx = (int) paramMap.get("mecBCx").getValue();
                mecBCy = (int) paramMap.get("mecBCy").getValue();
                neigs = (int) paramMap.get("neigs").getValue();
                if (xsect.equals("rect")) {
                    mecBCz = (int) paramMap.get("mecBCz").getValue();
                    fname_om += String.format("mx%dmy%dmz%d_", mecBCx, mecBCy, mecBCz);
                } else if (xsect.equals("tri")) {
                    fname_om += String.format("mx%dmy%d_", mecBCx, mecBCy);
                }
                fname_om += String.format("wm%.2fGHz_", mechFreq*1E-9);
            } 

            double optWvl = 0.0;
            int optBCx = 0;
            int optBCy = 0;
            int optBCz = 0;
            int neigsE = 0;
            if (solveOpt) {
                optWvl = (double) paramMap.get("optWvl").getValue();
                optBCx = (int) paramMap.get("optBCx").getValue();
                optBCy = (int) paramMap.get("optBCy").getValue();
                neigsE = (int) paramMap.get("neigsE").getValue();
                if (xsect.equals("rect")) {
                    optBCz = (int) paramMap.get("optBCz").getValue();
                    fname_om += String.format("ox%doy%doz%d_", optBCx, optBCy, optBCz);
                } else if (xsect.equals("tri")) {
                    fname_om += String.format("ox%doy%d_", optBCx, optBCy);
                }
                fname_om += String.format("wo%.0fnm_", optWvl*1E9);
            }

            String basefmt = "omc%sa%.0f_w%.0f_hx%.0f_hy%.0f_" + 
                            "nt%d_nd%d_hc%d_md%.4f_ob%.4f_tn%d_" + 
                            "%s";
            basename = String.format(basefmt, 
                                            fname_xsect, a*1E9, w*1E9, hx*1E9, hy*1E9,
                                            ntot, ndef, holeatctr, maxdef, oblong, tapern,
                                            fname_om);
            
            // remove trailing underscore
            if (basename.substring(basename.length()-1).equals("_")) {
                basename = basename.substring(0, basename.length()-1);
                System.out.println(basename);
            }
            String outdir = basedir + "\\" + basename;
            
            String[] pltSiVOris = (String[]) paramMap.get("pltSiVOris").getValue();
            String[] mPltExprs = (String[]) paramMap.get("mPltExprs").getValue();
            String[] oPltExprs = (String[]) paramMap.get("oPltExprs").getValue();
            
            // write params to log file
            logPath = outdir + "_log.txt";
            Utils.writeParamMapToLog(paramMap, logPath, true);
            
            // init/load model
            startTime = System.nanoTime();
            ModelUtil.initStandalone(false);
            ModelUtil.clear();


            
            Path path = Paths.get(outdir+".mph");
            // recreate model if no solution found
            
            boolean modelExists = Files.exists(path);
            boolean regenModel = false;
            boolean isSolved = false;
            
            // check model exists
            // else, (re)create model
            if (modelExists) {
                model = ModelTools.loadModel(outdir+".mph");
                // if model exists, check if solved
                String[] soltags = model.sol().tags();

                // check for solver tags
                boolean noSols = (soltags == null || soltags.length == 0);

                // if have solver tags, check if empty
                // else, recreate model
                if (!noSols) {
                    // if solver tags exist, check if have been run
                    for (String soltag : soltags) {
                        // boolean solIsInit = model.sol(soltag).isInitialized();
                        boolean solIsEmpty = model.sol(soltag).isEmpty();
                        regenModel = regenModel || solIsEmpty;
                    }
                } else {
                    // if no solver tags, recreate model
                    regenModel = true;
                }
            } else {
                // if model does not exist, create new model
                regenModel = true;
            }

            if (regenModel) {
                System.out.println(path.toString() + " exists but solver not run, recreating model...");
                ModelUtil.clear();
                model = ModelTools.initModel();
                isSolved = false;
            }

            // // [below does not work, gives error: The solution is in a state that is not supported by the withsol operator.]: 
            // // improve handling for cases where:
            // // - geom exists but solver does not
            // // - solver exists but not run
            // boolean modelExists = Files.exists(path);
            // boolean regenModel = false;
            // boolean solveModel = false;
            // boolean isSolved = false;
            // if (modelExists) {
            //     model = ModelTools.loadModel(outdir+".mph");
            //     // if model exists, check if solved
            //     String[] soltags = model.sol().tags();

            //     // check if no solver tags
            //     boolean noSols = (soltags == null || soltags.length == 0);

                
            //     if (!noSols) {
            //         // if solver tags exist, check if have been run
            //         for (String soltag : soltags) {
            //             // boolean solIsInit = model.sol(soltag).isInitialized();
            //             boolean solIsEmpty = model.sol(soltag).isEmpty();
            //             solveModel = solveModel || solIsEmpty;
            //         }
            //     } else {
            //         // if no solver tags, recreate model
            //         regenModel = true;
            //     }

                
                
            // } else {
            //     // if model does not exist, create new model
            //     regenModel = true;
            // }

            // if (regenModel) {
            //     System.out.println(path.toString() + " exists but solver not initialized, recreating model...");
            //     ModelUtil.clear();
            //     model = ModelTools.initModel();
            //     isSolved = false;
            // }

            // if (solveModel) {
            //     System.out.println(path.toString() + " exists but solver not run, solving model...");
            //     ModelUtil.showProgress(null);
            //     model.sol().run();
            //     ModelUtil.showProgress(false);
            //     isSolved = true;
            // }

            

            // boolean isSolved = Files.exists(path);
            // if (isSolved) {
            //     System.out.println(path.toString() + " exists, loading model...");
            //     model = ModelTools.loadModel(outdir+".mph");
            // } else {
            //     System.out.println(path.toString() + " does not exist, creating new model...");
            //     model = ModelTools.initModel();
            // }

            // long tendModel = System.nanoTime();
            timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Model", startTime, false);


            // set params
            if (!isSolved) {
                startTime = System.nanoTime();
                Params.setDefaultModelParams(model);

                double rxtal = (double) paramMap.get("rxtal_deg").getValue();
                Params.setDiamondMaterialParams(model, rxtal);
                Params.setGeom_a_w_hx_hy(model, a, w, hx, hy);

                if (xsect.equals("rect")) {
                    Params.setGeom_th(model, th);
                } else if (xsect.equals("tri")) {
                    Params.setGeom_theta(model, theta);
                } 

                Params.setGeom_ntot_ndef_holeatctr(model, ntot, ndef, holeatctr);
                Params.setGeom_maxdef_oblong_taperfn(model, maxdef, oblong, tapern);

                if (solveMec) {
                    Params.setMecBCs(model, mecBCx, mecBCy, mecBCz);
                    Params.setMec_neigs_freq(model, neigs, mechFreq);
                } 
                if (solveOpt) {
                    Params.setOptBCs(model, optBCx, optBCy, optBCz);
                    Params.setOpt_neigs_wvl(model, neigsE, optWvl);
                }
                // long tendParams = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Params", startTime, false);
                ModelTools.saveModel(model, basedir, basename+".mph");


                // create reduced geom
                startTime = System.nanoTime();
                GeomNB.createWgHoleNB(model, "compt", "geom", true);
                // long tendGeom = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Geom (w sym)", startTime, false);


                // create full geom
                startTime = System.nanoTime();
                FullCompt.createFullGeom(model, "compt1", "geom1");
                // long tendFullGeom = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Geom (full)", startTime, false);


                // definitions
                startTime = System.nanoTime();
                Definitions.selectAllDomsBnds(model);
                Definitions.selectNanobeamDomsBnds(model);
                if (solveOpt) {
                    Definitions.selectCylDomsBnds(model);
                    Definitions.genOptBCSelections(model);
                }
                if (solveMec) {
                    Definitions.genMecBCSelections(model);
                }
                if (calcGOM) {
                    Definitions.genMovingBndsSelection(model);
                }
                Definitions.createOprs(model);
                // long tendDefs = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Definitions", startTime, false);


                // full compt
                startTime = System.nanoTime();
                FullCompt.selectDoms(model, "compt1");
                FullCompt.createGenExtOprs(model, "compt");
                Mesh.addMesh(model, "compt1", meshSize-1);
                FullCompt.createViews(model, "compt1", "geom1");
                // long tendFullCompt = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Full Compt", startTime, false);


                // materials and physics
                startTime = System.nanoTime();
                Material.addDiamondCPE(model);
                if (solveOpt) {
                    Material.addAirMat(model);
                    Ewfd.addEwfd(model);
                }
                if (solveMec) {
                    SMech.addSmech(model);
                }
                // long tendMatPhys = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Material, Physics", startTime, false);
                ModelTools.saveModel(model, basedir, basename+".mph");


                // mesh reduced geom
                startTime = System.nanoTime();
                Mesh.addMesh(model, "compt", meshSize);
                // long tendMesh = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Mesh", startTime, false);
                ModelTools.saveModel(model, basedir, basename+".mph");


                // init and run simulations
                boolean toRun = true;
                // String oSolvType = "iterative";
                startTime = System.nanoTime();
                if (solveOpt && !solveMec) {
                    Study.eigStudy(model, "ewfd", oSolvType, toRun);
                } else if (solveMec && !solveOpt) {
                    Study.eigStudy(model, "smech", "", toRun);
                } else if (solveOM) {
                    Study.eigStudyOM(model, oSolvType, toRun);
                }
                // long tendStudy = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Study", startTime, false);
                ModelTools.saveModel(model, basedir, basename+".mph");
                isSolved = toRun;
            }

            if (isSolved) {
                Utils.writeSolvMsgToLog(model, logPath, false);

                // create datasets
                startTime = System.nanoTime();
                Results.prepFullGeomDsets(model);
                // long tendDset = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Datasets", startTime, false);
                ModelTools.saveModel(model, basedir, basename+"_solved.mph");
                // ModelTools.saveModelJava(model, basedir, basename+"_solved");

                // TODO: split opt and mech eval from gOM eval


                // calc GOM
                if (calcGOM) {
                    startTime = System.nanoTime();
                    Calc.addOMVars(model, "om_osol", "oIdx", "omvars");
                    model.sol("om_msol").updateSolution();
                    model.sol("om_osol").updateSolution();
                    ModelTools.saveModel(model, basedir, basename+"_solved.mph");
                    Calc.addOMEval(model, "om_osol_dset", "om_msol_dset", 
                                            outdir);
                    // long tendGOM = System.nanoTime();
                    timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Calc GOM", startTime, false);
                }

                // calc SiV
                if (calcSiV) {
                    startTime = System.nanoTime();
                    // ModelUtil.showProgress(null);
                    CalcSiV.addCalcSiVVars(model);
                    String solIn = model.param().get("mecsol");
                    model.sol(solIn).updateSolution();
                    CalcSiV.addgSiVEval(model, pltSiVOris, outdir);
                    // double[][] gMaxOriModes = CalcSiV.getgSiVMax(model);
                    model.sol(solIn).updateSolution();
                    // long tendSiV = System.nanoTime();
                    timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Calc SiV", startTime, false);
                    // ModelUtil.showProgress(false);
                    ModelTools.saveModel(model, basedir, basename+"_solved.mph");
                }

                // plots
                if (plotMec) {
                    startTime = System.nanoTime();
                    Plot.saveDefPlots(model, "", outdir);
                    // Plot.saveSurfPlots(model, "m", "v", "", outdir);
                    // Plot.saveSurfPlots(model, "m", new String[] {"eYY"}, "", outdir);
                    Plot.saveSurfPlots(model, "m", mPltExprs, "", outdir);
                    // long tendDispSurf = System.nanoTime();
                    timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Plot Mec", startTime, false);
                }

                if (plotSiV) {
                    startTime = System.nanoTime();
                    // String[] plotOris = {"111", "m111"};
                    Plot.gSiVSurfSlc(model, pltSiVOris, outdir);
                    // long tendgSiVSurf = System.nanoTime();
                    timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Plot SiV", startTime, false);
                    // ModelUtil.showProgress(false);

                    ModelTools.saveModel(model, basedir, basename+"_solved.mph");
                }

                if (plotOpt) {
                    startTime = System.nanoTime();
                    // Plot.saveSurfPlots(model, "o", "normE", "", outdir);
                    // Plot.saveSurfPlots(model, "o", new String[] {"Ey", "Ez"}, "", outdir);
                    Plot.saveSurfPlots(model, "o", oPltExprs, "", outdir);
                    // long tendEnormSurf = System.nanoTime();
                    timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Plot Opt", startTime, false);
                    ModelTools.saveModel(model, basedir, basename+"_solved.mph");
                }

                String mainTimeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Simulation runtime", startMainTime, false);
                System.out.println(mainTimeChkptStr);
                Utils.writeMsgToLog(mainTimeChkptStr, logPath, false);
            }


            
        } catch (Exception e) {
            // LocalDateTime currentDT = LocalDateTime.now();
            // String pattern = "yyyyMMddHHmmss";
            // DateTimeFormatter dtFmt = DateTimeFormatter.ofPattern(pattern);
            // String formattedDT = currentDT.format(dtFmt);
            // // System.out.println(formattedDT);
            if (logPath.isBlank() || logPath.isEmpty()) {
                logPath = basedir + "\\log_" + formattedDT + ".txt";
                Utils.writeParamMapToLog(paramMap, logPath, true);
            }
            if (basename.isBlank() || basename.isEmpty()) {
                basename = "m"+formattedDT;
            }
            ModelTools.saveModel(model, basedir, basename+"_debug.mph");
            
            System.out.println(e.getMessage());
            Utils.writeMsgToLog(e.getMessage(), logPath, false);
            e.printStackTrace();
            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            e.printStackTrace(pw);
            Utils.writeMsgToLog(sw.toString(), logPath, false);
            
        }

    }

    public static void RunUnitCell(Map<String, DynamicTypeValue> paramMap, String basedir) {
        
        Model model = null;
        LocalDateTime currentDT = LocalDateTime.now();
        String pattern = "yyyyMMddHHmmss";
        DateTimeFormatter dtFmt = DateTimeFormatter.ofPattern(pattern);
        String formattedDT = currentDT.format(dtFmt);
        String logPath = "";
        String basename = "";

        try {
            long startMainTime = System.nanoTime();
            long startTime = System.nanoTime();
            String timeChkptStr = "";

            // collect params
            double a = (double) paramMap.get("a").getValue();
            double w = (double) paramMap.get("w").getValue();
            double hx = (double) paramMap.get("hx").getValue();
            double hy = (double) paramMap.get("hy").getValue();
            
            String xsect = (String) paramMap.get("xsect").getValue();
            String geomType = (String) paramMap.get("geomType").getValue();
            String fname_xsect = "";
            double th = 0.0;
            double theta = 0.0;
            if (xsect.equals("rect")) {
                th = (double) paramMap.get("th").getValue();
                fname_xsect = String.format("%s_th%.0f_", xsect, th*1E9);
            } else if (xsect.equals("tri")) {
                theta = (double) paramMap.get("theta").getValue();
                if (theta % 1 == 0) {
                    fname_xsect = String.format("%s_%do_", xsect, (int) theta);
                } else {
                    fname_xsect = String.format("%s_%.1fo_", xsect, theta);
                }
            } else {
                String errmsg = "Specified cross-section (xsect): " + xsect + " should be one of {rect, tri}";
                throw new RuntimeException(errmsg);
            }

            int ntot = 1;
            int ndef = 0;
            int holeatctr = 0;

            
            String materialName = (String) paramMap.get("materialName").getValue();
            fname_xsect += String.format("%s_", materialName);
            
            double rxtal_degStr = (double) paramMap.get("rxtal_deg").getValue();
            fname_xsect += String.format("rxZ%.1fo_", rxtal_degStr);
            
            if (paramMap.containsKey("rxtalAlpha_deg")) {
                double rxtalAlpha_degStr = (double) paramMap.get("rxtalAlpha_deg").getValue();
                fname_xsect += String.format("rxAX%.1fo_", rxtalAlpha_degStr);
            }
            if (paramMap.containsKey("rxtalBeta_deg")) {
                double rxtalBeta_degStr = (double) paramMap.get("rxtalBeta_deg").getValue();
                fname_xsect += String.format("rxB%.1fo_", rxtalBeta_degStr);
            }
            


            int meshSize = (int) paramMap.get("meshSize").getValue();
            int nkpts = (int) paramMap.get("nkpts").getValue();
            String solverType = "direct";
            boolean solveMec = (boolean) paramMap.get("solveMec").getValue();
            boolean solveOpt = (boolean) paramMap.get("solveOpt").getValue();
            // boolean calcGOMVal = (boolean) paramMap.get("calcGOM").getValue();
            // boolean calcSiVVal = (boolean) paramMap.get("calcSiV").getValue();
            // boolean plotMecVal = (boolean) paramMap.get("plotMec").getValue();
            // boolean plotOptVal = (boolean) paramMap.get("plotOpt").getValue();
            // boolean plotSiVVal = (boolean) paramMap.get("plotSiV").getValue();

            // boolean solveOM = solveMec && solveOpt;
            // boolean calcGOM = solveOM  && calcGOMVal;
            // boolean calcSiV = solveMec && calcSiVVal;
            // boolean plotSiV = solveMec && plotSiVVal;

            // boolean plotMec = solveMec;
            // boolean plotOpt = solveOpt;

            boolean plotMec = (boolean) paramMap.get("plotMec").getValue();
            boolean plotOpt = (boolean) paramMap.get("plotOpt").getValue();

            String fname_om = "";
            String physics = "";

            double mechFreq = 0.0;
            int mecBCx = 9;
            int mecBCy = 0;
            int mecBCz = 0;
            int neigs = 0;
            String[] mPltExprs = {};
            if (solveMec) {
                mechFreq = (double) paramMap.get("mechFreq").getValue();
                // mecBCx = (int) paramMap.get("mecBCx").getValue();
                mecBCy = (int) paramMap.get("mecBCy").getValue();
                neigs = (int) paramMap.get("neigs").getValue();
                if (xsect.equals("rect")) {
                    mecBCz = (int) paramMap.get("mecBCz").getValue();
                    fname_om += String.format("my%dmz%d_", mecBCy, mecBCz);
                } else if (xsect.equals("tri")) {
                    fname_om += String.format("my%d_", mecBCy);
                }
                // fname_om += String.format("wm%.2fGHz_", mechFreq*1E-9);
                fname_xsect = "mec_" + fname_xsect;
                physics = "smech";
                mPltExprs = (String[]) paramMap.get("mPltExprs").getValue();
            } 

            double optWvl = 3000.0;
            int optBCx = 9;
            int optBCy = 0;
            int optBCz = 0;
            int neigsE = 0;
            String[] oPltExprs = {};
            if (solveOpt) {
                optWvl = (double) paramMap.get("optWvl").getValue();
                // optBCx = (int) paramMap.get("optBCx").getValue();
                optBCy = (int) paramMap.get("optBCy").getValue();
                neigsE = (int) paramMap.get("neigsE").getValue();
                if (xsect.equals("rect")) {
                    optBCz = (int) paramMap.get("optBCz").getValue();
                    fname_om += String.format("oy%doz%d_", optBCy, optBCz);
                } else if (xsect.equals("tri")) {
                    fname_om += String.format("oy%d_", optBCy);
                }
                // fname_om += String.format("wo%.0fnm_", optWvl*1E9);
                fname_xsect = "opt_" + fname_xsect;
                physics = "ewfd";
                oPltExprs = (String[]) paramMap.get("oPltExprs").getValue();
            }

            String basefmt = "bands%sa%.0f_w%.0f_hx%.0f_hy%.0f_" + 
                            "nt%d_%s";
            basename = String.format(basefmt, 
                                            fname_xsect, a*1E9, w*1E9, hx*1E9, hy*1E9,
                                            ntot, fname_om);

            String geomfmt = "bands%sa%.0f_w%.0f_hx%.0f_hy%.0f_nt%d";
            String geomfname = String.format(geomfmt, fname_xsect, a*1E9, w*1E9, hx*1E9, hy*1E9, ntot);
            
            // remove trailing underscore
            if (basename.substring(basename.length()-1).equals("_")) {
                basename = basename.substring(0, basename.length()-1);
                System.out.println(basename);
            }
            String outdir = basedir + "\\" + basename;

            // write params to log file
            logPath = outdir + "_log.txt";
            Utils.writeParamMapToLog(paramMap, logPath, false);

            // init/load model
            startTime = System.nanoTime();
            ModelUtil.initStandalone(false);
            ModelUtil.clear();


            Path path = Paths.get(outdir+".mph");
            Path path_solved = Paths.get(outdir+"_solved.mph");
            Path path_debug = Paths.get(outdir+"_debug.mph");
            Path path_bands = Paths.get(outdir+"_bands.csv");
            // recreate model if no solution found
            
            boolean modelExists = Files.exists(path);
            boolean solvedExists = Files.exists(path_solved);
            boolean debugExists = Files.exists(path_debug);
            boolean bandsExists = Files.exists(path_bands);
            System.out.println(".mph exist? "+modelExists);
            System.out.println("solved.mph exist? "+solvedExists);
            System.out.println("bands.csv exist? "+bandsExists);
            System.out.println("debug.mph exist? "+debugExists);
            boolean regenModel = false;
            boolean isSolved = false;
            
            // check model exists
            // else, (re)create model
            if (modelExists || solvedExists) {
                if (modelExists && !solvedExists) {
                    System.out.println("model exists but unsolved - loading unsolved model");
                    // model = ModelTools.loadModel(outdir+".mph");
                    // debug: skip
                } 
                // use solved file if it exists
                if (solvedExists) {
                    System.out.println("model exists and solved - loading solved model");
                    model = ModelTools.loadModel(outdir+"_solved.mph");
                    isSolved = true;
                }
                
                // if model exists, check if solved
                String[] soltags = model.sol().tags();

                // check for solver tags
                boolean noSols = (soltags == null || soltags.length == 0);

                // if have solver tags, check if empty
                // else, recreate model
                if (!noSols) {
                    // if solver tags exist, check if have been run
                    for (String soltag : soltags) {
                        // boolean solIsInit = model.sol(soltag).isInitialized();
                        boolean solIsEmpty = model.sol(soltag).isEmpty();
                        regenModel = regenModel || solIsEmpty;
                    }
                } else {
                    // if no solver tags, recreate model
                    regenModel = true;
                }
            } else {
                // if model does not exist, create new model
                regenModel = true;

                if (bandsExists) {
                    regenModel = false;
                    isSolved = true;
                }
                
            }

            if ((regenModel || debugExists) && !bandsExists) {
                System.out.println(path.toString() + "creating or recreating model...");
                ModelUtil.clear();
                model = ModelTools.initModel();
                isSolved = false;
            }

            // Model model = null;
            // Path path = Paths.get(outdir+".mph");
            // boolean isSolved = Files.exists(path);
            // if (isSolved) {
            //     System.out.println(path.toString() + " exists, loading model...");
            //     model = ModelTools.loadModel(outdir+".mph");
            // } else {
            //     System.out.println(path.toString() + " does not exist, creating new model...");
            //     model = ModelTools.initModel();
            // }

            // long tendModel = System.nanoTime();
            timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Model", startTime, false);


            // set params
            if (!isSolved && !bandsExists) {
                System.out.println("creating new model...");
                startTime = System.nanoTime();
                Params.setDefaultModelParams(model);

                double rxtal = (double) paramMap.get("rxtal_deg").getValue();
                if (materialName.toLowerCase().contains("silicon")) {
                    Params.setSiliconMaterialParams(model, rxtal);
                } else {
                    Params.setDiamondMaterialParams(model, rxtal);
                }

                if (paramMap.containsKey("rxtalAlpha_deg") && paramMap.containsKey("rxtalBeta_deg")) {
                    double rxtalAlpha_deg = (double) paramMap.get("rxtalAlpha_deg").getValue();
                    double rxtalBeta_deg = (double) paramMap.get("rxtalBeta_deg").getValue();
                    Params.setRxtalParams(model, rxtal, rxtalAlpha_deg, rxtalBeta_deg);
                }
                
                Params.setGeom_a_w_hx_hy(model, a, w, hx, hy);

                if (xsect.equals("rect")) {
                    Params.setGeom_th(model, th);
                } else if (xsect.equals("tri")) {
                    Params.setGeom_theta(model, theta);
                } 

                Params.setGeom_ntot_ndef_holeatctr(model, ntot, ndef, holeatctr);
                Params.setBands_nkpts(model, nkpts);

                if (solveMec) {
                    Params.setMecBCs(model, mecBCx, mecBCy, mecBCz);
                    Params.setMec_neigs_freq(model, neigs, mechFreq);
                } 
                if (solveOpt) {
                    Params.setOptBCs(model, optBCx, optBCy, optBCz);
                    Params.setOpt_neigs_wvl(model, neigsE, optWvl);
                }
                // long tendParams = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Params", startTime, false);
                ModelTools.saveModel(model, basedir, basename+".mph");


                // create reduced geom
                startTime = System.nanoTime();
                if (geomType.equals("blocktet")) {
                    GeomNB.createBlkTetUC(model, "compt", "geom", true);
                } else {
                    GeomNB.createWgHoleUC(model, "compt", "geom", true);
                }
                
                // long tendGeom = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Geom (w sym)", startTime, false);


                // create full geom
                startTime = System.nanoTime();
                if (geomType.equals("blocktet")) {
                    GeomNB.createBlkTetUC(model, "compt1", "geom1", false);
                } else {
                    GeomNB.createWgHoleUC(model, "compt1", "geom1", false);
                }
                // long tendFullGeom = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Geom (full)", startTime, false);

                
                // definitions
                startTime = System.nanoTime();
                Definitions.selectAllDomsBnds(model);
                Definitions.selectNanobeamDomsBnds(model);
                if (solveOpt) {
                    Definitions.selectCylDomsBnds(model);
                    Definitions.genOptBCSelections(model);
                }
                if (solveMec) {
                    Definitions.genMecBCSelections(model);
                }
                Definitions.createMaxOprs(model);
                // long tendDefs = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Definitions", startTime, false);

                

                // full compt
                startTime = System.nanoTime();
                FullCompt.selectDoms(model, "compt1");
                FullCompt.createGenExtOprs(model, "compt");
                Mesh.addMesh(model, "compt1", meshSize);
                FullCompt.createViews(model, "compt1", "geom1");
                // added 20260326
                // export to images
                Plot.saveImg(model, "mesh", "compt1_mesh", geomfname);
                Plot.saveImg(model, "geometry", "geom1", geomfname);
                // long tendFullCompt = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Full Compt", startTime, false);

                

                // materials and physics
                startTime = System.nanoTime();
                // if (materialName.toLowerCase().equals("silicon110")) {
                //     Material.addSilicon110CPE(model);
                // } else if (materialName.toLowerCase().equals("cawo4")) {
                //     Material.addCaWO4CPE(model);
                // } else {
                //     Material.addDiamondCPE(model);
                // }

                if (materialName.toLowerCase().contains("diamond")) {
                    Map<String, DynamicTypeValue> matParams = Material.diamondParams();
                    Material.addNewGenMat(model, materialName, "sel_NBdom", matParams);
                } else if (materialName.toLowerCase().equals("cawo4")) {
                    Map<String, DynamicTypeValue> matParams = Material.caWO4Params();
                    Material.addNewGenMat(model, materialName, "sel_NBdom", matParams);
                } else if (materialName.toLowerCase().equals("cawo4v0")) {
                    Map<String, DynamicTypeValue> matParams = Material.caWO4v0Params();
                    Material.addNewGenMat(model, materialName, "sel_NBdom", matParams);
                }
                
                
                if (solveOpt) {
                    Material.addAirMat(model);
                    Ewfd.addEwfd(model);
                }
                if (solveMec) {
                    SMech.addSmech(model);
                }
                // long tendMatPhys = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Material, Physics", startTime, false);
                ModelTools.saveModel(model, basedir, basename+".mph");


                // mesh reduced geom
                startTime = System.nanoTime();
                Mesh.addMesh(model, "compt", meshSize);
                // long tendMesh = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Mesh", startTime, false);
                ModelTools.saveModel(model, basedir, basename+".mph");

                // added 20260326
                // export to images
                Plot.saveImg(model, "mesh", "compt_mesh", geomfname);
                Plot.saveImg(model, "geometry", "geom", geomfname);

                // Plot.saveImg(model, "geometry", "geom", geomfname);
                // Plot.saveImg(model, "geometry", "geom1", geomfname);
                // Plot.saveImg(model, "mesh", "compt_mesh", geomfname);
                // Plot.saveImg(model, "mesh", "compt1_mesh", geomfname);

                // init and run simulations
                boolean toRun = true;
                // String solverType = "direct";
                startTime = System.nanoTime();
                Study.paramSweep(model, physics, solverType, toRun);
                // long tendStudy = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Study", startTime, false);
                ModelTools.saveModel(model, basedir, basename+"_solved.mph");
                Path mphUnsolv = Paths.get(outdir+".mph");
                try {
                    // Deletes the file, throws exception if it doesn't exist
                    Files.delete(mphUnsolv);
                    System.out.println("unsolved model deleted successfully.");
                } catch (IOException e) {
                    System.err.println("Unable to delete file: " + e.getMessage());
                }
                isSolved = toRun;
            }

            if (isSolved && !bandsExists) {
                System.out.println("model solved - postprocessing...");
                // TODO: debug writeSolvMsgToLog for bands param sweep
                // Utils.writeSolvMsgToLog(model, logPath, false);

                // create datasets
                startTime = System.nanoTime();
                Results.prepFullGeomDsets(model);
                CalcBands.saveFreqs(model, outdir);
                // long tendDset = System.nanoTime();
                timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Datasets, save freqs", startTime, false);
                ModelTools.saveModel(model, basedir, basename+"_solved.mph");


                // plots
                if (plotMec) {
                    startTime = System.nanoTime();
                    Plot.saveDefPlots(model, "UC", outdir);
                    // Plot.saveSurfPlots(model, "m", "v", "", outdir);
                    // Plot.saveSurfPlots(model, "m", new String[] {"eYY"}, "", outdir);
                    // Plot.saveSurfPlots(model, "m", mPltExprs, "UC", outdir);
                    // long tendDispSurf = System.nanoTime();
                    timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Plot Mec", startTime, false);
                }

                if (plotOpt) {
                    startTime = System.nanoTime();
                    // Plot.saveSurfPlots(model, "o", "normE", "", outdir);
                    // Plot.saveSurfPlots(model, "o", new String[] {"Ey", "Ez"}, "", outdir);
                    Plot.saveSurfPlots(model, "o", oPltExprs, "UC", outdir);
                    // long tendEnormSurf = System.nanoTime();
                    timeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Plot Opt", startTime, false);
                    
                }
                ModelTools.saveModel(model, basedir, basename+"_solved.mph");
                ModelTools.saveModelJava(model, basedir, basename+"_solved");
                String mainTimeChkptStr = Utils.getStringForTimeChkpt(timeChkptStr, "Simulation runtime", startMainTime, false);
                System.out.println(mainTimeChkptStr);
                Utils.writeMsgToLog(mainTimeChkptStr, logPath, false);

                // delete saved mph to save space
                ModelUtil.clear();
                Path mphSolv = Paths.get(outdir+"_solved.mph");
                try {
                    // Deletes the file, throws exception if it doesn't exist
                    Files.delete(mphSolv);
                    System.out.println("solved model deleted successfully.");
                } catch (IOException e) {
                    System.err.println("Unable to delete file: " + e.getMessage());
                }
            }

            ModelUtil.clear();


        } catch (Exception e) {
            // LocalDateTime currentDT = LocalDateTime.now();
            // String pattern = "yyyyMMddHHmmss";
            // DateTimeFormatter dtFmt = DateTimeFormatter.ofPattern(pattern);
            // String formattedDT = currentDT.format(dtFmt);
            // // System.out.println(formattedDT);
            if (logPath.isBlank() || logPath.isEmpty()) {
                logPath = basedir + "\\log_" + formattedDT + ".txt";
                Utils.writeParamMapToLog(paramMap, logPath, true);
            }
            if (basename.isBlank() || basename.isEmpty()) {
                basename = "m"+formattedDT;
            }
            try {
                ModelTools.saveModel(model, basedir, basename+"_debug.mph");
            } catch (Exception e1) {
                // TODO: handle exception
                System.out.println(e1.getMessage());
                Utils.writeMsgToLog(e1.getMessage(), logPath, false);
                e1.printStackTrace();
                StringWriter sw1 = new StringWriter();
                PrintWriter pw1 = new PrintWriter(sw1);
                e.printStackTrace(pw1);
                Utils.writeMsgToLog(sw1.toString(), logPath, false);
            }
            
            
            System.out.println(e.getMessage());
            Utils.writeMsgToLog(e.getMessage(), logPath, false);
            e.printStackTrace();
            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            e.printStackTrace(pw);
            Utils.writeMsgToLog(sw.toString(), logPath, false);
        }
    }

    public static void RunUnitCellSweepSym(Map<String, DynamicTypeValue> paramMap, String basedir) {
        try {
            String xsect = (String) paramMap.get("xsect").getValue();
            boolean solveMec = (boolean) paramMap.get("solveMec").getValue();
            boolean solveOpt = (boolean) paramMap.get("solveOpt").getValue();

            if (xsect.equals("rect")) {
                // specify y, z sym
                int[][] symCombi = {{1,1}, {-1,1}, {1,-1}, {-1,-1}};
                for (int[] sym : symCombi) {
                    if (solveMec) {
                        paramMap.put("mecBCy", new IntegerTypeValue(sym[0]));
                        paramMap.put("mecBCz", new IntegerTypeValue(sym[1]));
                    } 
                    if (solveOpt) {
                        paramMap.put("optBCy", new IntegerTypeValue(sym[0]));
                        paramMap.put("optBCz", new IntegerTypeValue(sym[1]));
                    }
                    Simulations.RunUnitCell(paramMap, basedir);
                }
            } else if (xsect.equals("tri")) {
                // specify y sym
                int[] symCombi = {1, -1};
                for (int sym : symCombi) {
                    if (solveMec) {
                        paramMap.put("mecBCy", new IntegerTypeValue(sym));
                        paramMap.put("mecBCz", new IntegerTypeValue(0));
                    } 
                    if (solveOpt) {
                        paramMap.put("optBCy", new IntegerTypeValue(sym));
                        paramMap.put("optBCz", new IntegerTypeValue(0));
                    }
                    Simulations.RunUnitCell(paramMap, basedir);
                }
            }

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Map<String, DynamicTypeValue> pMap = DefaultParams.rectOMCDefaultParams();
        String basedir = "C:\\Users\\cleav\\comsol\\testRunNB20250730";

        RunNanobeam(pMap, basedir);
    }
}
