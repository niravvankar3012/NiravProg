package SinglyLinkedList;

// Singly Linked List implementation in Java
class SinglyLinkedList {
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    // Insert at the beginning
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Insert at the end
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Insert at a specific position (0-based index)
    public void insertAtPosition(int data, int position) {
        if (position < 0) {
            System.out.println("Invalid position!");
            return;
        }
        if (position == 0) {
            insertAtBeginning(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        for (int i = 0; temp != null && i < position - 1; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Position out of range!");
            return;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Delete by value
    public void deleteByValue(int key) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.data == key) {
            head = head.next;
            return;
        }
        Node temp = head, prev = null;
        while (temp != null && temp.data != key) {
            prev = temp;
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Value not found!");
            return;
        }
        prev.next = temp.next;
    }

    // Update a node's value
    public void updateValue(int oldValue, int newValue) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == oldValue) {
                temp.data = newValue;
                return;
            }
            temp = temp.next;
        }
        System.out.println("Value not found!");
    }

    // Find a node
    public boolean find(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // Print the linked list
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Main method for testing
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.printList(); // 10 -> 20 -> 30 -> null

        list.insertAtBeginning(5);
        list.printList(); // 5 -> 10 -> 20 -> 30 -> null

        list.insertAtPosition(15, 2);
        list.printList(); // 5 -> 10 -> 15 -> 20 -> 30 -> null

        list.deleteByValue(10);
        list.printList(); // 5 -> 15 -> 20 -> 30 -> null

        list.updateValue(20, 25);
        list.printList(); // 5 -> 15 -> 25 -> 30 -> null

        System.out.println("Find 15: " + list.find(15)); // true
        System.out.println("Find 100: " + list.find(100)); // false
    }
}


