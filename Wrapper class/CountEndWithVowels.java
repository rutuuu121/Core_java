/*
 Q10. Count how many words in a string end with a vowel.
Input :- Java is easy to learn
Output :- 3
Explanation / Logic:
Split string into words
For each word, check last character
If last character is vowel → increase count

 */

import java.util.*;
public class CountEndWithVowels {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.next();
		int count = 0;
		int lastChar = 0;
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
		
			//If not space, store it as possible last character
			if(ch != ' ') {
				lastChar = ch;
			}
			if(ch == ' ') {
			//if space found ---> check previous character
				if(lastChar == 'a' || lastChar == 'e' || lastChar == 'i' ||
	                   lastChar == 'o' || lastChar == 'u' ||
	                   lastChar == 'A' || lastChar == 'E' || lastChar == 'I' ||
	                   lastChar == 'O' || lastChar == 'U') {
	                    count++;
				}
			}
		}
	
	// Check last word (important)
    if(lastChar == 'a' || lastChar == 'e' || lastChar == 'i' ||
       lastChar == 'o' || lastChar == 'u' ||
       lastChar == 'A' || lastChar == 'E' || lastChar == 'I' ||
       lastChar == 'O' || lastChar == 'U') {
        count++;
    }

    System.out.println("Number of words ending with vowel: " + count);
    
	}

}
