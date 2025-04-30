package Strings;

public class ReverseString {
    public static void main(String[] args) {
        // Input string
        String original = "Hello, World!";

        // Using StringBuilder to reverse the string
        String reversed = new StringBuilder(original).reverse().toString();

        // Print the reversed string
        System.out.println("Original String: " + original);
        System.out.println("Reversed String: " + reversed);
    }
}

