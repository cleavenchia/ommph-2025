import java.util.HashMap;
import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class SwpBTUC20251226var {
    public static void main(String[] args) {
        try {
            // String basedir = "C:\\Users\\cleav\\comsol\\swpBTUC20251223_fine";

            // params - define from scratch
            Map<String, DynamicTypeValue> paramMap = new HashMap<>();

            // geometry
            paramMap.put("a", new DoubleTypeValue(1.30E-7));
            paramMap.put("w", new DoubleTypeValue(0.90E-7));
            paramMap.put("hx", new DoubleTypeValue(0.96E-7));
            paramMap.put("hy", new DoubleTypeValue(0.20E-7));
            paramMap.put("th", new DoubleTypeValue(0.70E-7));
            paramMap.put("xsect", new StringTypeValue("rect"));
            paramMap.put("geomType", new StringTypeValue("blocktet"));
            paramMap.put("ntot", new IntegerTypeValue(1));
            paramMap.put("ndef", new IntegerTypeValue(0));
            paramMap.put("holeatctr", new IntegerTypeValue(0));
            paramMap.put("maxdef", new DoubleTypeValue(0.2044));
            paramMap.put("oblong", new DoubleTypeValue(2.1528));
            paramMap.put("tapern", new IntegerTypeValue(3));

            // material
            paramMap.put("rxtal_deg", new DoubleTypeValue(45.0));
            paramMap.put("materialName", new StringTypeValue("diamond"));

            // simulation and plot options
            paramMap.put("meshSize", new IntegerTypeValue(5));
            paramMap.put("nkpts", new IntegerTypeValue(10));
            // paramMap.put("oSolvType", new StringTypeValue("iterative"));
            paramMap.put("solveMec", new BooleanTypeValue(true));
            paramMap.put("solveOpt", new BooleanTypeValue(false));

            // paramMap.put("calcGOM", new BooleanTypeValue(false));
            // paramMap.put("calcSiV", new BooleanTypeValue(false));
            
            paramMap.put("plotMec", new BooleanTypeValue(false));
            paramMap.put("plotOpt", new BooleanTypeValue(false));
            paramMap.put("plotSiV", new BooleanTypeValue(false));


            // mec BCs: x,y,z = (1,1,1) for nanobeam
            paramMap.put("mechFreq", new DoubleTypeValue(0.0));
            paramMap.put("mecBCx", new IntegerTypeValue(9));
            paramMap.put("mecBCy", new IntegerTypeValue(1));
            paramMap.put("mecBCz", new IntegerTypeValue(1));
            paramMap.put("neigs", new IntegerTypeValue(10));

            // // opt BCs: x,y,z = (-1,-1,1) for holeinctr, TE-like mode
            // // opt BCs: x,y,z = ( 1,-1,1) for not holeinctr, TE-like mode
            // paramMap.put("optWvl", new DoubleTypeValue(1550E-9));
            // paramMap.put("optBCx", new IntegerTypeValue(-1));
            // paramMap.put("optBCy", new IntegerTypeValue(-1));
            // paramMap.put("optBCz", new IntegerTypeValue(1));
            // paramMap.put("neigsE", new IntegerTypeValue(1));

            
            String[] mPltExprs = {};
            // String[] oPltExprs = {"normE", "Ey", "Ez"};
            // String[] pltSiVOris = {"111", "m111"};  // {"111", "m111", "1m11", "m1m11"} allowed
            // paramMap.put("pltSiVOris", new StrArrayTypeValue(pltSiVOris));
            paramMap.put("mPltExprs", new StrArrayTypeValue(mPltExprs));
            // paramMap.put("oPltExprs", new StrArrayTypeValue(oPltExprs));

            // mec bands - sweep over symmetries
            // // run with base params
            // Simulations.RunUnitCellSweepSym(paramMap, basedir);

            // param sweep
            // double[] a_list = {110E-9, 120E-9, 130E-9, 140E-9, 150E-9};
            // String basedir = "C:\\Users\\cleav\\comsol\\swpBTUC20251223_fine";
            // double[] a_list = {120E-9};
            // double[] th_a_list = {0.5, 0.55, 0.6, 0.65, 0.7, 0.75};
            // double[] w_a_list = {0.65, 0.7, 0.75, 0.8, 0.85};
            // double[] hx_a_list = {0.55, 0.6, 0.65, 0.7, 0.75};
            // double[] hy_w_list = {0.15, 0.2, 0.25};

            // default params
            double[] a_list0 = {120E-9};
            double[] th_list0 = {87E-9};
            double[] w_list0 = {90E-9};
            double[] hx_a_list0 = {0.7};
            double[] hy_list0 = {11E-9};

            // sweeps
            double[] a_listS = {90E-9, 100E-9, 110E-9, 120E-9, 130E-9, 140E-9, 150E-9};
            double[] th_listS = {75E-9, 80E-9, 85E-9, 87E-9, 90E-9, 95E-9, 100E-9};
            double[] w_listS = {75E-9, 80E-9, 85E-9, 90E-9, 95E-9, 100E-9};
            double[] hx_a_listS = {0.55, 0.5, 0.6, 0.65, 0.7, 0.75, 0.8, 0.85};
            double[] hy_listS = {10E-9, 11E-9, 12E-9, 13E-9, 14E-9, 15E-9};
            
            String basedir = "C:\\Users\\cleav\\comsol\\swpBTUC20251226_varth";
            int si = 0;
            // for (double ai : a_list0) {
            //     double ai_nm = ai*1E9;
            //     for (double th : th_listS) {
            //         // double th = Math.round(th_a*ai_nm)*1E-9;
            //         for (double w : w_list0) {
            //             // double w = Math.round(w_a*ai_nm)*1E-9;
            //             for (double hx_a : hx_a_list0) {
            //                 double hx = Math.round(hx_a*ai_nm)*1E-9;
            //                 for (double hy : hy_list0) {
            //                     // double wi_nm = w*1E9;
            //                     // double hy = Math.round(hy_w*wi_nm)*1E-9;
                            
            //                     paramMap.put("a", new DoubleTypeValue(ai));
            //                     paramMap.put("w", new DoubleTypeValue(w));
            //                     paramMap.put("hx", new DoubleTypeValue(hx));
            //                     paramMap.put("hy", new DoubleTypeValue(hy));
            //                     paramMap.put("th", new DoubleTypeValue(th));
            //                     System.out.println(String.format("i=%d, a=%.0f, t=%.0f, w=%.0f, hx=%.0f, hy=%.0f", si, ai*1E9, th*1E9, w*1E9, hx*1E9, hy*1E9));
            //                     Simulations.RunUnitCellSweepSym(paramMap, basedir);
            //                     si++;
            //                 }
            //             }
            //         }
            //     }
            // }

            // basedir = "C:\\Users\\cleav\\comsol\\swpBTUC20251226_varw";
            // si = 0;
            // for (double ai : a_list0) {
            //     double ai_nm = ai*1E9;
            //     for (double th : th_list0) {
            //         // double th = Math.round(th_a*ai_nm)*1E-9;
            //         for (double w : w_listS) {
            //             // double w = Math.round(w_a*ai_nm)*1E-9;
            //             for (double hx_a : hx_a_list0) {
            //                 double hx = Math.round(hx_a*ai_nm)*1E-9;
            //                 for (double hy : hy_list0) {
            //                     // double wi_nm = w*1E9;
            //                     // double hy = Math.round(hy_w*wi_nm)*1E-9;
                            
            //                     paramMap.put("a", new DoubleTypeValue(ai));
            //                     paramMap.put("w", new DoubleTypeValue(w));
            //                     paramMap.put("hx", new DoubleTypeValue(hx));
            //                     paramMap.put("hy", new DoubleTypeValue(hy));
            //                     paramMap.put("th", new DoubleTypeValue(th));
            //                     System.out.println(String.format("i=%d, a=%.0f, t=%.0f, w=%.0f, hx=%.0f, hy=%.0f", si, ai*1E9, th*1E9, w*1E9, hx*1E9, hy*1E9));
            //                     Simulations.RunUnitCellSweepSym(paramMap, basedir);
            //                     si++;
            //                 }
            //             }
            //         }
            //     }
            // }

            basedir = "C:\\Users\\cleav\\comsol\\swpBTUC20251226_varhx";
            si = 0;
            for (double ai : a_list0) {
                double ai_nm = ai*1E9;
                for (double th : th_list0) {
                    // double th = Math.round(th_a*ai_nm)*1E-9;
                    for (double w : w_list0) {
                        // double w = Math.round(w_a*ai_nm)*1E-9;
                        for (double hx_a : hx_a_listS) {
                            double hx = Math.round(hx_a*ai_nm)*1E-9;
                            for (double hy : hy_list0) {
                                // double wi_nm = w*1E9;
                                // double hy = Math.round(hy_w*wi_nm)*1E-9;
                            
                                paramMap.put("a", new DoubleTypeValue(ai));
                                paramMap.put("w", new DoubleTypeValue(w));
                                paramMap.put("hx", new DoubleTypeValue(hx));
                                paramMap.put("hy", new DoubleTypeValue(hy));
                                paramMap.put("th", new DoubleTypeValue(th));
                                System.out.println(String.format("i=%d, a=%.0f, t=%.0f, w=%.0f, hx=%.0f, hy=%.0f", si, ai*1E9, th*1E9, w*1E9, hx*1E9, hy*1E9));
                                Simulations.RunUnitCellSweepSym(paramMap, basedir);
                                si++;
                            }
                        }
                    }
                }
            }

            // basedir = "C:\\Users\\cleav\\comsol\\swpBTUC20251226_varhy";
            // si = 0;
            // for (double ai : a_list0) {
            //     double ai_nm = ai*1E9;
            //     for (double th : th_list0) {
            //         // double th = Math.round(th_a*ai_nm)*1E-9;
            //         for (double w : w_list0) {
            //             // double w = Math.round(w_a*ai_nm)*1E-9;
            //             for (double hx_a : hx_a_list0) {
            //                 double hx = Math.round(hx_a*ai_nm)*1E-9;
            //                 for (double hy : hy_listS) {
            //                     // double wi_nm = w*1E9;
            //                     // double hy = Math.round(hy_w*wi_nm)*1E-9;
                            
            //                     paramMap.put("a", new DoubleTypeValue(ai));
            //                     paramMap.put("w", new DoubleTypeValue(w));
            //                     paramMap.put("hx", new DoubleTypeValue(hx));
            //                     paramMap.put("hy", new DoubleTypeValue(hy));
            //                     paramMap.put("th", new DoubleTypeValue(th));
            //                     System.out.println(String.format("i=%d, a=%.0f, t=%.0f, w=%.0f, hx=%.0f, hy=%.0f", si, ai*1E9, th*1E9, w*1E9, hx*1E9, hy*1E9));
            //                     Simulations.RunUnitCellSweepSym(paramMap, basedir);
            //                     si++;
            //                 }
            //             }
            //         }
            //     }
            // }

            // basedir = "C:\\Users\\cleav\\comsol\\swpBTUC20251226_vara";
            // si = 0;
            // for (double ai : a_listS) {
            //     double ai_nm = ai*1E9;
            //     for (double th : th_list0) {
            //         // double th = Math.round(th_a*ai_nm)*1E-9;
            //         for (double w : w_list0) {
            //             // double w = Math.round(w_a*ai_nm)*1E-9;
            //             for (double hx_a : hx_a_list0) {
            //                 double hx = Math.round(hx_a*ai_nm)*1E-9;
            //                 for (double hy : hy_list0) {
            //                     // double wi_nm = w*1E9;
            //                     // double hy = Math.round(hy_w*wi_nm)*1E-9;
                            
            //                     paramMap.put("a", new DoubleTypeValue(ai));
            //                     paramMap.put("w", new DoubleTypeValue(w));
            //                     paramMap.put("hx", new DoubleTypeValue(hx));
            //                     paramMap.put("hy", new DoubleTypeValue(hy));
            //                     paramMap.put("th", new DoubleTypeValue(th));
            //                     System.out.println(String.format("i=%d, a=%.0f, t=%.0f, w=%.0f, hx=%.0f, hy=%.0f", si, ai*1E9, th*1E9, w*1E9, hx*1E9, hy*1E9));
            //                     // Simulations.RunUnitCellSweepSym(paramMap, basedir);
            //                     si++;
            //                 }
            //             }
            //         }
            //     }
            // }
            // Simulations.RunUnitCellSweepSym(paramMap, basedir);

            


            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
