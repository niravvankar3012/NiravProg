package ArraysAssignment;

import java.util.Arrays;

public class CountOccurrences {
    public static void main(String[] args) {
        int[] a1 = {1, 1, 1, 1};
        int d = 1;

        int count = 0;
        for (int num : a1) {
            if (num == d) {
                count++;
            }
        }

        System.out.println("Count of " + d + " in array: " + count);
    }
}
