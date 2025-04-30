package ArraysPractice;

public class LeftRotateArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int d = 2;  // Number of positions to rotate the array

        // Time Complexity: O(n)
        // Space Complexity: O(1)

        leftRotate(arr, d);

        // Print the rotated array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    // Function to left rotate array by d positions
    public static void leftRotate(int[] arr, int d) {
        int n = arr.length;

        // Handle cases where d is greater than array length
        d = d % n;  // To handle cases where d > n

        // Step 1: Reverse the first part (arr[0] to arr[d-1])
        reverse(arr, 0, d - 1);

        // Step 2: Reverse the second part (arr[d] to arr[n-1])
        reverse(arr, d, n - 1);

        // Step 3: Reverse the entire array (arr[0] to arr[n-1])
        reverse(arr, 0, n - 1);
    }

    // Helper function to reverse the array between indices start and end
    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            // Swap the elements
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }
}
