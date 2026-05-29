/*
 * Q16.Problem Statement: Create a thread that runs for 5 seconds. Interrupt it after 2 seconds. 
 * Example Input: No input 
 * Example Output: Thread Interrupted 
 * Explanation: Use interrupt() and handle InterruptedException
 */


public class Interrupt {
    public static void main(String[] args) throws InterruptedException {

        Thread t = new Thread(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println("Thread Interrupted");
            }
        });

        t.start();
        Thread.sleep(2000);
        t.interrupt();
    }
}