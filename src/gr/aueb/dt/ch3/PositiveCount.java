package gr.aueb.dt.ch3;

/*
* The user enters positive integers and the
* program calculates the count od positive
*
* The condition is to stop counting is the first
* negative integer. This condition is called
* a "sentinel"
 */

import java.util.Arrays;
import java.util.Scanner;

public class PositiveCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int positiveCount = 0;

        System.out.println("Please enter a positive number(negative exit)");
        num = sc.nextInt();

        while (num >= 0 ) {
            positiveCount++;
            System.out.println("Please enter another positive number(negative exit) ") ;
            num = sc.nextInt();
        }
        System.out.println("The positive number is: " + positiveCount);
    }
}
