/*
 * 4. Sort ArrayList in Ascending Order
Problem Statement:
Write a Java program to store integers in an ArrayList and sort them in ascending order.
Input: ArrayList = [50, 10, 40, 20]

Output: Sorted List = [10, 20, 40, 50]
Explanation:
Use Collections.sort().
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class SortArrayListAscendingOrder {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array elements ");
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		
		ArrayList<Integer> al = new ArrayList<>();
		for(int i = 0; i < arr.length; i++) {
			al.add(arr[i]);
		}
		Collections.sort(al);
		System.out.println("Sorted List: "+al);
		
	}
}
