package PatternAssignment;

public class SandglassPattern {
    public static void main(String[] args) {
        int rows = 5; // Controls the height of the top/bottom

        // Upper inverted pyramid
        for (int i = rows; i >= 1; i--) {
            // Leading spaces
            for (int j = 0; j < rows - i; j++) {
                System.out.print("  ");
            }
            // Stars
            for (int k = 0; k < (2 * i - 1); k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Lower upright pyramid
        for (int i = 2; i <= rows; i++) {
            // Leading spaces
            for (int j = 0; j < rows - i; j++) {
                System.out.print("  ");
            }
            // Stars
            for (int k = 0; k < (2 * i - 1); k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

