package PatternAssignment;

public class HollowSquarePattern {
    public static void main(String[] args) {
        int size = 5; // Size of the square

        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= size; j++) {
                // Print star at border rows or border columns
                if (i == 1 || i == size || j == 1 || j == size) {
                    System.out.print("* ");
                } else {
                    System.out.print("  "); // Print space inside the square
                }
            }
            System.out.println(); // Move to next line
        }
    }
}
