package gr.aueb.dt.ch5;

import java.util.Scanner;

/**
 * Defines two methods, isEven and isOdd
 * that check if an int is even or odd.
 */

public class EvenOddApp {

    public static void main(String[] args) {
        //Declare and Initialize
        Scanner input = new Scanner(System.in);
        int n = 0;
        boolean check1 = false;
        boolean check2 = false;

        //Data Input
        System.out.println("Please give the number");
        n = input.nextInt();

        //Process and result
        check1 = IsEven(n);
        check2 = IsOdd(n);
        if (check1 == true) {
            System.out.println("The number is even ");
        } else if (check2 == true) {
                System.out.println("The number is odd " );
            }
    }
    /**
     * Checks if a given integer is even .
     *
     * @param n the integer to check
     * @return true id n is even, false otherwise
     */
    public static boolean IsEven(int n) {

        return n%2 ==0;
        }
    /**
     * Checks if a given integer is odd .
     *
     * @param n the integer to check/**
     * @return true if n is odd, false otherwise
     */
    public static boolean IsOdd(int n) {

        return n%2 !=0;
    }
}


