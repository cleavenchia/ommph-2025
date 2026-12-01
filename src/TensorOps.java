import java.util.*;

public class TensorOps {
    public static int[][] vo2DToLinLUT() {
        // return int array M where M[I][J] = n
        // where I, J = 1,...,6
        // and n = 1,...,21
        int[][] M = new int[][] {   { 1,  2,  3,  4,  5,  6},
                                    { 2,  7,  8,  9, 10, 11},
                                    { 3,  8, 12, 13, 14, 15},
                                    { 4,  9, 13, 16, 17, 18},
                                    { 5, 10, 14, 17, 19, 20},
                                    { 6, 11, 15, 18, 20, 21}};
        return M;
    }

    public static int[] linToVo2DLUT() {
        // return int list L where L[n] = m, m = 10*i + j <=> ij
        // where i, j = 1,...,6
        // and n = 1,...,21
        int[] L = new int[] {11, 12, 13, 14, 15, 16, 22, 23, 24, 25, 26,
                             33, 34, 35, 36, 44, 45, 46, 55, 56, 66};
        return L;
    }

    public static int[] vo1DToCart2DLUT() {
        // convert voigt to cartesian
        // return list v2c where v2c(k) = ij
        //  k =  1,  2,  3,  4,  5,  6
        // ij = 11, 22, 33, 23, 13, 12
        int[] v2c = {11, 22, 33, 23, 13, 12};
        return v2c;
    }

    public static int[][] cart2DToVo1DLUT() {
        // convert cartesian to voigt
        // return array c2v where c2v(ij) or c2v(i,j) = k
        //  k =  1,  2,  3,  4,  5,  6
        // ij = 11, 22, 33, 23, 13, 12
        int[][] c2v = { {1, 6, 5},
                        {6, 2, 4},
                        {5, 4, 3}};
        return c2v;
    }

    



    // added 20250402
    public static int getLinIdxFrVo2D(int vo) {
        // convert ij to n
        // where i, j = 1,...,6
        // and n = 1,...,21
        int j = vo % 10;
        int i = vo / 10;
        int[][] M = vo2DToLinLUT();
        return M[i-1][j-1];
    }

    // added 20250402
    public static int getLinIdxFrVo2D(int i, int j) {
        // convert ij to n
        // where i, j = 1,...,6
        // and n = 1,...,21
        int[][] M = vo2DToLinLUT();
        return M[i-1][j-1];
    }

    // added 20250402
    public static int[] getVo2DFrLinIdx(int idx) {
        // convert idx to ij
        // where i, j = 1,...,6
        // and idx = 1,...,21
        int[] L = linToVo2DLUT();
        int N = L[idx-1];
        int i = N/10;
        int j = N%10;
        return new int[] {i, j};
    }

    // added 20250404
    public static int[] getCart2DFrVo1D(int vo) {
        // get list (i, j) (= 1,2,3) from vo=1,...,6
        int[] L = vo1DToCart2DLUT();
        int ij = L[vo-1];
        int i = ij/10;
        int j = ij%10;
        return new int[] {i, j};
    }

    // added 20250404
    public static int getVo1DFrCart2D(int ij) {
        // get vo=1,...,6 from ij = (11,22,33,23,13,12)
        int i = ij/10;
        int j = ij%10;
        int[][] M = cart2DToVo1DLUT();
        int v = M[i-1][j-1];
        return v;
    }

    // added 20250404
    public static int getVo1DFrCart2D(int i, int j) {
        // get vo=1,...,6 from i, j = 1, 2, 3
        int[][] M = cart2DToVo1DLUT();
        int v = M[i-1][j-1];
        return v;
    }














    public static void main(String[] args) {
        System.out.println("vo2DToLinLUT");
        System.out.println(Arrays.deepToString(vo2DToLinLUT()));
        System.out.println("");

        System.out.println("linToVo2DLUT");
        System.out.println(Arrays.toString(linToVo2DLUT()));
        System.out.println("");

        System.out.println("cart2DToVo1DLUT");
        System.out.println(Arrays.deepToString(cart2DToVo1DLUT()));
        System.out.println("");

        System.out.println("vo1DToCart2DLUT");
        System.out.println(Arrays.toString(vo1DToCart2DLUT()));
        System.out.println("");

        for (int i = 1; i <= 6; i++) {
            for (int j = 1; j <= 6; j++) {
                if (i <= j) {
                    int ij1 = 10*i + j;
                    System.out.println(ij1);
                    int n1 = getLinIdxFrVo2D(ij1);
                    int n2 = getLinIdxFrVo2D(i,j);
                    System.out.println("getLinIdxFrVo2D(" + ij1 + ") = " + n1);
                    System.out.println("getLinIdxFrVo2D(" + i + "," + j + ") = " + n2);
                }
            }
        }
        System.out.println("");

        for (int i = 1; i <= 21; i++) {
            int[] ij2 = getVo2DFrLinIdx(i);
            System.out.println("getVo2DFrLinIdx(" + i + ") = " + ij2[0] + ij2[1]);
        }
        System.out.println("");

        for (int vo = 1; vo <= 6; vo++) {
            int[] L = getCart2DFrVo1D(vo);
            System.out.println("getCart2DFrVo1D(" + vo + ") = " + L[0] + L[1]);
        }
        System.out.println("");

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i <= j) {
                    int ij1 = 10*i + j;
                    System.out.println(ij1);
                    int n1 = getVo1DFrCart2D(ij1);
                    int n2 = getVo1DFrCart2D(i,j);
                    System.out.println("getVo1DFrCart2D(" + ij1 + ") = " + n1);
                    System.out.println("getVo1DFrCart2D(" + i + "," + j + ") = " + n2);
                }
            }
        }
        System.out.println("");
        
        System.out.println("");
        System.out.println("");
    }
    
}
