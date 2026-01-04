package CollectionFramework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class C14_Sorting_Array_and_List {
    public static void main(String[] args) {
        Integer ar[] = new Integer[] {1,3,9,5,3,2,5,7,4,1};
        // Arrays.sort(ar);
        for(int x:ar)
            System.out.println(x);

        List<Integer> alst= Arrays.asList(ar);
        // List<Integer> alst= new ArrayList<>();
        // alst.add(2);
        // alst.add(4);
        // alst.add(7);
        // alst.add(1);
        // alst.add(5);
        // alst.add(3);
        // alst.add(2);
        Collections.sort(alst);
        System.out.println(alst);

        //Not really used in interviews
        int x= Collections.binarySearch(alst, 8); //If key not found then: x = -(insertion point) -1;
        System.out.println(x);

        //upperbound and lower bound binary search is used and important.
    }
}
