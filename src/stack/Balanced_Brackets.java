package stack;
import java.util.Scanner;
import java.util.Stack;

public class Balanced_Brackets {
    public static boolean isBalanced(String str) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') { // Handle only brackets
                if (stack.isEmpty()) {
                    return false; // More closing brackets than opening ones
                }
                stack.pop(); // Match found, remove '('
            }
        }

        return stack.isEmpty(); // True if all '(' are matched
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(isBalanced(str));
        sc.close();
    }
}
