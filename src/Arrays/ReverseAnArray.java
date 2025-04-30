package Arrays;

public class ReverseAnArray {
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50};
        int[] reverse=new int[arr.length];

        int p=0;

        for(int i= arr.length-1;i>=0;i--){
            reverse[p]=arr[i];
            p++;
        }

        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i]+" ");
        }
    }
}
