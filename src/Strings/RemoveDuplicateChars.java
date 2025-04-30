package Strings;

import java.util.LinkedHashSet;

public class RemoveDuplicateChars {
    public static void main(String[] args) {
        // Input string
        String input = "programming";

        // Create a LinkedHashSet to preserve the insertion order and remove duplicates
        LinkedHashSet<Character> set = new LinkedHashSet<>();

        // Add each character of the string to the set
        for (char c : input.toCharArray()) {
            set.add(c);
        }

        // Build the resulting string from the set
        StringBuilder result = new StringBuilder();
        for (char c : set) {
            result.append(c);
        }

        // Print the result
        System.out.println("Original String: " + input);
        System.out.println("String after removing duplicates: " + result.toString());
    }
}

