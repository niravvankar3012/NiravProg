package ArraysPractice;

public class CopyArray {
    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};  // Original array
        int[] copy = new int[original.length];  // New array to copy elements

        // Loop to copy elements from original array to new array
        // Copy each element
        System.arraycopy(original, 0, copy, 0, original.length);

        // Print the copied array
        System.out.print("Copied array: ");
        for (int i = 0; i < copy.length; i++) {
            System.out.print(copy[i] + " ");
        }

        // Time Complexity: O(n)
        // - We loop through the original array once to copy all the elements.
        // - The loop runs n times, where n is the number of elements in the original array.

        // Space Complexity: O(n)
        // - We need extra space to store the copied array, which has the same size as the original.
        // - Therefore, the space complexity is O(n), where n is the size of the original array.
    }
}
