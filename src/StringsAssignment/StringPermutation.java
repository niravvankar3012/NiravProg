package StringsAssignment;

public class StringPermutation {
    public static void main(String[] args) {
        String s1 = "abac";
        String s2 = "acked";

        // Check if they are permutations
        boolean result = arePermutations(s1, s2);

        // Print result
        System.out.println("Are the two strings permutations of each other? " + result);
    }

    public static boolean arePermutations(String s1, String s2) {
        // If lengths are different, they cannot be permutations
        if (s1.length() != s2.length()) {
            return false;
        }

        // Create a frequency array for characters (ASCII size 256)
        int[] charCount = new int[256];

        // Count characters in the first string
        for (char c : s1.toCharArray()) {
            charCount[c]++;
        }

        // Subtract character counts using the second string
        for (char c : s2.toCharArray()) {
            charCount[c]--;
            if (charCount[c] < 0) { // If any count goes negative, not a permutation
                return false;
            }
        }

        return true;
    }
}

