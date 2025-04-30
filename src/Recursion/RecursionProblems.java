package Recursion;


    public class RecursionProblems {

        // 1. Infinite Recursive Function
        public static void infiniteFunction() {
            System.out.println("This function is running...");
            infiniteFunction(); // No base case, leads to StackOverflowError
        }

        // 2. Calculate the factorial of a number
        public static int factorial(int n) {
            if (n == 0) return 1; // Base case
            return n * factorial(n - 1); // Recursive case
        }

        // 3. Sum of 1 to n numbers
        public static int sumOfNumbers(int n) {
            if (n == 0) return 0; // Base case
            return n + sumOfNumbers(n - 1); // Recursive case
        }

        // 4. Print the array elements without using loop
        public static void printArray(int[] arr, int index) {
            if (index == arr.length) return; // Base case
            System.out.print(arr[index] + " "); // Print current element
            printArray(arr, index + 1); // Recursive case
        }

        // 5. Count the digits of a given number using recursion
        public static int countDigits(int number) {
            if (number == 0) return 0; // Base case
            return 1 + countDigits(number / 10); // Recursive case
        }

        // 6. Reverse an integer number using recursion
        public static int reverseNumber(int number, int reversed) {
            if (number == 0) return reversed; // Base case
            return reverseNumber(number / 10, reversed * 10 + number % 10); // Recursive case
        }

        // 7. Calculate the product of two numbers using recursion
        public static int product(int a, int b) {
            if (b == 0) return 0; // Base case
            return a + product(a, b - 1); // Recursive case
        }

        // 8. Find the sum of digits of a number using recursion
        public static int sumOfDigits(int number) {
            if (number == 0) return 0; // Base case
            return number % 10 + sumOfDigits(number / 10); // Recursive case
        }

        // 9. Get the largest element of an array using recursion
        public static int findLargest(int[] arr, int index, int maxSoFar) {
            if (index == arr.length) return maxSoFar; // Base case
            maxSoFar = Math.max(maxSoFar, arr[index]);
            return findLargest(arr, index + 1, maxSoFar); // Recursive case
        }

        // 10. Check if a number is a prime number or not using recursion
        public static boolean isPrime(int number, int divisor) {
            if (number < 2) return false; // Numbers less than 2 are not prime
            if (divisor > Math.sqrt(number)) return true; // No divisors found
            if (number % divisor == 0) return false; // Divisible by divisor
            return isPrime(number, divisor + 1); // Check next divisor
        }

        // 11. Print nth number in Fibonacci series using recursion
        public static int findFibonacci(int n) {
            if (n == 0) return 0; // Base case
            if (n == 1) return 1; // Base case
            return findFibonacci(n - 1) + findFibonacci(n - 2); // Recursive case
        }

        // Main method to demonstrate all functions
        public static void main(String[] args) {
            // 1. Infinite Recursive Function (commented to avoid crash)
            // infiniteFunction();

            // 2. Factorial
            System.out.println("Factorial of 5: " + factorial(5));

            // 3. Sum of 1 to n numbers
            System.out.println("Sum of numbers from 1 to 10: " + sumOfNumbers(10));

            // 4. Print array elements
            int[] array = {1, 2, 3, 4, 5};
            System.out.print("Array elements: ");
            printArray(array, 0);
            System.out.println();

            // 5. Count digits
            System.out.println("Number of digits in 12345: " + countDigits(12345));

            // 6. Reverse number
            System.out.println("Reversed number of 12345: " + reverseNumber(12345, 0));

            // 7. Product of two numbers
            System.out.println("Product of 5 and 3: " + product(5, 3));

            // 8. Sum of digits
            System.out.println("Sum of digits of 12345: " + sumOfDigits(12345));

            // 9. Largest element in array
            System.out.println("Largest element in array: " + findLargest(array, 0, Integer.MIN_VALUE));

            // 10. Prime check
            int numberToCheck = 29;
            System.out.println(numberToCheck + " is prime: " + isPrime(numberToCheck, 2));

            // 11. Fibonacci number
            System.out.println("10th Fibonacci number: " + findFibonacci(10));
        }
    }


