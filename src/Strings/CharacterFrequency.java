package Strings;

import java.util.HashMap;

public class CharacterFrequency {
    public static void main(String[] args) {
        // Input string
        String input = "programming";

        // Create a HashMap to store character frequencies
        HashMap<Character, Integer> frequencyMap = new HashMap<>();

        // Loop through each character in the string
        for (char c : input.toCharArray()) {
            // Update the frequency in the map
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Print the character frequencies
        System.out.println("Character frequencies:");
        for (char c : frequencyMap.keySet()) {
            System.out.println(c + ": " + frequencyMap.get(c));
        }
    }
}

