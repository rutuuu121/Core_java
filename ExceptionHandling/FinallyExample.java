/*
 * 8. Finally Block Demonstration
Problem Statement:
Write a Java program that performs division and includes a finally block that always executes.
Input:
Enter numbers: 10 0
Output:
Cannot divide by zero.
Program execution completed.
Explanation:
The finally block executes whether an exception occurs or not.

 */

import java.util.Scanner;

public class FinallyExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter numbers: ");
            int num1 = sc.nextInt();
            int num2 = sc.nextInt();

            int result = num1 / num2;   // May throw ArithmeticException
            System.out.println("Result = " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
        finally {
            System.out.println("Program execution completed.");
        }

        sc.close();
    }
}