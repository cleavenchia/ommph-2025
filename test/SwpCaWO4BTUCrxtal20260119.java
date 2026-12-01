import java.util.HashMap;
import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class SwpCaWO4BTUCrxtal20260119 {
    public static void main(String[] args) {
        try {
            

            // params - define from scratch
            Map<String, DynamicTypeValue> paramMap = new HashMap<>();

            // geometry
            paramMap.put("a", new DoubleTypeValue(1.00E-7));
            paramMap.put("w", new DoubleTypeValue(0.70E-7));
            paramMap.put("hx", new DoubleTypeValue(0.70E-7));
            paramMap.put("hy", new DoubleTypeValue(0.07E-7));
            paramMap.put("th", new DoubleTypeValue(0.60E-7));
            paramMap.put("xsect", new StringTypeValue("rect"));
            paramMap.put("geomType", new StringTypeValue("blocktet"));
            paramMap.put("ntot", new IntegerTypeValue(1));
            paramMap.put("ndef", new IntegerTypeValue(0));
            paramMap.put("holeatctr", new IntegerTypeValue(0));
            paramMap.put("maxdef", new DoubleTypeValue(0.2044));
            paramMap.put("oblong", new DoubleTypeValue(2.1528));
            paramMap.put("tapern", new IntegerTypeValue(3));

            // material
            // paramMap.put("rxtal_deg", new DoubleTypeValue(45.0));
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

            // mec bands - sweep over symmetries
            // // run with base params
            // 
            String basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119_test";

            // basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119\\001";
            // // rotation by theta about [001] axis: alpha = 0, beta = 0, gamma = theta
            // // benchmark with swpCaWO4BTUC_20260115testnewmatv2
            // paramMap.put("rxtalAlpha_deg", new DoubleTypeValue(0.0));
            // paramMap.put("rxtalBeta_deg", new DoubleTypeValue(0.0));
            // paramMap.put("rxtal_deg", new DoubleTypeValue(230.0));
            // paramMap.put("plotMec", new BooleanTypeValue(false));
            // Simulations.RunUnitCellSweepSym(paramMap, basedir);

            // [100] upwards = -90 about y, theta about x local ==> alpha = -90+theta, beta=90, gamma=90
            // [010] upwards: 90 about x, theta about y local ==> alpha = theta, beta=90, gamma=0
            // [001] upwards: theta about z local ==> alpha = 0, beta=0, gamma = theta

            // // sweep angle: 0 to 180 deg
            // paramMap.put("plotMec", new BooleanTypeValue(false));
            // // rotation by theta about [001] axis: alpha = 0, beta = 0, gamma = theta
            // basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119\\001";
            // for (int i=0; i<=180; i+=5) {
            //     Double rotAng = Double.valueOf(i);
            //     System.out.println("rotation by " + rotAng + "deg about [001]");
            //     paramMap.put("rxtalAlpha_deg", new DoubleTypeValue(0.0));
            //     paramMap.put("rxtalBeta_deg", new DoubleTypeValue(0.0));
            //     paramMap.put("rxtal_deg", new DoubleTypeValue(rotAng));
            //     Simulations.RunUnitCellSweepSym(paramMap, basedir);
            // } 
            
            // // rotation by theta about [010] axis: alpha = theta, beta = 90, gamma = 0
            // basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119\\010";
            // for (int i=0; i<=180; i+=5) {
            //     Double rotAng = Double.valueOf(i);
            //     System.out.println("rotation by " + rotAng + "deg about [010]");
            //     paramMap.put("rxtalAlpha_deg", new DoubleTypeValue(rotAng));
            //     paramMap.put("rxtalBeta_deg", new DoubleTypeValue(90.0));
            //     paramMap.put("rxtal_deg", new DoubleTypeValue(0.0));
            //     Simulations.RunUnitCellSweepSym(paramMap, basedir);
            // } 

            // // rotation by theta about [100] axis: alpha = -90+theta, beta = 90, gamma = 90
            // basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119\\100";
            // for (int i=0; i<=180; i+=5) {
            //     Double rotAng = Double.valueOf(i) - 90.0;
            //     System.out.println("rotation by " + rotAng + "deg about [100]");
            //     paramMap.put("rxtalAlpha_deg", new DoubleTypeValue(rotAng));
            //     paramMap.put("rxtalBeta_deg", new DoubleTypeValue(90.0));
            //     paramMap.put("rxtal_deg", new DoubleTypeValue(90.0));
            //     Simulations.RunUnitCellSweepSym(paramMap, basedir);
            // } 

            // // sweep angle: 185 to 360 deg
            // paramMap.put("plotMec", new BooleanTypeValue(false));
            // // rotation by theta about [001] axis: alpha = 0, beta = 0, gamma = theta
            // basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119\\001";
            // for (int i=185; i<=360; i+=5) {
            //     Double rotAng = Double.valueOf(i);
            //     System.out.println("rotation by " + rotAng + "deg about [001]");
            //     paramMap.put("rxtalAlpha_deg", new DoubleTypeValue(0.0));
            //     paramMap.put("rxtalBeta_deg", new DoubleTypeValue(0.0));
            //     paramMap.put("rxtal_deg", new DoubleTypeValue(rotAng));
            //     Simulations.RunUnitCellSweepSym(paramMap, basedir);
            // } 
            
            // // rotation by theta about [010] axis: alpha = theta, beta = 90, gamma = 0
            // basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119\\010";
            // for (int i=185; i<=360; i+=5) {
            //     Double rotAng = Double.valueOf(i);
            //     System.out.println("rotation by " + rotAng + "deg about [010]");
            //     paramMap.put("rxtalAlpha_deg", new DoubleTypeValue(rotAng));
            //     paramMap.put("rxtalBeta_deg", new DoubleTypeValue(90.0));
            //     paramMap.put("rxtal_deg", new DoubleTypeValue(0.0));
            //     Simulations.RunUnitCellSweepSym(paramMap, basedir);
            // } 

            // // rotation by theta about [100] axis: alpha = -90+theta, beta = 90, gamma = 90
            // basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119\\100";
            // for (int i=185; i<=360; i+=5) {
            //     Double rotAng = Double.valueOf(i) - 90.0;
            //     System.out.println("rotation by " + rotAng + "deg about [100]");
            //     paramMap.put("rxtalAlpha_deg", new DoubleTypeValue(rotAng));
            //     paramMap.put("rxtalBeta_deg", new DoubleTypeValue(90.0));
            //     paramMap.put("rxtal_deg", new DoubleTypeValue(90.0));
            //     Simulations.RunUnitCellSweepSym(paramMap, basedir);
            // } 

            // with plots
            System.out.println("with plots:");
            paramMap.put("plotMec", new BooleanTypeValue(true));
            paramMap.put("neigs", new IntegerTypeValue(5));
            
            // [100]: 
            //     # rxAX = -90+theta --> -180+theta
            //     # theta = rxAX + 180
            // [010]:
            //     # rxAX = theta --> 90+theta
            //     # theta = rxAX - 90
            
            for (int i=0; i<=360; i+=15) {
                Double rotAng = Double.valueOf(i);

                basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119plt\\001";
                System.out.println("rotation by " + rotAng + "deg about [001]");
                paramMap.put("rxtalAlpha_deg", new DoubleTypeValue(0.0));
                paramMap.put("rxtalBeta_deg", new DoubleTypeValue(0.0));
                paramMap.put("rxtal_deg", new DoubleTypeValue(rotAng));
                Simulations.RunUnitCellSweepSym(paramMap, basedir);

                // mistake
                // rotAng = 180 --> 90 deg
                // rotAng = 270 --> 180 deg
                // rotAng = 360/0 --> 270 deg
                // rotAng = 90 --> 0 deg
                basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119plt\\010";
                System.out.println("rotation by " + rotAng + "deg about [010]");
                paramMap.put("rxtalAlpha_deg", new DoubleTypeValue(rotAng));
                paramMap.put("rxtalBeta_deg", new DoubleTypeValue(90.0));
                paramMap.put("rxtal_deg", new DoubleTypeValue(0.0));
                Simulations.RunUnitCellSweepSym(paramMap, basedir);

                // mistake
                // rotAng = 180 --> 0 deg
                // rotAng = 270 --> 90 deg
                // rotAng = 360/0 --> 180 deg
                // rotAng = 90 --> 270 deg
                basedir = "C:\\Users\\cleav\\comsol\\swpCaWO4BTUCrxtal20260119plt\\100";
                System.out.println("rotation by " + rotAng + "deg about [100]");
                paramMap.put("rxtalAlpha_deg", new DoubleTypeValue(rotAng));
                paramMap.put("rxtalBeta_deg", new DoubleTypeValue(90.0));
                paramMap.put("rxtal_deg", new DoubleTypeValue(90.0));
                Simulations.RunUnitCellSweepSym(paramMap, basedir);
            } 
            
            

            

            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
