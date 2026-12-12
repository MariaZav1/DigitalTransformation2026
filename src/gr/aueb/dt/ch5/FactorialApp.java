package gr.aueb.dt.ch5;

import java.util.Arrays;
import java.util.Scanner;

/**
 *  Calculate the factorial n! with
 *  a method.
 */

public class FactorialApp {
    public static void main(String[] args) {

        //Declare and Initialize
        Scanner input = new Scanner(System.in);
        int n = 0;
        int factorial = 0;

        //Data Input
        System.out.println("Please give the number");
        n = input.nextInt();

        //Process and result
        factorial = facto(n);
        System.out.println("The factorial is: " + factorial);
    }

    public static int facto(int n) {
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;     // result = result * i
        }

        return result;
    }
}
