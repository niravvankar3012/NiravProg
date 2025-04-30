package ArraysPractice;

public class ReverseArrayInPlace {
    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};  // Original array

        // Print original array
        System.out.print("Original array: ");
        for (int i = 0; i < original.length; i++) {
            System.out.print(original[i] + " ");
        }
        System.out.println();

        // In-place reversal of the array
        int start = 0;  // Start index
        int end = original.length - 1;  // End index

        // Swap elements from start to end, moving towards the middle
        while (start < end) {
            // Swap original[start] and original[end]
            int temp = original[start];
            original[start] = original[end];
            original[end] = temp;

            start++;  // Move start index forward
            end--;    // Move end index backward
        }

        // Print the reversed array
        System.out.print("Reversed array: ");
        for (int i = 0; i < original.length; i++) {
            System.out.print(original[i] + " ");
        }

        // Time Complexity: O(n)
        // - The loop runs for n/2 iterations (swapping pairs), where n is the number of elements in the array.
        // - For big-O notation, it's considered O(n) as we only pass through the array once.

        // Space Complexity: O(1)
        // - No extra space is required for another array; we perform the reversal in-place.
        // - Therefore, the space complexity is O(1), as we only use a few extra variables for swapping.
    }
}

