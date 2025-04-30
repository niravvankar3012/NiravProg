package Arrays;

public class FindAverageOfAllTheElementOfArray {
    public static void main(String[] args) {
        int[] arr={1,20,3,40,5,60,7,80,9,100};
        int sum=0;
        for (int i=0;i< arr.length;i++ )
        {
            sum=sum+arr[i];
        }
        System.out.println(sum/arr.length);
    }
}
