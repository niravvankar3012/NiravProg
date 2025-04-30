package Recursion;

public class Fibonacci2 {
    public static void main(String[] args) {
        int n = 10;
        int result = findFibonacci(n);
        System.out.println(  n + result);
    }

    public static int findFibonacci(int n) {

        if (n == 0) {
            return 0; // F(0) = 0
        }
        if (n == 1) {
            return 1; // F(1) = 1
        }

        return findFibonacci(n - 1) + findFibonacci(n - 2);
    }
}
