package ArraysPractice;

public class ReverseArray2 {
    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};  // Original array
        int[] reversed = new int[original.length];  // New array to store elements in reverse order

        // Loop to reverse the array
        for (int i = 0; i < original.length; i++) {
            reversed[i] = original[original.length - 1 - i];  // Copy elements in reverse order
        }

        // Print the reversed array
        System.out.print("Reversed array: ");
        for (int i = 0; i < reversed.length; i++) {
            System.out.print(reversed[i] + " ");
        }

        // Time Complexity: O(n)
        // - We loop through the original array once to reverse it.
        // - The loop runs n times, where n is the number of elements in the array.

        // Space Complexity: O(n)
        // - We create a new array `reversed` of the same size as the original array.
        // - Therefore, the space complexity is O(n), where n is the size of the original array.
    }
}

