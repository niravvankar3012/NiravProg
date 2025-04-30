package ArraysPractice;

public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 3};  // Example array where 5 is missing
        int n = 6;  // Array should contain numbers from 1 to 6

        // Time Complexity: O(n)
        // Space Complexity: O(1)

        // Calculate the sum of first n natural numbers
        int expectedSum = n * (n + 1) / 2;

        // Calculate the sum of elements in the array
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }

        // Missing number is the difference between expected sum and actual sum
        int missingNumber = expectedSum - actualSum;

        System.out.println("The missing number is: " + missingNumber);
    }
}

