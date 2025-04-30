package stack;
import java.util.Stack;

public class Check_if_string_is_palindrome_or_not_using_stack {
    public static void main(String[] args) {
        String s=" php ";
        Stack<Character> stack=new Stack<>();
        for(int i=0; i<s.length(); i++){
            stack.push(s.charAt(i));
        }
        for(int i=0; i<s.length()/2; i++){

            char c=stack.pop();
            if(c!=s.charAt(i)){
                System.out.println("not palindrome");
                return;
            }
        }
        System.out.println("plindrome");
    }
}
