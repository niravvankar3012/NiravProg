package ArraysPractice;

import java.util.Scanner;

public class NthElement {
    public static void main(String[] args) {
        int[] numbers = {5, 10, 15, 20, 25};  // Sample array

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the index (0 to " + (numbers.length - 1) + "): ");
        int n = sc.nextInt();

        // Check if index is within bounds
        if (n >= 0 && n < numbers.length) {
            System.out.println("Element at index " + n + ": " + numbers[n]);
        } else {
            System.out.println("Invalid index!");
        }

        // Time Complexity: O(1)
        // - Accessing an element by index in an array takes constant time.

        // Space Complexity: O(1)
        // - Only a few extra variables are used, regardless of array size.
    }
}

