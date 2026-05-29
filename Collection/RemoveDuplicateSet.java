/*
 * 16. Remove Duplicates from ArrayList using Set
Problem Statement:
Remove duplicate elements from ArrayList.
Input:
[10,20,10,30,20]
Output:
[10,20,30]
Explanation:
Convert list into LinkedHashSet to preserve order.

 */
import java.util.*;

public class RemoveDuplicateSet {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(10);
		list.add(30);
		list.add(20);
		
		LinkedHashSet<Integer> lSet = new LinkedHashSet<>();
		for(int i = 0; i < list.size(); i++) {
			lSet.addAll(list);
		}
		
		System.out.println("Linked HashSet: "+lSet);
	}
}
