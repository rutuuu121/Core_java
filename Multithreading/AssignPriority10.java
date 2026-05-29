/*
 * Q10. Problem Statement:
Create two threads and assign different priorities.
Example Input:
 No input
Example Output:
 Thread-1 Priority: 8
 Thread-2 Priority: 3
Explanation:
 Use setPriority() method. Priority ranges from 1 to 10.

 */

class ThreadP extends Thread{
	public void run() {
        System.out.println(getName() + " Priority: " + getPriority());
    }
}
class ThreadQ extends Thread{
	public void run() {
        System.out.println(getName() + " Priority: " + getPriority());
    }
}
public class AssignPriority10 {
    public static void main(String[] args) {

    	ThreadP t1 = new ThreadP();
    	ThreadQ t2 = new ThreadQ();
    	t1.setName("Thread - 1");
    	t2.setName("Thread - 2");

        // Setting different priorities
        t1.setPriority(8);
        t2.setPriority(3);

        // Start threads
        t1.start();
        t2.start();
    }
}
