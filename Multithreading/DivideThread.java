/*
 * Q17.Problem Statement: Divide the array into two parts and calculate sum using two threads. 
 * Example Input: Array = {1,2,3,4,5,6} 
 * Example Output: Total Sum: 21 
 * Explanation: Each thread calculates partial sums and combines results.
 */

class SumThread extends Thread {
    int[] arr;
    int start, end;
    int partialSum = 0;

    SumThread(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    public void run() {
        for (int i = start; i < end; i++) {
            partialSum += arr[i];
        }
    }
}

public class DivideThread {
    public static void main(String[] args) throws InterruptedException {
        int[] arr = {1,2,3,4,5,6};

        SumThread t1 = new SumThread(arr, 0, 3);
        SumThread t2 = new SumThread(arr, 3, 6);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        int total = t1.partialSum + t2.partialSum;
        System.out.println("Total Sum: " + total);
    }
}