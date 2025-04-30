package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class Simple_Queue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        System.out.println(queue.isEmpty());
        queue.add(1);
        queue.add(2);
        System.out.println(queue.isEmpty());
        queue.add(3);
        queue.add(4);
        queue.add(5);
        System.out.println(queue);
        queue.remove();
        System.out.println(queue);
        queue.poll();
        System.out.println(queue);
        queue.size();
        System.out.print(queue.size());

    }
}
