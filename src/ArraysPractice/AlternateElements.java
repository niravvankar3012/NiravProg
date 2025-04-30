package ArraysPractice;

public class AlternateElements {
    public static void main(String[] args) {
        int[] numbers = {5, 10, 15, 20, 25, 30, 35, 40};  // Sample array

        System.out.println("Alternate elements in the array:");

        // Loop through the array with a step of 2 (i.e., print every alternate element)
        for (int i = 0; i < numbers.length; i += 2) {
            System.out.print(numbers[i] + " ");
        }

        // Time Complexity: O(n)
        // - The loop runs n/2 times, but we still consider it O(n) for big-O notation.

        // Space Complexity: O(1)
        // - Only a few variables are used (loop variable 'i'), regardless of array size.
    }
}

