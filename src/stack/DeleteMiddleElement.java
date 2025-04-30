package stack;

import java.util.Stack;

public class DeleteMiddleElement {
    public static void deleteMiddle(Stack<Integer> stack, int currentIndex, int middle) {
        // Base case: If current index reaches the middle, remove element
        if (currentIndex == middle) {
            stack.pop();
            return;
        }

        // Store the top element and pop it
        int temp = stack.pop();

        // Recursive call for next element
        deleteMiddle(stack, currentIndex + 1, middle);

        // Push back the stored element after deletion
        stack.push(temp);
    }

    public static void removeMiddleElement(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }

        int middle = stack.size() / 2; // Middle index (0-based)
        deleteMiddle(stack, 0, middle);
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        System.out.println("Original Stack: " + stack); // Output: [1, 2, 3, 4, 5]

        removeMiddleElement(stack);

        System.out.println("Stack after deleting middle element: " + stack); // Output: [1, 2, 4, 5]
    }
}
