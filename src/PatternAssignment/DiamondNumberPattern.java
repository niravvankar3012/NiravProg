package PatternAssignment;

public class DiamondNumberPattern {
    public static void main(String[] args) {
        int rows = 5;

        // Upper half: from 1 to rows
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // Lower half: from rows-1 down to 1
        for (int i = rows - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}


