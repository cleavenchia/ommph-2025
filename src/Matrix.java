// import java.util.*;

public class Matrix {
    // adapted from https://introcs.cs.princeton.edu/java/95linear/Matrix.java.html
    // M --> Nr, N --> Nc
    private final int Nr;             // number of rows
    private final int Nc;             // number of columns
    private final double[][] data;   // M-by-N array

    // constructor
    // create M-by-N matrix of 0's
    public Matrix(int Nr, int Nc) {
        this.Nr = Nr;
        this.Nc = Nc;
        data = new double[Nr][Nc];
    }

    // create matrix based on 2d array
    public Matrix(double[][] data) {
        Nr = data.length;
        Nc = data[0].length;
        this.data = new double[Nr][Nc];
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                this.data[i][j] = data[i][j];
            }
        }
    }

    // copy constructor
    @SuppressWarnings("unused")
    private Matrix(Matrix A) { 
        this(A.data); 
    }

    // create and return the N-by-N identity matrix
    public static Matrix identity(int N) {
        Matrix I = new Matrix(N, N);
        for (int i = 0; i < N; i++) {
            I.data[i][i] = 1;
        }
        return I;
    }

    // create and return the transpose of the invoking matrix
    public Matrix transpose() {
        Matrix A = new Matrix(Nc, Nr);
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                A.data[j][i] = this.data[i][j];
            }
        }
        return A;
    }

    // return C = A + B
    public Matrix plus(Matrix B) {
        Matrix A = this;
        // check that dims of both matrices are same
        if (B.Nr != A.Nr || B.Nc != A.Nc) {
            throw new RuntimeException("ERROR: Dimensions of both matrices are not identical");
        }
        Matrix C = new Matrix(Nr, Nc);
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                C.data[i][j] = A.data[i][j] + B.data[i][j];
            }
        }
        return C;
    }

    // return C = A - B
    public Matrix minus(Matrix B) {
        Matrix A = this;
        // check that dims of both matrices are same
        if (B.Nr != A.Nr || B.Nc != A.Nc) {
            throw new RuntimeException("ERROR: Dimensions of both matrices are not identical");
        }
        Matrix C = new Matrix(Nr, Nc);
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                C.data[i][j] = A.data[i][j] - B.data[i][j];
            }
        }
        return C;
    }

    // return C = A * B
    public Matrix times(Matrix B) {
        Matrix A = this;
        if (A.Nc != B.Nr) {
            throw new RuntimeException("ERROR: A*B - no. of cols in A != no. of rows in B");}
        Matrix C = new Matrix(A.Nr, B.Nc);
        for (int i = 0; i < C.Nr; i++) {
            for (int j = 0; j < C.Nc; j++) {
                for (int k = 0; k < A.Nc; k++) {
                    C.data[i][j] += (A.data[i][k] * B.data[k][j]);
                }
            }
        }
        return C;
    }

    // print matrix to standard output
    public void show() {
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                System.out.printf("%9.4f ", data[i][j]);
            }
            System.out.println();
        }
        
    }

    // added 20250311: overload
    // print matrix to standard output
    public void show(String fmt) {
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                System.out.printf(fmt, data[i][j]);
            }
            System.out.println();
        }
    }

    // added 20250311
    // show matrix as string array
    public String[][] toStringArray() {
        String[][] AStrArr = new String[Nc][Nr];
        for (int i = 0; i < Nr; i++) {
            for (int j = 0; j < Nc; j++) {
                AStrArr[i][j] = String.valueOf(this.data[i][j]);
                System.out.println(AStrArr[i][j]);
            }
            System.out.println();   
        }
        // System.out.println(Arrays.deepToString(AStrArr));
        return AStrArr;
    }

    // added 20250311
    // show multiplication of matrices as string array
    // public String[][] symbolicTimes(Matrix B, String nameA, String nameB, String nameC) {
    public void symbolicTimes(Matrix B, String nameA, String nameB, String nameC) {
        Matrix A = this;
        if (A.Nc != B.Nr) {
            throw new RuntimeException("ERROR: A*B - no. of cols in A != no. of rows in B");
        }
        // init new string arrays
        String[][] Astr = new String[A.Nr][A.Nc];
        String[][] Bstr = new String[B.Nr][B.Nc];
        String[][] Cstr = new String[A.Nr][B.Nc];

        // A*B = C <==> C_ij = A_ik*B_kj
        for (int i = 0; i < A.Nr; i++) {
            for (int j = 0; j < B.Nc; j++) {
                Cstr[i][j] = "0";
            }
            for (int k = 0; k < A.Nc; k++) {
                Astr[i][k] = nameA + i + k;
            }
        }

        for (int i = 0; i < B.Nr; i++) {
            for (int j = 0; j < B.Nc; j++) {
                Bstr[i][j] = nameB + i + j;
            }
        }


        // Matrix C = new Matrix(A.Nr, B.Nc);
        for (int i = 0; i < A.Nr; i++) {
            for (int j = 0; j < B.Nc; j++) {
                for (int k = 0; k < A.Nc; k++) {
                    Cstr[i][j] = Cstr[i][j] + " + " + Astr[i][k] + "*" + Bstr[k][j];
                }

                // remove leading zero, add brackets
                String rawStr = Cstr[i][j];
                String finStr = rawStr.substring(4);
                System.out.println(nameC+"_"+i+j+" = (" + finStr + ")");
            }
        }
        // return Cstr;
    }

    // added 20250311
    // show multiplication of matrices as string array
    // overloaded method: input is two string arrays
    public static void symbolicMatrixTimes(String[][] Astr, String[][] Bstr, String nameC) {
        int ANr = Astr.length;
        int ANc = Astr[0].length;
        int BNr = Bstr.length;
        int BNc = Bstr[0].length;
        if (ANc != BNr) {
            throw new RuntimeException("ERROR: A*B - no. of cols in A != no. of rows in B");
        }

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
                    Cstr[i][j] = Cstr[i][j] + " + " + Astr[i][k] + "*" + Bstr[k][j];
                }

                // remove leading zero, add brackets
                String rawStr = Cstr[i][j];
                String finStr = rawStr.substring(4);
                System.out.println(nameC+"_"+i+j+" = (" + finStr + ")");
            }
        }
        // return Cstr;
    }

    // test
    public static void main(String[] args) {
        double[][] d = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        Matrix A = new Matrix(d);
        A.show();
        System.out.println();

        Matrix B = A.transpose();
        B.show();
        System.out.println();

        Matrix C = Matrix.identity(5);
        C.show();
        System.out.println();

        A.plus(B).show();
        System.out.println();

        B.times(A).show();
        System.out.println();

        A.toStringArray();

        A.symbolicTimes(B, "A", "B", "C");

        String[][] Cstr = { {"D11", "D12", "D13", "0", "0", "0"}, 
                            {"D12", "D11", "D13", "0", "0", "0"}, 
                            {"D13", "D13", "D33", "0", "0", "0"}, 
                            {"0", "0", "0", "D44", "0", "0"}, 
                            {"0", "0", "0", "0", "D44", "0"}, 
                            {"0", "0", "0", "0", "0", "D66"}};

        String[][] matM = new String[6][6];
        // init
        for (int i=0; i<6; i++) {
            for (int j=0; j<6; j++) {
                matM[i][j] = "M_"+i+j;
            }
        }

        symbolicMatrixTimes(Cstr, matM, "CM");
        System.out.println("");
        
        Matrix vec = new Matrix(6,1);
        vec.show();

    }

    


}
