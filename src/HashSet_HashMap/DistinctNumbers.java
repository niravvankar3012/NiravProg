package HashSet_HashMap;

import java.util.HashSet;

public class DistinctNumbers {
    public static void main(String[] args) {
        int[] arr={1,1,2,3,3,3,4,4,5,6,8,8};

        HashSet<Integer> hashset= new HashSet<>();

        for (int i=0;i< arr.length;i++){
            hashset.add(arr[i]);
        }
        System.out.println(hashset);
    }
}
