/*
 * 2. Store Even Numbers in ArrayList
Problem Statement:
Write a Java program that stores only even numbers from an array into an ArrayList.
Input:
Array = 11 22 33 44 55 66
Output:
Even Numbers List = [22, 44, 66]
Explanation:
Traverse array → check arr[i] % 2 == 0 → add into ArrayList.

 */
import java.util.ArrayList;
import java.util.Scanner;
public class StoreEvenNumberArrayList {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array elements ");
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		ArrayList<Integer> al = new ArrayList<Integer>();
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] % 2 == 0) {
				al.add(arr[i]);
				
			}
			
		}
		System.out.println("Even Number list: "+al);
		
	}

}
