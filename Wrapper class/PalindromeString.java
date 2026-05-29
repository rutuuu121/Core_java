/*
 * Q7. Check whether a given string is a palindrome, ignoring spaces and case. 
 * Input :- A man a plan a canal Panama 
 * Output :- Palindrome 
 * Explanation / Logic: Remove spaces from string Convert string to lowercase Reverse the cleaned string Compare original and reversed
 */

public class PalindromeString {
	public static void main(String[] args) {
        String str = "A man a plan a canal Panama";
        
        str = str.replaceAll(" ", "").toLowerCase();
        String rev = "";
        
        for(int i = str.length()-1; i >= 0; i--)
            rev += str.charAt(i);
        
        if(str.equals(rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}