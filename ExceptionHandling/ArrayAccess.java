/*
 * 2. Array Element Access
Problem Statement:
Write a Java program to create an integer array of size 5.
 Allow the user to access an element by index.
 Handle ArrayIndexOutOfBoundsException.
Input:
Enter index: 7
Output:
Invalid index. Please enter an index between 0 and 4.
Explanation:
If the index entered is greater than array size, Java throws ArrayIndexOutOfBoundsException.

 */
import java.util.*;
public class ArrayAccess {
	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter index: ");
			int index = sc.nextInt();
		
			System.out.println("Element at index "+index+" is: "+arr[index]);
		
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid index");
		}
	}
}
