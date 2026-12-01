import java.util.*;

// import org.apache.commons.math3.geometry.euclidean.threed.Rotation;

public class testMatrixMultToString {
    public static void main(String[] args) {
        // test 6x6 matrix * 6x1 vector --> 6x1 vector
        // double[][] geomPArr = new double[ntot][6];
        String[][] mat1 = new String[6][6];
        String[] vec1 = new String[6];
        String[] outvec = new String[6];

        // init output vec
        for (int i=0; i<6; i++) {
            outvec[i] = "0";
            vec1[i] = "v"+i;
            for (int j=0; j<6; j++) {
                mat1[i][j] = "M"+i+j;
            }
        }
        System.out.println(Arrays.deepToString(outvec));
        System.out.println(Arrays.deepToString(vec1));
        System.out.println(Arrays.deepToString(mat1));

        // test mult - good!
        // just need to check indexing is in right order
        // Mv = b --> b_i = M_ij*b_j
        // implement as class?
        for (int i=0; i<6; i++) {
            for (int j=0; j<6; j++) {
                outvec[i] = outvec[i] + "+" + mat1[i][j] + "*" + vec1[j];
            }
        }
        System.out.println(Arrays.deepToString(outvec));
        for (int i=0; i<6; i++) {
            System.out.println(outvec[i]);
        }

        // test matrix times matrix
        String[][] matM = new String[6][6];
        String[][] matN = new String[6][6];
        String[][] matA = new String[6][6];
        // init
        for (int i=0; i<6; i++) {
            for (int j=0; j<6; j++) {
                matM[i][j] = "M_"+i+j;
                matN[i][j] = "N_"+i+j;
                matA[i][j] = "0";
            }
        }

        // M*N = A <==> A_ij = M_ik*N_kj
        for (int i=0; i<6; i++) {
            for (int j=0; j<6; j++) {
                for (int k=0; k<6; k++) {
                    matA[i][j] = matA[i][j] + " + " + matM[i][k] + "*" + matN[k][j];
                }
            }
        }

        for (int i=0; i<6; i++) {
            for (int j=0; j<6; j++) {
                System.out.println("A_"+i+j+" = "+matA[i][j]);
            }
        }
        
        // test matrix times "matrix"
        String[][] matM6 = new String[6][6];
        String[][] matN1 = new String[6][1];
        String[][] matA1 = new String[6][1];
        // init
        for (int i=0; i<6; i++) {
            for (int j=0; j<6; j++) {
                matM6[i][j] = "M1_"+i+j;
            }
            for (int k=0; k<1; k++) {
                
                matN1[i][k] = "N1_"+i+k;
                matA1[i][k] = "0";
            }
        }

        // M*N = A <==> A_ij = M_ik*N_kj
        for (int i=0; i<6; i++) {
            for (int j=0; j<1; j++) {
                for (int k=0; k<6; k++) {
                    matA1[i][j] = matA1[i][j] + " + " + matM6[i][k] + "*" + matN1[k][j];
                }
            }
        }

        for (int i=0; i<6; i++) {
            for (int j=0; j<1; j++) {
                String rawStr = matA1[i][j];
                String finStr = rawStr.substring(4);
                System.out.println("A1_"+i+j+" = "+finStr);
            }
        }

        // test matrix class from  https://introcs.cs.princeton.edu/java/95linear/Matrix.java.html
        double[][] d = { { 1, 2, 3 }, { 4, 5, 6 }, { 9, 1, 3} };
        testMatrixClass D = new testMatrixClass(d);
        D.show();
        System.out.println();

        // test mult
        // matlab:
        // K = [cos(rxtal)^2 sin(rxtal)^2 0 0 0 2*sin(rxtal)*cos(rxtal); ... 
        //     sin(rxtal)^2 cos(rxtal)^2 0 0 0 -2*sin(rxtal)*cos(rxtal); ... 
        //     0 0 1 0 0 0; ... 
        //     0 0 0 cos(rxtal) -1*sin(rxtal) 0; ... 
        //     0 0 0 sin(rxtal) cos(rxtal) 0; ... 
        //     -1*sin(rxtal)*cos(rxtal) sin(rxtal)*cos(rxtal) 0 0 0 (cos(rxtal)^2 - sin(rxtal)^2)];
        // TM = K*TM*K'; 

        // python:
        // # Rotation matrix - from Ting, Anisotropic Elasticity: Theory and Applications
        // R = np.array([[c**2, s**2, 0, 0,  0,         2*s*c],
        //             [s**2, c**2, 0, 0,  0,        -2*s*c],
        //             [   0,    0, 1, 0,  0,             0],
        //             [   0,    0, 0, c, -s,             0],
        //             [   0,    0, 0, s,  c,             0],
        //             [-s*c,  s*c, 0, 0,  0, (c**2 - s**2)]])
        
        // M = np.asarray(M)
        // M_rot = np.matmul(np.matmul(R,M),R.transpose())
        double rxtal = 45.0;
        double c = Math.cos(rxtal/180.0*Math.PI);
        double s = Math.sin(rxtal/180.0*Math.PI);
        double c2 = Math.pow(c, 2);
        double s2 = Math.pow(s, 2);
        double[][] d1 = { {  c2,   s2,    0,    0,    0,   2*s*c},
                          {  s2,   c2,    0,    0,    0,  -2*s*c},
                          {   0,    0,    1,    0,    0,       0},
                          {   0,    0,    0,    c,   -s,       0},
                          {   0,    0,    0,    s,    c,       0},
                          {-s*c,  s*c,    0,    0,    0, (c2-s2)}};
        testMatrixClass D1 = new testMatrixClass(d1);
        D1.show();
        System.out.println("");

        // test dia
        double D11 = 1.076E12;
        double D12 = 1.25E11;
        double D13 = D12;
        double D33 = D11;
        double D44 = 5.78E11;
        double D66 = D44;
        double[][] dvo = {  {D11, D12, D13, 0, 0, 0},
                            {D12, D11, D13, 0, 0, 0}, 
                            {D13, D13, D33, 0, 0, 0}, 
                            {0, 0, 0, D44, 0, 0}, 
                            {0, 0, 0, 0, D44, 0}, 
                            {0, 0, 0, 0, 0, D66}};
        testMatrixClass Dmat = new testMatrixClass(dvo);
        Dmat.show("%13.5e ");
        System.out.println("");

        // test matrix multiplication
        testMatrixClass D1T = D1.transpose();
        D1.times(Dmat).times(D1T).show("%13.5e "); // correct
        System.out.println("");
        D1T.times(Dmat).times(D1).show("%13.5e ");
        System.out.println("");
        // auto generated: org.apache.commons.math3.geometry.euclidean.threed.Rotation;
        // consider using?
    }
}
