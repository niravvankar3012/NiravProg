package ArraysPractice;

public class ThirdLargest {
    public static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 34, 1};

        // Initialize first, second and third largest
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;

        // Time Complexity: O(n) — one full pass through the array
        // Space Complexity: O(1) — only three variables used

        for (int num : arr) {
            if (num > first) {
                // update all three
                third = second;
                second = first;
                first = num;
            } else if (num > second && num != first) {
                // update second and third
                third = second;
                second = num;
            } else if (num > third && num != second && num != first) {
                // update third only if distinct from first and second
                third = num;
            }
        }

        if (third == Integer.MIN_VALUE) {
            System.out.println("There is no third largest element (not enough unique elements).");
        } else {
            System.out.println("Third largest element is: " + third);
        }
    }
}
