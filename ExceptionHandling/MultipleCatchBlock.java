/*
 * 4. Multiple Catch Blocks Program
Problem Statement:
Write a Java program that:
Takes two integers
Stores them in an array
Divides first element by second
 Handle:
ArithmeticException
ArrayIndexOutOfBoundsException


Input:
Enter first number: 10  
Enter second number: 0
Output:
Error: Cannot divide by zero.
Explanation:
Use multiple catch blocks to handle different exceptions separately.

 */

import java.util.Scanner;

public class MultipleCatchBlock {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] arr = new int[2];

        try {
            System.out.print("Enter first number: ");
            arr[0] = sc.nextInt();

            System.out.print("Enter second number: ");
            arr[1] = sc.nextInt();

            int result = arr[0] / arr[1];   // May throw ArithmeticException

            System.out.println("Result = " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of bounds.");
        }

        sc.close();
    }
}