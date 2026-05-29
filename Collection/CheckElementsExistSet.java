/*
 * 12. Check Element Exists in Set
Problem Statement:
Check whether a given number exists in HashSet.
Input:
Set = [10,20,30]
Check = 20
Output:
Element Found
Explanation:
Use set.contains().

 */

import java.util.HashSet;
public class CheckElementsExistSet {
	public static void main(String[] args) {
		HashSet<Integer> set = new HashSet<Integer>();
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(40);
		int check = 20;
		if(set.contains(check)) {
			System.out.println("Element Found");
		}
		else {
			System.out.println("Element not found");
		}
		
	}
}
