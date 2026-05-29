/*
 * Q13.Problem Statement: Two threads withdraw money from the same bank account. 
 * Example Input: Initial Balance = 1000 Thread1 withdraws 700 Thread2 withdraws 500 
 * Example Output: Thread1 Withdrawal Successful Thread2 Insufficient Balance 
 * Explanation: Use a synchronized method to protect withdrawal operations.
 */

class BankAccount {
    int balance = 1000;

    public synchronized void withdraw(int amount, String threadName) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(threadName + " Withdrawal Successful");
        } else {
            System.out.println(threadName + " Insufficient Balance");
        }
    }
}

public class WithdrawalBank {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> account.withdraw(700, "Thread1"));
        Thread t2 = new Thread(() -> account.withdraw(500, "Thread2"));

        t1.start();
        t2.start();
    }
}