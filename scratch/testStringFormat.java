import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class testStringFormat {
    public static void main(String args[]) {
        double myNumber = 123456.78;
        String result;

        // Default: 123456.780000
        result = String.format("%f", myNumber);
        System.out.println(result);

        // Two decimal digits: 123456.78
        result = String.format("%.2f", myNumber);
        System.out.println(result);

        // No decimal digits: 123457
        result = String.format("%.0f", myNumber);
        System.out.println(result);

        // No decimal digits but keep the decimal point: 123457
        result = String.format("%#.0f", myNumber);
        System.out.println(result);

        // Group digits: 123,456.78
        result = String.format("%,.2f", myNumber);
        System.out.println(result);

        // Scientific notation with two digits of precision: 1.23e+05
        result = String.format("%.2e", myNumber);
        System.out.println(result);

        double a = 5.80E-7;
        double w = 9.29E-7;
        double hx = 2.50E-7;
        double hy = 5.90E-7;
        int theta = 35;
        String xsect = "tri";
        int ntot = 14;
        int ndef = 7;
        int holeatctr = 1;
        double maxdef = 0.2;
        double oblong = 2.2;
        int tapern = 2;
        // String outdir = "D:\\chiac\\testcomsoljava";
        String mphfmt = "omc%s%d_a%.0f_w%.0f_hx%.0f_hy%.0f_" + 
                        "nt%d_nd%d_hc%d_md%.4f_ob%.4f_tn%d";
        String mphname = String.format( mphfmt, 
                                        xsect, theta, a*1E9, w*1E9, hx*1E9, hy*1E9,
                                        ntot, ndef, holeatctr, maxdef, oblong, tapern);
        System.out.println(mphname);

        LocalDateTime currentDT = LocalDateTime.now();
        String pattern = "yyyyMMddHHmmss";
        DateTimeFormatter dtFmt = DateTimeFormatter.ofPattern(pattern);
        String formattedDT = currentDT.format(dtFmt);
        System.out.println(formattedDT);

    }
}
