import java.lang.invoke.MethodHandles;
import java.time.Instant;
import java.util.*;
public class testHashMap {

    


    public static void main(String[] args) {
        // from https://www.w3schools.com/java/java_hashmap.asp
        System.out.println(MethodHandles.lookup().lookupClass());
        // create
        // <String, String> refers to object types of key and value
        HashMap<String, String> capitalCities = new HashMap<>();

        // add items: put()
        // Add keys and values (Country, City)
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Dehli");
        capitalCities.put("Austria", "Wien");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo"); // Duplicate - overwrites previous
        capitalCities.put("USA", "Washington DC");

        System.out.println(capitalCities);

        // access item: get()
        System.out.println(capitalCities.get("England"));

        // remove one item: remove()
        capitalCities.remove("England");

        // clear all: clear()
        // capitalCities.clear();

        // get no. of unique keys: size()
        System.out.println(capitalCities.size());

        // loop: use keySet() to loop over keys, values() to loop over values
        for (String i : capitalCities.keySet()) {
            System.out.println(i);
        }
        for (String i : capitalCities.values()) {
            System.out.println(i);
        }

        // Print keys and values
        for (String i : capitalCities.keySet()) {
            System.out.println("key: " + i + " value: " + capitalCities.get(i));
        }

        // using get() on key that does not exist
        System.out.println(capitalCities.get("Singapore"));

        // checking if key exists in map
        System.out.println(capitalCities.containsKey("Singapore"));
        System.out.println(capitalCities.containsKey("USA"));

        // Create a HashMap object called people
        // String key, Integer value
        HashMap<String, Integer> people = new HashMap<String, Integer>();

        // Add keys and values (Name, Age)
        people.put("John", 32);
        people.put("Steve", 30);
        people.put("Angie", 33);

        for (String i : people.keySet()) {
            System.out.println("key: " + i + " value: " + people.get(i));
        }

        // from https://www.baeldung.com/java-hashmap-different-value-types
        // hashmap with different value types
        // Object is supertype of all types
        Integer intValue = 777;
        int[] intArray = new int[]{2, 3, 5, 7, 11, 13};
        Instant instant = Instant.now();

        // put data
        Map<String, Object> rawMap = new HashMap<>();
        rawMap.put("E1 (Integer)", intValue);
        rawMap.put("E2 (IntArray)", intArray);
        // rawMap.put("E3 (Instant)", instant);

        // use data
        // - check type of value, then cast to proper type before using data
        // using instanceof operator

        // for each key-value pair (k, v) in rawMap
        rawMap.forEach((k, v) -> {
            if (v instanceof Integer) {
                Integer theV = (Integer) v;
                System.out.println(k + " -> "
                + String.format("The value is a %s integer: %d", theV > 0 ? "positive" : "negative", theV));
            } else if (v instanceof int[]) {
                int[] theV = (int[]) v;
                System.out.println(k + " -> "
                + String.format("The value is an array of %d integers: %s", theV.length, Arrays.toString(theV)));
            // } else if (v instanceof Instant) {
            //     Instant theV = (Instant) v;
            //     System.out.println(k + " -> "
            //     + String.format("The value is an instant: %s", FORMATTER.format(theV)));
            } else {
                throw new IllegalStateException("Unknown Type Found.");
            }
        });

        // disadvantages
        // - multiple if-else statements will become a large code block and make the code difficult to read.
        // - if the types we want to use contain inheritance relationships, the instanceof check may fail.

        // declare supertype in interface (separate file)
        // then subtypes in class (separate file)
        // with supertype declaration, declare new map
        Map<String, DynamicTypeValue1> theMap = new HashMap<>();
        theMap.put("E1 (Integer)", new IntegerTypeValue1(intValue));
        theMap.put("E2 (IntArray)", new IntArrayTypeValue1(intArray));

        theMap.forEach((k, v) -> System.out.println(k + " -> " + v.valueDescription()));

    }
}



