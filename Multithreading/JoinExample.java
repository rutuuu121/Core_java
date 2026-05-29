/*
 * Q7. Create two threads:
Thread A prints 1–5
Thread B should start only after A finishes.
Explanation:
Use t1.join() before starting t2.
 */
class ThreadA extends Thread{
	public void run() {
		for(int i = 0; i <= 5; i++) {
			System.out.println("Thread A: "+i);
			try {
				Thread.sleep(500);
			}
			catch(Exception e) {
				System.out.println("Error is: "+e);
			}
		}
	}
}

class ThreadB extends Thread{
	public void run() {
		for(int i = 0; i <= 7; i++) {
			System.out.println("Thread B: "+i);
		}
	}
}
public class JoinExample {
	public static void main(String[] args) {
		ThreadA t1 = new ThreadA();
		ThreadB t2 = new ThreadB();
		t1.start();
		try {
			t1.join();   //main thread waits until Thread A finishes
		}
		catch(Exception e) {
			System.out.println("Error is: "+e);
		}
		t2.start();
	}
}
