/*
 * 21. Remove All Elements from ArrayList
Problem Statement:
Clear all elements from ArrayList.
Input:
[1,2,3,4]
Output:
[]
Explanation:
Use clear() method.

 */
import java.util.*;
public class RemoveAllElementsArrayList {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(20);
		list.add(34);
		list.add(45);
		list.add(78);
		list.clear();
		System.out.println(list);
	}
}
