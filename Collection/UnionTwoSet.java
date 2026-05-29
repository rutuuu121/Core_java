/*
 * 22. Find Union of Two Sets
Problem Statement:
Find union of two HashSet.
Input:
Set1 = [1,2,3]
Set2 = [3,4,5]
Output:
Union = [1,2,3,4,5]
Explanation:
Use addAll().

 */
import java.util.*;
public class UnionTwoSet {
	public static void main(String[] args) {
		HashSet<Integer> set1 = new HashSet<>();
		set1.add(34);
		set1.add(35);
		set1.add(36);
		
		HashSet<Integer> set2 = new HashSet<>();
		set2.add(37);
		set2.add(38);
		set2.add(39);
		set1.addAll(set2);
		System.out.println(set1);
	}
}
