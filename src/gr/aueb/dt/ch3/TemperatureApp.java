package gr.aueb.dt.ch3;

import java.util.Arrays;
import java.util.Scanner;

/*
*The user provide the temperature and the
* program reports if the temperature is below
* zero or not
*/

public class TemperatureApp {
    public static void main(String[] args) {
        //Declare and initialize variables
        Scanner scanner = new Scanner(System.in);
        int temperature = 0;
        boolean isTemperatureBelowZero = false;

        // Data.scanner

        System.out.println("Please enter your temperature in Celsius: ");
        temperature = scanner.nextInt();

        // Process the data
        isTemperatureBelowZero = temperature < 0;

        // Print the result
        System.out.println("Is temperature below zero?" + temperature);
    }
}
