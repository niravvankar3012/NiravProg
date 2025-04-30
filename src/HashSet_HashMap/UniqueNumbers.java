package HashSet_HashMap;

import java.util.HashSet;

public class UniqueNumbers {
    public static void main(String[] args) {
        int[] arr={1,1,2,3,3,3,4,4,5,6,8,8};

        HashSet<Integer> hashSet=new HashSet<>();
        HashSet<Integer>duplicate=new HashSet<>();
        for (int i=0;i<arr.length;i++) {
            if (!hashSet.contains(arr[i])){
                hashSet.add(arr[i]);
            }
            else {
                duplicate.add(arr[i]);
            }
        }
        for (int i=0;i<arr.length;i++) {
            if (!duplicate.contains(arr[i])) {
                System.out.println(arr[i]);
                }
        }
    }
}
