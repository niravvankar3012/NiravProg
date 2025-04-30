package Strings;

import java.util.Arrays;

public class SortStringCharacters {
    public static void main(String[] args) {
        // Input string
        String original = "programming";

        // Convert the string to a character array
        char[] charArray = original.toCharArray();

        // Sort the character array
        Arrays.sort(charArray);

        // Convert the sorted character array back to a string
        String sortedString = new String(charArray);

        // Print the result
        System.out.println("Original String: " + original);
        System.out.println("Sorted String: " + sortedString);
    }
}

