package gr.aueb.dt.ch4;

import java.util.Arrays;

/**
 * Calculate the sum and mul of the
 * first 10 integers (from 1 to 10)
 */

public class SumMulApp {
    public static void main(String[] args) {

        int sum = 0;
        int mul = 1;

        for (int i = 1; i<= 10; i++) {
            sum += i; // sum = sum + 1;
            mul *= i; // mul = mul * 1;
        }
        System.out.println("Sum:" + sum);
        System.out.println("Mul:" + mul);
    }
}
