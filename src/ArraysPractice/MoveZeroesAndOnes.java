package ArraysPractice;

public class MoveZeroesAndOnes {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 0, 1, 1, 0, 1};

        // Time Complexity: O(n)
        // Space Complexity: O(1)

        int left = 0;  // Pointer for 1s
        int right = arr.length - 1;  // Pointer for 0s

        // Two-pointer approach
        while (left <= right) {
            if (arr[left] == 1) {
                // Move left pointer to the right
                left++;
            } else if (arr[right] == 0) {
                // Move right pointer to the left
                right--;
            } else {
                // Swap 0 at left and 1 at right
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                // Move both pointers
                left++;
                right--;
            }
        }

        // Print the modified array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

