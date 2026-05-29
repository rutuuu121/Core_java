/*
 * 
 * Q14.Problem Statement: Create two threads. Ensure the second thread starts only after the first thread finishes. 
 * Example Input: No input Example 
 * Output: Thread 1 Completed Thread 2 Started 
 * Explanation: Use join() method to make the main thread wait.
 */

public class JoinMethod {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 Completed");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2 Started");
        });

        t1.start();
        t1.join();   // Wait for t1 to finish
        t2.start();
    }
}