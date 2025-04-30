package CircularSinglyLinkedList;

// Node class representing each element in the Circular Singly Linked List
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Circular Singly Linked List class
public class CircularSinglyLinkedList {
    private Node last;

    public CircularSinglyLinkedList() {
        last = null;
    }

    // Add node at the end
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (last == null) {  // If the list is empty
            last = newNode;
            last.next = last; // Pointing to itself
        } else {
            newNode.next = last.next; // New node points to first node
            last.next = newNode;      // Last node points to new node
            last = newNode;           // New node becomes the last node
        }
    }

    // Add node at the beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (last == null) {  // If the list is empty
            last = newNode;
            last.next = last; // Pointing to itself
        } else {
            newNode.next = last.next; // New node points to first node
            last.next = newNode;      // Last node points to new first node
        }
    }

    // Remove a node from the list
    public void remove(int data) {
        if (last == null) return; // Empty list

        Node current = last.next;
        Node previous = last;

        // Check if the node to be removed is the only node in the list
        if (current == last && current.data == data) {
            last = null;
            return;
        }

        // Traverse the list to find the node to remove
        do {
            if (current.data == data) {
                if (current == last) {  // Removing the last node
                    previous.next = last.next;
                    last = previous;
                } else if (current == last.next) {  // Removing the first node
                    last.next = current.next;
                } else {  // Removing a middle node
                    previous.next = current.next;
                }
                return;
            }
            previous = current;
            current = current.next;
        } while (current != last.next);
    }

    // Display the list
    public void display() {
        if (last == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = last.next; // Start from the first node
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != last.next);
        System.out.println();
    }

    public static void main(String[] args) {
        CircularSinglyLinkedList csll = new CircularSinglyLinkedList();

        // Adding elements
        csll.addLast(10);
        csll.addLast(20);
        csll.addLast(30);
        csll.addFirst(5);

        // Display the list
        System.out.println("Display Circular Singly Linked List:");
        csll.display(); // Output: 5 10 20 30

        // Removing an element
        csll.remove(20);

        // Display after removal
        System.out.println("After removing 20:");
        csll.display(); // Output: 5 10 30
    }
}

