import java.util.*;

public class SymbMat {
    // adapted from https://introcs.cs.princeton.edu/java/95linear/Matrix.java.html
    private final int Nr;             // number of rows
    private final int Nc;             // number of columns
    private final String[][] data;   // M-by-N array; changed to public for access and output
    // private final String[] vec;
    
    // constructor
    // create M-by-N matrix of 0's
    public SymbMat(int Nr, int Nc) {
        this.Nr = Nr;
        this.Nc = Nc;
        data = new String[Nr][Nc];
    }

    // create matrix based on 2d array
    public SymbMat(String[][] data) {
        Nr = data.length;
        Nc = data[0].length;
        this.data = new String[Nr][Nc];
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                this.data[i][j] = data[i][j];
            }
        }
    }
    

    // TODO: add new SymbMat given double[][], i.e. convert double array to SymbMat
    //      AStrArr[i][j] = String.valueOf(this.data[i][j]);
    // TODO: add new SymbMat given String[], i.e. convert col vec into SymbMat
    public SymbMat withVector(String[] vec) {
        int N = vec.length;
        SymbMat M = new SymbMat(N, 1);
        for (int i = 0; i < N; i++) {
            this.data[i][0] = vec[i];
        } 
        return M;

    }

    public SymbMat withVector(String vx, String vy, String vz) {
        String[] vec = {vx, vy, vz};
        int N = vec.length;
        SymbMat M = new SymbMat(N, 1);
        for (int i = 0; i < N; i++) {
            this.data[i][0] = vec[i];
        } 
        return M;
    }

    

    // print matrix to standard output
    public void show() {
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                System.out.printf("%s   ", data[i][j]);
            }
            System.out.println();
        }
        
    }

    // create and return the transpose of the invoking matrix
    public SymbMat transpose() {
        SymbMat A = new SymbMat(Nc, Nr);
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                A.data[j][i] = this.data[i][j];
            }
        }
        return A;
    }

    // // symbolic addition
    // public SymbMat plus(SymbMat B) {
    //     SymbMat A = this;
    //     // check that dims of both matrices are same
    //     if (B.Nr != A.Nr || B.Nc != A.Nc) {
    //         throw new RuntimeException("ERROR: Dimensions of both matrices are not identical");
    //     }
    //     SymbMat C = new SymbMat(Nr, Nc);
    //     for (int i = 0; i < Nr; i++) {
    //         for (int j = 0; j < Nc; j++) {
    //             C.data[i][j] = A.data[i][j] + " + " + B.data[i][j];
    //         }
    //     }
    //     return C;
    // }

    // symbolic subtraction
    public SymbMat plus(SymbMat B) {
        SymbMat A = this;
        SymbMat C = A.elemOp(B, "+");
        return C;
    }

    // symbolic subtraction
    public SymbMat minus(SymbMat B) {
        SymbMat A = this;
        SymbMat C = A.elemOp(B, "-");
        return C;
    }

    // symbolic element-wise multiplication
    public SymbMat elemTimes(SymbMat B) {
        SymbMat A = this;
        SymbMat C = A.elemOp(B, "*");
        return C;
    }

    // symbolic element-wise multiplication
    public SymbMat elemDiv(SymbMat B) {
        SymbMat A = this;
        SymbMat C = A.elemOp(B, "/");
        return C;
    }

    // symbolic element-wise multiplication
    public SymbMat elemOp(SymbMat B, String op) {
        SymbMat A = this;
        // check that dims of both matrices are same
        if (B.Nr != A.Nr || B.Nc != A.Nc) {
            throw new RuntimeException("ERROR: Dimensions of both matrices are not identical");
        }
        SymbMat C = new SymbMat(Nr, Nc);
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                C.data[i][j] = A.data[i][j] + " " + op + " " + B.data[i][j];
            }
        }
        return C;
    }

    public SymbMat encap(String expr) {
        // A --> expr(A), element-wise
        // e.g. A_ij --> expr(A_ij)
        SymbMat A = this;
        SymbMat C = new SymbMat(Nr, Nc);
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                C.data[i][j] = expr + "(" + A.data[i][j] + ")";
            }
        }
        return C;
    }

    public SymbMat prefix(String expr) {
        // A --> exprA, element-wise
        // e.g. A_ij --> exprA_ij
        SymbMat A = this;
        SymbMat C = new SymbMat(Nr, Nc);
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                C.data[i][j] = expr + A.data[i][j];
            }
        }
        return C;
    }

    // TODO: FIX
    public SymbMat scalarTimes(String expr, boolean exclZero) {
        // A --> exprA, element-wise
        // e.g. A_ij --> exprA_ij
        SymbMat A = this;
        SymbMat C = new SymbMat(Nr, Nc);
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                boolean zeroExists = (expr.equals("0") || A.data[i][j].equals("0"));
                // boolean minusoneExists = (expr.equals("-1") || A.data[i][j].equals("-1"));
                // boolean oneExists = (expr.equals("0") || A.data[i][j].equals("0"));
                if (!zeroExists || !exclZero) {
                    C.data[i][j] = expr + "*" + A.data[i][j];
                }
                if (expr.equals("1")) {
                    C.data[i][j] = A.data[i][j];
                }
                if (A.data[i][j].equals("1")) {
                    C.data[i][j] = expr;
                }
                if (expr.equals("-1")) {
                    C.data[i][j] = "-" + A.data[i][j];
                }
                if (A.data[i][j].equals("-1")) {
                    C.data[i][j] = "-" + expr;
                }

                // if null, use zero
                if (C.data[i][j] == null) {
                    C.data[i][j] = "0";
                }
            }
        }
        return C;
    }


    // symbolic mult
    // elements of matrix = full symbolic expression
    public SymbMat times(SymbMat B, boolean exclZero) {
        SymbMat A = this;
        String[][] Astr = A.data;
        String[][] Bstr = B.data;

        int ANr = Astr.length;
        int ANc = Astr[0].length;
        int BNr = Bstr.length;
        int BNc = Bstr[0].length;
        if (ANc != BNr) {
            throw new RuntimeException("ERROR: A*B - no. of cols in A != no. of rows in B");
        }
        // String nameC = "C";

        
        String[][] Cstr = new String[ANr][BNc];

        for (int i = 0; i < ANr; i++) {
            for (int j = 0; j < BNc; j++) {
                Cstr[i][j] = "0";
            }
        }
        

        // A*B = C <==> C_ij = A_ik*B_kj
        for (int i = 0; i < ANr; i++) {
            for (int j = 0; j < BNc; j++) {
                for (int k = 0; k < ANc; k++) {
                    String Astr_ik = Astr[i][k];
                    String Bstr_kj = Bstr[k][j];
                    boolean zeroExists = (Astr_ik.equals("0") || Bstr_kj.equals("0") || Astr_ik.equals("(0)"));
                    
                    // if no zero terms, or include zero, then print full string
                    if (!zeroExists || !exclZero) {
                        // with handling of +/-1 terms
                        if (Bstr_kj.equals("1") && !Astr_ik.equals("1")) {
                            Cstr[i][j] = Cstr[i][j] + " + " + Astr_ik;
                        } else if (Astr_ik.equals("1") && !Bstr_kj.equals("1")) {
                            Cstr[i][j] = Cstr[i][j] + " + " + Bstr_kj;
                        // TODO: figure out why this does not work
                        // } else if (Bstr_kj.equals("-1") && !Astr_ik.equals("-1")) {
                        //     Cstr[i][j] = Cstr[i][j] + " - " + Astr_ik;
                        // } else if (Astr_ik.equals("-1") && !Bstr_kj.equals("-1")) {
                        //     Cstr[i][j] = Cstr[i][j] + " - " + Bstr_kj;
                        } else {
                            Cstr[i][j] = Cstr[i][j] + " + " + Astr_ik + "*" + Bstr_kj;
                        }

                        // old
                        // Cstr[i][j] = Cstr[i][j] + " + " + Astr_ik + "*" + Bstr_kj;
                    }

                    
                    // if (Bstr_kj.equals("-1")) {
                    //     Cstr[i][j] = Cstr[i][j] + " - " + Astr_ik;
                    // }
                    // if (Astr_ik.equals("-1")) {
                    //     Cstr[i][j] = Cstr[i][j] + " - " + Bstr_kj;
                    // }
    
                    // // if null, use zero
                    // if (Cstr[i][j] == null) {
                    //     Cstr[i][j] = "0";
                    // }
                    
                }

                // // if null, use zero
                // if (Cstr[i][j] == null) {
                //     Cstr[i][j] = "0";
                // }

                // remove leading zero, add brackets
                String rawStr = Cstr[i][j];
                String finStr = Cstr[i][j];
                if (rawStr.length() > 4) { 
                    finStr = rawStr.substring(4);
                }

                Cstr[i][j] = "(" + finStr + ")";
                // System.out.println(nameC+"_"+i+j+" = (" + finStr + ")");
            }
        }
        SymbMat C = new SymbMat(Cstr);
        return C;
    }

    // dot product between (column) vectors
    // A.vecDotB = AT*B
    public SymbMat vecDot(SymbMat B) {
        SymbMat A = this;
        // assert vectors are of correct sizes
        boolean isAColVec = (A.Nr > 1 && A.Nc == 1);
        boolean isARowVec = (A.Nr == 1 && A.Nc > 1);
        boolean isBColVec = (B.Nr > 1 && B.Nc == 1);
        boolean isBRowVec = (B.Nr == 1 && B.Nc > 1);

        if (!isAColVec && !isARowVec && !isBColVec && !isBRowVec) {
            throw new RuntimeException("ERROR: A.vecdot(B): Either A or B are not column/row vector");
        }

        SymbMat A1 = A;
        if (isAColVec) {
            A1 = A.transpose();
        } 

        SymbMat B1 = B;
        if (isBRowVec) {
            B1 = B.transpose();
        } 

        SymbMat C = A1.times(B1, false);
        return C;
    }

    // cross product between (column) vectors
    // A.vecCrossB = AT x B
    public SymbMat vecCross(SymbMat B) {
        SymbMat A = this;
        // assert vectors are of correct sizes
        boolean isAColVec = (A.Nr > 1 && A.Nc == 1);
        boolean isARowVec = (A.Nr == 1 && A.Nc > 1);
        boolean isBColVec = (B.Nr > 1 && B.Nc == 1);
        boolean isBRowVec = (B.Nr == 1 && B.Nc > 1);

        if (!isAColVec && !isARowVec && !isBColVec && !isBRowVec) {
            throw new RuntimeException("ERROR: A.vecdot(B): Either A or B are not column/row vector");
        }

        // convert A and B to col vecs
        SymbMat A1 = A;
        if (isARowVec) {
            A1 = A.transpose();
        } 

        SymbMat B1 = B;
        if (isBRowVec) {
            B1 = B.transpose();
        } 

        // do cross product here C = A x B
        /*
         * a x b = 
         * |  i  j  k |
         * | a0 a1 a2 |
         * | b0 b1 b2 |
         * = (a1b2-b1a2)i + (b0a2-a0b2)j + (a0b1-b0a1)j
         */
        String[][] A1d = A1.getData();
        String[][] B1d = B1.getData();
        String C0str = "(" + A1d[1][0] + "*" + B1d[2][0] + " - " + A1d[2][0] + "*" + B1d[1][0] + ")";
        String C1str = "(" + A1d[2][0] + "*" + B1d[0][0] + " - " + A1d[0][0] + "*" + B1d[2][0] + ")";
        String C2str = "(" + A1d[0][0] + "*" + B1d[1][0] + " - " + A1d[1][0] + "*" + B1d[0][0] + ")";
        // String[] Cstr = {C0str, C1str, C2str};

        SymbMat C = new SymbMat(3,1);
        C.withVector(C0str, C1str, C2str);
        return C;
    }

    public String[][] getData() {
        String[][] outDat = this.data;
        return outDat;
    }

    public String getString() {
        if (this.Nr > 1 || this.Nc > 1) {
            throw new RuntimeException("ERROR: not single element. Use getData() and index resultant string array output");
        }
        return this.data[0][0];
    }



    // test
    public static void main(String[] args) {
        String[][] s1 = new String[3][3];
        System.out.println(Arrays.deepToString(s1));
        System.out.println("");

        String[][] d1 = { { "1", "2", "3" }, { "4", "5", "6" }, { "7", "8", "9" } };
        SymbMat M1 = new SymbMat(d1);
        M1.show();
        System.out.println("");

        String[] v1 = { "1", "2", "3" };
        SymbMat Mv1 = new SymbMat(v1.length, 1);
        Mv1.withVector(v1);
        Mv1.show();
        System.out.println("");

        String[] vs = {"S1", "S2", "S3", "S4", "S5", "S6"};
        String[][] Cstr = { {"D11", "D12", "D12", "0", "0", "0"}, 
                            {"D12", "D11", "D12", "0", "0", "0"}, 
                            {"D12", "D12", "D11", "0", "0", "0"}, 
                            {"0", "0", "0", "D44", "0", "0"}, 
                            {"0", "0", "0", "0", "D44", "0"}, 
                            {"0", "0", "0", "0", "0", "D44"}};
        SymbMat vsM = new SymbMat(vs.length, 1);
        vsM.withVector(vs);
        vsM.show();
        System.out.println("");

        SymbMat C1 = new SymbMat(Cstr);
        C1.show();
        System.out.println("");

        C1.times(vsM, false).show();

        SymbMat v2 = new SymbMat(3, 1);
        v2.withVector("Ex", "Ey", "Ez");
        v2.show();
        System.out.println("");

        SymbMat M1T = M1.transpose();
        M1T.show();
        System.out.println("");

        SymbMat v2T = v2.transpose();
        v2T.show();
        System.out.println("");

        SymbMat M3 = M1.plus(M1T);
        M3.show();
        System.out.println("");

        SymbMat M3a = M1.minus(M1T);
        M3a.show();
        System.out.println("");

        // check if throw runtime exception
        // SymbMat M3b = M1.minus(v2);
        // M3b.show();
        // System.out.println("");

        SymbMat M4 = M1.elemTimes(M1T);
        M4.show();
        System.out.println("");

        SymbMat M4a = M1.elemDiv(M1T);
        M4a.show();
        System.out.println("");

        // v3 = 
        v2.vecDot(v2).show();
        System.out.println("");
        // M1.vecDot(v2).show();

        // String outExp = SymbMat.bracket()

        // test rotation
        String[][] Rstr = { {"c2", "s2", "0", "0", "0", "2sc"}, 
                            {"s2", "c2", "0", "0", "0", "-2sc"}, 
                            {"0", "0", "1", "0", "0", "0"}, 
                            {"0", "0", "0", "c", "-s", "0"}, 
                            {"0", "0", "0", "s", "c", "0"}, 
                            {"-sc", "sc", "0", "0", "0", "(c2-s2)"}};
        SymbMat R1 = new SymbMat(Rstr);

        // multiply: RT.C.R from right to left
        SymbMat CR = R1.times(C1,true);
        CR.show();
        System.out.println("");
        SymbMat RTCR = CR.times(R1.transpose(), true);
        RTCR.show();
        System.out.println("");

        String[][] R2str = { {"cos(rxtal)^2", "sin(rxtal)^2", "0", "0", "0", "2*sin(rxtal)*cos(rxtal)"}, 
                            {"sin(rxtal)^2", "cos(rxtal)^2", "0", "0", "0", "-2*sin(rxtal)*cos(rxtal)"}, 
                            {"0", "0", "1", "0", "0", "0"}, 
                            {"0", "0", "0", "cos(rxtal)", "-sin(rxtal)", "0"}, 
                            {"0", "0", "0", "sin(rxtal)", "cos(rxtal)", "0"}, 
                            {"-sin(rxtal)*cos(rxtal)", "sin(rxtal)*cos(rxtal)", "0", "0", "0", "(cos(rxtal)^2-sin(rxtal)^2)"}};
        SymbMat R2 = new SymbMat(R2str);

        String[][] C2str = { {"c11", "c12", "c13", "0", "0", "c16"}, 
                            {"c12", "c11", "c12", "0", "0", "0"}, 
                            {"c13", "c12", "c33", "0", "0", "0"}, 
                            {"0", "0", "0", "c44", "0", "0"}, 
                            {"0", "0", "0", "0", "c44", "0"}, 
                            {"c16", "0", "0", "0", "0", "c66"}};
        SymbMat C2 = new SymbMat(C2str);
        C2.show();
        System.out.println("");

        // multiply: RT.C.R from right to left
        SymbMat C2R = R2.times(C2,true);
        C2R.show();
        System.out.println("");
        SymbMat RTC2R = C2R.times(R2.transpose(), true);
        RTC2R.show();
        System.out.println("");

        // test for SiV rotation
        // rotation about z (to undo rxtal)
        String[][] RZstr = {{"cr", "-sr", "0"},
                            {"sr", "cr", "0"},
                            {"0", "0", "1"}};
        SymbMat RZ = new SymbMat(RZstr);

        // rotation from geom xyz to SiV basis
        String[][] RSstr = {{"xSx", "xSy", "xSz"},
                            {"ySx", "ySy", "ySz"},
                            {"zSx", "zSy", "zSz"}};
        SymbMat RS = new SymbMat(RSstr);

        // strain tensor in sim basis
        String[][] eSstr = {{"eXX", "eXY", "eXZ"},
                            {"eXY", "eYY", "eYZ"},
                            {"eXZ", "eYZ", "eZZ"}};
        SymbMat eS = new SymbMat(eSstr);

        // RTot = RS*RZ
        // eSiV = RTot*eS*RTot.transpose
        // SymbMat A.times(B) = A*B
        SymbMat RTot = RS.times(RZ, true);
        SymbMat eSiV = RTot.times(eS, true).times(RTot.transpose(), false);
        // eSiV.show();
        String[][] eSiVDat = eSiV.getData();
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i <= j) {
                    System.out.println("eSiV_"+i+j);
                    System.out.println(eSiVDat[i-1][j-1]);
                }
            }
        }
        System.out.println("");

        // test cross product
        


        /*
         * x = y x z
         *    i  j  k
         *    1 -1  0
         *    1  1  1
         * 
         */
        

    }
}
