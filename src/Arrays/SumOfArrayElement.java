package Arrays;

public class SumOfArrayElement {
    public static void main(String[] args) {
        int[] arr = {7,5,3,4,1,2,8,9,6};
        int sum = 0;

        for (int i = 0; i < arr.length; i++)
        {
            sum = sum + arr[i];
        }
        System.out.println(sum);
    }
}
