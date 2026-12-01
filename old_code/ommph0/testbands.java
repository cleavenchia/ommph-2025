import com.comsol.model.*;
import com.comsol.model.util.*;
import ommph.*;

public class testbands {
    public static void main(String[] args) {
        ModelUtil.initStandalone(false);
        run();
        System.out.println("main finished running!");
    }
    public static Model run() {
        BuildModel buildmodel = new BuildModel();
        buildmodel.createUnitCellGeometry();
        buildmodel.createUnitCellSelections();
        return buildmodel.model;
    }
}
