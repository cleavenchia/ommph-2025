import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestSimulationsRunNBUC20250731 {
    public static void main(String[] args) {
        try {
            String basedir = "";

            // ================================================================
            // test NB
            basedir = "C:\\Users\\cleav\\comsol\\testRunNB20250731";

            // // rect OMC, run from scratch
            Map<String, DynamicTypeValue> rectOMCpMap = DefaultParams.rectOMCDefaultParams();
            // Simulations.RunNanobeam(rectOMCpMap, basedir);

            // // rect OMC, run from solved
            Simulations.RunNanobeam(rectOMCpMap, basedir);

            // // tri OMC, run from scratch
            Map<String, DynamicTypeValue> triOMCpMap = DefaultParams.triOMCDefaultParams();
            // Simulations.RunNanobeam(triOMCpMap, basedir);

            // // tri OMC, run from solved
            // Simulations.RunNanobeam(triOMCpMap, basedir);


            // ================================================================
            // // test UC
            // basedir = "C:\\Users\\cleav\\comsol\\testRunUC20250731";

            // // rect - load params, or define from scratch
            // rectOMCpMap = DefaultParams.rectOMCDefaultParams();

            // // mec bands - set values
            // rectOMCpMap.put("nkpts", new IntegerTypeValue(4));
            // rectOMCpMap.put("neigs", new IntegerTypeValue(10));
            // rectOMCpMap.put("solveMec", new BooleanTypeValue(true));
            // rectOMCpMap.put("solveOpt", new BooleanTypeValue(false));

            // // mec bands - create new model and solve
            // Simulations.RunUnitCell(rectOMCpMap, basedir);

            // // rerun mec bands - load from solved
            // Simulations.RunUnitCell(rectOMCpMap, basedir);

            // // opt bands - set values
            // rectOMCpMap.put("nkpts", new IntegerTypeValue(4));
            // rectOMCpMap.put("neigsE", new IntegerTypeValue(3));
            // rectOMCpMap.put("solveMec", new BooleanTypeValue(false));
            // rectOMCpMap.put("solveOpt", new BooleanTypeValue(true));

            // // opt bands - create new model and solve
            // Simulations.RunUnitCell(rectOMCpMap, basedir);

            // // opt bands - load from solved
            // Simulations.RunUnitCell(rectOMCpMap, basedir);
            

            // // tri - load params, or define from scratch
            // triOMCpMap = DefaultParams.triOMCDefaultParams();

            // // mec bands - set values
            // triOMCpMap.put("nkpts", new IntegerTypeValue(4));
            // triOMCpMap.put("neigs", new IntegerTypeValue(10));
            // triOMCpMap.put("solveMec", new BooleanTypeValue(true));
            // triOMCpMap.put("solveOpt", new BooleanTypeValue(false));

            // // mec bands - create new model and solve
            // Simulations.RunUnitCell(triOMCpMap, basedir);

            // // rerun mec bands - load from solved
            // Simulations.RunUnitCell(triOMCpMap, basedir);

            // // opt bands - set values
            // triOMCpMap.put("nkpts", new IntegerTypeValue(4));
            // triOMCpMap.put("neigsE", new IntegerTypeValue(3));
            // triOMCpMap.put("solveMec", new BooleanTypeValue(false));
            // triOMCpMap.put("solveOpt", new BooleanTypeValue(true));

            // // opt bands - create new model and solve
            // Simulations.RunUnitCell(triOMCpMap, basedir);

            // // opt bands - load from solved
            // Simulations.RunUnitCell(triOMCpMap, basedir);

            // // ================================================================
            // // test sweep
            // basedir = "C:\\Users\\cleav\\comsol\\testRunUC20250731";

            // // rect - load params, or define from scratch
            // rectOMCpMap = DefaultParams.rectOMCDefaultParams();

            // // mec bands - set values
            // rectOMCpMap.put("nkpts", new IntegerTypeValue(4));
            // rectOMCpMap.put("neigs", new IntegerTypeValue(10));
            // rectOMCpMap.put("solveMec", new BooleanTypeValue(true));
            // rectOMCpMap.put("solveOpt", new BooleanTypeValue(false));

            // // mec bands - sweep over symmetries
            // Simulations.RunUnitCellSweepSym(rectOMCpMap, basedir);

            // // opt bands - set values
            // rectOMCpMap.put("nkpts", new IntegerTypeValue(4));
            // rectOMCpMap.put("neigsE", new IntegerTypeValue(2));
            // rectOMCpMap.put("solveMec", new BooleanTypeValue(false));
            // rectOMCpMap.put("solveOpt", new BooleanTypeValue(true));

            // // opt bands - sweep over symmetries
            // Simulations.RunUnitCellSweepSym(rectOMCpMap, basedir);
            

            // // tri - load params, or define from scratch
            // triOMCpMap = DefaultParams.triOMCDefaultParams();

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
