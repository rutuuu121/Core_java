/*
 * Q4.Write a program to find the second non-repeating character in a given string.
Input: programming
Output: Second Non-Repeating Character = o
 */

import java.util.*;
public class SeconNonRepeatingChar {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.next();
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
		for(char ch : str.toCharArray()) {
			map.put(ch,  map.getOrDefault(ch,  0) + 1);
			
		}
		int count = 0;
		for(Map.Entry<Character, Integer> entry : map.entrySet()) {
			if(entry.getValue() == 1) {
				count++;
				if(count == 2) {
					System.out.println("Second non-repeating character: "+entry.getKey());
					return;
				}
			}
			
		}
		System.out.println("Second non repeating character not found");
	}
}
