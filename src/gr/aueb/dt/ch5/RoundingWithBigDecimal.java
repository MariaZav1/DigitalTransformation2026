package gr.aueb.dt.ch5;

import java.math.BigDecimal;
import java.util.Arrays;
import java.math.RoundingMode;

/**
 * Big Decimal is a class that is used for high-precision aritmetic.
 * It is used when we need to perform calculations that require a high
 * degree of accuracy, such as financial calculations or scientific computations.
 * BigDecimal provide methods for rounding, scaling, and performing
 * arithmetic operations with arbirary precision.
 */

public class RoundingWithBigDecimal {

    public static void main(String[] args) {
        BigDecimal bigNum = new BigDecimal("123.456789");
        BigDecimal bigNum2 = new BigDecimal("3.14159");
        BigDecimal result = new BigDecimal("0.0");

        // Rounding to 2 Decimal places
        result = bigNum.divide(bigNum2, 2, RoundingMode.HALF_UP);

        System.out.println("Result of division rounded to 2 decimal places:" + result);
    }
}
