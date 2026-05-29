/*\
 * Q5. Write a Java program to remove duplicate characters from a string and print the result. 
 * Input :- programming 
 * Output :- progamin 
 * Explanation / Logic: Traverse string character by character For each character, check whether it already appeared earlier 
 * If not appeared → add to result string
 */

public class RemoveDuplicateChar {
    public static void main(String[] args) {
        String str = "programming";
        String result = "";
        
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            
            if(result.indexOf(ch) == -1)
                result += ch;
        }
        
        System.out.println(result);
    }

}
