/*
 * Q3.Write a Java program to find the most frequently occurring character in a string.
Explanation / Logic:
Convert string to character array
Use nested loops to count occurrences of each character
Track maximum count and corresponding character
Ignore already counted characters

 */

import java.util.*;
public class MostFrequentCharacter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.next();
		char[] arr = str.toCharArray();
		int maxCount = 0;
		char maxChar = ' ';
		
		for(int i = 0; i < arr.length; i++) {
			
			// Skip if already counted
			if(arr[i] == '0')
				continue;
			
			int count = 1;
			
			for(int j = i + 1; j < arr.length; i++) {
				if(arr[i] == arr[j]) {
					count++;
					arr[j] = '0';
				}
			}
			
			if(count > maxCount) {
				maxCount = count;
				maxChar = arr[i];
			}
			
		}
		System.out.println("Most Frequent Character: "+maxChar);
		System.out.println("Frequency: "+maxCount);
	}
}
