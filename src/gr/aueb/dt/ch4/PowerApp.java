package gr.aueb.dt.ch4;

import java.util.Arrays;
import java.util.Scanner;

/**
 * The user inserts the base and power and the
 * program calculates and prints the pase^power.
 * For instance: 2^10 = 1024
 */

public class PowerApp {
    public static void main(String[] args) {

        // Declare and init the variables
        Scanner sc = new Scanner(System.in);
        int base;
        int pwr;
        int result = 1;

        // Get the input
        System.out.println("Enter the base:");
        base = sc.nextInt();
        System.out.println("Enter the pwr:");
        pwr = sc.nextInt();

        // Process
        for (int i = 1; i<= pwr; i++) {
            result = base * result;
        }
        System.out.println("The result is:" + result);
    }
}
