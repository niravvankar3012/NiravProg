package Strings;

public class AllWordsPalindrome {
    public static void main(String[] args)

    {
        // Input string
        String input = "madam eye nitin";

        // Split the string into words
        String[] words = input.split(" ");

        // Flag to check if all words are palindrome
        boolean allPalindrome = true;

        // Loop through each word and check if it's a palindrome
        for (String word : words) {
            if (!isPalindrome(word)) {
                allPalindrome = false;
                break;
            }
        }

        // Print the result
        if (allPalindrome) {
            System.out.println("All words are palindromes.");
        } else {
            System.out.println("Not all words are palindromes.");
        }
    }

    // Method to check if a word is a palindrome
    public static boolean isPalindrome(String word) {
        int start = 0;
        int end = word.length() - 1;

        // Check characters from start and end
        while (start < end) {
            if (word.charAt(start) != word.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}

