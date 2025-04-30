package stack;

import java.util.Stack;
import java.util.Scanner;

public class ReverseWordsStack {
    public static void reverseWords(String sentence) {
        String[] words = sentence.split(" "); // Split the sentence into words

        for (String word : words) {
            Stack<Character> stack = new Stack<>();

            // Push characters of the word onto the stack
            for (char ch : word.toCharArray()) {
                stack.push(ch);
            }

            // Pop characters to print the reversed word
            while (!stack.isEmpty()) {
                System.out.print(stack.pop());
            }

            System.out.print(" "); // Maintain space between words
        }
        System.out.println(); // Move to the next line after printing
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        reverseWords(input); // Reverse individual words and print
        sc.close();
    }
}
