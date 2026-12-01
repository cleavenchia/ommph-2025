import java.util.HashMap;
import java.io.PrintWriter;
import java.io.StringWriter;

public class JavaQuickRefs {
    private static void checkIfElemInArr() {
        String[] varTags = model.component(cmpt).variable().tags();
        boolean varsExists = Arrays.asList(varTags).contains(vars);
    }

    private static void checkIfKeyInMap() {
        HashMap<String, String> capitalCities = new HashMap<>();
        // add items: put()
        // Add keys and values (Country, City)
        capitalCities.put("USA", "Washington DC");
        
        // using get() on key that does not exist
        System.out.println(capitalCities.get("Singapore")); // prints null

        // containsKey(): checking if key exists in map
        System.out.println(capitalCities.containsKey("Singapore")); // prints false
        System.out.println(capitalCities.containsKey("USA"));       // prints true

    }

    private static void throwException() {
        String errmsg = "Specified orientation(s): " + errmsg + " should be one of {111, m111, m1m11, 1m11}";
        throw new RuntimeException(errmsg);
    }

    private static void stackTraceAsString() {
        // import java.io.PrintWriter;
        // import java.io.StringWriter;
        try {

        } catch (Exception e) {
            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            e.printStackTrace(pw);
            String stackTraceStr = sw.toString();
        }
    }
}
