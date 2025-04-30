package Recursion;


import java.util.HashMap;

public class Fibonacci {
    static HashMap<Integer, Integer> memo = new HashMap<>();

    public static void main(String[] args) {
        int n = 10;
        int result = findFibonacci(n);
        System.out.println( n + result);
    }

    public static int findFibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        if (memo.containsKey(n)) {
            return memo.get(n);
        }

        int result = findFibonacci(n - 1) + findFibonacci(n - 2);
        memo.put(n, result);

        return result;
    }
}
