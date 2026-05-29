/*
 * Q9.Problem Statement:
Create a thread and set its name as “MyThread”.
Example Input:
 No input
Example Output:
 Thread Name: MyThread
Explanation:
Use setName("MyThread") before starting the thread.

 */

class MyThreads extends Thread{
	public void run() {
		System.out.println("Thread Name: "+Thread.currentThread().getName());
	}
	
}
public class ThreadName9 {
	public static void main(String[] args) {
		MyThreads t1 = new MyThreads();
		t1.setName("MyThread");
		t1.start();
	}
}
