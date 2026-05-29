/*
 * 5. Compare Two ArrayLists
Problem Statement:
Write a Java program to check whether two ArrayList<Integer> are equal or not.
Input:
List1 = [10,20,30]
List2 = [10,20,30]
Output:
Both lists are equal.
Explanation:
Use list1.equals(list2).

 */
import java.util.*;
public class CompareTwoList {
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
		ArrayList<Integer> list1 = new ArrayList<>();
		for(int i = 0; i < arr1.length; i++) {
			list1.add(arr1[i]);
		}
		ArrayList<Integer> list2 = new ArrayList<>();
		for(int i = 0; i < arr2.length; i++) {
			list2.add(arr2[i]);
		}
		if(list1.equals(list2)) {
			System.out.println("Both lists are equals");
		}
		else {
			System.out.println("Lists are not equals");
		}
	}
}
