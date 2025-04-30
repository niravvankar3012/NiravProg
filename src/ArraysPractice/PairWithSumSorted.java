package ArraysPractice;

public class PairWithSumSorted {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 7, 10, 12};
        int target = 10;

        // Time Complexity: O(n) using two-pointer technique
        // Space Complexity: O(1)

        int left = 0;
        int right = arr.length - 1;
        boolean found = false;

        // Two-pointer approach
        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                System.out.println("Pair found: (" + arr[left] + ", " + arr[right] + ")");
                found = true;
                break;
            } else if (sum < target) {
                left++;  // Move left pointer to the right to increase the sum
            } else {
                right--;  // Move right pointer to the left to decrease the sum
            }
        }

        if (!found) {
            System.out.println("No pair with given sum found.");
        }
    }
}
