/*
 * 5. Null String Length Finder
Problem Statement:
Write a Java program that assigns null to a String variable and tries to find its length.
 Handle NullPointerException.
Input:
(No input required)
Output:
String is null. Cannot calculate length.
Explanation:
Calling .length() on null throws NullPointerException.

 */

public class NullStringEx {
    public static void main(String[] args) {

        String str = null;   // Assigning null to String

        try {
            int length = str.length();   // May throw NullPointerException
            System.out.println("Length = " + length);
        }
        catch (NullPointerException e) {
            System.out.println("String is null. Cannot calculate length.");
        }
    }
}