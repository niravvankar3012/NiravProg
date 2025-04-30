package HashSet_HashMap;

import java.util.HashMap;
import java.util.HashSet;

public class ArrayIsSubsetOfAnotherArray {
    public static void main(String[] args) {
        int[]arr={1,2,2,3,4,5,5,5,6,8,8};
        HashSet<Integer>set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }
        int[] arr2={2,4,8};
        for (int i:arr2){
            if (!set.contains(i)){
                System.out.println("not sabset");
                return;
            }
        }
        System.out.println(" sabset");
    }
}
