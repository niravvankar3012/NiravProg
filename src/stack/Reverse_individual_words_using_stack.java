package stack;

public class Reverse_individual_words_using_stack {
    public static void main(String[] args) {
        String s = "hello how are you";
        char[] stack = new char[s.length()];
        int top = -1; 
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                while (!isEmpty(top)){
                    top= pop(stack,top);
                }
                System.out.print(" ");
            } else {
                top= push(stack,top,s.charAt(i));
            }
        }
        while (!isEmpty(top)){
            top= pop(stack,top);
        }
//        System.out.println(Arrays.toString(stack));

    }
    static int pop(char[] stack , int top ) {
        if(top==-1){
            System.out.println("stack is Empty");
            return top ;
        }
        System.out.print(stack[top]);
        top--;
        return top;
    }
    static int push(char[] stack ,int top,char value) {
        if (top == stack.length - 1) {
            System.out.println("stack is overflow");
            return top;
        }
        top++;
        stack[top]=value;
        return top;
    }
    private static boolean isEmpty(int top){
        if(top==-1){
            return true;
        }
        return false ;
    }
}
