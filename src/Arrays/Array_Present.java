package Arrays;
import java.util.*;

public class Array_Present {
    public static void main(String[] args) {
        int[] arr = {10,4,15,24,21,50};
        int d = 4;
        for (int i=0; i< arr.length; i++){
            if (arr[i] == d){
                System.out.println("present");
                return;
            }
        }
        System.out.println("not present");
    }
}
