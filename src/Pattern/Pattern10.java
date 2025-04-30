package Pattern;

public class Pattern10 {
    public static void main(String[] args) {
        int n= 5;

        System.out.println("\nPattern 10:");
        for (int i = 0; i < n; i++) {
            for (int j = n; j > 0; j--) {
                if (j == n - i) {
                    System.out.print("* ");
                } else {
                    System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }
}
