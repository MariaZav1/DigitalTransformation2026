package gr.aueb.dt.ch5;

import java.util.Scanner;

/**
 * Calculate the power of an int with
 * a method that returns the base raised
 * into a power, base^power.
 *
 * In the main method the user inserts two ints,
 * the base ant the power, then the power method
 * is invoked and then the user gets feedback.
 */

public class PowerApp {

    public static void main(String[] args) {

        //Declare and Initialize
        Scanner input = new Scanner(System.in);
        int pwr = 0;
        int base = 0;
        int result = 0;

        //Data Input
        System.out.println("Please give the base:");
        base = input.nextInt();
        System.out.println("Please give the power:");
        pwr = input.nextInt();

        //Process and result
        result = power(base, pwr);
        System.out.println("The result is:" + result);
    }

    public static int power(int base,int power) {
        int i = 1;
        int result = 1;

        while (i <= power) {
            result *= base;// result = result * base
            i++;
        }

        return result;
    }
}
