
public class SymOps {
    // for derivations, see bottom of script file

    public static String[] secLblLUT(){
        // create LUT to convert single index or binary index to sector labels
        return new String[] {"XpYpZp", "XpYpZm", "XpYmZp", "XpYmZm", 
                             "XmYpZp", "XmYpZm", "XmYmZp", "XmYmZm"};
    }

    // 20250414: transfer from testStrainSecExprs
    
    public static SymbMat parity(String dirn, String symBC) {
        // generate parity operators

        String[][] sxA = {  { "1",  "0",  "0"},
                            { "0",  "1",  "0"},
                            { "0",  "0",  "1"}};
        if (dirn.equals("x")) {
            sxA[0][0] = "-1";
        } else if (dirn.equals("y")) {
            sxA[1][1] = "-1";
        } else if (dirn.equals("z")) {
            sxA[2][2] = "-1";
        } else {
            throw new RuntimeException("ERROR: specify x, y or z-direction");
        }
        SymbMat sx = new SymbMat(sxA);
        if (!symBC.isEmpty()) {
            sx = sx.scalarTimes(symBC, true);
        }
        return sx;
    }

    public static String formatBracNeg(String str) {
        // util method to format brackets and negative signs to compact expression

        // find counts of left bracket
        // same method does not work with right brackets - to figure out
        int NmSign = 0;

        // KIV
        // if (str.contains("(") && str.contains(")")) {
        //     String[] splitLBrac = str.split("\\(");
        //     NLBrac = splitLBrac.length - 1;
        //     // String[] splitRBrac = str.split("\\)");
        //     // NRBrac = splitRBrac.length - 1;
        // }

        // find no. of -ve signs
        if (str.contains("-")) {
            String[] splitmSign = str.split("-");
            NmSign = splitmSign.length - 1;
        }
        // System.out.println("" + NLBrac + " " + NRBrac + " " + NmSign);
        

        // replace all (, ), -ve signs
        String outStr =  str.replace("(", "")
                            .replace(")", "")
                            .replace("-", "")
                            .replace("*1", "");

        // if no. of -ve signs is odd, prefix with -ve sign
        if (NmSign % 2 == 1) {
            outStr = "-" + outStr;
        }

        return outStr;

    }

    public static String getPrefac(String str) {
        // get prefactors only
        // replace *u, *v, ..., *eIJ with blanks

        String[] searchList = {"u", "v", "w", "eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY", "Ex", "Ey", "Ez"};
        for (String s : searchList) {
            if (str.equals(s)) {
                str = "1";
            } else {
                str = str.replaceAll("\\*"+s, "");
            }
        }
        return str;
    }

    public static String[] vecSecPre(String vecType, int comptIdx) {
        // generate prefactor in XlYlZl sector for displacement (u,v,w) 
        // or E-field (specify vecType = "E")
        // comptIdx = 1,2,3 for displacement or E-field

        // if l = m, (u,v,w) --> sym*parity*(u,v,w)
        
        int Nsec = 8;
        String[] uvw = new String[]{"u", "v", "w"};
        String parityPrefix = "p";
        if (vecType.equals("E")) {
            uvw = new String[]{"Ex", "Ey", "Ez"};
            parityPrefix = "o";
        }

        String[] outArr = new String[Nsec];

        // init disp vector
        // String[] uvw = {"u", "v", "w"};
        SymbMat uvec = new SymbMat(3, 1);
        // uvec.withVector(uvw);

        // init parity ops
        SymbMat px1 = parity("x", parityPrefix+"x");
        SymbMat py1 = parity("y", parityPrefix+"y");
        SymbMat pz1 = parity("z", parityPrefix+"z");

        
        for (int si=0; si<Nsec; si++) {
            // convert XYZ p/m to ijk 0/1
            int i = si/4;
            int j = (si%4) / 2;
            int k = (si%4) % 2;

            // System.out.println(""+i+j+k);
            // uvec = new SymbMat(3, 1);
            uvec.withVector(uvw);

            // if sector sign label is m, apply parity with sym
            if (i==1) {uvec = px1.times(uvec, true);}
            if (j==1) {uvec = py1.times(uvec, true);}
            if (k==1) {uvec = pz1.times(uvec, true);}

            // remove brackets
            String outStr = formatBracNeg(uvec.getData()[comptIdx-1][0]);
            outStr = getPrefac(outStr);
            outArr[si] = outStr;  
            // for (int di=0; di<Ncomps; di++) {
            //     String outStr = formatBracNeg(uvec.getData()[di][0]);
            //     outStr = getPrefac(outStr);
            //     outArr[si][di] = outStr;                
            // }
        }

        return outArr;
    }

    public static String[] eVoSecPre(int comptIdx) {
        // generate prefactor in XlYlZl sector for strain
        // if l = m, (u,v,w) --> sym*parity*(u,v,w) and (x,y,z) --> parity*(x,y,z)
        // effective rotation: {eij} --> sym*parity*{eij}*parity
        // then reshape 3x3 {eij} tensor to 6x1 {eVo} Voigt vector
        // comptIdx = 1,...,6 for strain (Voigt)

        int Nsec = 8;
        // String[][] outArr = new String[Nsec][Ncomps];

        String[] outArr = new String[Nsec];

        String[] eVo = new String[]{"eXX", "eYY", "eZZ", "eYZ", "eXZ", "eXY"};
        // String parityPrefix = "p";

        // init strain tensor in cartesian
        String[][] eStr = { {eVo[0], eVo[5], eVo[4]},
                            {eVo[5], eVo[1], eVo[3]},
                            {eVo[4], eVo[3], eVo[2]}};
        // String[][] eStr = { { "eXX",  "eXY",  "eXZ"},
        //                     { "eXY",  "eYY",  "eYZ"},
        //                     { "eXZ",  "eYZ",  "eZZ"}};

        // init parity ops
        SymbMat px1 = parity("x", "px");
        SymbMat py1 = parity("y", "py");
        SymbMat pz1 = parity("z", "pz");

        SymbMat px0 = parity("x", "");
        SymbMat py0 = parity("y", "");
        SymbMat pz0 = parity("z", "");

        for (int si=0; si<Nsec; si++) {
            // convert XYZ p/m to ijk 0/1
            int i = si/4;
            int j = (si%4) / 2;
            int k = (si%4) % 2;

            SymbMat eMat = new SymbMat(eStr);

            // if sector sign label is m, apply parity with sym
            if (i==1) {eMat = px1.times(eMat, true).times(px0, true);}
            if (j==1) {eMat = py1.times(eMat, true).times(py0, true);}
            if (k==1) {eMat = pz1.times(eMat, true).times(pz0, true);}

            // format
            // get voigt component
            int[] ij = TensorOps.getCart2DFrVo1D(comptIdx);
            int ie = ij[0] - 1;
            int je = ij[1] - 1;
            String outStr = formatBracNeg(eMat.getData()[ie][je]);
            outStr = getPrefac(outStr);
            outArr[si] = outStr;

            // for (int vi=0; vi<Ncomps; vi++) {
            //     // get voigt component
            //     int[] ij = TensorOps.getCart2DFrVo1D(vi+1);
            //     int ie = ij[0] - 1;
            //     int je = ij[1] - 1;
            //     String outStr = formatBracNeg(eMat.getData()[ie][je]);
            //     outStr = getPrefac(outStr);
            //     outArr[si][vi] = outStr;                
            // }
        }



        return outArr;
    }

    public static int[] getSecIdxs(int xsymInt, int ysymInt, int zsymInt) {
        // get int list of sector no.s from xsym, ysym, zsym indicator
        // e.g. xsym, ysym, zsym = 1, 1, 0 returns 0, 2, 4, 6
        // and secLblLUT()[0, 2, 4, 6] = "XpYpZp", "XpYmZp", "XmYpZp", "XmYmZp"
        // since only Zp sectors allowed
        int cnt = 0;
        int Nsec = (int) Math.pow(2, (xsymInt+ysymInt+zsymInt));
        int[] secIdxList = new int[Nsec];
        for (int i=0; i<=xsymInt; i++) {
            for (int j=0; j<=ysymInt; j++) {
                for (int k=0; k<=zsymInt; k++) {
                    int bin = i*4 + j*2 + k*1;
                    // String secLbl = "X" + lbls[i] + "Y" + lbls[j] + "Z" + lbls[k];
                    // System.out.println(secLbl + " " + i + " " + j + " " + k + " " + bin);
                    secIdxList[cnt] = bin;
                    cnt += 1;
                }
            }
        }
        return secIdxList;
    }

    public static String[][] secSgnStrLUT(){
        // create LUT to convert single index or binary index to sector sign strings
        return new String[][] { {"","",""}, {"","","-"}, {"","-",""}, {"","-","-"},
                                {"-","",""}, {"-","","-"}, {"-","-",""}, {"-","-","-"}};
    }

    public static void main(String[] args) {
        // test sym sec lbl utils
        
        // test parity
        System.out.println("\npx0");
        SymbMat px0 = parity("x", "");
        px0.show();

        System.out.println("\npy0");
        SymbMat py0 = parity("y", "");
        py0.show();

        System.out.println("\npz0");
        SymbMat pz0 = parity("z", "");
        pz0.show();

        System.out.println("\npx1");
        SymbMat px1 = parity("x", "px");
        px1.show();

        System.out.println("\npy1");
        SymbMat py1 = parity("y", "py");
        py1.show();

        System.out.println("\npz1");
        SymbMat pz1 = parity("z", "pz");
        pz1.show();

        // get displacement prefactors in sectors
        for (int comptIdx=1; comptIdx<=3; comptIdx++) {
            System.out.println("\ndisplacement component " + comptIdx + " in sectors:");
            String[] vsp = vecSecPre("", comptIdx);
            for (String vp : vsp) {
                System.out.println(vp);
            }
        }

        // get E-field prefactors in sectors
        for (int comptIdx=1; comptIdx<=3; comptIdx++) {
            System.out.println("\nE-field component " + comptIdx + " in sectors:");
            String[] vsp = vecSecPre("E", comptIdx);
            for (String vp : vsp) {
                System.out.println(vp);
            }
        }

        // get strain prefactors in sectors
        for (int comptIdx=1; comptIdx<=6; comptIdx++) {
            System.out.println("\nstrain tensor Voigt component " + comptIdx + " in sectors:");
            String[] esp = eVoSecPre(comptIdx);
            for (String ep : esp) {
                System.out.println(ep);
            }
        }
        
    }
}
// notes:
// redo
// under different sectors:
// parity flip px/y/z = p, q, r = +/1
// p, q, r = 1 if respective sector label is p (!)
// u(-x) = -pu(x), u(-y) = +qu(y), u(-z) = +ru(z)
// v(-x) = +pv(x), v(-y) = -qv(y), v(-z) = +rv(z)
// w(-x) = +pw(x), w(-y) = +qw(y), w(-z) = -rw(z)
//
// displacements:
// sec    x y z n  u(sec)      v(sec)      w(sec)
// XpYpZp 0 0 0 0   1* 1* 1*u   1* 1* 1*v   1* 1* 1*w 
// XpYpZm 0 0 1 1   1* 1* r*u   1* 1* r*v   1* 1*-r*w 
// XpYmZp 0 1 0 2   1* q* 1*u   1*-q* 1*v   1* q* 1*w 
// XpYmZm 0 1 1 3   1* q* r*u   1*-q* r*v   1* q*-r*w 
// XmYpZp 1 0 0 4  -p* 1* 1*u   p* 1* 1*v   p* 1* 1*w
// XmYpZm 1 0 1 5  -p* 1* r*u   p* 1* r*v   p* 1*-r*w 
// XmYmZp 1 1 0 6  -p* q* 1*u   p*-q* 1*v   p* q* 1*w 
// XmYmZm 1 1 1 7  -p* q* r*u   p*-q* r*v   p* q*-r*w 
//
// displacements, simplified; strain, shear
// sec    u(sec)  v(sec) w(sec) 2eYZ = v_z + w_y     2eXZ = u_z + w_x     2eXY = u_y + v_x    
// -------------------------------------------------------------------------------------------
// XpYpZp      u      v      w      v_ z +     w_ y      u_ z +     w_ x      u_ y +     v_ x
// XpYpZm     ru     rv  -  rw     rv_-z + -  rw_ y     ru_-z + -  rw_ x     ru_ y +    rv_ x
// XpYmZp    q u  - q v    q w  - q v_ z +   q w_-y    q u_ z +   q w_ x    q u_-y + - q v_ x
// XpYmZm    qru  - qrv  - qrw  - qrv_-z + - qrw_-y    qru_-z + - qrw_ x    qru_-y + - qrv_ x
// XmYpZp  -p  u   p  v   p  w   p  v_ z +  p  w_ y  -p  u_ z +  p  w_-x  -p  u_ y +  p  v_-x
// XmYpZm  -p ru   p rv  -p rw   p rv_-z + -p rw_ y  -p ru_-z + -p rw_-x  -p ru_ y +  p rv_-x
// XmYmZp  -pq u  -pq v   pq w  -pq v_ z +  pq w_-y  -pq u_ z +  pq w_-x  -pq u_-y + -pq v_-x 
// XmYmZm  -pqru  -pqrv  -pqrw  -pqrv_-z + -pqrw_-y  -pqru_-z + -pqrw_-x  -pqru_-y + -pqrv_-x
// -------------------------------------------------------------------------------------------
//                              2eYZ = v_z + w_y     2eXZ = u_z + w_x     2eXY = u_y + v_x    
//
// displacements, simplified; strain, static
// sec    u(sec)  v(sec) w(sec)  eXX = u_x  eYY = v_y  eZZ = w_z
// --------------------------------------------------------------------------------------------
// XpYpZp      u      v      w       u_ x       v_ y       w_ z 
// XpYpZm     ru     rv  -  rw      ru_ x      rv_ y   -  rw_-z 
// XpYmZp    q u  - q v    q w     q u_ x   - q v_-y     q w_ z 
// XpYmZm    qru  - qrv  - qrw     qru_ x   - qrv_-y   - qrw_-z 
// XmYpZp  -p  u   p  v   p  w   -p  u_-x    p  v_ y    p  w_ z 
// XmYpZm  -p ru   p rv  -p rw   -p ru_-x    p rv_ y   -p rw_-z            
// XmYmZp  -pq u  -pq v   pq w   -pq u_-x   -pq v_-y    pq w_ z             
// XmYmZm  -pqru  -pqrv  -pqrw   -pqru_-x   -pqrv_-y   -pqrw_-z            
// --------------------------------------------------------------------------------------------
//  
//
// displacements, simplified; strain, static, simplified
// sec    u(sec)  v(sec) w(sec)  eXX = u_x  eYY = v_y  eZZ = w_z
// --------------------------------------------------------------------------------------------
// XpYpZp      u      v      w       u_ x       v_ y       w_ z 
// XpYpZm     ru     rv  -  rw      ru_ x      rv_ y      rw_ z 
// XpYmZp    q u  - q v    q w     q u_ x     q v_ y     q w_ z 
// XpYmZm    qru  - qrv  - qrw     qru_ x     qrv_ y     qrw_ z 
// XmYpZp  -p  u   p  v   p  w    p  u_ x    p  v_ y    p  w_ z 
// XmYpZm  -p ru   p rv  -p rw    p ru_ x    p rv_ y    p rw_ z            
// XmYmZp  -pq u  -pq v   pq w    pq u_ x    pq v_ y    pq w_ z             
// XmYmZm  -pqru  -pqrv  -pqrw    pqru_ x    pqrv_ y    pqrw_ z            
// --------------------------------------------------------------------------------------------
//       
// FINAL ANSWER
// displacements, simplified; strain, simplified
// sec    u(sec)  v(sec) w(sec)      eXX       eYY       eZZ      eYZ      eXZ      eXY     
// ----------------------------------------------------------------------------------------
// XpYpZp      u      v      w       eXX       eYY       eZZ      eYZ      eXZ      eXY
// XpYpZm     ru     rv  -  rw      reXX      reYY      reZZ    -reYZ    -reXZ     reXY
// XpYmZp    q u  - q v    q w     q eXX     q eYY     q eZZ   -q eYZ    q eXZ   -q eXY
// XpYmZm    qru  - qrv  - qrw     qreXX     qreYY     qreZZ    qreYZ   -qreXZ   -qreXY
// XmYpZp  -p  u   p  v   p  w    p  eXX    p  eYY    p  eZZ   p  eYZ  -p  eXZ  -p  eXY
// XmYpZm  -p ru   p rv  -p rw    p reXX    p reYY    p reZZ  -p reYZ   p reXZ  -p reXY 
// XmYmZp  -pq u  -pq v   pq w    pq eXX    pq eYY    pq eZZ  -pq eYZ  -pq eXZ   pq eXY 
// XmYmZm  -pqru  -pqrv  -pqrw    pqreXX    pqreYY    pqreZZ   pqreYZ   pqreXZ   pqreXY 
// ----------------------------------------------------------------------------------------                       

// strain - target output for different sectors:
// sec            eXX         eYY         eZZ        eYZ        eXZ        eXY
// ---------------------------------------------------------------------------
// XpYpZp         (1)         (1)         (1)        (1)        (1)        (1)
// XpYpZm          pz          pz          pz        -pz        -pz         pz
// XpYmZp       py          py          py        -py         py        -py   
// XpYmZm       py*pz       py*pz       py*pz      py*pz     -py*pz     -py*pz
// XmYpZp    px*         px*         px*        px*       -px*       -px*     
// XmYpZm    px*   pz    px*   pz    px*   pz  -px*   pz   px*   pz  -px*   pz
// XmYmZp    px*py       px*py       px*py     -px*py     -px*py      px*py   
// XmYmZm    px*py*pz    px*py*pz    px*py*pz   px*py*pz   px*py*pz   px*py*pz
// ---------------------------------------------------------------------------
