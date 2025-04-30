package PatternAssignment;

public class StarPattern {
    public static void main(String[] args) {
        int rows = 5; // Number of rows for the triangle pattern

        // Outer loop for the number of rows
        for (int i = 1; i <= rows; i++) {
            // Inner loop for printing spaces
            for (int j = 1; j < i; j++) {
                System.out.print(" "); // Print leading spaces
            }
            // Inner loop for printing asterisks
            for (int k = 1; k <= rows; k++) {
                if (k >= i) {
                    System.out.print("* "); // Print asterisk followed by space
                }
            }
            // Move to the next line after printing each row
            System.out.println();
        }
    }
}


