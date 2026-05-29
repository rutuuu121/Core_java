/*
 * Q8. Write a Java program to find the longest word in a given sentence. 
 * Explanation / Logic: Split sentence into words Compare length of each word Track the word with maximum length
 */
public class LongestWord {
    public static void main(String[] args) {
        String str = "Java programming is very easy";
        String[] words = str.split(" ");
        
        String longest = "";
        
        for(String word : words) {
            if(word.length() > longest.length())
                longest = word;
        }
        
        System.out.println("Longest word: " + longest);
    }
}