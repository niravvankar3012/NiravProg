package Metrix;

public class FindHighestSumAmongAllColumns {

    public static void main(String[] args) {
        int[][] mat = {
                {2, 9, 6},
                {1, 4, 13},
                {20, 0, 5},
                {3, 6, 4}};

        int row = mat.length;
        int col = mat[0].length;

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < col; i++) {
            int sum = 0;
            for (int j = 0; j < row; j++) {
                sum = sum+mat[j][i];
            }
            if (sum > max) {
                max = sum;
            }
        }
        System.out.println(max);
    }
}
