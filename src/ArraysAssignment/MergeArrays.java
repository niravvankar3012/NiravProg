package ArraysAssignment;

import java.util.Arrays;

public class MergeArrays {
    public static void main(String[] args) {
        int[] a1 = {0, 7, 1, 4};
        int[] a2 = {10, 4, 2, 6, 7};

        int[] mergedArray = new int[a1.length + a2.length];

        System.arraycopy(a1, 0, mergedArray, 0, a1.length);
        System.arraycopy(a2, 0, mergedArray, a1.length, a2.length);

        System.out.println("Merged array: " + Arrays.toString(mergedArray));
    }
}

