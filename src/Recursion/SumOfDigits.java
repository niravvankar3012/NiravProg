package Recursion;

public class SumOfDigits {
    public static void main(String[] args) {
        int Number = 123456; // Input number
        int sum = findSumOfDigits(Number);
        System.out.println("Sum of digits: " + sum); // Output the result
    }

    public static int findSumOfDigits(int Number) {
        // Base case: If the number is 0, return 0
        if (Number == 0) {
            return 0;
        }
        // Recursive case: Add the last digit to the sum of the remaining digits
        int lastDigit = Number % 10;
        return lastDigit + findSumOfDigits(Number / 10);
    }
}
