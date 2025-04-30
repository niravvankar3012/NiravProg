package ArraysPractice;

public class MoveOddEven {
    public static void main(String[] args) {
        int[] arr = {12, 34, 45, 9, 8, 90, 3};

        // Time Complexity: O(n)
        // Space Complexity: O(1)

        int left = 0;  // Pointer for odd numbers
        int right = arr.length - 1;  // Pointer for even numbers

        // Two-pointer approach
        while (left <= right) {
            // If left is odd and right is even, no need to swap
            if (arr[left] % 2 != 0 && arr[right] % 2 == 0) {
                left++;
                right--;
            }
            // If left is even and right is odd, swap them
            else if (arr[left] % 2 == 0 && arr[right] % 2 != 0) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
            // If both are even, move right pointer to the left
            else if (arr[left] % 2 == 0) {
                right--;
            }
            // If both are odd, move left pointer to the right
            else {
                left++;
            }
        }

        // Print the modified array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
