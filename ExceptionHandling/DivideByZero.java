import java.util.*;
public class DivideByZero {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a, b, c;
		System.out.println("Enter first value");
		a = sc.nextInt();
		System.out.println("Enter second value");
		b = sc.nextInt();
		try {
			c = a / b;
			System.out.println("Division is: "+c);
		}
		catch(ArithmeticException ex) {
			System.out.println("Error is "+ex);
		}
		System.out.println("Logic 1");
		System.out.println("Logic 2");
		System.out.println("Logic 3");
	}
	

}
