/*
 * 25. Count Words Frequency in String using HashMap
Problem Statement:
Count frequency of words in a given string.
Input:
"java is easy java is powerful"
Output:
java = 2
is = 2
easy = 1
powerful = 1
Explanation:
Split string → store words in HashMap → count frequency.

 */

import java.util.*;
public class CountWordFreqHashMap {
	public static void main(String[] args) {
		 String str = "java is easy java is powerful";
	        
	        // Split string into words
	        String[] words = str.split(" ");
	        
	        // Create HashMap
	        HashMap<String, Integer> map = new HashMap<>();
	        
	        // Count frequency
	        for (String word : words) {
	            if (map.containsKey(word)) {
	                map.put(word, map.get(word) + 1);
	            } else {
	                map.put(word, 1);
	            }
	        }
	        
	        // Print result
	        for (Map.Entry<String, Integer> entry : map.entrySet()) {
	            System.out.println(entry.getKey() + " = " + entry.getValue());
	        }
	    }
	
}
