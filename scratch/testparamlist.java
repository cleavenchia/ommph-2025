import java.util.*;

public class testparamlist {
    public static List<Double> genParams(Double a, Integer n_kpts) {
        List<Double> kList = new ArrayList<>();
        for (Integer i = 0; i < n_kpts; i++) {
            // successive division of integers returns 0
            // Double k = i*Math.PI/n_kpts/a;
            // System.out.println(k);
            kList.add(i*Math.PI/n_kpts/a);
        }
        return kList;
    }

    public static String genPlistarr(Double a, Integer n_kpts) {
        List<Double> kList = genParams(a, n_kpts);
        String plistarrString = ""; 
        for (Double k : kList) {
            // System.out.println(k);
            plistarrString += Double.toString(k) + ", ";
        }
        // remove ", " at end of string
        plistarrString = plistarrString.substring(0, plistarrString.length()-2);
        return plistarrString;
    }

    public static String[] genParamStrArr(Double a, Integer n_kpts) {
        List<Double> kList = genParams(a, n_kpts);
        List<String> kStr = new ArrayList<String>();
        for (Double k : kList) {
            kStr.add("\"k\", \"" + Double.toString(k) + "\"");
        }
        String[] paramStrArr = kStr.toArray(new String[0]);
        return paramStrArr;
    }

    public static void main(String[] args) {
        String p = genPlistarr(5.28E-7, 10);
        System.out.println(p);

        String[] p2 = genParamStrArr(5.28E-7, 10);
        for (String elem: p2) {
            System.out.println(elem);
        }

        // System.out.println(1/1E-7*Math.PI);

        Integer i = 1;
        Integer n_kpts = 10;
        Double a = 5.28E-7;
        Double n1 = i*Math.PI/n_kpts/a;
        System.out.println(Double.toString(n1));

        // List<Double> p = genParams(1.0, 10);

        // for (Double elem : arrList) {
        //     System.out.println(elem);
        // }

        // test converting math.pow to int
        String is1 = "-1";
        Integer i1 = (int) Math.pow(2,Math.abs(Integer.parseInt(is1)));
        Integer i2 = Integer.parseInt(is1);
        System.out.println(i1);
        System.out.println(i2);

        System.out.println(i2 == -1);
    }
}
