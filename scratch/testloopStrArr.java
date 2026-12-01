import java.util.*;

// to test calling method from external class

public class testloopStrArr {
    
    public static void main(String[] args) {
        // test loop over string array, substrings
        String[] sides = {"xsym", "xend", "ysym", "zsym"};
        for (String sd : sides) {
            String dirn = sd.substring(0,1);
            String face = sd.substring(1);
            System.out.println(dirn);
            System.out.println(face);
            
            // init new string array
            // xmin, xmax, ymin, ymax, zmin, zmax
            String[] boxcoords = {"-stol", "beamLen+stol", "-w/2-stol", "w/2+stol", "-th/2-stol", "th/2+stol"};
            // boxcoords[1] = "a" + boxcoords[1];
            // System.out.println(boxcoords[1]);
            if (sd.equals("xsym")) {boxcoords[1] = "stol";}
            else if (sd.equals("xend")) {boxcoords[0] = "beamLen-stol";}
            else if (sd.equals("ysym")) {boxcoords[2] = "-stol"; boxcoords[3] = "stol";}
            else if (sd.equals("zsym")) {boxcoords[4] = "-stol"; boxcoords[5] = "stol";}

            System.out.println(Arrays.deepToString(boxcoords));

        }

        // test split string into array
        String str1 = "xsym, xend, ysym, zsym, ";
        String[] sta1 = str1.split(", ");
        System.out.println(Arrays.deepToString(sta1));
        for (String s2 : sta1) {
            System.out.println(s2);
        }

        String str2 = "";
        System.out.println(str2.isEmpty());
        if (!str2.isEmpty()) {
            String[] sta2 = str2.split(", ");
            System.out.println(Arrays.deepToString(sta2));
        }
        
        
        // for (String s2 : sta1) {
        //     System.out.println(s2);
        // }
    }
}
