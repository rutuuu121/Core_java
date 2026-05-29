/*
 * Q20.Problem Statement: Create two threads printing messages from a shared method. Use a synchronized block. 
 * Example Input: No input 
 * Example Output: Thread-1: Message Thread-2: Message 
 * Explanation: Use synchronized(this) block to prevent simultaneous access.
 */



class MessagePrinter {

    public void printMessage(String threadName) {
        synchronized (this) {
            System.out.println(threadName + ": Message");
        }
    }
}

public class Synchronized {
    public static void main(String[] args) {

        MessagePrinter printer = new MessagePrinter();

        Thread t1 = new Thread(() -> printer.printMessage("Thread-1"));
        Thread t2 = new Thread(() -> printer.printMessage("Thread-2"));

        t1.start();
        t2.start();
    }
}