package StringsAssignment;

public class StringPattern {
    public static void main(String[] args) {
        // Given string
        String str = "PROGRAM";

        // Loop to print substrings incrementally
        for (int i = 1; i <= str.length(); i++) {
            System.out.println(str.substring(0, i));
        }
    }
}

