package Strings;

public class StringComparison {
    public static void main(String[] args) {
        // Input strings
        String str1 = "hello";
        String str2 = "hello";

        // Check if strings are the same length
        if (str1.length() != str2.length()) {
            System.out.println("The strings are not the same.");
            return;
        }

        // Compare character by character
        boolean areSame = true;
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                areSame = false;
                break;
            }
        }

        // Print the result
        if (areSame) {
            System.out.println("The strings are the same.");
        } else {
            System.out.println("The strings are not the same.");
        }
    }
}

