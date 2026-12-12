package gr.aueb.dt.ch7;

import java.util.Arrays;

public class StrEtc {

    public static void main(String[] args) {

        // Splitting a string into an array of substrings
        String s = "Athens University   of Economics  and   Business";
        String[] tokens = s.split(" +");

        for (String token : tokens) {
            System.out.println(token);
        }

        // Concatenating strings
        String s1 = "Digital";
        String s2 = "Transformation";
        String s3 = s1 + " " + s2;
        String s4 = s1.concat(" ").concat(s2);

        // Trimming whitespace from a string
        String s5 = "   Maria   ";
        String trimmed = s5.trim();

        // Upper and lower case conversion
        String upper = trimmed.toUpperCase();
        String lower = trimmed.toLowerCase();

        // Normalizing strings for comparison
        String s6 = "Αθήνα";
        String s7 = "αθήνα";
        boolean areEqual = s6.toUpperCase().equals(s7.toUpperCase());

        // String indexing and character retrieval
        char firstChar = s6.charAt(0);
        char lastChar = s6.charAt(s6.length() - 1);

        // Searching for a character
        int position = s6.indexOf('Α');

        if (position != -1) {
            System.out.println("The character A is found");
        } else {
            System.out.println("The character A is not found");
        }
    }
}
