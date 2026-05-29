/*
 * 13. Find Maximum Value in ArrayList
Problem Statement:
Find maximum value stored in an ArrayList.
Input:
[10, 50, 20, 80, 40]
Output:
Maximum = 80
Explanation:
Use Collections.max().

 */
import java.util.*;
public class MaximumArraylist {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(50);
		list.add(20);
		list.add(80);
		list.add(40);
		int max = Collections.max(list);
		
//		int max = list.get(0);
//		for(int i = 1; i < list.size(); i++) {
//			if(list.get(i) > max) {
//				max = list.get(i);
//			}
//		}
	System.out.println("Maximum: "+max);
	}
}
