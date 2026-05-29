/*
 * Q2. Write a Java program to count total vowels in a string. 
 * Description:Accept a string and count how many vowels (a,e,i,o,u) are present. 
 * Input:Enter string: education 
 * Output:Total vowels are: 5
 */

import java.util.*;
public class Q2_CountVowels {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		int count = 0;
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
				count++;
				
			}
		}
		System.out.println("Total vowels are: "+count);
	}
}
