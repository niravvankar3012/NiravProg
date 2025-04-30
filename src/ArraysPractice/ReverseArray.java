package ArraysPractice;

public class ReverseArray {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Array in reverse order:");

        // Time Complexity: O(n) - because we loop through the entire array once
        // Space Complexity: O(1) - no extra space is used except loop variable 'i'
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " "); // printing elements from last to first
        }
    }
}
