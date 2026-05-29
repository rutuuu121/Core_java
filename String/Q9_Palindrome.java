/*
 * Q9. Write a Java program to check whether a string is palindrome. 
 * Description: Check whether the given string reads the same forward and backward. 
 * Input:Enter string: madam 
 * Output:String is Palindrome
 */

import java.util.*;
public class Q9_Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		String rev ="";
		for(int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);
		}
		if(str.equals(rev)) {
			System.out.println("String is Palindrome");
		}
		else {
			System.out.println("Not Palindrome");
		}
	}
}
