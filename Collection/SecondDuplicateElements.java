/*
 * Find second duplicate elements in given array
 * 
 */

/*
 * Program to find the Second Duplicate Element in an Array
 * Input
 * Enter number of elements: 8
Enter array elements:
10 5 3 4 3 5 6 10

Output: Second Duplicate Element: 5
 */

import java.util.Scanner;
import java.util.HashSet;

public class SecondDuplicateElements {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();
        int count = 0;

        for(int i = 0; i < n; i++) {

            if(set.contains(arr[i])) {
                count++;

                if(count == 2) {
                    System.out.println("Second Duplicate Element: " + arr[i]);
                    return;
                }
            } 
            else {
                set.add(arr[i]);
            }
        }

        System.out.println("Second duplicate element not found");
    }
}