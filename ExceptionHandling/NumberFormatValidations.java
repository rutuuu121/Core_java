/*
 * 3. Number Format Validation
Problem Statement:
Write a Java program that accepts a number as a String and converts it into an integer.
 Handle invalid number input using NumberFormatException.
Input:
Enter number: 12A5
Output:
Invalid number format.
Explanation:
If the input contains characters, conversion using Integer.parseInt() throws a NumberFormatException.

 */
import java.util.Scanner;

public class NumberFormatValidations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number: ");
            String input = sc.nextLine();

            int number = Integer.parseInt(input);  // May throw NumberFormatException

            System.out.println("Converted number: " + number);
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        }

        sc.close();
    }
}
