/*
 * Q4. Check whether two given strings are anagrams of each other. 
 * Example: listen and silent → Anagram 
 * Explanation / Logic: First check length of both strings Count frequency of characters in both strings Compare frequency of each character If all match → anagram
 */

import java.util.*;
public class AnagramCheck {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first string: ");
		String str1 = sc.next().toLowerCase();
		
		System.out.println("Enter second string: ");
		String str2 = sc.next().toLowerCase();
		
		// Remove spaces
        str1 = str1.replace(" ", "");
        str2 = str2.replace(" ", "");

        if (str1.length() != str2.length()) {
            System.out.println("Not Anagram");
            return;
        }
        int[] count = new int[256];

        for (int i = 0; i < str1.length(); i++) {
            count[str1.charAt(i)]++;
            count[str2.charAt(i)]--;
        }

        for (int i = 0; i < 256; i++) {
            if (count[i] != 0) {
                System.out.println("Not Anagram");
                return;
            }
        }

        System.out.println("Anagram");

	}

}
