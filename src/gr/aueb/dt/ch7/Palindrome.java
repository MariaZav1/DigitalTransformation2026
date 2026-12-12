package gr.aueb.dt.ch7;

/**
 * This class is a placeholder for the Palundrome functionality.
 * Palindromew are strings that read the same forwards and backwards.
 * For instance, "madam" and "racecar" and "abcba" are palindormes.
 */
import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter a word:");
        String word = scanner.nextLine();

        if (isPalindrome(word)) {
            System.out.println("The word is a palindrome.");
        } else {
            System.out.println("The word is not a palindrome.");
        }
    }

        /**
         * Checks whether a string is a palindrome.
         *
         * @param s the string to check.
         * @return true if the string is a palindrome,
         *         false otherwise.
         */
        public static boolean isPalindrome(String s) {
            s = s.toLowerCase();

            for (int i = 0; i < s.length() / 2; i++) {
                if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                    return false;
                }
            }

            return true;
        }
    }
