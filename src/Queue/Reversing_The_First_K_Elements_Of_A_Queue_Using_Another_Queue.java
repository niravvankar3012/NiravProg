package Queue;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Reversing_The_First_K_Elements_Of_A_Queue_Using_Another_Queue {
    public static void main(String[] args) {
        Deque<Integer> deque= new LinkedList<>();
        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);
        deque.addLast(40);
        deque.addLast(50);

        int k =3;
        Queue<Integer>temp = new LinkedList<>();

        while (k>0){
            temp.add(deque.removeFirst());
            k--;
        }

        while (!temp.isEmpty()){
            deque.addFirst(temp.poll());
        }
        System.out.println(deque);
        System.out.println(temp);
    }
}
