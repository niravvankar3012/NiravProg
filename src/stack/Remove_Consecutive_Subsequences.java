package stack;

import java.util.Stack;

public class Remove_Consecutive_Subsequences {
    public static int[] remove(int[] array){
        int n = array.length;

        Stack<Integer>stack = new Stack<>();
        for (int i = 0; i <n; i++) {
            if (stack.size() == 0 || stack.peek() != array[i]) {
                stack.push(array[i]);
            } else if (array[i] == stack.peek()) {
                if (array[i] == n - 1 || array[i] != array[i + 1]) {
                    stack.pop();
                }
            }
        }
            int[] res= new int[stack.size()];
            int m = res.length;
            for (int j = m-1; j>=0; j--) {
                res[j]=stack.pop();
            }
            return res;
        }
    public static void main(String[] args) {
        int [] array = {1,2,2,3,4,4,5,5,7,7,7,8,8,8,9,9,6};
        int [] res = remove(array);
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i]+" ");
        }

    }
}
