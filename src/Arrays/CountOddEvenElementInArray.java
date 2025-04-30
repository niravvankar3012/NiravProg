package Arrays;

public class CountOddEvenElementInArray {

    public static void main(String[] args) {

        int[] arr = {4,8,9,7,5,6};
        int even = 0;
        int odd = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if (arr[i] % 2 == 0)
            {
                even++;
            }
            else
            {
                odd++;
            }

        }

        System.out.println(even + "");
        System.out.println(odd + " ");
    }
}
