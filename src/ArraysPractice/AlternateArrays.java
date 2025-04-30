package ArraysPractice;

public class AlternateArrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7, 9};  // First array
        int[] arr2 = {2, 4, 6, 8, 10};  // Second array

        // Ensure both arrays are of the same size
        if (arr1.length != arr2.length) {
            System.out.println("Arrays are not of the same size!");
            return;
        }

        int[] arr3 = new int[arr1.length * 2];  // New array to store alternating elements

        // Loop to alternate elements between arr1 and arr2
        int index = 0;  // Index to track position in arr3
        for (int i = 0; i < arr1.length; i++) {
            arr3[index++] = arr1[i];  // Add element from arr1 to arr3
            arr3[index++] = arr2[i];  // Add element from arr2 to arr3
        }

        // Print the new array arr3
        System.out.print("New array (arr3 with alternating elements): ");
        for (int i = 0; i < arr3.length; i++) {
            System.out.print(arr3[i] + " ");
        }

        // Time Complexity: O(n)
        // - We loop through arr1 (or arr2) once, and for each element, we add two elements to arr3.
        // - The loop runs n times, where n is the number of elements in arr1 (or arr2).

        // Space Complexity: O(n)
        // - We create a new array arr3 of size 2n, where n is the size of arr1 (or arr2).
        // - Therefore, the space complexity is O(n), where n is the size of the original arrays.
    }
}
