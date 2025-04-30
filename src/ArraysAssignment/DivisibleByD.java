package ArraysAssignment;

public class DivisibleByD {
    public static void main(String[] args) {
        int[] arr = {1, 12, 6, 31, 7, 9, 3, 5, 0};
        int d = 3;

        System.out.print("Numbers divisible by " + d + ": ");
        for (int num : arr) {
            if (num % d == 0) {
                System.out.print(num + " ");
            }
        }
    }
}

