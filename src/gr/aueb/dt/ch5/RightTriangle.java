package gr.aueb.dt.ch5;

/**
 * The three sides of the triangle
 */

import java.util.Arrays;
import java.util.Scanner;

public class RightTriangle {
    public static void main(String[] args) {

        //Declaration and initialization
        Scanner input = new Scanner(System.in);
        double a = 0.0;
        double b = 0.0;
        double c = 0.0;
        boolean isRight = false;
        final double EPSILON = 0.000005;

        //Data Input and Binding
        System.out.println("Please enter the three sides of the triangle:");
        a = input.nextDouble();
        b = input.nextDouble();
        c = input.nextDouble();

        //Process
        isRight = Math.abs (a*a - b*b - c*c ) <= EPSILON;

        System.out.println("The area of the triangle is:" + (isRight? "right" : "not right"));
    }
}
