package gr.aueb.dt.ch2;

import java.util.Scanner;

/**
 *  The user inserts their age (assume it is an integer)
 *  and the program calculates and returns the age in format.
 *  Assume that 1 year  = 365 days. For example, if the user inserts
 *  20 (years) the output should be 7300 days.
 */
public class YearsToDays {

    public static void main(String[] args) {

        // Declaration and initialization of variables
        Scanner scanner = new Scanner(System.in);
        int age = 0;
        int days = 0;
        final int DAYS_IN_YEAR = 365;

        // Reads the data and binds them to variables - data binding
        System.out.println("Enter the age: ");
        age = scanner.nextInt();

        // Process the data
        days = age * DAYS_IN_YEAR;

        // Print the results
        System.out.printf("The days of the age %d are: %d\n", age, days);

    }
}
