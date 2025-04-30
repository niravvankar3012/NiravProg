package ArraysPractice;

public class CountOddEven {
    public static void main(String[] args) {
        int[] numbers = {5, 8, 13, 22, 9, 6};  // Sample array
        int oddCount = 0;
        int evenCount = 0;

        // Loop through the array to count odd and even numbers
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                evenCount++;  // If number is divisible by 2, it's even
            } else {
                oddCount++;   // Otherwise, it's odd
            }
        }

        System.out.println("Number of even elements: " + evenCount);
        System.out.println("Number of odd elements: " + oddCount);

        // Time Complexity: O(n)
        // - The loop runs n times, where n is the number of elements in the array.

        // Space Complexity: O(1)
        // - Only a fixed number of variables are used (oddCount, evenCount, i).
    }
}

