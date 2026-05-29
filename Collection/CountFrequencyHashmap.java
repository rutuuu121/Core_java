/*
 * 3. Count Frequency of Each Element using HashMap
Problem Statement:
Write a Java program to count frequency of each element in an integer array using HashMap.
Input:
Array = 1 2 3 2 4 1 5 2
Output:
1 = 2
2 = 3
3 = 1
4 = 1
5 = 1
Explanation:
Use map.put(key, map.getOrDefault(key,0)+1).

 */

import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class CountFrequencyHashmap {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array elements: ");
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		
		HashMap<Integer, Integer> hm = new HashMap<>();
		for(int num : arr) {
			hm.put(num, hm.getOrDefault(num, 0) + 1);
		}
		
		System.out.println("Frequency of elements: ");
		for(Map.Entry<Integer, Integer> s : hm.entrySet()) {
			System.out.println(s.getKey()+ " "+s.getValue());
		}
	}
}
