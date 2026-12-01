import java.util.*;

// see notes below class
public class testStrainSecExprs {
    public static void main(String[] args) {
        // test parity v2
        String[][] sxA = {  {"-1",  "0",  "0"},
                            { "0",  "1",  "0"},
                            { "0",  "0",  "1"}};

        String[][] syA = {  { "1",  "0",  "0"},
                            { "0", "-1",  "0"},
                            { "0",  "0",  "1"}};

        String[][] szA = {  { "1",  "0",  "0"},
                            { "0",  "1",  "0"},
                            { "0",  "0", "-1"}};

        SymbMat sx = new SymbMat(sxA);
        SymbMat sy = new SymbMat(syA);
        SymbMat sz = new SymbMat(szA);
        System.out.println(Arrays.deepToString(sx.getData()));
        System.out.println(Arrays.deepToString(sy.getData()));
        System.out.println(Arrays.deepToString(sz.getData()));

        // parity with symmetry
        SymbMat psx = sx.scalarTimes("px", true);
        SymbMat psy = sy.scalarTimes("py", true);
        SymbMat psz = sz.scalarTimes("pz", true);
        System.out.println(Arrays.deepToString(psx.getData()));
        System.out.println(Arrays.deepToString(psy.getData()));
        System.out.println(Arrays.deepToString(psz.getData()));

        // displacement in XpYpZp sector
        String[] uvw = {"u", "v", "w"};
        SymbMat uvec = new SymbMat(3, 1);
        uvec.withVector(uvw);

        // displacement in each sector
        int Nsec1 = 8;
        for (int si=0; si<Nsec1; si++) {
            // convert XYZ p/m to ijk 0/1
            int i = si/4;
            int j = (si%4) / 2;
            int k = (si%4) % 2;

            System.out.println(""+i+j+k);
            uvec = new SymbMat(3, 1);
            uvec.withVector(uvw);

            // if sector sign label is m, apply parity with sym
            if (i==1) {uvec = psx.times(uvec, true);}
            if (j==1) {uvec = psy.times(uvec, true);}
            if (k==1) {uvec = psz.times(uvec, true);}

            // uvec.show();
            // System.out.println("");
            System.out.println( uvec.getData()[0][0] + "    " + 
                                uvec.getData()[1][0] + "    " + 
                                uvec.getData()[2][0]);
            System.out.println("");
        }

        // strain - apply another parity/sym op for coord flip, in addition to displacement
        for (int si=0; si<Nsec1; si++) {
            // convert XYZ p/m to ijk 0/1
            int i = si/4;
            int j = (si%4) / 2;
            int k = (si%4) % 2;

            System.out.println(""+i+j+k);
            String[][] eStr = { { "eXX",  "eXY",  "eXZ"},
                                { "eXY",  "eYY",  "eYZ"},
                                { "eXZ",  "eYZ",  "eZZ"}};
            SymbMat eMat = new SymbMat(eStr);

            // correct order: e' = ps.e.s
            // wrong order: e' = ps.s.e
            if (i==1) {eMat = psx.times(eMat, true).times(sx, true);}
            if (j==1) {eMat = psy.times(eMat, true).times(sy, true);}
            if (k==1) {eMat = psz.times(eMat, true).times(sz, true);}

            // print voigt components
            System.out.println( eMat.getData()[0][0] + "    " + 
                                eMat.getData()[1][1] + "    " + 
                                eMat.getData()[2][2] + "    " + 
                                eMat.getData()[1][2] + "    " + 
                                eMat.getData()[0][2] + "    " + 
                                eMat.getData()[0][1]);
            System.out.println("");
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

