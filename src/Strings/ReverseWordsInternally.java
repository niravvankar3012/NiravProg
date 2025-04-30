package Strings;

public class ReverseWordsInternally {
    public static void main(String[] args) {
        // Input string
        String input = "good evening";

        // Split the string into words
        String[] words = input.split(" ");

        // StringBuilder to store the result
        StringBuilder result = new StringBuilder();

        // Reverse each word
        for (String word : words) {
            StringBuilder reversedWord = new StringBuilder(word);
            result.append(reversedWord.reverse().toString()).append(" ");
        }

        // Trim the trailing space and print the result
        System.out.println("Original String: " + input);
        System.out.println("String with words reversed: " + result.toString().trim());
    }
}

