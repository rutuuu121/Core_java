/*
 * 10. Banking Withdrawal Validation
Problem Statement:
Write a Java program that:
Accepts account balance and withdrawal amount
Throws exception if withdrawal amount is greater than balance
Input:
Enter balance: 5000  
Enter withdrawal amount: 7000
Output:
Insufficient balance.
Explanation:
Use manual exception using throw keyword when withdrawal exceeds balance.

 */

import java.util.Scanner;

public class BankingWithdrawal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter balance: ");
            double balance = sc.nextDouble();

            System.out.print("Enter withdrawal amount: ");
            double withdrawal = sc.nextDouble();

            if (withdrawal > balance) {
                throw new Exception("Insufficient balance.");
            }

            balance = balance - withdrawal;
            System.out.println("Withdrawal successful. Remaining balance: " + balance);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
