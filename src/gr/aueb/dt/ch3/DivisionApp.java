package gr.aueb.dt.ch3;

import java.util.Arrays;
import java.util.Scanner;
/**
 * Allows user to repeatedly enter two integers in order
 * to perform a division. Should be aware of an
 * exit condition (for instance we exit when numerator is zero)
 * and also be aware that division by zero (if denominator is zero)
 * is not allowed.
 */

public class DivisionApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numerator;
        int denominator;

        while (true) {

            System.out.println("Enter numerator:");
            numerator = sc.nextInt();

            if (numerator == 0) {
                System.out.println("Exiting....");
                break;
            }

            System.out.println("Enter denominator:");
            denominator = sc.nextInt();

            if (denominator == 0) {
                System.out.println("Division by zero not allowed. Try again!");
                break;
            }

            int result = numerator / denominator;

            System.out.println("Result: " + result);

            break;
        }
        sc.close();
    }

}
