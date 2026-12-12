package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * Count the number of digits of an int that user provides.
 * For instance if a number is 123, then the output should be 3.
 */

public class DigitsCount {
    public static void main(String[] args) {
        Scanner check = new Scanner(System.in);
        int count = 0;
        int num = 1;
        System.out.println("Please enter an integer: ");
        num = check.nextInt();

        do {
            count++;
            num = num / 10;
        } while (num != 0);

        System.out.println("Number of digits: " + count);
        check.close();
    }
}
