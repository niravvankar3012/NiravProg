package HashSet_HashMap;

import java.util.HashSet;

public class PairWithGivenSum {
    public static void main(String[] args) {
        int[] arr={9,1,0,5,15};
        int sum= 15;

        HashSet<Integer>hashSet=new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            int diff=sum-arr[i];
            if (hashSet.contains(diff)){
                System.out.println("Present");
                return;
            }
            else {
                hashSet.add(arr[i]);
            }
        }
        System.out.println(" Not Present");
    }
}
