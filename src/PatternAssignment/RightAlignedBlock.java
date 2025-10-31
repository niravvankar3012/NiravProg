package PatternAssignment;

public class RightAlignedBlock {
    public static void main(String[] args) {
        int rows = 5; // Total number of rows

        for (int i = rows; i >= 1; i--) {
            // Print leading spaces
            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }
            // Print stars with space
            for (int k = 1; k <= 5; k++) {
                System.out.print("* ");
            }
            System.out.println(); // Move to the next line
        }
    }
}
