/*
 * 2. Write a program in Java to display the contents of a HashTable using enumeration.

 */

import java.util.*;
public class HashTableEnumerations {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Hashtable<Integer, String> table = new Hashtable<>();
		System.out.println("Enter number of elements: ");
		int n = sc.nextInt();
		for(int i = 0; i < n; i++) {
			System.out.println("Enter key");
			int key = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter a value string: ");
			String value = sc.next();
			table.put(key, value);
			}
		Enumeration<Integer> keys = table.keys();
		System.out.println("Contents of HashTable: ");
		while(keys.hasMoreElements()) {
			Integer k = keys.nextElement();
			System.out.println("Key: "+k+" Value: "+table.get(k));
		}
	}
}
