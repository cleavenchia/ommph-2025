import java.util.HashMap;
import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class SwpCaWO4WHUCTri20260304 {
    public static void main(String[] args) {
        try {
            

            // params - define from scratch
            Map<String, DynamicTypeValue> paramMap = new HashMap<>();

            // geometry
            paramMap.put("a", new DoubleTypeValue(77.5E-9));
            paramMap.put("w", new DoubleTypeValue(100.7E-9));
            paramMap.put("hx", new DoubleTypeValue(15.5E-9));
            paramMap.put("hy", new DoubleTypeValue(80.6E-9));
            // paramMap.put("th", new DoubleTypeValue(0.60E-7));
            paramMap.put("theta", new DoubleTypeValue(35.0));
            paramMap.put("xsect", new StringTypeValue("tri"));
            paramMap.put("geomType", new StringTypeValue("elps"));
            paramMap.put("ntot", new IntegerTypeValue(1));
            paramMap.put("ndef", new IntegerTypeValue(0));
            paramMap.put("holeatctr", new IntegerTypeValue(0));
            paramMap.put("maxdef", new DoubleTypeValue(0.2044));
            paramMap.put("oblong", new DoubleTypeValue(2.1528));
            paramMap.put("tapern", new IntegerTypeValue(3));

            // material
            paramMap.put("rxtal_deg", new DoubleTypeValue(70.0));
            paramMap.put("materialName", new StringTypeValue("CaWO4"));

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

            
            // // run with base params
            // String basedir = "D:\\chiac\\testCaWO4WHUCTri20260304";
            // paramMap.put("plotMec", new BooleanTypeValue(true));
            // Simulations.RunUnitCellSweepSym(paramMap, basedir);

            // debug v62 issues?
            int[] meshVals = {5, 4};
            // // bandsmec_tri_20o_CaWO4_rxZ70.0o_a100_w60_hx90_hy18_nt1_my1
            // paramMap.put("a", new DoubleTypeValue(100E-9));
            // paramMap.put("w", new DoubleTypeValue(60E-9));
            // paramMap.put("hx", new DoubleTypeValue(90E-9));
            // paramMap.put("hy", new DoubleTypeValue(18E-9));
            // paramMap.put("theta", new DoubleTypeValue(20.0));

            // // bandsmec_tri_25o_CaWO4_rxZ70.0o_a100_w110_hx90_hy22_nt1_my1
            // paramMap.put("a", new DoubleTypeValue(100E-9));
            // paramMap.put("w", new DoubleTypeValue(110E-9));
            // paramMap.put("hx", new DoubleTypeValue(90E-9));
            // paramMap.put("hy", new DoubleTypeValue(22E-9));
            // paramMap.put("theta", new DoubleTypeValue(25.0));

            // // bandsmec_tri_25o_CaWO4_rxZ70.0o_a100_w140_hx20_hy56_nt1_my1_debug
            // paramMap.put("a", new DoubleTypeValue(100E-9));
            // paramMap.put("w", new DoubleTypeValue(140E-9));
            // paramMap.put("hx", new DoubleTypeValue(20E-9));
            // paramMap.put("hy", new DoubleTypeValue(56E-9));
            // paramMap.put("theta", new DoubleTypeValue(25.0));

            // // bandsmec_tri_20o_CaWO4_rxZ70.0o_a100_w60_hx80_hy18_nt1_my1
            // paramMap.put("a", new DoubleTypeValue(100E-9));
            // paramMap.put("w", new DoubleTypeValue(60E-9));
            // paramMap.put("hx", new DoubleTypeValue(80E-9));
            // paramMap.put("hy", new DoubleTypeValue(18E-9));
            // paramMap.put("theta", new DoubleTypeValue(20.0));

            // String basedir = "D:\\chiac\\debugCaWO4WHUCTri20260304";
            // paramMap.put("plotMec", new BooleanTypeValue(false));
            // for (int mi : meshVals) {
            //     paramMap.put("meshSize", new IntegerTypeValue(mi));
            //     String basedirMesh = basedir + "\\m" + mi;
            //     Simulations.RunUnitCellSweepSym(paramMap, basedirMesh);
            // }

            // run single remaining 25o: [100.   25.    1.1   0.9   0.2]
            // String basedir = "D:\\chiac\\swpCaWO4WHUCTri20260307";
            // paramMap.put("plotMec", new BooleanTypeValue(false));
            // paramMap.put("meshSize", new IntegerTypeValue(4));
            // paramMap.put("a", new DoubleTypeValue(100E-9));
            // paramMap.put("w", new DoubleTypeValue(110E-9));
            // paramMap.put("hx", new DoubleTypeValue(90E-9));
            // paramMap.put("hy", new DoubleTypeValue(22E-9));
            // paramMap.put("theta", new DoubleTypeValue(25.0));
            // Simulations.RunUnitCellSweepSym(paramMap, basedir);

            // param sweep
            String basedir = "D:\\chiac\\swpCaWO4WHUCTri20260307";
            double[] a_list = {100E-9};
            double[] theta_list = {20.0, 25.0, 30.0, 35.0, 40.0, 45.0, 50.0, 55.0, 60.0, 65.0, 70.0};
            // double[] w_a_list = {0.6, 0.7, 0.8, 0.9, 1.0, 1.1, 1.2, 1.3, 1.4};
            double[] w_a_list = {0.5, 0.4, 0.3, 0.2};
            double[] hx_a_list = {0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9};
            double[] hy_w_list = {0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9};
            paramMap.put("plotMec", new BooleanTypeValue(false));

            int si = 0;
            for (double ai : a_list) {
                double ai_nm = ai*1E9;
                for (double w_a : w_a_list) {
                    // double th = Math.round(th_a*ai_nm)*1E-9;
                    double w = Math.round(w_a*ai_nm)*1E-9;
                    for (double theta : theta_list) {
                        
                        for (double hx_a : hx_a_list) {
                            double hx = Math.round(hx_a*ai_nm)*1E-9;
                            for (double hy_w : hy_w_list) {
                                double wi_nm = w*1E9;
                                double hy = Math.round(hy_w*wi_nm)*1E-9;
                            
                                
                                paramMap.put("a", new DoubleTypeValue(ai));
                                paramMap.put("w", new DoubleTypeValue(w));
                                paramMap.put("hx", new DoubleTypeValue(hx));
                                paramMap.put("hy", new DoubleTypeValue(hy));
                                paramMap.put("theta", new DoubleTypeValue(theta));
                                System.out.println(String.format("i=%d, theta=%.0f, w/a=%.2f, hx/a=%.2f, hy/w=%.2f, a=%.0f, w=%.0f, hx=%.0f, hy=%.0f", si, theta, w_a, hx_a, hy_w, ai*1E9, w*1E9, hx*1E9, hy*1E9));
                                
                                // meshing
                                // paramMap.put("meshSize", new IntegerTypeValue(4));
                                // if (hx_a > 0.7 || hy_w > 0.7 ) {
                                //     if (theta < 30 && theta >= 24) {
                                //         paramMap.put("meshSize", new IntegerTypeValue(3));
                                //     } else if (theta < 25) {
                                //         paramMap.put("meshSize", new IntegerTypeValue(2));
                                //     } else {
                                //         paramMap.put("meshSize", new IntegerTypeValue(4));
                                //     }
                                // } else {
                                //     paramMap.put("meshSize", new IntegerTypeValue(5));
                                // }
                                paramMap.put("meshSize", new IntegerTypeValue(4));
                                Simulations.RunUnitCellSweepSym(paramMap, basedir);
                                si++;
                            }
                        }
                    }
                }
            }
            

            


            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
