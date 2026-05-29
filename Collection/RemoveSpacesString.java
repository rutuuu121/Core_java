/*
 * Q5.Write a program to remove all spaces from a given string.
Input: Java Programming Language
Output: JavaProgrammingLanguage
 */

import java.util.Scanner;

public class RemoveSpacesString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Remove spaces
        String result = str.replace(" ", "");

        System.out.println("Output: " + result);
    }
}