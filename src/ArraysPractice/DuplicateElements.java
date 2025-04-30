package ArraysPractice;

import java.util.HashMap;
import java.util.Map;

public class DuplicateElements {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 2, 1, 3, 5, 6};

        // Using HashMap to count the frequency of each element
        // Time Complexity: O(n) - We loop through the array once
        // Space Complexity: O(n) - In the worst case, we store all elements in the map

        Map<Integer, Integer> countMap = new HashMap<>();

        // Count frequency of each number
        for (int num : arr) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        System.out.println("Duplicate elements are:");
        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() > 1) {  // If count is more than 1, it's a duplicate
                System.out.print(entry.getKey() + " ");
            }
        }
    }
}

