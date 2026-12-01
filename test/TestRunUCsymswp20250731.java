import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestRunUCsymswp20250731 {
    public static void main(String[] args) {
        try {
            String basedir = "C:\\Users\\cleav\\comsol\\testSim1UC20251218";

            // rect - load params, or define from scratch
            Map<String, DynamicTypeValue> rectOMCpMap = DefaultParams.rectOMCDefaultParams();

            // mec bands - set values
            rectOMCpMap.put("nkpts", new IntegerTypeValue(4));
            rectOMCpMap.put("neigs", new IntegerTypeValue(10));
            rectOMCpMap.put("solveMec", new BooleanTypeValue(true));
            rectOMCpMap.put("solveOpt", new BooleanTypeValue(false));

            // mec bands - sweep over symmetries
            Simulations.RunUnitCellSweepSym(rectOMCpMap, basedir);

            // // opt bands - set values
            // rectOMCpMap.put("nkpts", new IntegerTypeValue(4));
            // rectOMCpMap.put("neigsE", new IntegerTypeValue(2));
            // rectOMCpMap.put("solveMec", new BooleanTypeValue(false));
            // rectOMCpMap.put("solveOpt", new BooleanTypeValue(true));

            // // opt bands - sweep over symmetries
            // Simulations.RunUnitCellSweepSym(rectOMCpMap, basedir);
            

            // // tri - load params, or define from scratch
            // Map<String, DynamicTypeValue> triOMCpMap = DefaultParams.triOMCDefaultParams();

            // // mec bands - set values
            // triOMCpMap.put("nkpts", new IntegerTypeValue(4));
            // triOMCpMap.put("neigs", new IntegerTypeValue(10));
            // triOMCpMap.put("solveMec", new BooleanTypeValue(true));
            // triOMCpMap.put("solveOpt", new BooleanTypeValue(false));

            // // mec bands - sweep over symmetries
            // Simulations.RunUnitCellSweepSym(triOMCpMap, basedir);

            // // opt bands - set values
            // triOMCpMap.put("nkpts", new IntegerTypeValue(4));
            // triOMCpMap.put("neigsE", new IntegerTypeValue(2));
            // triOMCpMap.put("solveMec", new BooleanTypeValue(false));
            // triOMCpMap.put("solveOpt", new BooleanTypeValue(true));

            // // opt bands - sweep over symmetries
            // Simulations.RunUnitCellSweepSym(triOMCpMap, basedir);


            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
