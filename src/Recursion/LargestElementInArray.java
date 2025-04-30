package Recursion;

public class LargestElementInArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 50, 5, 100, 25};
        int largest = findLargest(arr, 0, arr[0]);
        System.out.println(largest);
    }

    public static int findLargest(int[] arr, int index, int maxSoFar) {
        if (index == arr.length) {
            return maxSoFar;
        }
        maxSoFar = Math.max(maxSoFar, arr[index]);
        return findLargest(arr, index + 1, maxSoFar);
    }
}
