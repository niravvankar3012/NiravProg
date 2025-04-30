package Recursion;

public class PrimeCheck {
    public static void main(String[] args) {
        int number = 29;
        boolean isPrime = isPrime(number, 2);
        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }
    }

    public static boolean isPrime(int number, int divisor) {
        if (divisor > Math.sqrt(number)) {
            return true;
        }
        // If the number is divisible by the current divisor, it's not prime
        if (number % divisor == 0) {
            return false;
        }
        // Recursive case: Check the next divisor
        return isPrime(number, divisor + 1);
    }
}

