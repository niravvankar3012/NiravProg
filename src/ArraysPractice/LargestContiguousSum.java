package ArraysPractice;

public class LargestContiguousSum {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};  // Example array
        // Time Complexity: O(n)
        // Space Complexity: O(1)

        int maxSum = largestSubarraySum(arr);
        System.out.println("The largest contiguous subarray sum is: " + maxSum);
    }

    // Function to find the largest contiguous subarray sum
    public static int largestSubarraySum(int[] arr) {
        int maxSum = arr[0];  // Initialize maxSum with the first element
        int currentSum = arr[0];  // Initialize currentSum with the first element

        for (int i = 1; i < arr.length; i++) {
            // Update currentSum to either the current element or the sum of current element and previous currentSum
            currentSum = Math.max(arr[i], currentSum + arr[i]);

            // Update maxSum if currentSum is greater than maxSum
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}

