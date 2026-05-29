/*
 * Q6. Write a program to remove duplicate characters from a string while keeping the first occurrence.
Input: programming
Output: progamin
 */

import java.util.*;
public class RemoveDuplicateChar {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.next();
		
		String result = " ";
		for(int i = 0; i < str.length();i++) {
			char ch = str.charAt(i);
			
			if(result.indexOf(ch) == -1) {
				result = result + ch;
			}
		}
		System.out.println("String after removing duplicates: "+result);
	}
}
