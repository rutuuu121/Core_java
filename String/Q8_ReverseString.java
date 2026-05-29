/*
 * Q8. Write a Java program to reverse a string. 
 * Description:Accept a string and print it in reverse order. 
 * Input:Enter string: coding 
 * Output:Reversed string: gnidoc
 */

import java.util.*;
public class Q8_ReverseString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		String rev = " ";
		for(int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);
			
		}
		System.out.println("Reversed string: "+rev);
	}
}
