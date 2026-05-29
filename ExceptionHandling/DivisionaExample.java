/*
 * Problem Statement:
Write a Java program that accepts two integers from the user and performs division.
 Handle the exception if the denominator is zero using ArithmeticException.
Input:
Enter first number: 10  
Enter second number: 0
Output:
Cannot divide by zero.
Explanation:
If the second number is 0, division throws ArithmeticException.
 Use try-catch to handle it and display a user-friendly message
 */

import java.util.*;
public class DivisionaExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter first number: ");
			int num1 = sc.nextInt();
			System.out.print("Enter second number: ");
            int num2 = sc.nextInt();

            int result = num1 / num2;   // May throw ArithmeticException

            System.out.println("Result = " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }

        sc.close();
    }

		
	
}
