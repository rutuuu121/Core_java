/*
 * Q8. Create two threads with priority 1 and 10. Print their priority.
 Explanation :- Use setPriority().

 */

class MyThread1 extends Thread{
	public void run() {
		System.out.println(Thread.currentThread().getName()+" Priority: " +Thread.currentThread().getPriority());
	}
}
public class ThreadPriority {
	public static void main(String[] args) {
		MyThread1 t1 = new MyThread1();
		MyThread1 t2 = new MyThread1();
		t1.setName("LowPriority Thread");
		t2.setName("HighPriority Thread");
		t1.setPriority(1);   //minimum priority
		t2.setPriority(10);   //maximum priority
		t1.start();
		t2.start();
	}
}
