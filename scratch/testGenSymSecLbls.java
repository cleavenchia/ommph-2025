import java.util.*;
public class testGenSymSecLbls {
    public static void main(String[] args) {
        int xsymInt = 0;
        int ysymInt = 0;
        int zsymInt = 1;
        String[] lbls = new String[] {"p", "m"};

        // idea of using binary
        // - print all possible labels
        for (int i=0; i<=1; i++) {
            for (int j=0; j<=1; j++) {
                for (int k=0; k<=1; k++) {
                    int bin = i*4 + j*2 + k*1;
                    String secLbl = "X" + lbls[i] + "Y" + lbls[j] + "Z" + lbls[k];
                    System.out.println(secLbl + " " + i + " " + j + " " + k + " " + bin);
                }
            }
        }
        System.out.println("");

        // return indices based on specified sym
        int cnt = 0;
        int Nsec = (int) Math.pow(2, (xsymInt+ysymInt+zsymInt));
        int[] secIdxList = new int[Nsec];
        for (int i=0; i<=xsymInt; i++) {
            for (int j=0; j<=ysymInt; j++) {
                for (int k=0; k<=zsymInt; k++) {
                    int bin = i*4 + j*2 + k*1;
                    String secLbl = "X" + lbls[i] + "Y" + lbls[j] + "Z" + lbls[k];
                    System.out.println(secLbl + " " + i + " " + j + " " + k + " " + bin);
                    secIdxList[cnt] = bin;
                    cnt += 1;
                }
            }
        }
        System.out.println(Arrays.toString(secIdxList));

        for (int i : secIdxList) {
            System.out.println(SymOps.secLblLUT()[i]);
        }
        System.out.println("");

        // test convert no. to binary
        for (int n=0; n<8; n++) {
            int i = n/4;
            int j = (n%4) / 2;
            int k = (n%4) % 2;
            System.out.println(""+n+i+j+k);
        }
        String[][] outArr = new String[3][3];
        System.out.println(Arrays.deepToString(outArr));
        System.out.println(outArr[0][0]+"a");

        // below: wrong implementation
        // if no sign flip, prefactor is one
        // // test sign flips
        // // a, b, c = +/-1; px/y/z = p, q, r = +/1
        // // want:
        // // u(-x) = -pu(x), u(-y) = +qu(y), u(-z) = +ru(z)
        // // v(-x) = +pv(x), v(-y) = -qv(y), v(-z) = +rv(z)
        // // w(-x) = +pw(x), w(-y) = +qw(y), w(-z) = -rw(z)
        // //
        // // under different sectors:
        // // sec    x y z n
        // // XpYpZp 0 0 0 0  u  v  w
        // // XpYpZm 0 0 1 1  u  v -w
        // // XpYmZp 0 1 0 2  u -v  w
        // // XpYmZm 0 1 1 3  u -v -w
        // // XmYpZp 1 0 0 4 -u  v  w
        // // XmYpZm 1 0 1 5 -u  v -w
        // // XmYmZp 1 1 0 6 -u -v  w
        // // XmYmZm 1 1 1 7 -u -v -w
        
        // //
        // // u(ax, by, cz) = a*p*q*r*u(x, y, z)
        // // v(ax, by, cz) = b*p*q*r*v(x, y, z)
        // // w(ax, by, cz) = c*p*q*r*v(x, y, z)


        // // p, q, r
        // SymbExp px = new SymbExp("px");
        // SymbExp py = new SymbExp("py");
        // SymbExp pz = new SymbExp("pz");
        // String[] dispComps = new String[] {"u", "v", "w"};
        // for (int di=0; di<3; di++) {
        //     String exprIn = dispComps[di];
        //     // String[] sgnFlip = SymOps.dispSgnFlipLUT()[di];

        //     SymbExp exprS = new SymbExp(exprIn);
        //     SymbExp exprCMax = exprS.brac("compt.maxNB");

        //     for (int si=0; si<8; si++) {
        //         System.out.println(exprIn + ", sec " + SymOps.secLblLUT()[si]);

        //         String sec = SymOps.secLblLUT()[si];
        //         String[] sgn = SymOps.secSgnStrLUT()[si];
                
        //         SymbExp reflSgn = new SymbExp(sgn[di]+"1");
                
        //         SymbExp exprG = exprS.brac("compt.ge"+sec);
        //         SymbExp exprPlt = reflSgn.times(px).times(py).times(pz).times(exprG).div(exprCMax);
        //         String exprStr = exprPlt.getString();
        //         System.out.println(exprStr);
        //     }
        // }

        
        


        




















        // // get total no. of sectors 
        // int Nc = xsymInt + ysymInt + zsymInt;
        // int Nsec = (int) Math.pow(2, Nc);
        // String[] symSecLblList = new String[Nsec];
        // String[] lbls = new String[] {"p", "m"};
        // int cnt = 0;

        // for (int i=0; i<=xsymInt; i++) {
        //     for (int j=0; j<=ysymInt; j++) {
        //         for (int k=0; k<=zsymInt; k++) {
        //             symSecLblList[cnt] = "X" + lbls[i] + "Y" + lbls[j] + "Z" + lbls[k];
        //             System.out.println(symSecLblList[cnt]);
        //             cnt += 1;
        //         }
        //     }
        // }

        // for (int li=0; li<symSecLblList.length; li++) {
        //     char xSgnC = symSecLblList[li].charAt(1);
        //     String xSgn = String.valueOf(xSgnC);
        //     System.out.println(symSecLblList[li].indexOf("X"));
        //     System.out.println(symSecLblList[li].indexOf("Y"));
        //     System.out.println(xSgn + " " + xSgn.equals("p"));
        // }


        
        // strain - test sign flips
        // a, b, c = +/-1; px/y/z = p, q, r = +/1
        // want:
        // u(-x) = -pu(x), u(-y) = +qu(y), u(-z) = +ru(z)
        // v(-x) = +pv(x), v(-y) = -qv(y), v(-z) = +rv(z)
        // w(-x) = +pw(x), w(-y) = +qw(y), w(-z) = -rw(z)
        //
        // under different sectors:
        // TO REDO
        // x --> -x means u --> -pu, v --> pv, w --> pw
        // x --> -x means u --> -pu, v --> pv, w --> pw
        //
        // sec     x  y  z   u   v   w   eXX   eYY   eZZ   eYZ           eXZ           eXY
        // XpYpZp  x  y  z   u   v   w   u_x   v_y   w_z   v_z + w_y     u_z + w_x     u_y + v_x

        // XpYpZm  x  y -z  pu  qv -rw   pu_x  qv_y  rw_z  -qv_z - rw_y  -pu_z - rw_x   pu_y + qv_x
        
        // XpYmZp  x -y  z  pu -qv  rw   pu_x  qv_y  rw_z  -qv_z - rw_y   pu_z + rw_x  -pu_y - qv_x
        
        // XpYmZm  x -y -z  pu -qv -rw   pu_x  qv_y  rw_z   qv_z + rw_y  -pu_z - rw_x  -pu_y - qv_x
        
        // XmYpZp -x  y  z -pu  qv  rw   pu_x  qv_y  rw_z   qv_z + rw_y  -pu_z - rw_x  -pu_y - qv_x
        
        // XmYpZm -x  y -z -pu  qv -rw   pu_x  qv_y  rw_z  -qv_z - rw_y   pu_z + rw_x  -pu_y - qv_x
        
        // XmYmZp -x -y  z -pu -qv  rw   pu_x  qv_y  rw_z  -qv_z - rw_y  -pu_z - rw_x   pu_y + qv_x
        
        // XmYmZm -x -y -z -pu -qv -rw   pu_x  qv_y  rw_z   qv_z + rw_y   pu_z + rw_x   pu_y + qv_x
        //
        //
        // old:
        // sec     x  y  z   u   v   w   eXX   eYY   eZZ   eYZ           eXZ           eXY
        // XpYpZp  x  y  z  pu  qv  rw   pu_x  qv_y  rw_z   qv_z + rw_y   pu_z + rw_x   pu_y + qv_x
        // XpYpZm  x  y -z  pu  qv -rw   pu_x  qv_y  rw_z  -qv_z - rw_y  -pu_z - rw_x   pu_y + qv_x
        // XpYmZp  x -y  z  pu -qv  rw   pu_x  qv_y  rw_z  -qv_z - rw_y   pu_z + rw_x  -pu_y - qv_x
        // XpYmZm  x -y -z  pu -qv -rw   pu_x  qv_y  rw_z   qv_z + rw_y  -pu_z - rw_x  -pu_y - qv_x
        // XmYpZp -x  y  z -pu  qv  rw   pu_x  qv_y  rw_z   qv_z + rw_y  -pu_z - rw_x  -pu_y - qv_x
        // XmYpZm -x  y -z -pu  qv -rw   pu_x  qv_y  rw_z  -qv_z - rw_y   pu_z + rw_x  -pu_y - qv_x
        // XmYmZp -x -y  z -pu -qv  rw   pu_x  qv_y  rw_z  -qv_z - rw_y  -pu_z - rw_x   pu_y + qv_x
        // XmYmZm -x -y -z -pu -qv -rw   pu_x  qv_y  rw_z   qv_z + rw_y   pu_z + rw_x   pu_y + qv_x

        String[][] secStrainSymLUT = {  { "",  "",  "",  "",  "",  ""},
                                        { "",  "",  "", "-", "-",  ""},
                                        { "",  "",  "", "-",  "", "-"},
                                        { "",  "",  "",  "", "-", "-"},
                                        { "",  "",  "",  "", "-", "-"},
                                        { "",  "",  "", "-",  "", "-"},
                                        { "",  "",  "", "-", "-",  ""},
                                        { "",  "",  "",  "",  "",  ""}};

        














        // structure for mirroring geometry
        Boolean mirxExists = (Math.abs(xsymInt) == 1);
        Boolean miryExists = (Math.abs(ysymInt) == 1);
        Boolean mirzExists = (Math.abs(zsymInt) == 1);

        if (mirxExists) {
            // code here: xsym
            
        }

        if (miryExists) {
            // code here: ysym

            if (mirxExists) {
                // code here: xsym & ysym

            } else {
                // code here: ysym only

            }
            
            
        }

        if (mirzExists) {
            // code here: zsym

            if (mirxExists) {
                // code here: zsym & xsym

            } else if (miryExists) {
                // code here: zsym & ysym

            } else if (mirxExists && miryExists) {
                // code here: all syms

            } else {
                // code here: zsym only
            }
            
            
        }

    }
}
