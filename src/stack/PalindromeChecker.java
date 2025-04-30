package stack;

import java.util.Stack;
import java.util.Scanner;

public class PalindromeChecker {
    public static boolean isPalindrome(String str) {
        Stack<Character> stack = new Stack<>();
        String cleanStr = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase(); // Remove spaces & convert to lowercase

        // Push all characters onto the stack
        for (char ch : cleanStr.toCharArray()) {
            stack.push(ch);
        }

        // Build the reversed string
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        // Compare original and reversed string
        return cleanStr.equals(reversed.toString());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        if (isPalindrome(input)) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is NOT a palindrome.");
        }

        sc.close();
    }
}
