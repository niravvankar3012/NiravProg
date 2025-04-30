package stack;

import java.util.Stack;

class MinStackOptimized {
    private Stack<Long> stack;
    private long minElement;

    // Constructor
    public MinStackOptimized() {
        stack = new Stack<>();
    }

    // Push operation
    public void push(int x) {
        if (stack.isEmpty()) {
            minElement = x;
            stack.push((long) x);
        } else {
            if (x < minElement) {
                stack.push(2L * x - minElement); // Store encoded value
                minElement = x; // Update minElement
            } else {
                stack.push((long) x);
            }
        }
    }

    // Pop operation
    public void pop() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }

        long popped = stack.pop();

        if (popped < minElement) {
            minElement = 2 * minElement - popped; // Restore previous minElement
        }
    }

    // Get the top element
    public int top() {
        if (stack.isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }

        long topValue = stack.peek();
        return (topValue < minElement) ? (int) minElement : (int) topValue;
    }

    // Get the minimum element in O(1) time
    public int getMin() {
        if (stack.isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }
        return (int) minElement;
    }

    // Print Stack
    public void printStack() {
        System.out.println("Stack: " + stack);
    }
}

public class MinStackOptimizedExample {
    public static void main(String[] args) {
        MinStackOptimized stack = new MinStackOptimized();

        stack.push(5);
        stack.push(2);
        stack.push(8);
        stack.push(1);
        stack.push(3);

        System.out.println("Minimum element: " + stack.getMin()); // Output: 1

        stack.pop();
        System.out.println("Minimum element after pop: " + stack.getMin()); // Output: 1

        stack.pop();
        System.out.println("Minimum element after pop: " + stack.getMin()); // Output: 2
    }
}
