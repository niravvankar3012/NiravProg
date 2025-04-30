package Arrays;

public class BinaryNumber {
    public static void main(String[] args) {
        int[]arr={12,21,30,56,78,85,160,250,300,350};
        int d=55;
        int left=0, right= arr.length-1;

        while (left<=right)
        {
            int mid=(left+right)/2;
            if (arr[mid]==d)
            {
                System.out.println("present");
                return;
            }
            else if (d< arr[mid])
            {
                right=mid-1;
            }
            else
            {
                left=mid+1;
            }
        }

        System.out.print("not present");
    }
}
