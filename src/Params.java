import java.util.*;

import com.comsol.model.*;

public class Params {
    /* methods to set groups of params */
    // added 20250304
    public static void setDefaultModelParams(Model model) {
        model.param().set("comptName", "compt", "Component name");
        model.param().set("geomName", "geom", "Geometry name");
        model.param().set("n_dims", 3, "No. of geometry dimensions");
        setParam(model, "stol", "1E-9", "Tolerance for selections");
    }

    // added 20250304
    public static void setDiamondMaterialParams(Model model, double rxtal) {
        setParam(model, "rho_d", "3500", "Diamond material density [kg m^-3]");
        setParam(model, "rxtal_deg", rxtal, "Crystal rotation about <001> axis, degrees");
        setParam(model, "rxtal", "rxtal_deg/180*pi", "Crystal rotation about <001> axis, radians");
        if (Utils.checkEqual(rxtal, 0.0, 1e-6)) {
            setParam(model, "D11", "1.076E12", "Elasticity tensor, Voigt, 11-component [Pa]");
            setParam(model, "D12", "1.25E11", "Elasticity tensor, Voigt, 12-component [Pa]");
            setParam(model, "D13", "D12", "Elasticity tensor, Voigt, 13-component [Pa]");
            setParam(model, "D33", "D11", "Elasticity tensor, Voigt, 33-component [Pa]");
            setParam(model, "D44", "5.78E11", "Elasticity tensor, Voigt, 44-component [Pa]");
            setParam(model, "D66", "D44", "Elasticity tensor, Voigt, 66-component [Pa]");
        } else if (Utils.checkEqual(rxtal, 0.0, 1e-6)) {
            setParam(model, "D11", "1.1785E12", "Elasticity tensor, Voigt, 11-component [Pa]");
            setParam(model, "D12", "2.25E10", "Elasticity tensor, Voigt, 12-component [Pa]");
            setParam(model, "D13", "1.25E11", "Elasticity tensor, Voigt, 13-component [Pa]");
            setParam(model, "D33", "1.076E12", "Elasticity tensor, Voigt, 33-component [Pa]");
            setParam(model, "D44", "5.78E11", "Elasticity tensor, Voigt, 44-component [Pa]");
            setParam(model, "D66", "4.755E11", "Elasticity tensor, Voigt, 66-component [Pa]");
        } else {
            // currently defaults 
            // TODO: implement tensor rotation
            setParam(model, "D11", "1.1785E12", "Elasticity tensor, Voigt, 11-component [Pa]");
            setParam(model, "D12", "2.25E10", "Elasticity tensor, Voigt, 12-component [Pa]");
            setParam(model, "D13", "1.25E11", "Elasticity tensor, Voigt, 13-component [Pa]");
            setParam(model, "D33", "1.076E12", "Elasticity tensor, Voigt, 33-component [Pa]");
            setParam(model, "D44", "5.78E11", "Elasticity tensor, Voigt, 44-component [Pa]");
            setParam(model, "D66", "4.755E11", "Elasticity tensor, Voigt, 66-component [Pa]");
        }

        setParam(model, "n", "2.386", "Diamond refractive index");

    }

    // added 20250304
    public static void setSiliconMaterialParams(Model model, double rxtal) {
        setParam(model, "rho_d", "2330", "Diamond material density [kg m^-3]");
        setParam(model, "rxtal_deg", rxtal, "Crystal rotation about <001> axis, degrees");
        setParam(model, "rxtal", "rxtal_deg/180*pi", "Crystal rotation about <001> axis, radians");
        setParam(model, "n", "3.493", "Diamond refractive index");
        setParam(model, "D11", "166E9", "Elasticity tensor, Voigt, 11-component [Pa]");
        setParam(model, "D12", "64E9", "Elasticity tensor, Voigt, 12-component [Pa]");
        setParam(model, "D44", "80E9", "Elasticity tensor, Voigt, 44-component [Pa]");
    }

    // added 20260111
    public static void setRxtalParams(Model model, double rxtal_deg, double rxtalA_deg, double rxtalB_deg) {
        setParam(model, "rxtal_deg", rxtal_deg, "Crystal rotation about <001> axis, degrees");
        setParam(model, "rxtal", "rxtal_deg/180*pi", "Crystal rotation about <001> axis, radians");
        setParam(model, "rxtalAlpha_deg", rxtalA_deg, "Euler rotation angle alpha, degrees");
        setParam(model, "rxtalAlpha", "rxtalAlpha_deg/180*pi", "Euler rotation angle alpha, radians");
        setParam(model, "rxtalBeta_deg", rxtalB_deg, "Euler rotation angle beta, degrees");
        setParam(model, "rxtalBeta", "rxtalBeta_deg/180*pi", "Euler rotation angle beta, radians");
    }

    // added 20250305
    public static void setGeom_a_w_hx_hy(Model model, double a, double w, double hx, double hy) {
        setParam(model, "a", a, "Lattice constant");
        setParam(model, "w", w, "Width");
        setParam(model, "hx", hx, "Hole x-diameter");
        setParam(model, "hy", hy, "Hole y-diameter");
    }

    // added 20250305
    public static void setGeom_theta(Model model, double theta) {
        setParam(model, "theta", theta, "Apex half-angle (for tri x-sect)");
        setParam(model, "xsect", "tri", "Cross-section geometry");
    }
    
    // added 20250305
    public static void setGeom_th(Model model, double th) {
        setParam(model, "th", th, "Thickness");
        setParam(model, "xsect", "rect", "Cross-section geometry");
    }

    

    // added 20250304
    public static void setGeom_ntot_ndef_holeatctr(Model model, int ntot, int ndef, 
                                                    int holeatctr) {
        setParam(model, "ntot", ntot, "Total no. of holes");
        setParam(model, "ndef", ndef, "No. of defect holes");
        setParam(model, "holeatctr", holeatctr, "1/0 if hole/dielectric at center");
    }

    public static void setGeom_maxdef_oblong_taperfn(Model model, double maxdef, 
                                                        double oblong, int tapern) {
        setParam(model, "maxdef", maxdef, "Maximum defect % of lattice constant");
        setParam(model, "oblong", oblong, "Oblong parameter for hole deformation");
        setParam(model, "tapern", tapern, "Taper function order");
    }

    // added 20250305
    public static void setMecBCs(Model model, int xBC, int yBC, int zBC) {
        setParam(model, "mecBCx", xBC, "Mech BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
        setParam(model, "mecBCy", yBC, "Mech BC at y-symmetry plane: 1/-1 for even/odd, 0 for none");
        setParam(model, "mecBCz", zBC, "Mech BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
    }

    public static void setMec_neigs_freq(Model model, int neigs, double mechFreq) {
        setParam(model, "mechFreq", mechFreq, "Freq shift [Hz]");
        setParam(model, "neigs", neigs, "No. of eigenmodes to solve for");
    }

    public static void setBands_nkpts(Model model, int nkpts) {
        setParam(model, "n_kpts", nkpts, "No. of k-points (excluding gamma-point)");
        setParam(model, "kx", 0, "Floquet wavevector");
        // setParam(model, "mechFreq", 0, "Freq shift [Hz]");
    }

    public static void setOpt_neigs_wvl(Model model, int neigsE, double wavelength) {
        setParam(model, "optWvl", wavelength, "Resonance wavelength [m]");
        setParam(model, "rPMLCyl", "1.5*optWvl + 0.5*w", "Radius of PML cylinder");
        setParam(model, "neigsE", neigsE, "No. of EM eigenmodes  to solve for");
    }

    public static void setOptBCs(Model model, int xBC, int yBC, int zBC) {
        setParam(model, "optBCx", xBC, "Opt BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
        setParam(model, "optBCy", yBC, "Opt BC at y-symmetry plane: 1/-1 for even/odd, 0 for none");
        setParam(model, "optBCz", zBC, "Opt BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
    }

    

    // 

    /* mmethods to set/get individual parama */
    // add param with int value
    public static void setParam(Model model, String pname, int pval, String pdesc)  {
        if (doesParamExists(model, pname)) {
            pdesc = model.param().descr(pname);
        }
        model.param().set(pname, Integer.toString(pval), pdesc);
        System.out.println("setParam: " + pname);
    }

    // overload method - add param with double value
    public static void setParam(Model model, String pname, double pval, String pdesc) {
        if (doesParamExists(model, pname)) {
            pdesc = model.param().descr(pname);
        }
        model.param().set(pname, Double.toString(pval), pdesc);
        System.out.println("setParam: " + pname);
    }

    // added 20250227
    // overload method - add param with string value
    public static void setParam(Model model, String pname, String pval, String pdesc) {
        if (doesParamExists(model, pname)) {
            pdesc = model.param().descr(pname);
        }
        model.param().set(pname, pval, pdesc);
        System.out.println("setParam: " + pname);
    }

    // added 20250224
    // get param with int value
    // deprecated 20250717 in favor of getParamEvalInt
    // public static int getParamValInt(Model model, String pname) {
    //     String paramValStr = model.param().get(pname);
    //     Integer paramValInt = Integer.parseInt(paramValStr);
    //     return paramValInt;
    // }

    // added 20250224
    // get param with double value
    public static double getParamEvalDbl(Model model, String pname) {
        double paramValFloat = model.param().evaluate(pname);
        return paramValFloat;
    }

    // added 20250224
    // get param with int value using model.param.evaluate
    public static int getParamEvalInt(Model model, String pname) {
        double paramEval = model.param().evaluate(pname);
        int paramValInt = (int) paramEval;
        return paramValInt;
    }

    /* methods for checks */
    // added 20250227
    // check if param already exists
    public static boolean doesParamExists(Model model, String pname) {
        String[] paramList = model.param().varnames();
        boolean exists = Arrays.stream(paramList).anyMatch(pname::equals);
        return exists;
    }

    // added 20250603
    // check if results param already exists
    public static boolean doesResultParamExists(Model model, String pname) {
        String[] paramList = model.result().param().varnames();
        boolean exists = Arrays.stream(paramList).anyMatch(pname::equals);
        return exists;
    }

    // added 20250227
    // sanity checks
    // currently run in Geom methods
    public static void checkParams(Model model) {
        // tri x-sect
        String xsectStr = model.param().get("xsect");
        if (xsectStr.equals("tri")) {
            // setParam(model, "theta", 35, "Apex half-angle (for tri x-sect)");
            setParam(model, "th", "w/(2*tan(theta*pi/180))", "");
            if (doesParamExists(model, "optBCz")) {
                setParam(model, "optBCz", "0", "");
            }
            if (doesParamExists(model, "mecBCz")) {
                setParam(model, "mecBCz", "0", "");
            }
        }

        
        // check symmetries, create parameters xsym, ysym, zsym for geometry
        String[] dirns = {"x", "y", "z"};
        for (String di : dirns) {
            boolean mecBCExists = doesParamExists(model, "mecBC"+di);
            boolean mecBCAbsEq1 = false;
            if (mecBCExists) {
                mecBCAbsEq1 = Math.abs(getParamEvalInt(model, "mecBC"+di))==1;
            } 
            
            boolean optBCExists = doesParamExists(model, "optBC"+di);
            boolean optBCAbsEq1 = false;
            if (optBCExists) {
                optBCAbsEq1 = Math.abs(getParamEvalInt(model, "optBC"+di))==1;
            }
            
            
            if (optBCExists && mecBCExists) {
                if (optBCAbsEq1 && !mecBCAbsEq1) {
                    setParam(model, "mecBC"+di, 1, "Mech BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
                    System.out.println("NOTE: |optBC"+di+"|==1 but |mecBC"+di+"|!=1 - setting mecBC"+di+"=1");
                }
                if (!optBCAbsEq1 && mecBCAbsEq1) {
                    setParam(model, "OptBC"+di, -1, "Opt BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
                    System.out.println("NOTE: |mecBC"+di+"|==1 but |optBC"+di+"|!=1 - setting optBC"+di+"=-1");
                }
            }


            if ((mecBCExists && mecBCAbsEq1) || (optBCExists && optBCAbsEq1)) {
                setParam(model, di+"sym", 1, di+"-symmetry of geometry");
            } else {
                setParam(model, di+"sym", 0, di+"-symmetry of geometry");
            }
            
        }

        setParam(model, "symFac", "2^(xsym+ysym+zsym)", "Total no. of sectors in full structure");
        

        // public static void setGeom_xyzsymBC(Model model, int xsym, int ysym, int zsym) {
        //     setParam(model, "xsym", xsym, "BC at x-symmetry plane: 1/-1 for even/odd, 0 for none, 9 for PBC");
        //     setParam(model, "ysym", ysym, "BC at y-symmetry plane: 1/-1 for even/odd, 0 for none");
        //     setParam(model, "zsym", zsym, "BC at z-symmetry plane: 1/-1 for even/odd, 0 for none");
        // }
    }

    
}
