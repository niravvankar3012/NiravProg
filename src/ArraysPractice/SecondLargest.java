package ArraysPractice;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 34, 1};

        // Initialize first and second largest
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        // Time Complexity: O(n)
        // Space Complexity: O(1)
        for (int num : arr) {
            if (num > first) {
                // update both first and second
                second = first;
                first = num;
            } else if (num > second && num != first) {
                // update second only if num is different from first
                second = num;
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("There is no second largest element.");
        } else {
            System.out.println("Second largest element is: " + second);
        }
    }
}

