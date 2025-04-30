package ArraysPractice;

public class AverageOfArray {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};  // Array of integers
        int sum = 0;  // Variable to store the sum

        // Loop through the array to calculate sum
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Calculate average
        double average = (double) sum / numbers.length;

        System.out.println("Average of array elements: " + average);

        // Time Complexity: O(n)
        // - The loop runs n times to calculate the sum.

        // Space Complexity: O(1)
        // - Only constant space is used (variables sum, i, and average).
    }
}
