/*
 * 9. Input Mismatch Handling
Problem Statement:
Write a Java program that accepts an integer using Scanner.
 Handle invalid input using InputMismatchException.
Input:
Enter number: ABC
Output:
Invalid input. Please enter integers only.
Explanation:
If a user enters a string instead of an integer, Scanner throws an InputMismatchException.

 */

import java.util.Scanner;
import java.util.InputMismatchException;

public class InputMismatchExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number: ");
            int number = sc.nextInt();   // May throw InputMismatchException

            System.out.println("You entered: " + number);
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter integers only.");
        }

        sc.close();
    }
}