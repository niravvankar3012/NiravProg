package StringsAssignment;

public class StringToInteger {
    public static void main(String[] args) {
        // Input string
        String str = "123";

        // Convert string to integer
        int result = stringToInt(str);

        // Print the result
        System.out.println("Converted Integer: " + result);
    }

    public static int stringToInt(String str) {
        int num = 0;
        int n = str.length();

        for (int i = 0; i < n; i++) {
            char c = str.charAt(i);

            // Convert character to digit
            int digit = c - '0';

            // Update number by shifting left (multiplying by 10) and adding digit
            num = num * 10 + digit;
        }

        return num;
    }
}

