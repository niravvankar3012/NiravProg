package HashSet_HashMap;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;

public class MostFrequent {
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,2,3,4,4,5,6,7,7,7,8,9,9,9};

        HashMap<Integer, Integer> hashMap = new HashMap<>();

        // Count occurrences
        for (int num : arr) {
            hashMap.put(num, hashMap.getOrDefault(num, 0) + 1);
        }

        int maxFreq = 0;
        ArrayList<Integer> mostFrequentElements = new ArrayList<>();

        // Find the maximum frequency
        for (int freq : hashMap.values()) {
            maxFreq = Math.max(maxFreq, freq);
        }

        // Collect all elements with the highest frequency
        for (Map.Entry<Integer, Integer> entry : hashMap.entrySet()) {
            if (entry.getValue() == maxFreq) {
                mostFrequentElements.add(entry.getKey());
            }
        }

        // Print result
        System.out.println("Most frequent elements: " + mostFrequentElements + " (Frequency: " + maxFreq + ")");
    }
}
