package Recursion;

public class CalculateTheFactorialNumber {
    public static void main(String[] args) {
        int n=5;
        int Ans= Factorial(n);
        System.out.println(Ans);
    }

    public static int Factorial(int n){
        if(n==1){
            return 1;
        }
        return n*Factorial(n-1);
    }
}
