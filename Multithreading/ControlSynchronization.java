/*
 * Q19.Problem Statement: One thread prints numbers 1 to 5, another prints 6 to 10 after first completes. 
 * Example Input: No input 
 * Example Output: 1 2 3 4 5 6 7 8 9 10 
 * Explanation: Use join() or synchronization to control execution order.
 */

public class ControlSynchronization {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 5; i++)
                System.out.print(i + " ");
        });

        Thread t2 = new Thread(() -> {
            for (int i = 6; i <= 10; i++)
                System.out.print(i + " ");
        });

        t1.start();
        t1.join();
        System.out.println();
        t2.start();
    }
}