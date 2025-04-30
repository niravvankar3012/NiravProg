package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class Implement_Stack_Using_2_Queues {

    static Queue<Integer>queue1=new LinkedList<>();
    static Queue<Integer>queue2=new LinkedList<>();
    public static void main(String[] args) {
        insert(10);
        insert(20);
        insert(30);
        delete();
        insert(40);
        insert(50);
        delete();
        System.out.println(queue1);
    }
    private static void insert(int value){
        queue1.add(value);
    }

    private static void delete(){
        while (queue1.size()>1){
            queue2.add(queue1.poll());
        }
        queue1.poll();
        queue1=queue2;
        queue2=new LinkedList<>();
    }
}
