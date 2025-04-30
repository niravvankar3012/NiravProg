package stack;

import java.util.Stack;
import java.util.Scanner;

public class ReverseStringStack {
    public static String reverseString(String str) {
        Stack<Character> stack = new Stack<>();

        // Push all characters onto the stack
        for (char ch : str.toCharArray()) {
            stack.push(ch);
        }

        // Pop characters and build the reversed string
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return reversed.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String reversed = reverseString(input);
        System.out.println("Reversed string: " + reversed);

        sc.close();
    }
}

