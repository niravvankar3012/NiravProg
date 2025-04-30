package ArraysAssignment;

import java.util.Arrays;

public class CheckIncreasingOrder {
    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 4};

        boolean isIncreasing = true;
        for (int i = 1; i < a1.length; i++) {
            if (a1[i] < a1[i - 1]) {
                isIncreasing = false;
                break;
            }
        }

        System.out.println("Is array in increasing order? " + isIncreasing);
    }
}
