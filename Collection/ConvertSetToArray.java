/*
 * 18. Convert Set to Array
Problem Statement:
Convert a HashSet into an integer array.
Input:
Set = [10,20,30]
Output:
Array = 10 20 30
Explanation:
Use toArray().

 */

import java.util.*;
public class ConvertSetToArray {
	public static void main(String[] args) {
		HashSet<Integer> set = new HashSet<>();
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(40);
		Integer[] arr = set.toArray(new Integer[0]);
		System.out.print("Array: ");
		for(int i = 0; i < arr.length; i++) {
		
			System.out.print(arr[i]+" ");
		}
	}
}
