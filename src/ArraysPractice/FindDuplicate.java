package ArraysPractice;

public class FindDuplicate {
    public static void main(String[] args) {
        int[] arr = {3, 1, 3, 4, 2};  // Example array where 3 is the duplicate
        // Time Complexity: O(n)
        // Space Complexity: O(1)

        int duplicate = findDuplicate(arr);
        System.out.println("The duplicate number is: " + duplicate);
    }

    public static int findDuplicate(int[] arr) {
        // Phase 1: Finding intersection point in the cycle
        int tortoise = arr[0];
        int hare = arr[0];

        // Move tortoise one step and hare two steps
        do {
            tortoise = arr[tortoise];  // Move tortoise by 1 step
            hare = arr[arr[hare]];     // Move hare by 2 steps
        } while (tortoise != hare);  // Continue until they meet

        // Phase 2: Find the entry point of the cycle (duplicate number)
        tortoise = arr[0];  // Start tortoise from the beginning

        while (tortoise != hare) {
            tortoise = arr[tortoise];  // Move tortoise by 1 step
            hare = arr[hare];          // Move hare by 1 step
        }

        return hare;  // The point where they meet is the duplicate
    }
}
