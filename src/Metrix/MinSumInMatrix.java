package Metrix;

public class MinSumInMatrix {
    public static void main(String[] args) {

        int[][] mat= {
                {0,1,1},
                {4,0,1},
                {2,4,3},
                {0,10,1}};

        int row= mat.length;
        int col=mat[0].length;

        for (int i = 0; i <row; i++) {
            for (int j = 0; j <col; j++) {
                if (i==0 && j==0){
                  continue;
                } else if (i==0) {
                    mat[i][j]=mat[i][j]+mat[i][j-1];
                } else if (j==0) {
                    mat[i][j]=mat[i][j]+mat[i-1][j];
                }else {
                    mat[i][j]=mat[i][j]+Math.min(mat[i][j-1],mat[i-1][j]);
                }
            }

        }
        System.out.println(mat[row-1][col-1]);
    }
}
