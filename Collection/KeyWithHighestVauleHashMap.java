/*
 * 
 * 15. Find Key with Highest Value in HashMap
Problem Statement:
Find the student with highest marks using HashMap.
Input:
A = 60
B = 90
C = 75
Output:
Topper = B
Explanation:
Iterate using entrySet() and compare values.

 */
import java.util.*;
public class KeyWithHighestVauleHashMap {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashMap<String, Integer> hm = new HashMap<>();
		System.out.println("Enter number of students: ");
		int n = sc.nextInt();
		sc.nextLine();
		for(int i = 0; i < n; i++) {
			System.out.println("Enter Student name: ");
			String name = sc.next();
			
			System.out.println("Enter Marks: ");
			int marks = sc.nextInt();
			sc.nextLine();
			hm.put(name, marks);
			
		}
		String topper = " ";
		int maxMarks = Integer.MIN_VALUE;
		for (Map.Entry<String, Integer> entry : hm.entrySet()) {
            if (entry.getValue() > maxMarks) {
                maxMarks = entry.getValue();
                topper = entry.getKey();
            }
        }
		 System.out.println("Topper = " + topper);
		
	}
}


