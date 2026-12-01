import java.util.HashMap;
import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestSimUC20251217 {
    public static void main(String[] args) {
        try {
            String basedir = "C:\\Users\\cleav\\comsol\\testSim1UC20251217";

            // params - define from scratch
            Map<String, DynamicTypeValue> paramMap = new HashMap<>();

            // geometry
            paramMap.put("a", new DoubleTypeValue(5.00E-7));
            paramMap.put("w", new DoubleTypeValue(5.00E-7));
            paramMap.put("hx", new DoubleTypeValue(4.00E-7));
            paramMap.put("hy", new DoubleTypeValue(1.00E-7));
            paramMap.put("th", new DoubleTypeValue(2.20E-7));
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
            paramMap.put("materialName", new StringTypeValue("silicon110"));

            // simulation and plot options
            paramMap.put("meshSize", new IntegerTypeValue(4));
            paramMap.put("nkpts", new IntegerTypeValue(10));
            // paramMap.put("oSolvType", new StringTypeValue("iterative"));
            paramMap.put("solveMec", new BooleanTypeValue(true));
            paramMap.put("solveOpt", new BooleanTypeValue(false));

            // paramMap.put("calcGOM", new BooleanTypeValue(false));
            // paramMap.put("calcSiV", new BooleanTypeValue(false));
            
            paramMap.put("plotMec", new BooleanTypeValue(true));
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
            Simulations.RunUnitCellSweepSym(paramMap, basedir);

            


            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
