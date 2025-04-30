package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Reverse_A_queue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        queue.add(4);
        queue.add(5);
        System.out.println(queue);
        Stack<Integer> stack = new Stack<>();

        while (queue.size()>0){
            stack.push(queue.remove());
        }
        while (stack.size()>0){
            queue.add(stack.pop());
        }
        System.out.print(queue);
    }
}
