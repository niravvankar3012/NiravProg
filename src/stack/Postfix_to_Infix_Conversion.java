package stack;
import java.util.Stack;

public class Postfix_to_Infix_Conversion {
    public static void main(String[] args) {
        String postfix="ab+cd-/"; 

        Stack<String> stack=new Stack<>();
        for (int i = 0; i <postfix.length(); i++) {
            if (IsOperator(postfix.charAt(i))){
                String right=stack.pop();
                String left =stack.pop();
                String newstring="("+left+postfix.charAt(i)+postfix.charAt(i)+right+")";
                stack.push(newstring);
            }
            else {
                stack.push(postfix.charAt(i)+"");
            }
        }
        System.out.println(stack.peek());
    }
    private static boolean IsOperator(char c )
    {
        return c=='+' || c=='-' || c=='*'|| c=='/'|| c=='%';
    }
}
