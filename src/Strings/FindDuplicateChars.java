package Strings;

import java.util.HashMap;

public class FindDuplicateChars {
    public static void main(String[] args) {
        // Input string
        String input = "programming";

        // Create a HashMap to store the frequency of each character
        HashMap<Character, Integer> charCountMap = new HashMap<>();

        // Loop through each character in the string
        for (char c : input.toCharArray()) {
            // Update the frequency of the character in the map
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // Print the duplicate characters
        System.out.println("Duplicate characters in the string:");
        for (char c : charCountMap.keySet()) {
            if (charCountMap.get(c) > 1) {
                System.out.println(c + ": " + charCountMap.get(c));
            }
        }
    }
}

