/*
 * Q15.Problem Statement: Implement simple producer-consumer using wait() and notify(). 
 * Example Input: Producer produces 1 item Consumer consumes 1 item Example 
 * Output: Produced: 1 Consumed: 1 Explanation:
 */

class SharedResource {
    private int item;
    private boolean available = false;

    public synchronized void produce(int value) throws InterruptedException {
        while (available) {
            wait();
        }
        item = value;
        available = true;
        System.out.println("Produced: " + item);
        notify();
    }

    public synchronized void consume() throws InterruptedException {
        while (!available) {
            wait();
        }
        System.out.println("Consumed: " + item);
        available = false;
        notify();
    }
}

public class NotifyWaitMethod {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        Thread producer = new Thread(() -> {
            try {
                resource.produce(1);
            } catch (InterruptedException e) { }
        });

        Thread consumer = new Thread(() -> {
            try {
                resource.consume();
            } catch (InterruptedException e) { }
        });

        producer.start();
        consumer.start();
    }
}