package ArraysPractice;

public class MergeSortedArrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7};  // First sorted array
        int[] arr2 = {2, 4, 6, 8};  // Second sorted array

        // Time Complexity: O(n + m)
        // Space Complexity: O(n + m) for storing merged array

        int[] mergedArray = mergeArrays(arr1, arr2);

        // Print the merged sorted array
        for (int num : mergedArray) {
            System.out.print(num + " ");
        }
    }

    // Function to merge two sorted arrays
    public static int[] mergeArrays(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;

        // Create a result array to hold merged values
        int[] mergedArray = new int[n + m];
        int i = 0, j = 0, k = 0;

        // Merge arrays while elements are remaining in both
        while (i < n && j < m) {
            if (arr1[i] <= arr2[j]) {
                mergedArray[k++] = arr1[i++];
            } else {
                mergedArray[k++] = arr2[j++];
            }
        }

        // If there are remaining elements in arr1
        while (i < n) {
            mergedArray[k++] = arr1[i++];
        }

        // If there are remaining elements in arr2
        while (j < m) {
            mergedArray[k++] = arr2[j++];
        }

        return mergedArray;
    }
}
