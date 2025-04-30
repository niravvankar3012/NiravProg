package Recursion;

public class ReverseIntegerNumber {
    public static void main(String[] args) {
        System.out.println((Reverse(1243,0)));
    }

    public static int Reverse(int n ,int Rev){
        if (n==0){
            return Rev;
        }
        int Digit=n%10;
        Rev=Rev*10+Digit;
        return Reverse(n/10,Rev);
    }
}
