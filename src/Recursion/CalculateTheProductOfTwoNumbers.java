package Recursion;

public class CalculateTheProductOfTwoNumbers {
    public static void main(String[] args) {
        System.out.println(Product2(5,6));
    }

    public static int Product1(int x,int y){
        if (y==0){
            return 0;
        }
        return x+Product1(x,y-1);
    }

    public static int Product2(int x,int y){
        if (y>x){
            return Product2(y,x);
        }
        if (y==0){
            return 0;
        }

        return x+Product2(x,y-1);
    }
}
