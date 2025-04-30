package Arrays;

public class CopyEvenAndOddInNewArray {
    public static void main(String[] args) {
        int[] arr={2,4,9,12,19,25,67,45,32,44,66};
        int[] ans=new int[arr.length];
        int j =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==1){
               ans[j]=arr[i];
               j++;
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                ans[j]=arr[i];
                j++;
            }
        }

        for(int i=0;i< ans.length;i++){
            System.out.print(ans[i]+" ");
        }
    }
}
