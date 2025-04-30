package DoublyLinkedList;

// Node class representing each element in the Doubly Linked List
class Node {
    int data;
    Node prev;
    Node next;

    public Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

// Doubly Linked List class
public class DoublyLinkedList {
    private Node head;
    private Node tail;

    public DoublyLinkedList() {
        head = null;
        tail = null;
    }

    // Add node at the end
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) { // Empty list
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Add node at the beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) { // Empty list
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    // Remove a node from the list
    public void remove(int data) {
        if (head == null) return; // Empty list

        Node current = head;

        // Traverse the list to find the node to be removed
        while (current != null) {
            if (current.data == data) {
                if (current == head) { // Removing head
                    head = head.next;
                    if (head != null) {
                        head.prev = null;
                    }
                } else if (current == tail) { // Removing tail
                    tail = tail.prev;
                    if (tail != null) {
                        tail.next = null;
                    }
                } else { // Removing a middle node
                    current.prev.next = current.next;
                    if (current.next != null) {
                        current.next.prev = current.prev;
                    }
                }
                return;
            }
            current = current.next;
        }
    }

    // Display the list from head to tail
    public void displayForward() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    // Display the list from tail to head
    public void displayBackward() {
        Node current = tail;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        // Adding elements
        dll.addLast(10);
        dll.addLast(20);
        dll.addLast(30);
        dll.addFirst(5);

        // Display the list
        System.out.println("Display forward:");
        dll.displayForward(); // Output: 5 10 20 30

        System.out.println("Display backward:");
        dll.displayBackward(); // Output: 30 20 10 5

        // Removing an element
        dll.remove(20);

        // Display after removal
        System.out.println("After removing 20:");
        dll.displayForward(); // Output: 5 10 30
    }

    public void display() {
    }
}
