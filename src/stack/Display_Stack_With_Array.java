package stack;
import java.util.Stack;

public class Display_Stack_With_Array {
    public static void main(String[] args) {
        Stack<Integer> st =new Stack<>();
        st.push(7);
        st.push(5);
        st.push(3);
        st.push(1);
        st.push(9);

        int n =st.size();
        int [] arr = new int [n];

        for (int i = n-1; i >=0; i--){
            arr[i]=st.pop();
        }
        for (int i = 0; i <n; i++) {
            int x =arr[i];
            System.out.print(arr[i]+ " ");
            st.push(arr[i]);
        }
    }
}
