package ArraysPractice;

public class LargestElement {
    public static void main(String[] args) {
        int[] numbers = {10, 15, 30, 25, 50, 5, 100};  // Sample array

        // Assume the first element is the largest
        int max = numbers[0];

        // Loop through the array to find the maximum element
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];  // Update max if current element is larger
            }
        }

        System.out.println("The largest element in the array is: " + max);

        // Time Complexity: O(n)
        // - We iterate through the array once, comparing each element to the current maximum.
        // - The loop runs n times, where n is the number of elements in the array.

        // Space Complexity: O(1)
        // - Only a few extra variables are used (max and loop counter 'i').
        // - No additional space is used that grows with the input size.
    }
}

