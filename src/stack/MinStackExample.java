package stack;

import java.util.Stack;

class MinStack {
    private Stack<Integer> mainStack;
    private Stack<Integer> minStack;

    // Constructor
    public MinStack() {
        mainStack = new Stack<>();
        minStack = new Stack<>();
    }

    // Push operation
    public void push(int x) {
        mainStack.push(x);

        // Push to minStack if it's empty or x is the new minimum
        if (minStack.isEmpty() || x <= minStack.peek()) {
            minStack.push(x);
        }
    }

    // Pop operation
    public void pop() {
        if (mainStack.isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }
        int popped = mainStack.pop();
        if (popped == minStack.peek()) {
            minStack.pop();
        }
    }

    // Get the top element
    public int top() {
        if (mainStack.isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }
        return mainStack.peek();
    }

    // Get the minimum element in O(1) time
    public int getMin() {
        if (minStack.isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }
        return minStack.peek();
    }

    // Print Stack
    public void printStack() {
        System.out.println("Stack: " + mainStack);
    }
}

public class MinStackExample {
    public static void main(String[] args) {
        MinStack stack = new MinStack();

        stack.push(5);
        stack.push(2);
        stack.push(8);
        stack.push(1);
        stack.push(3);

        stack.printStack(); // Output: Stack: [5, 2, 8, 1, 3]
        System.out.println("Minimum element: " + stack.getMin()); // Output: 1

        stack.pop();
        System.out.println("Minimum element after pop: " + stack.getMin()); // Output: 1

        stack.pop();
        System.out.println("Minimum element after pop: " + stack.getMin()); // Output: 2
    }
}
     
