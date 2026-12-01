import java.util.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.comsol.model.*;

public class Utils {
    // to deprecate, use Params.getParamValInt or Params.getParamEvalInt
    public static Integer getSymInt(Model model, String symParamStr) {
        // method to return integer symmetry indicator from model param name symParamStr
        // e.g. symParamStr = ysym, zsym
        String symStr = model.param().get(symParamStr);
        Integer symInt = Integer.parseInt(symStr);
        return symInt;
    }

    public static int getSymFacInt(Model model, String symParamStr) {
        // Integer symInt = getSymInt(model, symParamStr);

        int symInt = Params.getParamEvalInt(model, symParamStr);
        int symFacInt = (int) Math.pow(2, Math.abs(symInt));
        return symFacInt;
    }

    // added 20250304
    public static boolean checkEqual (double a, double b, double tol) {
        // check "almost" equal: |a-b| < tol
        boolean chk = (Math.abs(a - b) < tol);
        return chk;
    }

    // added 20250415
    // file handling methods
    public static void createDir(String outdir) {
        // creates directories and sub-directories
        // does not return anything if path already exists
        Path outpath = Paths.get(outdir);
        try {
            Files.createDirectories(outpath);
            System.out.println(outpath.toString() + " created");
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

    // added 20250530
    public static boolean chkItemInStrArr(String[] strArr, String item) {
        return Arrays.asList(strArr).contains(item);
    }

    // added 20250729
    // timing chkpt fn
    // 
    public static String getStringForTimeChkpt(String inStr, String outName, long startTime, boolean toPrint) {
        // get runtime
        long endTime = System.nanoTime();
        long duration = endTime - startTime;

        // convert to min
        double durMin = (double) Math.floor(duration*1E-9/60.0);
        double durSec = (double) (duration*1E-9)%60;

        // print runtime on new line
        
        String outStr = String.format("\n- %s: %.0f mins %.2f sec", outName, durMin, durSec);

        if (toPrint) {System.out.println(outStr);}

        return inStr + outStr;
    }

    // added 20250723
    // generate filename given map and string array of field names and format (without %)
    public static String genFilename(Map<String, DynamicTypeValue> paramMap, String[][] fldFmtScls, String prefix, String suffix) {
        // fldFmtScls[i] = {field, format, scaling, shortname}
        String outfname = "";
        if (!prefix.isEmpty()) { outfname = outfname + prefix; }
        System.out.println(outfname);

        String pName = "";
        String fmt = "";
        String fPart = "";
        for (String[] ffs : fldFmtScls) {
            pName = ffs[0];
            
            fmt = "_" + ffs[1];
            DynamicTypeValue dtv = paramMap.get(ffs[0]);
            Object val = dtv.getValue(); 
            // fld = String.valueOf(val);
            if (val instanceof Double) {
                if (ffs[2].isEmpty()) {
                    ffs[2] = "1.0";
                }
                Double scl = Double.valueOf(ffs[2]);
                Double pVal = (Double) val  * scl;
                fPart = String.format(fmt, pVal);
            } else {
                // fld = String.valueOf(val);
                fPart = String.format(fmt, val);
            }
            // System.out.println(fld);
            
            System.out.println(fmt);
            System.out.println(pName);
            System.out.println(fPart);
            outfname = outfname + fPart;
            System.out.println(outfname);
        }

        if (!suffix.isEmpty() || suffix != null) { outfname = outfname + suffix; }

        return outfname;
    }

    public static void writeSolvMsgToLog(Model model, String logfileName, boolean overwrite) {
        // write results to log
        // if log file does not exist, create log file
        Path path = Paths.get(logfileName);
        boolean logExists = Files.exists(path);
        if (!logExists || overwrite) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(logfileName))) {
                writer.write("\n\n");
                System.out.println("Msg written to " + logfileName);
            } catch (IOException e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }

        String[] solTags = model.sol().tags();
        String mainSolTag = "";
        for (String soltag : solTags) {
            // check which is main solver tag
            String[] solFeaTags = model.sol(soltag).feature().tags();
            boolean emptysolFeaTags = (solFeaTags == null || solFeaTags.length == 0);
            if (!emptysolFeaTags) {
                mainSolTag = soltag;
            }
        }
        for (String soltag : solTags) {
            // get eigenvalue solver tag
            String soletag = soltag + "_e";
            String solMsg = model.sol(mainSolTag).feature(soletag).getString("message");

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(logfileName, true))) {
                writer.write("\n\n================\n\n");
                writer.write(solMsg);
                System.out.println("Solver msg written to " + logfileName);
            } catch (IOException e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public static void writeParamMapToLog(Map<String, DynamicTypeValue> paramMap, String logfileName, boolean overwrite) {
        // write results to log
        // if log file does not exist, create log file
        Path path = Paths.get(logfileName);
        boolean logExists = Files.exists(path);
        if (!logExists || overwrite) {
            File file = new File(logfileName);
            // This line creates the necessary directories
            file.getParentFile().mkdirs(); 
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(logfileName))) {
                writer.write("\n");
                System.out.println("Msg written to " + logfileName);
            } catch (IOException e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logfileName, true))) {
            for (Map.Entry<String, DynamicTypeValue> entry : paramMap.entrySet()) {
                writer.newLine(); // Add a new line after each entry
                writer.write(entry.getKey() + " = " + entry.getValue().description());
                
            }
            System.out.println("Params written to " + logfileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
        
    }

    public static void writeMsgToLog(String msg, String logfileName, boolean overwrite) {
        // write results to log
        // if log file does not exist, create log file
        Path path = Paths.get(logfileName);
        boolean logExists = Files.exists(path);
        if (!logExists || overwrite) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(logfileName))) {
                writer.write("\n\n");
                System.out.println("Msg written to " + logfileName);
            } catch (IOException e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }

        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logfileName, true))) {
            writer.write("\n\n================\n\n");
            writer.write(msg);
            System.out.println("Msg written to " + logfileName);
        } catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        
    }

    


    

    @SuppressWarnings("unused")
    public static void main(String[] args) {
        // tests
        System.out.println(checkEqual(0, 0, 1e-6));
        System.out.println(checkEqual(1, 0, 1e-6));

        // 20250403: moved to TensorOps
        // int a = 16;
        // int b = 10;
        // System.out.println(a/b);
        // System.out.println(a%b);

        // // convert 16th index in list to Voigt index 44
        // System.out.println(convIdxToVo(a));

        // // convert 1,6 Voigt index to index 6 in list
        // System.out.println(convVoToIdx(a));

        // String [] CVoij = new String[] {"C11", "C12", "C13", "C14", "C15", "C16", "C22", "C23", "C24", "C25", "C26",
        //                       "C33", "C34", "C35", "C36", "C44", "C45", "C46", "C55", "C56", "C66"};
        // for (int i = 0; i < CVoij.length; i++) {
        //     int voIdx = Utils.convIdxToVo(i+1);
        //     System.out.println(voIdx);
        // }

        // test timing and file naming
        long startTime = System.nanoTime();
        Map<String, DynamicTypeValue> pMap = DefaultParams.rectOMCDefaultParams();
        String[][] fieldFmts = {{"xsect", "%s", ""},
                                {"th", "th%.0fnm", "1E9"},
                                {"a", "a%.0fnm", "1E9"},
                                {"w", "w%.0fnm", "1E9"},
                                {"hx", "hx%.0fnm", "1E9"},
                                {"hy", "hy%.0fnm", "1E9"},
                                {"ntot", "nt%d", ""},
                                {"ndef", "nd%d", ""},
                                {"maxdef", "md%.4f", ""},
                                {"oblong", "ob%.4f", ""},
                                {"mechFreq", "wm%.0fGHz", "1E-9"},
                                {"optWvl", "wo%.0fnm", "1E9"}
                                };
        String outfname = genFilename(pMap, fieldFmts, "omc", "");
        System.out.println(outfname);

        Map<String, Map<String, String>> outerMap = new HashMap<String, Map<String, String>>();
        Map<String, String> innerMap = new HashMap<String, String>();    
        innerMap.put("innerKey", new String());

        String outStr = getStringForTimeChkpt("", "testfilegen", startTime, true);
        
    }
}
