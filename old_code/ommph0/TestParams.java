import com.comsol.model.*;
import com.comsol.model.util.*;

public class TestParams {
    public static void add_default_params(Model model) {
        // model.param().set("kx", "0");
        model.param().set("a", "5.58E-7", "Lattice const");
        model.param().set("w", "7.63E-7", "Width");
        // model.param().set("th", "3.44E-7", "Thickness");
        model.param().set("hx", "1.9E-7", "Hole x-diameter");
        model.param().set("hy", "5.91E-7", "Hole y-diameter");
        model.param().set("stol", "1E-8", "Tolerance for selections");
        model.param().set("rho", "3500", "Material density [kg m^-3]");
        model.param().set("D11", "1.1785E12", "Elasticity tensor, Voigt, 11-component [Pa]");
        model.param().set("D12", "2.25E10", "Elasticity tensor, Voigt, 12-component [Pa]");
        model.param().set("D13", "1.25E11", "Elasticity tensor, Voigt, 13-component [Pa]");
        model.param().set("D33", "1.076E12", "Elasticity tensor, Voigt, 33-component [Pa]");
        model.param().set("D44", "5.78E11", "Elasticity tensor, Voigt, 44-component [Pa]");
        model.param().set("D66", "4.755E11", "Elasticity tensor, Voigt, 66-component [Pa]");
        model.param().set("n_kpts", "10", "No. of k-points for band calc");
        model.param().set("shift", "0", "Freq shift [Hz]");
        model.param().set("neigs", "9", "No. of eigenmodes to solve for");
        System.out.println("add_default_params: done");
    }

    // add param with int value
    static void add_param(Model model, String pname, int pval, String pdesc)  {
        model.param().set(pname, Integer.toString(pval), pdesc);
        System.out.println("add_param: " + pname);
    }

    // overload method depending on pval's type - to fix
    static void add_param(Model model, String pname, double pval, String pdesc) {
        model.param().set(pname, Double.toString(pval), pdesc);
        System.out.println("add_param: " + pname);
    }
}
