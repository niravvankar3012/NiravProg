package ArraysPractice;

public class CopyOddEven {
    public static void main(String[] args) {
        int[] original = {10, 15, 20, 25, 30, 35, 40};  // Original array
        int[] result = new int[original.length];  // New array to store the result

        int oddIndex = 0;  // Index for odd elements
        int evenIndex = original.length / 2;  // Index for even elements (start after odd elements)

        // Loop through the original array to separate odd and even elements
        for (int i = 0; i < original.length; i++) {
            if (original[i] % 2 != 0) {
                result[oddIndex++] = original[i];  // Copy odd element first
            } else {
                result[evenIndex++] = original[i];  // Copy even element later
            }
        }

        // Print the new array with odd elements first, then even elements
        System.out.print("Resultant array (Odd first, Even later): ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }

        // Time Complexity: O(n)
        // - We loop through the original array once to separate odd and even elements.
        // - The loop runs n times, where n is the number of elements in the original array.

        // Space Complexity: O(n)
        // - We create a new array `result` of the same size as the original array.
        // - Therefore, the space complexity is O(n), where n is the size of the original array.
    }
}

