/*
 * 7. Convert Array to HashSet
Problem Statement:
Convert a given integer array into a HashSet and display elements.
Input:
Array = 5 10 15 5 20
Output:
Set = [5, 10, 15, 20]
Explanation:
Add array elements into HashS

 */

import java.util.*;
public class ConvertArrayToHashSet {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array elements: ");
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		HashSet<Integer> set = new HashSet<>();
		for(int i = 0; i < arr.length; i++) {
				set.add(arr[i]);
		}
		System.out.println("Set: "+set);
	}
}
