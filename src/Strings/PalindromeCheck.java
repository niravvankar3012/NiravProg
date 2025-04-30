package Strings;

public class PalindromeCheck {
    public static void main(String[] args) {
        // Input string
        String original = "madam";

        // Check if it is a palindrome using StringBuilder
        String reversed = new StringBuilder(original).reverse().toString();

        // Compare original and reversed
        if (original.equals(reversed)) {
            System.out.println(original + " is a palindrome.");
        } else {
            System.out.println(original + " is not a palindrome.");
        }
    }
}

