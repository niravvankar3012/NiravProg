package Queue;

public class ArrayImplementation {
    public static class QueueArray {
        private int first = -1;
        private int rear = -1;
        private int size = 0;
        private int[] arr = new int[12];

        // Method to add an element to the queue
        public void add(int value) {
            if (size == arr.length) {
                System.out.println("Queue is Full");
                return;
            }
            if (isEmpty()) {
                first = 0; // Initialize first for the first element
                rear = 0; // Initialize rear for the first element
            } else {
                rear++; // Increment rear
            }
            arr[rear] = value; // Add the new value
            size++;
        }

        // Method to remove an element from the queue
        public int remove() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            int x = arr[first];
            first++;
            size--;
            // Reset indices if the queue is empty after removal
            if (isEmpty()) {
                first = -1;
                rear = -1;
            }
            return x;
        }

        // Method to peek at the front element
        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            return arr[first];
        }

        // Method to check if the queue is empty
        public boolean isEmpty() {
            return size == 0;
        }

        // Method to display the contents of the queue
        public void display() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
            } else {
                for (int i = first; i <= rear; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        QueueArray queue = new QueueArray();

        queue.add(10);
        queue.add(20);
        queue.add(30);

        System.out.println("Current Queue:");
        queue.display();

        System.out.println("Removed: " + queue.remove());
        System.out.println("Front Element: " + queue.peek());

        System.out.println("Current Queue after removal:");
        queue.display();

        queue.add(40);
        queue.add(50);
        System.out.println("Current Queue after adding more elements:");
        queue.display();

        while (!queue.isEmpty()) {
            queue.remove();
        }
        System.out.println("Current Queue after removing all elements:");
        queue.display();
    }
}
