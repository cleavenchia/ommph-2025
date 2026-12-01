import java.util.*;

// to test calling method from external class

public class testcallextclass {
    public static void testmethod() {
        String p = testparamlist.genPlistarr(5.28E-7, 10);
        System.out.println(p);
    }

    public static int parseIntTest(String st1) {
        Integer st1i = Integer.parseInt(st1);
        return st1i;
    }



    public static void main(String[] args) {
        testmethod();

        int i1 = parseIntTest("1");
        System.out.println(i1);

        double d1 = 2;
        int i2 = (int) d1;
        System.out.println(i2);

        String s1 = "tri";
        String s2 = "tri";
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals("tri"));

    }
}
