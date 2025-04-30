package ArraysPractice;

public class SmallerThanCurrent {
    public static void main(String[] args) {
        int[] original = {8, 1, 2, 2, 3};  // Original array
        int[] countArray = new int[original.length];  // Array to store the count of smaller elements

        // Loop through each element of the array to count how many are smaller
        for (int i = 0; i < original.length; i++) {
            int count = 0;  // Variable to store the count of smaller elements for the current element

            // Compare the current element with all other elements
            for (int j = 0; j < original.length; j++) {
                if (original[i] > original[j]) {  // If original[i] is greater than original[j]
                    count++;  // Increment count
                }
            }

            // Store the count in the countArray
            countArray[i] = count;
        }

        // Print the countArray
        System.out.print("Count array (how many numbers smaller than current): ");
        for (int i = 0; i < countArray.length; i++) {
            System.out.print(countArray[i] + " ");
        }

        // Time Complexity: O(n^2)
        // - We have two nested loops. The outer loop runs n times, and for each iteration of the outer loop,
        //   the inner loop runs n times to compare the current element with all other elements.
        // - Therefore, the time complexity is O(n^2), where n is the number of elements in the array.

        // Space Complexity: O(n)
        // - We create a new array `countArray` of the same size as the original array.
        // - Therefore, the space complexity is O(n), where n is the size of the original array.
    }
}

