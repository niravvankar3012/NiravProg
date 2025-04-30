package ArraysPractice;

import java.util.Scanner;

public class ElementSearch {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};  // Array of integers
        int target;

        // Taking input from user
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the element to search: ");
        target = sc.nextInt();

        boolean found = false;

        // Linear search: check each element
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                found = true;
                break; // Exit early if element is found
            }
        }

        if (found) {
            System.out.println(target + " is present in the array.");
        } else {
            System.out.println(target + " is NOT present in the array.");
        }

        // Time Complexity: O(n)
        // - Worst case: we may need to check all elements of the array.

        // Space Complexity: O(1)
        // - Only a few extra variables used regardless of array size.
    }
}

