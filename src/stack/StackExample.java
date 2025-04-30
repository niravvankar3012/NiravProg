package stack;

import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        // Creating a Stack of integers
        Stack<Integer> stack = new Stack<>();

        // Push elements onto the stack
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack after push: " + stack); // Output: [10, 20, 30]

        // Peek (top element)
        System.out.println("Top element: " + stack.peek()); // Output: 30

        // Pop (remove top element)
        System.out.println("Popped element: " + stack.pop()); // Output: 30
        System.out.println("Stack after pop: " + stack); // Output: [10, 20]

        // Check if stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty()); // Output: false

        // Stack size
        System.out.println("Stack size: " + stack.size()); // Output: 2

        // Print remaining elements
        System.out.println("Final Stack: " + stack); // Output: [10, 20]
    }
}

