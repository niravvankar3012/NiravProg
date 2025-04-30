package ArraysPractice;

public class DuplicateArrayElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};  // Original array
        int[] arr2 = new int[arr.length * 2];  // New array with double the size of arr

        // Loop to copy each element of arr twice into arr2
        int index = 0;  // Index to track position in arr2
        for (int i = 0; i < arr.length; i++) {
            arr2[index++] = arr[i];  // Copy element from arr to arr2
            arr2[index++] = arr[i];  // Copy the same element again into arr2
        }

        // Print the new array arr2
        System.out.print("New array (arr2 with double size): ");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }

        // Time Complexity: O(n)
        // - We go through the original array arr once, copying each element twice into arr2.
        // - The loop runs n times where n is the number of elements in the original array arr.
        // - The process of copying each element twice takes constant time.

        // Space Complexity: O(n)
        // - We create a new array arr2 of double the size of arr. Therefore, the space complexity is O(n),
        //   where n is the size of the original array arr, since arr2 will store 2n elements.
    }
}
