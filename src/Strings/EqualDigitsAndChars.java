package Strings;

public class EqualDigitsAndChars {
    public static void main(String[] args) {
        // Input string
        String input = "abc123";

        // Variables to count digits and characters
        int digitCount = 0;
        int charCount = 0;

        // Loop through the string to count digits and characters
        for (char c : input.toCharArray()) {
            if (Character.isDigit(c)) {
                digitCount++;
            } else if (Character.isLetter(c)) {
                charCount++;
            }
        }

        // Check if the number of digits and characters are equal
        if (digitCount == charCount) {
            System.out.println("The string has an equal number of digits and characters.");
        } else {
            System.out.println("The string does not have an equal number of digits and characters.");
        }
    }
}

