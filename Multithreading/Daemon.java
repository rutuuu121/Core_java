/*
 * Q18.Problem Statement: Create a daemon thread and a user thread. 
 * Example Input: No input 
 * Example Output: User Thread Running Daemon Thread Running 
 * Explanation: Use setDaemon(true) before start().
 */


public class Daemon {
    public static void main(String[] args) {

        Thread daemonThread = new Thread(() -> {
            while (true) {
                System.out.println("Daemon Thread Running");
                try { Thread.sleep(1000); } catch (InterruptedException e) { }
            }
        });

        Thread userThread = new Thread(() -> {
            System.out.println("User Thread Running");
        });

        daemonThread.setDaemon(true);
        daemonThread.start();
        userThread.start();
    }
}