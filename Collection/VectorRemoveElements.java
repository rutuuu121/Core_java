/*
 * 10. Remove Element from Vector
Problem Statement:
Write a program to remove a given element from Vector.
Input:
Vector = [10,20,30,40]
Remove = 30
Output:
Updated Vector = [10,20,40]
Explanation:
Use vector.remove(Integer.valueOf(30)).

 */

import java.util.*;
public class VectorRemoveElements {
	public static void main(String[] args) {
		Vector<Integer> vector = new Vector<>();
		vector.add(10);
		vector.add(20);
		vector.add(30);
		vector.add(40);
		System.out.println("Original vector: "+vector);
		vector.remove(Integer.valueOf(30));
		System.out.println("Updated vector: "+vector);
		
	}

}
