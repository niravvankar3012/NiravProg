package Arrays;

import java.util.ArrayList;
import java.util.Collections;

//import java.util.*;


public class ArrayFucation {
    public static void main(String[] args) {

        ArrayList<Integer> list=new ArrayList<Integer>();

        // Add elements
        list.add(0);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println(list);

        // Get elements
        int elements= list.get(1);
        System.out.println(elements);

        //Add elements in beetween
        list.add(2,6);
        System.out.println(list);

        //Set elements
        list.set(4,8);
        System.out.println(list);

        //User.Delete elements
        list.remove(5);
        System.out.println(list);

        //size
       int size= list.size();
        System.out.println(size);

        //loop
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i);
        }
        System.out.print(list);

        //Sorting
        Collections.sort(list);
        System.out.println(list);
    }
}
