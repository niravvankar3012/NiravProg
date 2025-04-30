package ArraysPractice;

import java.util.HashMap;

public class CheckUnique {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 1};  // Array with numbers
        int numToCheck = 5;  // Number to check if it's unique

        // Call method to check if numToCheck is unique
        boolean isUnique = checkUnique(arr, numToCheck);

        // Print the result
        if (isUnique) {
            System.out.println(numToCheck + " is unique in the array.");
        } else {
            System.out.println(numToCheck + " is not unique in the array.");
        }

        // Time Complexity: O(n)
        // - We loop through the array once to count the occurrences of each number.
        // - For each element, the insertion and retrieval from the HashMap occur in constant time, O(1).
        // - Therefore, the time complexity is O(n), where n is the number of elements in the array.

        // Space Complexity: O(n)
        // - We use a HashMap to store the frequency of each element in the array.
        // - In the worst case, the HashMap will contain n entries (if all elements are unique).
        // - Therefore, the space complexity is O(n), where n is the number of elements in the array.
    }

    // Method to check if a given number is unique (appears only once)
    public static boolean checkUnique(int[] arr, int numToCheck) {
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();  // Map to store frequency of each element

        // Loop through the array to count occurrences of each number
        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);  // Increment the frequency count
        }

        // Check if the frequency of numToCheck is exactly 1
        return frequencyMap.getOrDefault(numToCheck, 0) == 1;
    }
}

