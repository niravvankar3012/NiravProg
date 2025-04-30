package ArraysPractice;

public class PairWithSumON2 {
    public static void main(String[] args) {
        int[] arr = {10, 15, 3, 7};
        int target = 17;
        boolean found = false;

        // Time Complexity: O(n^2)
        // Space Complexity: O(1)
        // Brute force: check all pairs
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Pair found: (" + arr[i] + ", " + arr[j] + ")");
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        if (!found) {
            System.out.println("No pair with given sum found.");
        }
    }
}
