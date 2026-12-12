package gr.aueb.dt.ch3;

/*
* The user enters two integers, assume a, b
* and the program calculates the power of
* a & b
 */

import java.util.Arrays;
import java.util.Scanner;

public class PowerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;
        int i = 1;

        System.out.println("Please enter base and power: ");
        base = sc.nextInt();
        power = sc.nextInt();

        while (i <= power); {
            result *= base;// result = result + base
            i++;
        }
        System.out.println("Result is:" + result);
    }
}
