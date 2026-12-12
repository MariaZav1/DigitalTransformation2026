package gr.aueb.dt.ch6;

import java.util.Arrays;

/**
 * Demonstrates the initialization of arrays in Java.
 */
public class Arrayinit {

    public static void main(String[] args) {
        int[] arr1 = new int[5];              //Default values are 0
        int[] arr2 = {1, 2, 3, 4, 5};         //Unsized array initialization - we populate the array
        int[] arr3;
        arr3 = new int[] {6, 7, 8, 9, 10};   //Array initializer

        arr1[0] = 10;
        arr1[1] = 20;
        arr1[2] = 30;
        arr1[3] = 40;
        arr1[4] = 50;
        // arr1[5] = 60;       // gives ArrayIndexOutOfBoundsException because the array has only 5 elements

        System.out.println("arr1[0] " + arr1[0]);

        // Print the length of the arrays
        System.out.println("The length of arr1 is " + arr1.length);
        System.out.println("The length of arr1 is " + arr2.length);
        System.out.println("The length of arr1 is " + arr3.length);

    }
}
