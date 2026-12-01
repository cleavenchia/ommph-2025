import java.util.Map;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestRunNB20250730 {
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
            Simulations.RunNanobeam(triOMCpMap, basedir);
            
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
