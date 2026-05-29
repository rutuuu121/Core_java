/*
 * 1. Remove Duplicate Elements from Array using HashSet
Problem Statement:
Write a Java program that accepts an integer array of size N and removes duplicate elements using HashSet. Display the unique elements.
Input:
N = 8
Array = 10 20 30 20 40 10 50 30
Output:
Unique Elements = 10 20 30 40 50
Explanation:
Use HashSet to automatically remove duplicates and print elements.

 */
import java.util.*;
public class RemoveDuplicates {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array element: ");
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		HashSet<Integer> set = new HashSet<Integer>();
		for(int i = 0; i < n; i++) {
			set.add(arr[i]);
		}
		System.out.println("Unique Elements: ");
		for(Integer num : set) {
			System.out.print(num+" ");
		}
	}

}
