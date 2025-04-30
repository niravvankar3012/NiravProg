package Strings;

public class RemoveVowels {
    public static void main(String[] args) {
        // Input string
        String original = "Hello, World!";

        // Define a string of vowels
        String vowels = "aeiouAEIOU";

        // Create a StringBuilder for the result
        StringBuilder result = new StringBuilder();

        // Loop through each character of the string
        for (char c : original.toCharArray()) {
            // Append the character if it is not a vowel
            if (vowels.indexOf(c) == -1) {
                result.append(c);
            }
        }

        // Print the result
        System.out.println("Original String: " + original);
        System.out.println("String without vowels: " + result.toString());
    }
}

