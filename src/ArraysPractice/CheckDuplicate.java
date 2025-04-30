package ArraysPractice;

import java.util.HashSet;

public class CheckDuplicate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 1};  // Array with numbers
        int numToCheck = 1;  // Number to check for duplication

        // Call method to check if numToCheck is a duplicate
        boolean isDuplicate = checkDuplicate(arr, numToCheck);

        // Print the result
        if (isDuplicate) {
            System.out.println(numToCheck + " is a duplicate in the array.");
        } else {
            System.out.println(numToCheck + " is not a duplicate in the array.");
        }

        // Time Complexity: O(n)
        // - We loop through the array once, and for each element, we check if it exists in the set.
        // - The set lookup operation is O(1), so the overall time complexity is O(n), where n is the number of elements in the array.

        // Space Complexity: O(n)
        // - We use a HashSet to store the elements we've seen so far, which requires space proportional to the number of elements in the array.
        // - Therefore, the space complexity is O(n), where n is the number of elements in the array.
    }

    // Method to check if a given number is a duplicate
    public static boolean checkDuplicate(int[] arr, int numToCheck) {
        HashSet<Integer> seen = new HashSet<>();  // Set to store unique elements

        // Loop through the array and check for duplicates
        for (int num : arr) {
            if (seen.contains(numToCheck)) {
                return true;  // If numToCheck is found in the set, it's a duplicate
            }
            seen.add(num);  // Add current number to the set
        }

        return false;  // If numToCheck is not found in the set, it's not a duplicate
    }
}

