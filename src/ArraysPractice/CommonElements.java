package ArraysPractice;

import java.util.ArrayList;
import java.util.HashSet;

public class CommonElements {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};  // First array
        int[] arr2 = {3, 4, 5, 6, 7};  // Second array

        // Call method to find common elements
        int[] commonElements = findCommonElements(arr1, arr2);

        // Print the common elements
        System.out.print("Common elements between arr1 and arr2: ");
        for (int num : commonElements) {
            System.out.print(num + " ");
        }

        // Time Complexity: O(n + m)
        // - We loop through the first array (arr1) to insert its elements into a HashSet, which takes O(n) time.
        // - Then, we loop through the second array (arr2) to check if any element is in the HashSet, which takes O(m) time.
        // - Therefore, the total time complexity is O(n + m), where n and m are the sizes of arr1 and arr2.

        // Space Complexity: O(n)
        // - We use a HashSet to store the elements of arr1, which takes O(n) space in the worst case.
        // - The result array will store the common elements, and in the worst case, it can store all elements of arr1.
        // - Therefore, the space complexity is O(n), where n is the size of arr1.
    }

    // Method to find common elements between two arrays
    public static int[] findCommonElements(int[] arr1, int[] arr2) {
        HashSet<Integer> set1 = new HashSet<>();  // Set to store elements of arr1
        ArrayList<Integer> commonList = new ArrayList<>();  // List to store common elements

        // Add elements of arr1 to the HashSet
        for (int num : arr1) {
            set1.add(num);
        }

        // Check for common elements in arr2
        for (int num : arr2) {
            if (set1.contains(num)) {  // If num is in arr1
                commonList.add(num);  // Add to the list of common elements
            }
        }

        // Convert the commonList to an array
        int[] commonArray = new int[commonList.size()];
        for (int i = 0; i < commonList.size(); i++) {
            commonArray[i] = commonList.get(i);
        }

        return commonArray;  // Return the array of common elements
    }
}

