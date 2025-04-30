package ArraysPractice;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayOperations {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose Operation:");
            System.out.println("1. Insert");
            System.out.println("2. Update");
            System.out.println("3. Search");
            System.out.println("4. Print");
            System.out.println("5. Delete");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: // Insert
                    System.out.print("Enter number to insert: ");
                    int insertVal = sc.nextInt();
                    arr.add(insertVal); // Insert at end
                    // Time Complexity: O(1) average
                    // Space Complexity: O(1)
                    break;

                case 2: // Update
                    System.out.print("Enter index to update: ");
                    int indexToUpdate = sc.nextInt();
                    if (indexToUpdate >= 0 && indexToUpdate < arr.size()) {
                        System.out.print("Enter new value: ");
                        int newVal = sc.nextInt();
                        arr.set(indexToUpdate, newVal);
                        // Time: O(1), Space: O(1)
                    } else {
                        System.out.println("Invalid index.");
                    }
                    break;

                case 3: // Search
                    System.out.print("Enter number to search: ");
                    int searchVal = sc.nextInt();
                    boolean found = false;
                    // Time Complexity: O(n), Space: O(1)
                    for (int i = 0; i < arr.size(); i++) {
                        if (arr.get(i) == searchVal) {
                            System.out.println("Found at index: " + i);
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Not found.");
                    break;

                case 4: // Print
                    System.out.println("Array: " + arr);
                    // Time: O(n), Space: O(1)
                    break;

                case 5: // Delete
                    System.out.print("Enter index to delete: ");
                    int indexToDelete = sc.nextInt();
                    if (indexToDelete >= 0 && indexToDelete < arr.size()) {
                        arr.remove(indexToDelete);
                        // Time Complexity: O(n) because elements shift left
                        // Space Complexity: O(1)
                        System.out.println("Deleted successfully.");
                    } else {
                        System.out.println("Invalid index.");
                    }
                    break;

                case 6: // Exit
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}

