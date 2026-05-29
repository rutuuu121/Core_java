/*
 * 11. Reverse ArrayList
Problem Statement:
Reverse elements of an ArrayList.
Input:
[1,2,3,4]
Output:
[4,3,2,1]
Explanation:
Use Collections.reverse().

 */
import java.util.*;
public class ReverseArrayList {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		System.out.println("Original List: "+list);
		int n = list.size();
		for(int i = 0; i < n / 2; i++) {
			int temp = list.get(i);
			list.set(i, list.get(n - 1 - i));
			list.set(n - 1 - i, temp);
		}
		System.out.println("Reversed List: "+list);
		
	}
}
