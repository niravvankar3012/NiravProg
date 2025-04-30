package stack;

import java.util.Stack;

public class Insertion_In_Stack {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(8);
        st.push(4);
        st.push(2);
        st.push(6);
        st.push(5);
        System.out.println(st);

        int idx=2;
        int x=1;
        Stack<Integer> temp=new Stack<>();

        while (st.size()>idx){
            temp.push(st.pop());
        }
        st.push(x);
        while (temp.size()>0){
            st.push(temp.pop());
        }
        System.out.println(st);
    }
}
