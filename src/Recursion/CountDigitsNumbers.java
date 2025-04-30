package Recursion;

public class CountDigitsNumbers {
    public static void main(String[] args) {
        int Number= 123456;
        int Count=CountDigits(Number);
        System.out.println(Count);
    }

    public static int CountDigits( int Number){
        if (Number==0){
            return 0;
        }
        return 1+CountDigits(Number/10);
    }
}
