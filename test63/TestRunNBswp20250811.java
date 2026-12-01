import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestRunNBswp20250811 {
    public static void main(String[] args) {
        try {
            String basedir = "";

            // ================================================================
            // test NB
            basedir = "D:\\chiac\\testommph\\testRunNBswp20250811";

            // // rect OMC, run from scratch
            Map<String, DynamicTypeValue> rectOMCpMap = DefaultParams.rectOMCDefaultParams();
            rectOMCpMap.put("oSolvType", new StringTypeValue("direct"));
            // paramMap.put("maxdef", new DoubleTypeValue(0.2044));
            // paramMap.put("oblong", new DoubleTypeValue(2.1528));
            double[] maxdefArr = new double[] { 0.11, 0.12, 0.13, 0.14, 0.15, 0.16, 0.17, 0.18, 0.19, 0.2, 
                                                0.21, 0.22, 0.23, 0.24, 0.25};
            double[] oblongArr = new double[] { 1.5, 1.55, 1.6, 1.65, 1.7, 1.75, 1.8, 1.85, 1.9, 1.95, 2.0,
                                                2.05, 2.1, 2.15, 2.2, 2.25, 2.3, 2.35, 2.4, 2.45, 2.5, 2.55};
            for (double md : maxdefArr) {
                for (double ob : oblongArr) {
                    rectOMCpMap.put("maxdef", new DoubleTypeValue(md));
                    rectOMCpMap.put("oblong", new DoubleTypeValue(ob));
                    Simulations.RunNanobeam(rectOMCpMap, basedir);
                }
            }
            

            // // rect OMC, run from solved
            // Simulations.RunNanobeam(rectOMCpMap, basedir);

            // // tri OMC, run from scratch
            // Map<String, DynamicTypeValue> triOMCpMap = DefaultParams.triOMCDefaultParams();
            // Simulations.RunNanobeam(triOMCpMap, basedir);

            // // tri OMC, run from solved
            // Simulations.RunNanobeam(triOMCpMap, basedir);
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
