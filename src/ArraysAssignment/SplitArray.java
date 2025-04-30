package ArraysAssignment;

import java.util.Arrays;

public class SplitArray {
    public static void main(String[] args) {
        int[] arr = {9, 2, 5, 7, 3, 8, 9, 0};

        int n = arr.length;
        int[] a1 = Arrays.copyOfRange(arr, 0, n / 2);
        int[] a2 = Arrays.copyOfRange(arr, n / 2, n);

        System.out.println("a1 = " + Arrays.toString(a1));
        System.out.println("a2 = " + Arrays.toString(a2));
    }
}

