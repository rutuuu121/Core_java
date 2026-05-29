/*
 * Q1. Create two threads:
Thread 1 prints numbers from 1–5
Thread 2 prints numbers from 6–10
Both threads should run simultaneously.
Output: 1 6 2 7 3 8 4 9 5 10
Explanation:
Two threads execute independently. Since scheduling is controlled by JVM, output order may differ

 */

class ThreadOne extends Thread {
    public void run() {
        for(int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
            try {
                Thread.sleep(100);   // small delay for mixing output
            } catch(Exception e) {}
        }
    }
}

class ThreadTwo extends Thread {
    public void run() {
        for(int i = 6; i <= 10; i++) {
            System.out.print(i + " ");
            try {
                Thread.sleep(100);
            } catch(Exception e) {}
        }
    }
}

public class CreateTwoThread {
    public static void main(String[] args) {
        
        ThreadOne t1 = new ThreadOne();
        ThreadTwo t2 = new ThreadTwo();
        
        t1.start();   // Starts first thread
        t2.start();   // Starts second thread
    }
}

