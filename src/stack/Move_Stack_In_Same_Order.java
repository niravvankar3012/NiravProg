package stack;
import java.util.Scanner;
import java.util.Stack;

public class Move_Stack_In_Same_Order {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer>st = new Stack<>();

        st.push(2);
        st.push(5);
        st.push(8);
        st.push(7);
        st.push(9);

        System.out.println(st);

        Stack<Integer>gt = new Stack<>();
        while (st.size()>0){
            gt.push(st.pop());
        }
//        System.out.println(gt);
        Stack<Integer>rt=new Stack<>();
        while (gt.size()>0){
            rt.push(gt.pop());
        }
        System.out.println(rt);
    }
}
