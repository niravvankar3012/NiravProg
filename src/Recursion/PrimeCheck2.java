package Recursion;

public class PrimeCheck2 {
    public static void main(String[] args) {
        int number = 29; // Example input
        boolean isPrime = isPrime(number, 2);
        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }
    }

    public static boolean isPrime(int number, int divisor) {
        if (number < 2) {
            return false; // Numbers less than 2 are not prime
        }
        if (divisor > Math.sqrt(number)) {
            return true; // No divisors found, number is prime
        }
        if (number % divisor == 0) {
            return false; // Divisible by divisor, not prime
        }
        return isPrime(number, divisor + 1); // Check next divisor
    }
}
