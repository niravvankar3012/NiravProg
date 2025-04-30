package ArraysPractice;

import java.util.HashMap;
import java.util.Map;

public class UniqueElements {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 4, 5, 8};

        // Using HashMap to count frequency of each element
        // Time Complexity: O(n) - loop through array once
        // Space Complexity: O(n) - storing counts for up to n elements
        Map<Integer, Integer> countMap = new HashMap<>();

        for (int num : arr) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        System.out.println("Unique elements are:");
        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() == 1) { // If count is 1, it is unique
                System.out.print(entry.getKey() + " ");
            }
        }
    }
}

