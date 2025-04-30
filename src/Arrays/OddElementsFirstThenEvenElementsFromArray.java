package Arrays;

public class  OddElementsFirstThenEvenElementsFromArray {
    public static void main(String[] args) {
        int[] arr={7,4,1,8,5,2,9,6,3,0};

        for (int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 == 1){
                System.out.print(arr[i]+" ");
            }
        }

        for (int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 == 0){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
