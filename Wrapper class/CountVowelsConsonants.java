/*
 * Q1.Write a Java program to count the number of vowels, consonants, digits, and special characters present in a given string. 
 * Explanation / Logic: Traverse the string character by character using a loop Check: If character is a vowel (a, e, i, o, u) 
 * Else if it is an alphabet → consonant Else if it is a digit (0–9) Otherwise → special character Maintain separate counters for each
 */


public class CountVowelsConsonants {
	public static void main(String[] args) {
        String str = "Java123@#";
        
        int vowels = 0, consonants = 0, digits = 0, special = 0;
        
        str = str.toLowerCase();
        
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            
            if(ch >= 'a' && ch <= 'z') {
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                    vowels++;
                else
                    consonants++;
            }
            else if(ch >= '0' && ch <= '9')
                digits++;
            else
                special++;
        }
        
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Special Characters: " + special);
    }

}
