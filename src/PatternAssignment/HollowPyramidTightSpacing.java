package PatternAssignment;

public class HollowPyramidTightSpacing {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            // Print leading spaces to center the pyramid
            for (int j = i; j < rows; j++) {
                System.out.print(" ");
            }

            if (i == 1) {
                // Top star
                System.out.println(" *");
            } else if (i == rows) {
                // Base row: print stars with spaces
                for (int k = 1; k <= rows; k++) {
                    System.out.print("*  ");
                }
                System.out.println();
            } else {
                // Middle rows: print star, spaces, star
                System.out.print("*");

                // Inner spaces increase with the row number
                int innerSpaces = 2 * i - 3;
                for (int s = 0; s < innerSpaces; s++) {
                    System.out.print(" ");
                }

                System.out.println("*");
            }
        }
    }
}

