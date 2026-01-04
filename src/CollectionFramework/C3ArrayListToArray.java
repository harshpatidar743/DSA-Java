package CollectionFramework;

import java.util.ArrayList;
import java.util.List;

public class C3ArrayListToArray {
    public static void main(String[] args){
        List<Integer> alist = new ArrayList<>();
        alist.add(10);
        alist.add(20);
        alist.add(30);

        Integer [] arr=  alist.toArray(new Integer[0]);
        for(int x: arr)
            System.out.println(x+ " ");

        // Integer [] arr=  (Integer[]) alist.toArray();
        // for(int x: arr)
        //     System.out.println(x+ " ");
    }
}
