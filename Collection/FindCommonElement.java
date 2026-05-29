/*
 * 8. Find Common Elements between Two Arrays using Set
Problem Statement:
Write a program to find common elements between two arrays using HashSet.
Input:
Array1 = 1 2 3 4 5
Array2 = 3 4 5 6 7
Output:
Common Elements = 3 4 5
Explanation:
Add first array to set → check second array elements.

 */

import java.util.*;
public class FindCommonElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first array size: ");
		int n1 = sc.nextInt();
		int[] arr1 = new int[n1];
		System.out.println("Enter first array elements ");
		for(int i = 0; i < n1; i++) {
			arr1[i] = sc.nextInt();
		}
		System.out.println("Enter Second array size: ");
		int n2 = sc.nextInt();
		int[] arr2 = new int[n2];
		System.out.println("Enter Second array elements ");
		for(int i = 0; i < n2; i++) {
			arr2[i] = sc.nextInt();
		}
		
		HashSet<Integer> hs1 = new HashSet<>();
		for(int i = 0; i < arr1.length; i++) {
			hs1.add(arr1[i]);
		}
		HashSet<Integer> hs2 = new HashSet<>();
		for(int i = 0; i < arr2.length; i++) {
			hs2.add(arr2[i]);
		}
		//retainAll() keeps only the elements that are common in both sets.
		hs1.retainAll(hs2);
		System.out.print("Common Elements = "+hs1);
	}
}




