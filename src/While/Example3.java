package While;

public class Example3 {
    public static void main(String[] args) {
        // Print table of 5 using while loop
        System.out.println("Table of 5 (while loop):");
        int k = 1;
        while (k <= 10) {
            System.out.println("5 x " + k + " = " + (5 * k));
            k++;
        }
        System.out.println();
    }
}
