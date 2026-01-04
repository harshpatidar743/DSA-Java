package CollectionFramework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class C10LinkedHashSet {
    public static void main(String[] args) {
        List<Integer> nums=new ArrayList<>();
        nums.add(1);
        // nums.add(6);
        // nums.add(3);
        
        System.out.println("List: "+ nums);

        Set<Integer> hs= new HashSet<>(nums);
        hs.add(1);
        hs.add(8); 
        hs.add(7);

        //LinkedHashSet is the extention of Hash Set but it mentains the order of insertion of elements.
        Set<Integer> lhs= new LinkedHashSet<>(nums);
        lhs.add(1);
        lhs.add(8);
        lhs.add(7);
        
        

        System.out.println("HashSet: " + hs);

        for(int x: hs){
            System.out.print(x+",");
        }
        System.out.println();

        System.out.println("Linked HS: " + lhs);

        for(int x: lhs){
            System.out.print(x+",");
        }
        // set1.remove(4);
        // System.out.println("Set 1 after removing 4: " + set1);

        // Set<Integer> set2= new HashSet<>();
        // set2.add(2);
        // set2.add(3);
        // set2.add(4);

        // System.out.println("Set2: "+set2);

        // set1.retainAll(set2); //intersection
        // System.out.println("set 1: " + set1);
        // System.out.println("Set2: "+set2);

        // set1.add(1);
        // System.out.println("Set 1 after aagain adding 1:"+ set1);

        // set2.removeAll(set1); //difference
        // System.out.println("set 1: " + set1);
        // System.out.println("Set2: "+set2);

        // set2.addAll(set1); //union
        // System.out.println("set 1: " + set1);
        // System.out.println("Set2: "+set2);

        // set2.add(7);
        // set2.add(9);
        // set2.add(5);
        // System.out.println("set 2: " + set2);

    }
}
