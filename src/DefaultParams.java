import java.util.*;

public class DefaultParams {
    public static Map<String, DynamicTypeValue> rectOMCDefaultParams() {
        Map<String, DynamicTypeValue> paramMap = new HashMap<>();

        // geometry
        paramMap.put("a", new DoubleTypeValue(5.58E-7));
        paramMap.put("w", new DoubleTypeValue(7.63E-7));
        paramMap.put("hx", new DoubleTypeValue(1.90E-7));
        paramMap.put("hy", new DoubleTypeValue(5.91E-7));
        paramMap.put("th", new DoubleTypeValue(3.44E-7));
        paramMap.put("xsect", new StringTypeValue("rect"));
        paramMap.put("ntot", new IntegerTypeValue(18));
        paramMap.put("ndef", new IntegerTypeValue(8));
        paramMap.put("holeatctr", new IntegerTypeValue(1));
        paramMap.put("maxdef", new DoubleTypeValue(0.2044));
        paramMap.put("oblong", new DoubleTypeValue(2.1528));
        paramMap.put("tapern", new IntegerTypeValue(3));

        // material
        paramMap.put("rxtal_deg", new DoubleTypeValue(45.0));

        // simulation and plot options
        paramMap.put("meshSize", new IntegerTypeValue(4));
        paramMap.put("oSolvType", new StringTypeValue("iterative"));
        paramMap.put("solveMec", new BooleanTypeValue(true));
        paramMap.put("solveOpt", new BooleanTypeValue(true));

        paramMap.put("calcGOM", new BooleanTypeValue(true));
        paramMap.put("calcSiV", new BooleanTypeValue(true));
        
        paramMap.put("plotMec", new BooleanTypeValue(true));
        paramMap.put("plotOpt", new BooleanTypeValue(true));
        paramMap.put("plotSiV", new BooleanTypeValue(true));


        // mec BCs: x,y,z = (1,1,1) for nanobeam
        paramMap.put("mechFreq", new DoubleTypeValue(8E9));
        paramMap.put("mecBCx", new IntegerTypeValue(1));
        paramMap.put("mecBCy", new IntegerTypeValue(1));
        paramMap.put("mecBCz", new IntegerTypeValue(1));
        paramMap.put("neigs", new IntegerTypeValue(10));

        // opt BCs: x,y,z = (-1,-1,1) for holeinctr, TE-like mode
        // opt BCs: x,y,z = ( 1,-1,1) for not holeinctr, TE-like mode
        paramMap.put("optWvl", new DoubleTypeValue(1550E-9));
        paramMap.put("optBCx", new IntegerTypeValue(-1));
        paramMap.put("optBCy", new IntegerTypeValue(-1));
        paramMap.put("optBCz", new IntegerTypeValue(1));
        paramMap.put("neigsE", new IntegerTypeValue(1));

        
        String[] mPltExprs = {"v", "eYY"};
        String[] oPltExprs = {"normE", "Ey", "Ez"};
        String[] pltSiVOris = {"111", "m111"};  // {"111", "m111", "1m11", "m1m11"} allowed
        paramMap.put("pltSiVOris", new StrArrayTypeValue(pltSiVOris));
        paramMap.put("mPltExprs", new StrArrayTypeValue(mPltExprs));
        paramMap.put("oPltExprs", new StrArrayTypeValue(oPltExprs));

        return paramMap;
    }

    public static Map<String, DynamicTypeValue> triOMCDefaultParams() {
        Map<String, DynamicTypeValue> paramMap = new HashMap<>();

        // geometry
        paramMap.put("a", new DoubleTypeValue(5.80E-7));
        paramMap.put("w", new DoubleTypeValue(9.29E-7));
        paramMap.put("hx", new DoubleTypeValue(2.50E-7));
        paramMap.put("hy", new DoubleTypeValue(5.90E-7));
        paramMap.put("theta", new DoubleTypeValue(35.0));
        paramMap.put("xsect", new StringTypeValue("tri"));
        paramMap.put("ntot", new IntegerTypeValue(14));
        paramMap.put("ndef", new IntegerTypeValue(7));
        paramMap.put("holeatctr", new IntegerTypeValue(1));
        paramMap.put("maxdef", new DoubleTypeValue(0.2));
        paramMap.put("oblong", new DoubleTypeValue(2.2));
        paramMap.put("tapern", new IntegerTypeValue(2));

        // material
        paramMap.put("rxtal_deg", new DoubleTypeValue(45.0));

        // simulation and plot options
        paramMap.put("meshSize", new IntegerTypeValue(4));
        paramMap.put("oSolvType", new StringTypeValue("iterative"));
        paramMap.put("solveMec", new BooleanTypeValue(true));
        paramMap.put("solveOpt", new BooleanTypeValue(true));

        paramMap.put("calcGOM", new BooleanTypeValue(true));
        paramMap.put("calcSiV", new BooleanTypeValue(true));
        
        paramMap.put("plotMec", new BooleanTypeValue(true));
        paramMap.put("plotOpt", new BooleanTypeValue(true));
        paramMap.put("plotSiV", new BooleanTypeValue(true));


        // mec BCs: x,y,z = (1,1,1) for nanobeam
        paramMap.put("mechFreq", new DoubleTypeValue(6E9));
        paramMap.put("mecBCx", new IntegerTypeValue(1));
        paramMap.put("mecBCy", new IntegerTypeValue(1));
        paramMap.put("mecBCz", new IntegerTypeValue(0));
        paramMap.put("neigs", new IntegerTypeValue(10));

        // opt BCs: x,y,z = (-1,-1,1) for holeinctr, TE-like mode
        // opt BCs: x,y,z = ( 1,-1,1) for not holeinctr, TE-like mode
        paramMap.put("optWvl", new DoubleTypeValue(1550E-9));
        paramMap.put("optBCx", new IntegerTypeValue(-1));
        paramMap.put("optBCy", new IntegerTypeValue(-1));
        paramMap.put("optBCz", new IntegerTypeValue(0));
        paramMap.put("neigsE", new IntegerTypeValue(1));

        
        String[] mPltExprs = {"v", "eYY"};
        String[] oPltExprs = {"normE", "Ey", "Ez"};
        String[] pltSiVOris = {"111", "m111"};  // {"111", "m111", "1m11", "m1m11"} allowed
        paramMap.put("pltSiVOris", new StrArrayTypeValue(pltSiVOris));
        paramMap.put("mPltExprs", new StrArrayTypeValue(mPltExprs));
        paramMap.put("oPltExprs", new StrArrayTypeValue(oPltExprs));
        
        return paramMap;
    }

    public static Map<String, DynamicTypeValue> blockTetASN() {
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
        paramMap.put("maxdef", new DoubleTypeValue(0.2));
        paramMap.put("oblong", new DoubleTypeValue(2.2));
        paramMap.put("tapern", new IntegerTypeValue(2));

        // material
        paramMap.put("rxtal_deg", new DoubleTypeValue(45.0));
        paramMap.put("materialName", new StringTypeValue("silicon110"));

        // simulation and plot options
        paramMap.put("meshSize", new IntegerTypeValue(5));
        paramMap.put("oSolvType", new StringTypeValue("iterative"));
        paramMap.put("solveMec", new BooleanTypeValue(true));
        paramMap.put("solveOpt", new BooleanTypeValue(true));

        paramMap.put("calcGOM", new BooleanTypeValue(true));
        paramMap.put("calcSiV", new BooleanTypeValue(true));
        
        paramMap.put("plotMec", new BooleanTypeValue(true));
        paramMap.put("plotOpt", new BooleanTypeValue(true));
        paramMap.put("plotSiV", new BooleanTypeValue(true));


        // mec BCs: x,y,z = (1,1,1) for nanobeam
        paramMap.put("mechFreq", new DoubleTypeValue(6E9));
        paramMap.put("mecBCx", new IntegerTypeValue(1));
        paramMap.put("mecBCy", new IntegerTypeValue(1));
        paramMap.put("mecBCz", new IntegerTypeValue(0));
        paramMap.put("neigs", new IntegerTypeValue(10));

        // opt BCs: x,y,z = (-1,-1,1) for holeinctr, TE-like mode
        // opt BCs: x,y,z = ( 1,-1,1) for not holeinctr, TE-like mode
        paramMap.put("optWvl", new DoubleTypeValue(1550E-9));
        paramMap.put("optBCx", new IntegerTypeValue(-1));
        paramMap.put("optBCy", new IntegerTypeValue(-1));
        paramMap.put("optBCz", new IntegerTypeValue(0));
        paramMap.put("neigsE", new IntegerTypeValue(1));

        
        String[] mPltExprs = {"v", "eYY"};
        String[] oPltExprs = {"normE", "Ey", "Ez"};
        String[] pltSiVOris = {"111", "m111"};  // {"111", "m111", "1m11", "m1m11"} allowed
        paramMap.put("pltSiVOris", new StrArrayTypeValue(pltSiVOris));
        paramMap.put("mPltExprs", new StrArrayTypeValue(mPltExprs));
        paramMap.put("oPltExprs", new StrArrayTypeValue(oPltExprs));
        
        return paramMap;
    }

    public static Map<String, DynamicTypeValue> blockTetDiaKK() {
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
        paramMap.put("maxdef", new DoubleTypeValue(0.2));
        paramMap.put("oblong", new DoubleTypeValue(2.2));
        paramMap.put("tapern", new IntegerTypeValue(2));

        // material
        paramMap.put("rxtal_deg", new DoubleTypeValue(45.0));
        paramMap.put("materialName", new StringTypeValue("silicon110"));

        // simulation and plot options
        paramMap.put("meshSize", new IntegerTypeValue(5));
        paramMap.put("oSolvType", new StringTypeValue("iterative"));
        paramMap.put("solveMec", new BooleanTypeValue(true));
        paramMap.put("solveOpt", new BooleanTypeValue(true));

        paramMap.put("calcGOM", new BooleanTypeValue(true));
        paramMap.put("calcSiV", new BooleanTypeValue(true));
        
        paramMap.put("plotMec", new BooleanTypeValue(true));
        paramMap.put("plotOpt", new BooleanTypeValue(true));
        paramMap.put("plotSiV", new BooleanTypeValue(true));


        // mec BCs: x,y,z = (1,1,1) for nanobeam
        paramMap.put("mechFreq", new DoubleTypeValue(6E9));
        paramMap.put("mecBCx", new IntegerTypeValue(1));
        paramMap.put("mecBCy", new IntegerTypeValue(1));
        paramMap.put("mecBCz", new IntegerTypeValue(0));
        paramMap.put("neigs", new IntegerTypeValue(10));

        // opt BCs: x,y,z = (-1,-1,1) for holeinctr, TE-like mode
        // opt BCs: x,y,z = ( 1,-1,1) for not holeinctr, TE-like mode
        paramMap.put("optWvl", new DoubleTypeValue(1550E-9));
        paramMap.put("optBCx", new IntegerTypeValue(-1));
        paramMap.put("optBCy", new IntegerTypeValue(-1));
        paramMap.put("optBCz", new IntegerTypeValue(0));
        paramMap.put("neigsE", new IntegerTypeValue(1));

        
        String[] mPltExprs = {"v", "eYY"};
        String[] oPltExprs = {"normE", "Ey", "Ez"};
        String[] pltSiVOris = {"111", "m111"};  // {"111", "m111", "1m11", "m1m11"} allowed
        paramMap.put("pltSiVOris", new StrArrayTypeValue(pltSiVOris));
        paramMap.put("mPltExprs", new StrArrayTypeValue(mPltExprs));
        paramMap.put("oPltExprs", new StrArrayTypeValue(oPltExprs));
        
        return paramMap;
    }
    

    private static void symSecDispLUT(){
        // LUT to get prefactor for displacement for specified symmetry sector
        // indexed by [si][di] 
        // where si = 0,...,7 are sector indices corresponding to XpYpZp,...,XmYmZm
        // and di = 0,1,2 corresponds to u, v, w-compts of displacement
        // return new String[][] { {"", "", ""},                               // XpYpZp
        //                         {       "pz",        "pz",       "-pz"},    // XpYpZm
        //                         {    "py"   ,    "-py",        "py"   },    // XpYmZp
        //                         {    "py*pz",    "-py*pz",    "-py*pz"},    // XpYmZm
        //                         {"-px"      ,  "px",        "px"      },    // XmYpZp
        //                         {"-px*pz"   ,  "px*pz"   , "-px*pz"   },    // XmYpZm
        //                         {"-px*py"   , "-px*py"   , " px*py"   },    // XmYmZp
        //                         {"-px*py*pz", "-px*py*pz", "-px*py*pz"}};   // XmYmZm
    }

    private static void symSecStrainLUT(){
        // LUT to get prefactor for strain for specified symmetry sector
        // indexed by [si][vi] 
        // where si = 0,...,7 are sector indices corresponding to XpYpZp,...,XmYmZm
        // and vi = 0,...,5 corresponds to Voigt compts of strain (eXX, eYY, eZZ, eYZ, eXZ, eXY)

        // target output:
        // sec            eXX         eYY         eZZ        eYZ        eXZ        eXY
        // ---------------------------------------------------------------------------
        // XpYpZp         (1)         (1)         (1)        (1)        (1)        (1)
        // XpYpZm          pz          pz          pz        -pz        -pz         pz
        // XpYmZp       py          py          py        -py         py        -py   
        // XpYmZm       py*pz       py*pz       py*pz      py*pz     -py*pz     -py*pz
        // XmYpZp    px*         px*         px*        px*       -px*       -px*     
        // XmYpZm    px*   pz    px*   pz    px*   pz  -px*   pz   px*   pz  -px*   pz
        // XmYmZp    px*py       px*py       px*py     -px*py     -px*py      px*py   
        // XmYmZm    px*py*pz    px*py*pz    px*py*pz   px*py*pz   px*py*pz   px*py*pz
        // ---------------------------------------------------------------------------
    }

    public static void main(String[] args) {
        Map<String, DynamicTypeValue> pMap = rectOMCDefaultParams();
        pMap.forEach((k, v) -> System.out.println(k + " = " + v.description()));
        System.out.println("");
        pMap.forEach((k, v) -> System.out.println(k + " = " + v.getValue()));

        symSecDispLUT();
        symSecStrainLUT();
    }
}
