package gr.aueb.dt.ch3;

import java.util.Scanner;
/**
 * The user insert the sum of grades in a series of modules
 * and also the count of modules, and the program calculates
 * the avg, and then based on the average outputs the
 * following feedback: 9-10 excellent, 7-8 is very good
 * 5-6 is good, and <5 is fail
 * The valid range of grades is between 0 and 10
 * Assume that the avg is integer.
 */

public class GradesApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int grades;
        int modules;
        int avg;

        do {
            System.out.println("Enter the sum of grades:");
            grades = sc.nextInt();

            System.out.println("Enter the number of modules:");
            modules = sc.nextInt();

            if (modules <= 0 || grades < 0 || grades > modules * 10) {
                System.out.println("Invalid input! Try again.");
            }

        } while (modules <= 0 || grades < 0 || grades > modules * 10);

        avg = (int) Math.round((double) grades / modules);

        System.out.println("Average: " + avg);

        if (avg >= 9) {
            System.out.println("Excellent");
        } else if (avg >= 7) {
            System.out.println("Very Good");
        } else if (avg >= 5) {
            System.out.println("Good");
        } else {
            System.out.println("Fail");
        }

        sc.close();
    }
}