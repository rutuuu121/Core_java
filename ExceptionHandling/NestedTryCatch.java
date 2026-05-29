/*
 * Use throw keyword to manually throw an exception when condition fails.
7. Nested Try-Catch Program
Problem Statement:
Write a Java program with nested try-catch blocks:
Outer try: division
Inner try: array access
Handle both exceptions properly.
Input:
Enter array index: 6
Output:
Invalid array index.
Explanation:
Demonstrates nested exception handling structure.

 */

import java.util.Scanner;

public class NestedTryCatch
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] arr = {10, 20, 30, 40, 50};

        try {
            // Outer try block (Division)
            int result = 100 / 2;   // Safe division (can change to test divide by zero)

            try {
                // Inner try block (Array access)
                System.out.print("Enter array index: ");
                int index = sc.nextInt();

                if (index < 0 || index >= arr.length) {
                    throw new ArrayIndexOutOfBoundsException();
                }

                System.out.println("Element: " + arr[index]);
            }
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid array index.");
            }

            System.out.println("Division Result = " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }

        sc.close();
    }
}