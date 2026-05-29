/*
 * Q12.Problem Statement: Create a shared counter variable. 
 * Two threads increment the counter 5 times each. 
 * Example Input: No input Example 
 * Output: Final Counter Value: 10 
 * Explanation: Use synchronized keywords to avoid race conditions.
 */

class Counter {
    int count = 0;

    public synchronized void increment() {
        count++;
    }
}

public class SharedCounter {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Counter Value: " + counter.count);
    }
}