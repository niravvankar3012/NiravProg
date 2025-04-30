package Metrix;

public class FindElementFromMatrix {
    public static void main(String[] args) {
        int[][] mat= {
                    {1,23,3},
                    {4,565,6},
                    {72,9,49},
                    {10,11,12}
        };


        int row = mat.length;
        int col= mat[0].length;

             int val = 9;

        for (int i = 0; i <row; i++) {
            for (int j = 0; j <col; j++) {
                if (mat[i][j]==val)
                {
                    System.out.println("present");
                    return;
                }
            }
        }
            System.out.println("not present");
    }
}
