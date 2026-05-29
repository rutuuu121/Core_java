/*
 * 9. Store Student Names and Marks using HashMap
Problem Statement:
Store 5 student names and their marks in HashMap and display all records.
Input:
Amit = 80
Ravi = 70
Output:
Amit → 80
Ravi → 70

Explanation:
Use HashMap<String, Integer>.

 */
import java.util.*;

public class StudentDataHashMap {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		HashMap<String, Integer> hm = new HashMap<>();

        System.out.println("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();  // consume leftover newline

        for (int i = 0; i < n; i++) {
            System.out.println("Enter student name: ");
            String name = sc.nextLine();

            System.out.println("Enter marks: ");
            int marks = sc.nextInt();
            sc.nextLine(); // consume newline

            hm.put(name, marks);
        }

        System.out.println("\nStudent Records:");
        for (Map.Entry<String, Integer> entry : hm.entrySet()) {
            System.out.println(entry.getKey() + " ---> " + entry.getValue());
        }
	}

}
