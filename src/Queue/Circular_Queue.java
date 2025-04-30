package Queue;

public class Circular_Queue {
    static int[] queue = new int[3];
    static int front=-1, rear = -1;
    public static void main(String[] args) {
        enqueue(10);
        dequeue();
        print();
    }

    private static void dequeue() {
        if (front == -1){
            System.out.println("queue is empty");
        }else if (front == rear){
            front=rear=-1;
        }else {
            front = (front+1) % queue.length;
        }
    }

    private static void print() {
        if (front == -1){
            System.out.println("queue is empty");
        }else {
            int i=front;
            while (i != rear){
                System.out.print(queue[i] + " ");
                i = (i+1) % queue.length;
            }
            System.out.print(queue[i] + " ");
        }
    }

    private static void enqueue(int value) {
        if (front == -1) {
            front = rear = 0;
            queue[rear] = value;
        } else if ((rear + 1) % queue.length == front) {
            System.out.println("queue is full");
        } else {
            rear = (rear + 1) % queue.length;
            queue[rear] = value;
        }
    }
}
