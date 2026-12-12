package gr.aueb.dt.ch8;

import java.util.Arrays;
import java.util.Scanner;
import java.util.InputMismatchException;

public class FinallyApp {

    public static void main(String[] args) {

        //this is a resource that needs to be closed
        Scanner sc = new Scanner(System.in);
        int num = 0;

        try {
            num = sc.nextInt();
            System.out.println("Number:" + num);
        } catch (InputMismatchException e) {
            System.out.println("Input is not an integer. ");
        } finally {
            try {
                if (sc !=null) sc.close();
            } catch (Exception e) {
                System.out.println("Error closing scanner.");
            }
        }
    }
}
