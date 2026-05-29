//Output: 
/* Error is: java.lang.NullPointerException: 
 * Cannot store to int array because "NullPointerEx.a" is null
 */


import java.util.*;
//class ABC{
//	void show() {
//		System.out.println("I am show");
//	}
//}

public class NullPointerEx {
	//static ABC a1;
	
	static int a[];
	public static void main(String[] args) {
		try {
			a[0] = 100;
			System.out.println(a[0]);
			
			
//			a1 = new ABC();
//			a1.show();
		}
		catch(Exception e) {
			System.out.println("Error is: "+e);
		}
		
		
//		catch(NullPointerException ex) {
//			System.out.println("Error is: "+ex);
//		}
	}
}
