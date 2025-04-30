package ArraysPractice;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5, 8}; // Sorted array is required for binary search
        int target = 4;

        // Time Complexity: O(log n) - the array is divided in half each time
        // Space Complexity: O(1) - no extra space is used (iterative version)
        int left = 0;
        int right = arr.length - 1;

        boolean found = false;

        while (left <= right) {
            int mid = left + (right - left) / 2;  // Prevent overflow

            if (arr[mid] == target) {
                System.out.println("Element found at index: " + mid);
                found = true;
                break;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }
}

