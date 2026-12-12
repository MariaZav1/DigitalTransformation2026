package gr.aueb.dt.ch3;

import java.util.Arrays;
import java.util.Scanner;

/**
 * The user enters an int and the program
 * calculates and prints the absolute value.
 * which is always possible. So, for example
 * abs(-3)=3 and else abs(3)=3
 */

public class AbsApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int abs;

        System.out.println("Please enter the first and the second number:");
        num = sc.nextInt();
        if(num>0){
            abs = num;
        } else {
            abs = -num;
        }
        System.out.println("The abs is:" + abs);
    }
}
