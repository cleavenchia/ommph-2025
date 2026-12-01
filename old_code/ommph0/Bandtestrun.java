import com.comsol.model.*;
import com.comsol.model.util.*;

class Bandtestrun {
    public static void main(String[] args) {
        ModelUtil.initStandalone(false);
        Bandstest1 bt1 = new Bandstest1();
        Model model = bt1.init_model("D:\\chiac\\testcomsol", "bt1.mph");
        bt1.add_parameters(model);
        bt1.add_geometry(model);
        System.out.println("main finished running!");
        System.exit(0);
    }
}
