/*
 * Q6. Set thread names as "StudentThread" and "TeacherThread".
Output:
StudentThread is running
TeacherThread is running
Explanation:
Use setName().

 */
class MyThread extends Thread{
	public void run() {
		System.out.println(Thread.currentThread().getName()+" is running");
	}
}
public class SetThreadName {
	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		MyThread t2 = new MyThread();
		t1.setName("StudentThread");
		t2.setName("TeacherThread");
		t1.start();
		t2.start();
	}
}
