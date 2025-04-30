package ArraysPractice;

public class AlternateElementsFromLast {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50, 60, 70};  // Sample array

        System.out.println("Alternate elements from the last element in the array:");

        // Loop from the last element to the first with a step of 2 (i.e., print every alternate element)
        for (int i = numbers.length - 1; i >= 0; i -= 2) {
            System.out.print(numbers[i] + " "); // Print every alternate element from the end
        }

        // Time Complexity: O(n)
        // - The loop runs n/2 times, where n is the number of elements in the array.
        // - But for big-O notation, it's considered O(n) because we are iterating through the array once.

        // Space Complexity: O(1)
        // - Only a few extra variables (like loop counter 'i') are used, regardless of array size.
    }
}

