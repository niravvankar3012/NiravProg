package Pattern;

public class Pattern7 {
    public static void main(String[] args) {
        int n=5;

        System.out.println("\nPattern 7:");
        for (int i = 0; i < n; i++) {
            for (int j = n - i; j > 0; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
