package Arrays;

public class PrintArrayInReverseOrder {
    public static void main(String[] args) {
        int[] arr={4,5,8,7,1,2,3,6,9};

        for (int i=arr.length-1;i>=0;i--)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
