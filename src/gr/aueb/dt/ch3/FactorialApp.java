package gr.aueb.dt.ch3;

import java.util.Scanner;

/*
* The uset enters an ibr and the program
* calculates the factorial of n
*
* For example the factorial of S is denoted
* be 5! = 1 * 2 * 3 * 4 * 5
 */
public class FactorialApp {
    public static void main(String[] args) {
        Scanner check = new Scanner(System.in);
        int i = 1;
        int num = 1;
        int factorial = 1;
        System.out.println("Please enter an integer: ");
        num = check.nextInt();


        while (i <= num) {
            factorial = factorial * i;
            i = i + 1;
        }
        System.out.println("The factorial of is: " + factorial);
    }
}