package ArraysAssignment;

public class PrimeNumbers {
    public static void main(String[] args) {
        int[] arr = {4, 3, 6, 7, 21, 11, 15, 5};

        System.out.print("Prime numbers: ");
        for (int num : arr) {
            if (isPrime(num)) {
                System.out.print(num + " ");
            }
        }
    }

    public static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
