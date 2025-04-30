package stack;
import java.util.Stack;

public class Get_Min_01Time_01space {
    static Stack<Integer>stack=new Stack<>();

    static int minvalue=0;
    public static void main(String[] args) {
        push(4);
        push(2);
        push(5);
        push(7);
        push(6);
        System.out.println(minvalue);
        pop();
        System.out.println(minvalue);


    }

    static void push(int x){
        if (stack.isEmpty()){
            stack.push(x);
            minvalue=x;
        }
        else if (x<minvalue) {
            stack.push(x-minvalue);
            minvalue=x;
        }
        else {
            stack.push(x);
        }
    }

    static void pop(){
        int popvalue=stack.pop();
        if (popvalue<0){
            minvalue=minvalue-popvalue;
        }
    }
}
