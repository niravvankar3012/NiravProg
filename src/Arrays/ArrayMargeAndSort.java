package Arrays;

import java.util.Arrays;

public class ArrayMargeAndSort {
    public static void main(String[] args) {
        int[]arr1={1,4,5,7,8,9};
        int[]arr2={2,3,6,10,11,12};

        int n1=arr1.length;
        int n2= arr2.length;

        int[] arr3=new int[n1+n2];
        int k=0,i=0,j=0;

        while (i<n1 && j<n2){
            if (arr1[i]<arr2[j]){
                arr3[k]=arr1[i];
                i++;
            }
            else {
                arr3[k]=arr2[j];
                j++;
            }
            k++;
        }
        while (i<n1){
            arr3[k]=arr1[i];
            i++;
            k++;
        }
        while (j<n2){
            arr3[k]=arr2[j];
            j++;
            k++;
        }
        System.out.println(Arrays.toString(arr3));
    }
}
