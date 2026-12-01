// Java program to show the use of List Interface
// from https://www.geeksforgeeks.org/list-interface-java-examples/
// package scratch;

import java.util.*;

class Lists_GFGDemo {

    public static void main(String[] args)
    {

        // Creating a List of Strings using ArrayList
        List<String> li = new ArrayList<>();

        // Adding elements in List
        li.add("Java");
        li.add("Python");
        li.add("DSA");
        li.add("C++");

        System.out.println("Elements of List are:");

        // Iterating through the list
        for (String s : li) {
            System.out.println(s);
        }

        // Accessing elements
        System.out.println("Element at Index 1: "+ li.get(1));

        // Updating elements
        li.set(1, "JavaScript");
        System.out.println("Updated List: " + li);

        // Removing elements
        li.remove("C++");
        System.out.println("List After Removing Element: " + li);

        // from https://www.geeksforgeeks.org/convert-list-to-array-in-java/
        // convert to array
        String[] arr = li.toArray(new String[0]);
        System.out.println(Arrays.toString(arr));
        for (String x : arr) {
            System.out.print(x + " ");
        }

        String[] input = new String[]{"ucellplane", "hole_1", "hole_2"};
        System.out.println(Arrays.toString(input));


    }
}