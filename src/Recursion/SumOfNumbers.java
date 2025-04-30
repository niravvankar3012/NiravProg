package Recursion;

public class SumOfNumbers {
    public static void main(String[] args) {
        int n=5;
        int Ans=SumOfNumber(n);
        System.out.println(Ans);
    }

    public static int SumOfNumber(int n){
        if (n==1){
            return 1;
        }
        return n+SumOfNumber(n-1);
    }
}
