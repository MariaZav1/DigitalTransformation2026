package gr.aueb.dt.ch7;

/* This class demonstrates the usage of String equality and comparison
 * It includes examples of using the equals() method for content comparison
 * for lexilogical comparison of strings
 */

import java.util.Arrays;

public class StrEqualAndCompare {

    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "hello";

        // Using equals() method for content comparison
        System.out.println("Equality " + s1.equals(s2)); //true

        //Using compareTo() method for lexicographical comparison
        System.out.println("Comparison: " + s1.compareTo(s2)); // >0; <0, 0

        //Ignoring case for comparison
        System.out.println("Equality (ignore case):" + s1.equalsIgnoreCase(s2)); //true
        System.out.println("Equality (ignore case):" + s1.compareToIgnoreCase(s2)); //0
    }

}
