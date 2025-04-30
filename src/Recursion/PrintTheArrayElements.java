package Recursion;

import java.util.Arrays;

public class PrintTheArrayElements {
    public static void main(String[] args) {
        int[] Arr = {10, 20, 30, 40, 50, 60};
        Print(Arr, 0); // Start recursive function from index 0
    }

    // Recursive method to print array elements
    public static void Print(int[] Arr, int Index) {
        if (Index == Arr.length) { // Base case: If Index reaches the end of the array
            return;
        }
        System.out.print(Arr[Index] + " "); // Print current element
        Print(Arr, Index + 1); // Recurse to the next index
    }
}

