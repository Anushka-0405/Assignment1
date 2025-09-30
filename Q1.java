package Assignment;
//import java.util.Scanner;
//public class Q1 {
//
//	public static void main(String[] args) {
//      Scanner scr=new Scanner(System.in);
//      System.out.println("Enter a no for multiplication table");
//      int no=scr.nextInt();
//      for(int i=1;i<=10;i++) {
//    	  System.out.println(no+"*"+i+"="+(no*i));
//      }
//	}
//
//}

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Q1 {
    public static void main(String[] args) {
        try {
            // Create BufferedReader to read input from command prompt
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

            // Prompt user to enter a number
            System.out.print("Enter a number to generate its multiplication table: ");
            String input = reader.readLine();

            // Convert the input string to an integer
            int number = Integer.parseInt(input);

            // Print multiplication table from 1 to 10
            System.out.println("\nMultiplication Table of " + number + ":");
            for (int i = 1; i <= 10; i++) {
                System.out.println(number + " x " + i + " = " + (number * i));
            }

        } catch (IOException e) {
            System.out.println("An error occurred while reading input.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Please enter an integer.");
        }
    }
}

