package PatternAssignment;

public class SteppedStarPattern {
    public static void main(String[] args) {
        int rows = 5;
        int starsPerRow = 5;

        for (int i = 0; i < rows; i++) {
            // Print leading spaces for indentation (i spaces)
            for (int s = 0; s < i; s++) {
                System.out.print("  "); // two spaces for better alignment
            }
            // Print 5 stars separated by spaces
            for (int j = 0; j < starsPerRow; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
