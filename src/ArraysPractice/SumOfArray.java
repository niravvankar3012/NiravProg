package ArraysPractice;

public class SumOfArray {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};  // Array of integers
        int sum = 0;  // Variable to store the sum

        // Loop through the array
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];  // Add each element to sum
        }

        System.out.println("Sum of array elements: " + sum);

        // Time Complexity: O(n)
        // - The loop runs n times, where n is the size of the array.

        // Space Complexity: O(1)
        // - Only a fixed amount of extra memory is used (for 'sum' and 'i').
    }
}



