package stack;

import java.util.Stack;

public class Display_Stack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(3);
        st.push(9);
        st.push(7);
        st.push(5);
        System.out.println(st);

        Stack<Integer> rt = new Stack<>();
        while (st.size()>0){
            rt.push(st.pop());
        }
        while (rt.size()>0){
            int x =rt.pop();
            System.out.print(x + " ");
            st.push(x);
        }
    }
}
