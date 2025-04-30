package Strings;

public class MergeStringsAlternately {
    public static void main(String[] args) {
        // Input strings
        String str1 = "abc";
        String str2 = "xyz";

        // StringBuilder to store the merged result
        StringBuilder merged = new StringBuilder();

        // Loop through both strings and merge alternately
        for (int i = 0; i < str1.length(); i++) {
            merged.append(str1.charAt(i));
            merged.append(str2.charAt(i));
        }

        // Print the merged string
        System.out.println("Merged String: " + merged.toString());
    }
}

