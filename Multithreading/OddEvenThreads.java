/*
 * Q2. Create two threads:
One thread for even numbers (1–20)
One thread for odd numbers (1–20)
Output:
Odd: 1
Even: 2
Odd: 3
Even: 4
Explanation:
Each thread checks condition (i % 2 == 0) and prints accordingly.

 */
class EvenThread extends Thread {
    public void run() {
        for(int i = 1; i <= 20; i++) {
            if(i % 2 == 0) {
                System.out.println("Even: " + i);
            }
        }
    }
}

class OddThread extends Thread {
    public void run() {
        for(int i = 1; i <= 20; i++) {
            if(i % 2 != 0) {
                System.out.println("Odd: " + i);
            }
        }
    }
}

public class OddEvenThreads {
    public static void main(String[] args) {
        
        EvenThread t1 = new EvenThread();
        OddThread t2 = new OddThread();
        
        t1.start();   // start even thread
        t2.start();   // start odd thread
    }
}
