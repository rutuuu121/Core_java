/*
 * Q1.Write a Java program to count the number of vowels, consonants, digits, and special characters present in a given string.
Explanation / Logic:
Traverse the string character by character using a loop
Check:
If character is a vowel (a, e, i, o, u)
Else if it is an alphabet → consonant
Else if it is a digit (0–9)
Otherwise → special character
Maintain separate counters for each

 */

import java.util.*;
public class CountCharacter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.next();
		int vowels = 0;
		int consonants = 0;
		int digits = 0;
		int specialSymbol = 0;
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			
			// convert to lowercase for easy comparison
			
			ch = Character.toLowerCase(ch);
			
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				vowels++;
			}
			else if(ch >= 'a' && ch <= 'z') {
				consonants++;
			}
			else if(ch >= '0' && ch <= '9') {
				digits++;
			}
			else {
				if(ch != ' ')             // ignoring spaces
					specialSymbol++;
			}	
		}
		System.out.println("Vowels: "+vowels);
		System.out.println("Consonants: "+consonants);
		System.out.println("Digits: "+digits);
		System.out.println("Special Symbol: "+specialSymbol);
	}
}
