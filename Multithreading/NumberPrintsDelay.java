/*
 * Q4. Create a thread that prints numbers from 1–5 with 1-second delay between each number.
Output:
1 (1 sec delay)
2 (1 sec delay)
...
Explanation:
Use Thread.sleep(1000) inside loop.

 */
class NumberDelay extends Thread{
	public void run() {
		for(int i = 1;i <= 5; i++) {
			System.out.println(i+" ");
			try {
				Thread.sleep(1000);
			}
			catch(InterruptedException e) {
                System.out.println("Thread interrupted");
			}
		}
	}
}
public class NumberPrintsDelay {
	public static void main(String[] args) {
		NumberDelay n1 = new NumberDelay();
		n1.start();   //create thread
	}
}
