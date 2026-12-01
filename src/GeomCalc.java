import java.util.*;

import com.comsol.model.*;

public class GeomCalc {
    
    
    public static double[][] calcHoles(Model model, String aMode) {
        

        // retrieve params
        double a = Params.getParamEvalDbl(model, "a");
        double w = Params.getParamEvalDbl(model, "w");
        double hx = Params.getParamEvalDbl(model, "hx");
        double hy = Params.getParamEvalDbl(model, "hy");
        int ntot = Params.getParamEvalInt(model, "ntot");
        int ndef = Params.getParamEvalInt(model, "ndef");
        double maxdef = Params.getParamEvalDbl(model, "maxdef");
        double oblong = Params.getParamEvalDbl(model, "oblong");
        int holeatctr = Params.getParamEvalInt(model, "holeatctr");
        int tapern = Params.getParamEvalInt(model, "tapern");

        // double a = 580e-9;
        // double w = 929e-9;
        // double hx = 250e-9;
        // double hy = 590e-9;
        // int ntot = 14;
        // int ndef = 7;
        // double maxdef = 0.2;
        // double oblong = 2.2;
        // int holeatctr = 1;
        // int tapern = 2;

        // int nmir = ntot - ndef;

        // if tapering a, hx, hy to predefined values
        double aT = 0.0;
        double hxT = 0.0;
        double hyT = 0.0;

        // fabrication tolerance checks
        checkFabTols(a, w, hx, hy, maxdef, oblong);

        
        // generate values of a_i, hx_i, hy_i depending on a, hx, hy, maxdef, oblong
        // a_i = separation between i-th and (i-1)-th hole
        // center is p (q) if holeatctr = 1 (0)
        //              p     q
        // i+1          i     |    i-1
        //  |           |     |     |
        // ---------------------------
        //  0           0           0
        // ---------------------------
        //  |<-a_(i+1)->|<---a_i--->|

        // init array of xpos, ypos, hx's, hy's, a's, w's
        // duplicate matlab
        double[][] geomPArr = new double[ntot][6];
        // System.out.println("ok");

        // cumulative x position
        double xpos = 0.0;

        // generate hole positions, sizes
        for (int i=0; i<ntot; i++) {
            // init with zeros
            for (int j=0; j<6; j++) {
                geomPArr[i][j] = 0.0;
            }

            
            double id = i;
            double x = Math.min(id/ndef, 1.0); 
            // to include for mirror, consider min(i/ndef, 1)
            double f = taperfunc(x, tapern);
            geomPArr[i][2] = hxT + (hx-hxT)*Math.pow((1-maxdef*f),(1-oblong)); // hx        
            geomPArr[i][3] = hyT + (hy-hyT)*Math.pow((1-maxdef*f),(1+oblong)); // hy

            if (aMode.equals("holeCtr")) {
                double ai = aT  + (a-aT)*(1-maxdef*f);
                if (i == 0) {
                    double hc = holeatctr;
                    geomPArr[i][4] = ai * (1 - (hc/2.0));

                } else {
                    geomPArr[i][4] = ai;
                }
            } else {
                double xa = (i-1-holeatctr)/(ndef-holeatctr);
                if (xa < 0) {
                    if (holeatctr==1 && i>1) {
                        geomPArr[i][4] = aT  + (a-aT)*(1-maxdef);
                    } else {
                        geomPArr[i][4] = 0.0;
                    }
                } else {
                    geomPArr[i][4] = aT  + (a-aT)*(1-maxdef*f);
                }
            }

            if (i == 0) {
                if (holeatctr == 1) {
                    xpos = 0.0;
                } else {
                    xpos = 0.5*geomPArr[i][4];
                }
            } else {
                xpos = xpos + geomPArr[i][4];
            }
                
            
            // xpos = xpos + geomPArr[i][4];
            geomPArr[i][0] = xpos;
            geomPArr[i][1] = 0.0;
            geomPArr[i][5] = w;

            

            // for a, consider cases for:                    
            // - holeinctr=1: a_i = 0
            // - holeinctr=0: a_i = a_maxdef/2
            // geomPArr[i][4] = aT  + (a-aT)*(1-maxdef*f); // a
            String resultString = String.format("i = %d, x = %.3e, hx = %.3e, hy = %.3e, a = %.3e", 
                                                    i,
                                                    geomPArr[i][0],
                                                    geomPArr[i][2],
                                                    geomPArr[i][3],
                                                    geomPArr[i][4]);
            System.out.println(resultString);
        }

        return geomPArr;
        
    }

    

    public static void addHoleParams(Model model) {
        // generate geometry parameters for all holes
        double[][] geomPArr = calcHoles(model, "");
        
        // calc beam len
        // if a = separation between holes,
        // beam len = final xpos + final a/2
        double beamLen = geomPArr[geomPArr.length-1][0] + 0.5*geomPArr[geomPArr.length-1][4];
        Params.setParam(model, "beamLen", beamLen, "Total beam length");
        System.out.println(beamLen);

        // add to model params
        for (int i = 0; i < geomPArr.length; i++) {
            String iStr = Integer.toString(i);
            String holeStr = "h" + iStr;
            String xStr = holeStr + "x";
            String yStr = holeStr + "y";
            String hxStr = holeStr + "hx";
            String hyStr = holeStr + "hy";
            String descStr = "hole i = " + i + ", ";

            Params.setParam(model, xStr, geomPArr[i][0], descStr + "x-position");
            Params.setParam(model, yStr, geomPArr[i][1], descStr + "y-position");
            Params.setParam(model, hxStr, geomPArr[i][2], descStr + "x-diameter");
            Params.setParam(model, hyStr, geomPArr[i][3], descStr + "y-diameter");
        }
    }

    public static double[][] calcHolesUnitCell(double a, double w, double hx, double hy, int holeatctr) {
        // fabrication tolerance checks
        // checkFabTols(a, w, hx, hy, 0.0, 1.0);

        // init array of xpos, ypos, hx's, hy's, a's, w's
        // duplicate matlab
        int ntot = 2;
        double[][] geomPArr = new double[ntot][6];

        double x0 = 0;
        if (holeatctr == 0) {
            x0 = 0.5*a;
        }
        // generate hole positions, sizes
        for (int i=0; i<ntot; i++) {
            // init with zeros
            for (int j=0; j<6; j++) {
                geomPArr[i][j] = 0.0;
            }

            geomPArr[i][0] = x0 + i*a;  // xpos
            geomPArr[i][1] = 0.0;       // ypos
            geomPArr[i][2] = hx;
            geomPArr[i][3] = hy;
            geomPArr[i][4] = a;
            geomPArr[i][5] = w;

        }
        return geomPArr;
    }

    public static void addHolesUnitCellParams(Model model) {
        // retrieve params
        double a = Params.getParamEvalDbl(model, "a");
        double w = Params.getParamEvalDbl(model, "w");
        double hx = Params.getParamEvalDbl(model, "hx");
        double hy = Params.getParamEvalDbl(model, "hy");
        int holeatctr = Params.getParamEvalInt(model, "holeatctr");

        // generate geometry parameters for all holes
        double[][] geomPArr = calcHolesUnitCell(a, w, hx, hy, holeatctr);
        double beamLen = a;
        Params.setParam(model, "beamLen", beamLen, "Total beam length");
        Params.setParam(model, "ntot", 2, "");
        Params.setParam(model, "maxdef", 0, "Maximum defect % of lattice constant");
        Params.setParam(model, "oblong", 0, "Oblong parameter for hole deformation");

        // add geometry params to model
        for (int i = 0; i < geomPArr.length; i++) {
            String iStr = Integer.toString(i);
            String holeStr = "h" + iStr;
            String xStr = holeStr + "x";
            String yStr = holeStr + "y";
            String hxStr = holeStr + "hx";
            String hyStr = holeStr + "hy";
            String descStr = "hole i = " + i + ", ";

            Params.setParam(model, xStr, geomPArr[i][0], descStr + "x-position");
            Params.setParam(model, yStr, geomPArr[i][1], descStr + "y-position");
            Params.setParam(model, hxStr, geomPArr[i][2], descStr + "x-diameter");
            Params.setParam(model, hyStr, geomPArr[i][3], descStr + "y-diameter");
        }
    }

    // temp overload for BT
    public static double[][] calcBTUnitCell(double a, double w, double hx, double hy, int holeatctr) {
        // fabrication tolerance checks
        // checkFabTols(a, w, hx, hy, 0.0, 1.0);

        // init array of xpos, ypos, hx's, hy's, a's, w's
        // duplicate matlab
        int ntot = 2;
        double[][] geomPArr = new double[ntot][6];

        double x0 = 0;
        if (holeatctr == 0) {
            x0 = 0.5*a;
        }
        // generate hole positions, sizes
        for (int i=0; i<ntot; i++) {
            // init with zeros
            for (int j=0; j<6; j++) {
                geomPArr[i][j] = 0.0;
            }

            geomPArr[i][0] = x0 + i*a;  // xpos
            geomPArr[i][1] = 0.0;       // ypos
            geomPArr[i][2] = hx;
            geomPArr[i][3] = hy;
            geomPArr[i][4] = a;
            geomPArr[i][5] = w;

        }
        return geomPArr;
    }

    public static void addBTUnitCellParams(Model model) {
        // retrieve params
        double a = Params.getParamEvalDbl(model, "a");
        double w = Params.getParamEvalDbl(model, "w");
        double hx = Params.getParamEvalDbl(model, "hx");
        double hy = Params.getParamEvalDbl(model, "hy");
        int holeatctr = Params.getParamEvalInt(model, "holeatctr");

        // generate geometry parameters for all holes
        double[][] geomPArr = calcBTUnitCell(a, w, hx, hy, holeatctr);
        double beamLen = a;
        Params.setParam(model, "beamLen", beamLen, "Total beam length");
        Params.setParam(model, "ntot", 2, "");
        Params.setParam(model, "maxdef", 0, "Maximum defect % of lattice constant");
        Params.setParam(model, "oblong", 0, "Oblong parameter for hole deformation");

        // add geometry params to model
        for (int i = 0; i < geomPArr.length; i++) {
            String iStr = Integer.toString(i);
            String holeStr = "h" + iStr;
            String xStr = holeStr + "x";
            String yStr = holeStr + "y";
            String hxStr = holeStr + "hx";
            String hyStr = holeStr + "hy";
            String descStr = "hole i = " + i + ", ";

            Params.setParam(model, xStr, geomPArr[i][0], descStr + "x-position");
            Params.setParam(model, yStr, geomPArr[i][1], descStr + "y-position");
            Params.setParam(model, hxStr, geomPArr[i][2], descStr + "x-diameter");
            Params.setParam(model, hyStr, geomPArr[i][3], descStr + "y-diameter");
        }
    }

    public static double taperfunc(double x, int order) {
        double f = 1.0;
        if (order == 1) {
            f = 1 - x;
        } else if (order == 2) {
            f = 1 - Math.pow(x,2);
        } else if (order == 3) {
            f = 1 - 3*Math.pow(x,2) + 2*Math.pow(x, 3);
        } else {
            System.out.println("NOTE: uniform taper function used.");
        }
        return f; 
    }

    public static void checkFabTols(double a, double w, double hx, double hy, double maxdef, double oblong) {
        double gapHoleEdge = (w-hx)*1E9;
        if (gapHoleEdge < 150) {
            // System.out.println("gap between hole and edge of beam = "+gapHoleEdge+" nm < 150 nm - too small for lithography");
            throw new RuntimeException("gap between hole and edge of beam = "+gapHoleEdge+" nm < 150 nm - too small for lithography");
        }

        // check difference between smallest hole and smallest lattice constant
        double gapCtrHoles = (a*(1-maxdef) - hx*Math.pow((1-maxdef), (1-oblong)))*1E9;
        if (maxdef != 1 && gapCtrHoles < 50) {
            // System.out.println("gap between smallest holes = "+gapCtrHoles+" nm < 100 nm - too small for lithography");
            throw new RuntimeException("gap between smallest holes = "+gapCtrHoles+" nm < 100 nm - too small for lithography");
        }

        // check holes too small for litho
        if (hx*1E9 < 150 || hy*1E9 < 150) {
            // System.out.println("hx or hy < 150 nm - too small for lithography");
            throw new RuntimeException("hx or hy < 150 nm - too small for lithography");
        }
    }

    public static void main(String[] args) {
        // double[][] geomPArr = calcHoles("");    
        // System.out.println(geomPArr[geomPArr.length-1][0]);
        // addBeamParams(geomPArr);

        double[][] geomPArr = calcHolesUnitCell(4.0, 3.0, 2.0, 1.0, 1);
        // for (int i=0; i<geomPArr.length; i++) {
        //     System.out.println(geomPArr[i]);
        // }
        System.out.println(Arrays.deepToString(geomPArr));
    }

}
