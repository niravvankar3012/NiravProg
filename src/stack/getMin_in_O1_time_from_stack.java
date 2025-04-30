package stack;
import java.util.Stack;

public class getMin_in_O1_time_from_stack {
    static Stack<Integer> stack = new Stack<>();
    static Stack<Integer> minStack = new Stack<>();
    public static void main(String[] args) {


        push(3);
        push(7);
        push(5);
        push(2);
        pop();
        System.out.println(getMin());
//        pop();
//        System.out.println(getMin());
    }
    static void push(int x){
        stack.push(x);
        if (minStack.isEmpty()){
            minStack.push(x);
        }
        else if (x < minStack.peek()){
            minStack.push(x);
        }
    }

    static void pop(){
        int popValue = stack.pop();
        if (popValue == minStack.peek()){
            minStack.pop();
        }
    }

    static int getMin(){
        return minStack.peek();
    }

}
