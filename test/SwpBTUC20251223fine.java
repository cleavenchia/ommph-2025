import java.util.HashMap;
import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class SwpBTUC20251223fine {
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

            // String basedir = "C:\\Users\\cleav\\comsol\\swpBTUC20251225_fine";
            // double[] a_list = {120E-9};
            // double[] th_a_list = {0.65, 0.625, 0.675, 0.7, 0.725, 0.75, 0.775};
            // double[] w_a_list = {0.7, 0.675, 0.725, 0.75, 0.775, 0.8};
            // double[] hx_a_list = {0.65, 0.625, 0.675, 0.7};
            // double[] hy_w_list = {0.15, 0.125, 0.175};

            String basedir = "C:\\Users\\cleav\\comsol\\swpBTUC20251225_fine2";
            double[] a_list = {120E-9};
            double[] th_a_list = {0.5, 0.525, 0.55, 0.575, 0.6, 0.625, 0.65, 0.675, 0.7, 0.725, 0.75, 0.775};
            double[] w_a_list = {0.65, 0.675, 0.7, 0.725, 0.75, 0.775, 0.8, 0.825, 0.85};
            double[] hx_a_list = {0.55, 0.575, 0.6, 0.625, 0.65, 0.675, 0.7, 0.725, 0.75};
            double[] hy_w_list = {0.125, 0.15, 0.175, 0.2, 0.225, 0.25};


            
            
            int si = 0;
            for (double ai : a_list) {
                double ai_nm = ai*1E9;
                for (double th_a : th_a_list) {
                    double th = Math.round(th_a*ai_nm)*1E-9;
                    for (double w_a : w_a_list) {
                        double w = Math.round(w_a*ai_nm)*1E-9;
                        for (double hx_a : hx_a_list) {
                            double hx = Math.round(hx_a*ai_nm)*1E-9;
                            for (double hy_w : hy_w_list) {
                                double wi_nm = w*1E9;
                                double hy = Math.round(hy_w*wi_nm)*1E-9;
                            
                                
                                paramMap.put("a", new DoubleTypeValue(ai));
                                paramMap.put("w", new DoubleTypeValue(w));
                                paramMap.put("hx", new DoubleTypeValue(hx));
                                paramMap.put("hy", new DoubleTypeValue(hy));
                                paramMap.put("th", new DoubleTypeValue(th));
                                System.out.println(String.format("i=%d, th/a=%.2f, w/a=%.2f, hx/a=%.2f, hy/w=%.2f, a=%.0f, t=%.0f, w=%.0f, hx=%.0f, hy=%.0f", si, th_a, w_a, hx_a, hy_w, ai*1E9, th*1E9, w*1E9, hx*1E9, hy*1E9));
                                Simulations.RunUnitCellSweepSym(paramMap, basedir);
                                si++;
                            }
                        }
                    }
                }
            }
            // Simulations.RunUnitCellSweepSym(paramMap, basedir);

            


            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
