package Strings;

public class RemoveDigits {
    public static void main(String[] args) {
        // Input string
        String input = "Hello123 World4563 !";

        // Remove all digits using regex
        String result = input.replaceAll("[0-9]", "");

        // Print the result
        System.out.println("Original String: " + input);
        System.out.println("String after removing digits: " + result);
    }
}

