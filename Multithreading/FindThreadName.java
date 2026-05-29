/*
 * Q5. Create 2 threads and print their names using getName().
Output:
Thread-0
Thread-1
Explanation:
Default names are assigned by JVM.

 */
class Ones extends Thread{
	public void run() {
		System.out.println(Thread.currentThread().getName());
		try {
			Thread.sleep(100);
		}
		catch(Exception e){
			System.out.println("Error is: "+e);
		}
	}
}

class Twos extends Thread{
	public void run() {
		System.out.println(Thread.currentThread().getName());
		try {
			Thread.sleep(100);
		}
		catch(Exception e){
			System.out.println("Error is: "+e);
		}
	}
}
public class FindThreadName {
	public static void main(String[] args) {
		Ones t1 = new Ones();
		Twos t2 = new Twos();
		t1.start();
		t2.start();
	}
}
