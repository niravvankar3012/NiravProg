package ArrayListPractice;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        // Create an ArrayList to store Integer values
        ArrayList<Integer> list = new ArrayList<>();

        // Add elements to the ArrayList
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Display the ArrayList
        System.out.println("ArrayList: " + list);  // Output: [10, 20, 30, 40]

        // Access an element at a specific index
        System.out.println("Element at index 2: " + list.get(2));  // Output: 30

        // Replace element at index 1
        list.set(1, 25);
        System.out.println("Updated ArrayList: " + list);  // Output: [10, 25, 30, 40]

        // Remove element at index 0
        list.remove(0);
        System.out.println("After removal: " + list);  // Output: [25, 30, 40]

        // Check if an element exists in the ArrayList
        System.out.println("Contains 30? " + list.contains(30));  // Output: true

        // Get the size of the ArrayList
        System.out.println("Size of ArrayList: " + list.size());  // Output: 3

        // Clear all elements from the ArrayList
        list.clear();
        System.out.println("After clearing: " + list);  // Output: []
    }
}

