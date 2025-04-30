package ArraysPractice;

public class OddEvenElements {
    public static void main(String[] args) {
        int[] numbers = {10, 15, 20, 25, 30, 35, 40};  // Sample array

        System.out.println("Odd elements followed by even elements:");

        // Print odd elements first
        System.out.print("Odd elements: ");
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) {  // Check if the number is odd
                System.out.print(numbers[i] + " ");
            }
        }

        // Print even elements
        System.out.print("\nEven elements: ");
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {  // Check if the number is even
                System.out.print(numbers[i] + " ");
            }
        }

        // Time Complexity: O(n)
        // - We go through the array twice (once for odd and once for even), so the time complexity is O(n).

        // Space Complexity: O(1)
        // - Only a few extra variables are used (loop counters), regardless of array size.
    }
}
