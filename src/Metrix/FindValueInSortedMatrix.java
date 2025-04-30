package Metrix;

public class FindValueInSortedMatrix {
    public static void main(String[] args) {
        int[][] mat = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},
                {10, 11, 12}
        };

        int v = 12;

        int row = mat.length;
        int col = mat[0].length;

        int rowToBeSearched = -1;
        int top = 0, bottom = row - 1;

        // Step 1: Binary search to find the row
        while (top <= bottom) {
            int midrow = (top + bottom) / 2; // ✅ Corrected row calculation

            if (v >= mat[midrow][0] && v <= mat[midrow][col - 1]) {
                rowToBeSearched = midrow;
                break;
            } else if (v > mat[midrow][col - 1]) {
                top = midrow + 1;
            } else {
                bottom = midrow - 1;
            }
        }

        if (rowToBeSearched == -1) {
            System.out.println("not present");
            return;
        }

        // Step 2: Binary search within the selected row
        int left = 0, right = col - 1;

        while (left <= right) {
            int midcol = (left + right) / 2;
            if (v == mat[rowToBeSearched][midcol]) {
                System.out.println("present at row: " + rowToBeSearched + ", col: " + midcol);
                return;
            } else if (v > mat[rowToBeSearched][midcol]) {
                left = midcol + 1;
            } else {
                right = midcol - 1;
            }
        }
        System.out.println("not present");
    }
}
