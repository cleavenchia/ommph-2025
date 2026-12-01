import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestRunNBvar20250811 {
    public static void main(String[] args) {
        try {
            String basedir = "";

            // ================================================================
            // test NB
            basedir = "D:\\chiac\\testommph\\testRunNBvar20250811";

            Map<String, DynamicTypeValue> rectOMCpMap = DefaultParams.rectOMCDefaultParams();
            
            // rect OMC, run single
            rectOMCpMap.put("oSolvType", new StringTypeValue("direct"));
            rectOMCpMap.put("calcSiV", new BooleanTypeValue(false));
            rectOMCpMap.put("plotSiV", new BooleanTypeValue(false));

            // text exception handling
            // bad geometry
            // rectOMCpMap.put("maxdef", new DoubleTypeValue(0.25));
            // rectOMCpMap.put("oblong", new DoubleTypeValue(3.5));
            // Simulations.RunNanobeam(rectOMCpMap, basedir);

            // good geometry
            // rectOMCpMap.put("maxdef", new DoubleTypeValue(0.2));
            // rectOMCpMap.put("oblong", new DoubleTypeValue(2.2));
            // Simulations.RunNanobeam(rectOMCpMap, basedir);

            // skipping OM eval
            rectOMCpMap.put("maxdef", new DoubleTypeValue(0.13));
            rectOMCpMap.put("oblong", new DoubleTypeValue(1.5));
            Simulations.RunNanobeam(rectOMCpMap, basedir);
            
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
