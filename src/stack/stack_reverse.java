package stack;

public class stack_reverse {
    public static void main(String[] args) {
        String s= "hello";
            char[] stack = new char[s.length()];
            int top=-1;
            for (int i = 0; i <s.length(); i++) {
                top=push(stack,top,s.charAt(i));
            }
            while (!isEmpty(top)){
                top=pop(stack,top);
            }
        }


    private static boolean isEmpty(int top){
        if(top==-1){
            return true;
        }
        return false;
    }

    private  static int pop(char[] stack,int top){
        System.out.print(stack[top]);
        top--;
        return top;
    }

    private static int push (char[] stack , int top,char value){
        top++;
        stack[top]=value;
        return top;
    }
}

