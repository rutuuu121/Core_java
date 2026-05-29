/*
 * 14. Merge Two ArrayLists
Problem Statement:
Merge two ArrayList<Integer> into one list.
Input:
List1 = [1,2]
List2 = [3,4]
Output:
Merged List = [1,2,3,4]
Explanation:
Use list1.addAll(list2).

 */
import java.util.*;
public class MergeArrayList {
	public static void main(String[] args) {
		ArrayList<Integer> list1 = new ArrayList<Integer>();
		list1.add(1);
		list1.add(2);
		list1.add(3);
		System.out.println("List1: "+list1);
		ArrayList<Integer> list2 = new ArrayList<Integer>();
		list2.add(4);
		list2.add(5);
		System.out.println("List2: "+list2);
		list1.addAll(list2);
		System.out.println("Merged List: "+list1);
	}
}
