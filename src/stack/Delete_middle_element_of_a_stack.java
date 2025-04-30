package stack;
import java.util.Stack;

public class Delete_middle_element_of_a_stack {
    public static void main(String[] args) {
        Stack<Integer>Stack=new Stack <>();
        Stack.push(10);
        Stack.push(20);
        Stack.push(30);
        Stack.push(40);
        Stack.push(50);
        Stack.push(60);

        Stack<Integer>temp=new Stack<>();
        int n=Stack.size();
        for(int i=1; i<=n/2; i++) {
            temp.push(Stack.pop());
        }
        Stack.pop();
        while (!temp.isEmpty()){
            Stack.push (temp.pop());
        }
        System.out.println(Stack);

}
}
