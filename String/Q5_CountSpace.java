/*
 * Q5. Write a Java program to count total spaces in a string. 
 * Description: Accept a sentence and count number of blank spaces. 
 * Input: Enter string: Java is easy 
 * Output: Total spaces are: 2
 */

import java.util.*;
public class Q5_CountSpace {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		int count = 0;
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if(str.charAt(i) == ' ') {
				count++;
			}
		}
		System.out.println("Total spaces are: "+count);
	}
}
