package gr.aueb.dt.ch3;

/*
* The user name enters an integer and the program
* calculate the sum from 1 to the number that
* the user entered.
 */

import java.util.Scanner;

public class SumApp {
    public static void main(String[] args) {
        Scanner check = new Scanner(System.in);
        int i = 1;
        int num = 0;
        int sum = 0;
        System.out.println("Please enter an integer: ");
        num = check.nextInt();

        while (i <= num) {
            sum = sum + i;
            i = i + 1;
        }
        System.out.println("The sum is: " + sum);
    }
}
