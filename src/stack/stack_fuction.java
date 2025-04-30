package stack;

public class stack_fuction {
    public static void main(String[] args) {

        int[] stack = new int[5];
        int top=-1;

        top=push(stack,top,10);
        top=push(stack,top,20);
        top=push(stack,top,30);
        top=push(stack,top,40);

        top=pop(stack,top);
        top=pop(stack,top);

        System.out.println(size(top));
        peek(stack,top);

    }

    static int pop(int[] stack , int top ) {
        if(top==-1){
            System.out.println("stack is Empty");
            return top ;
        }
        System.out.println(stack[top] + " is Deleted");
        top--;
        return top;
    }

    private static void peek(int[] stack,int top ){
        if(top==-1){
            System.out.println("stack is empty");
            return;
        }
        System.out.println(stack[top]);
    }

    private static boolean isEmpty(int top){
        if(top==-1){
            return true;
        }
        return false ;
    }

    private static int size (int top){
        return top+1;
    }

    static int push(int[] stack ,int top,int value) {
        if (top == stack.length - 1) {
            System.out.println("stack is overflow");
            return top;
        }
        top++;
        stack[top]=value;
        return top;
    }
}
 