import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestRunNBvar20250806 {
    public static void main(String[] args) {
        try {
            String basedir = "";

            // ================================================================
            // test NB
            // deliberately change maxdef and oblong to not support high-Q mode
            basedir = "C:\\Users\\cleav\\comsol\\testRunNBvar20250806";

            // // rect OMC, run from scratch
            Map<String, DynamicTypeValue> rectOMCpMap = DefaultParams.rectOMCDefaultParams();
            rectOMCpMap.put("maxdef", new DoubleTypeValue(0.13));
            rectOMCpMap.put("oblong", new DoubleTypeValue(1.5));
            rectOMCpMap.put("calcSiV", new BooleanTypeValue(false));
            rectOMCpMap.put("plotSiV", new BooleanTypeValue(false));
            Simulations.RunNanobeam(rectOMCpMap, basedir);

            // // rect OMC, run from solved
            // Simulations.RunNanobeam(rectOMCpMap, basedir);

            // // tri OMC, run from scratch
            // Map<String, DynamicTypeValue> triOMCpMap = DefaultParams.triOMCDefaultParams();
            // // Simulations.RunNanobeam(triOMCpMap, basedir);

            // // // tri OMC, run from solved
            // Simulations.RunNanobeam(triOMCpMap, basedir);
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
