/*
 * 20. Replace Value in HashMap
Problem Statement:
Replace marks of a student in HashMap.
Input:
Ravi = 60
Update Ravi = 85
Output:
Ravi = 85
Explanation:
Use map.replace().

 */
import java.util.*;

public class ReplacesValueHashMap {
	public static void main(String[] args) {
		
		HashMap<String, Integer> hm = new HashMap<>();
		hm.put("Ravi ", 60);
		hm.put("Rutuja ", 89);
		
		hm.replace("Rutuja ", 95);
		
		System.out.println(hm);
	}
}
