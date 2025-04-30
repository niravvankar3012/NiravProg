package StringsAssignment;

public class CharArraySum {
    public static void main(String[] args) {
        // Given character arrays
        char[] arr1 = {'5', '2', '3'};
        char[] arr2 = {'1', '6', '2'};

        // Convert character arrays to integers
        int num1 = charArrayToInt(arr1);
        int num2 = charArrayToInt(arr2);

        // Compute the sum
        int sum = num1 + num2;

        // Print the result
        System.out.println("Sum: " + sum);
    }

    // Method to convert a character array to an integer
    public static int charArrayToInt(char[] arr) {
        int num = 0;
        for (char c : arr) {
            num = num * 10 + (c - '0'); // Convert char to int and form the number
        }
        return num;
    }
}

