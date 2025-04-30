package ArraysPractice;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 4, 2};
        int target = 4;
        boolean found = false;

        // Time Complexity: O(n) - in worst case, you may check every element
        // Space Complexity: O(1) - only a few variables are used
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                found = true;
                System.out.println("Element found at index: " + i);
                break;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }
}
