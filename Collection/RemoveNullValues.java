/*
 * 6. Remove All Null Values from ArrayList
Problem Statement:
Write a Java program to remove all null elements from an ArrayList.
Input:
[10, null, 20, null, 30]
Output:
[10, 20, 30]
Explanation:
Use removeAll(Collections.singleton(null)).

 */

import java.util.*;

public class RemoveNullValues {
	public static void main(String[] args) {
		
	//	Scanner sc = new Scanner(System.in);
//		System.out.println("Enter array size: ");
//		int n = sc.nextInt();
//		int[] arr = new int[n];
//		System.out.println("Enter array elements: ");
//		for(int i = 0; i < n; i++) {
//			arr[i] = sc.nextInt();
//		}
		
	   List<Integer> list= new ArrayList<>();
	   list.add(10);
	   list.add(null);
	   list.add(20);
	   list.add(null);
	   list.add(30);
        		
	   System.out.println("Before removing null: "+list);
		list.removeAll(Collections.singleton(null));
		System.out.println("After removing null: "+list);
		
		
	/*	
		Iterator<Integer> it=list.iterator();
		
		while(it.hasNext())
		{
			if(it.next()==null)
			{
				it.remove();
				//list.removeAll(Collections.singleton(it));
			}
			
		}
		System.out.println("After removing null: "+list);
		*/
	
//		Another Solution
		
//		ArrayList<Integer> list = new ArrayList<Integer>();
//		for(int i = 0; i < arr.length; i++) {
//			list.add(arr[i]);
//		}
//		list.removeAll(Collections.singleton(null));
//		System.out.println("After removing null: "+list);
	}

}
