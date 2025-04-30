package ArraysPractice;

import java.util.Scanner;

public class NthElementFromLast {
    public static void main(String[] args) {
        int[] numbers = {5, 10, 15, 20, 25};  // Sample array

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n (1 to " + numbers.length + "): ");
        int n = sc.nextInt();

        // Check if n is within valid range
        if (n > 0 && n <= numbers.length) {
            // Accessing nth element from last: numbers[length - n]
            System.out.println("Element " + n + " from the last: " + numbers[numbers.length - n]);
        } else {
            System.out.println("Invalid input! Please enter a value between 1 and " + numbers.length);
        }

        // Time Complexity: O(1)
        // - Accessing an element by index in an array is constant time.

        // Space Complexity: O(1)
        // - Only a few extra variables are used, regardless of array size.
    }
}

