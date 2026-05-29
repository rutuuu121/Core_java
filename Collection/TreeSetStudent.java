/*
 * 24. Store Employee IDs in TreeSet
Problem Statement:
Store employee IDs in TreeSet and display in sorted order.
Input:
IDs = 105, 101, 110, 103
Output:
Sorted IDs = [101,103,105,110]
Explanation:
TreeSet stores elements in sorted order automatically.

 */

import java.util.*;
public class TreeSetStudent {
	public static void main(String[] args) {
		TreeSet<Integer> ts = new TreeSet<>();
		ts.add(105);
		ts.add(101);
		ts.add(110);
		ts.add(103);
		System.out.println("Sorted IDs: "+ts);
		
	}
}
