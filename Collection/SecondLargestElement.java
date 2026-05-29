/*
 * 19. Find Second Largest Element using ArrayList
Problem Statement:
Find second largest number from an ArrayList.
Input:
[10, 50, 20, 80, 40]
Output:
Second Largest = 50
Explanation:
Sort list → access size()-2.

 */

import java.util.*;
public class SecondLargestElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array elements");
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		
		ArrayList<Integer> list = new ArrayList<>();
		for(int i = 0; i < n; i++) {
			list.add(arr[i]);
		}
		Collections.sort(list);
		int secondLarge = list.get(list.size() - 2);
		System.out.println("Second largest: "+secondLarge);
	}
}
