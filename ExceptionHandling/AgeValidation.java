/*
 * 6. Custom Age Validation
Problem Statement:
Create a program that accepts age from the user.
 If age is less than 18, throw an exception with the message "Not eligible for voting".
Input:
Enter age: 15
Output:
Not eligible for voting
Explanation:
Use throw keyword to manually throw an exception when condition fails.

 */
import java.util.Scanner;

public class AgeValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter age: ");
            int age = sc.nextInt();

            if (age < 18) {
                throw new Exception("Not eligible for voting");
            }

            System.out.println("Eligible for voting.");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}