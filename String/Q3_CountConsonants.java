/*
 * Q3. Write a Java program to count total consonants in a string. 
 * Description:Accept a string and count all consonants excluding vowels and spaces. 
 * Input:Enter string: programming 
 * Output:Total consonants are: 8
 */

import java.util.*;
public class Q3_CountConsonants {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		int count = 0;
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
				if(!(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')) {
					count++;
				}
			}
		}
		System.out.println("total consonants: "+count);
		
	}
}
