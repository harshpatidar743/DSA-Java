package CollectionFramework;

import java.util.ArrayList;
import java.util.List;
import java.util.NavigableSet;
import java.util.Stack;
import java.util.TreeSet;

public class C11_Tree_Set {
    public static void main(String[] args){
        // NavigableSet<C7StudentMarks> treeSet = new TreeSet<>((s1,s2) -> s2.getPhysics() - s1.getPhysics());
        
        // treeSet.add(new C7StudentMarks(88, 83));
        // treeSet.add(new C7StudentMarks(82, 76));
        // treeSet.add(new C7StudentMarks(100, 58));
        // treeSet.add(new C7StudentMarks(72, 85));
        // treeSet.add(new C7StudentMarks(67, 78));
        // treeSet.add(new C7StudentMarks(87, 96));
        // treeSet.add(new C7StudentMarks(67, 88));

        // System.out.println();
        // for(C7StudentMarks x: treeSet){
        //     System.out.println(x+", ");
        // }

        // //Top 3
        // int index=0;
        // System.out.println("Top 3");
        // while(!treeSet.isEmpty()){
        //     if (index==3) {
        //         break;
        //     }
        //     System.out.println(treeSet.pollFirst());
        //     index++;
        // }

        // System.out.println(treeSet);

        // //Bottom 3
        // Stack<C7StudentMarks> bottom3 = new Stack();
        // System.out.println("Last 3");
        // index=0;
        // while(!treeSet.isEmpty()){
        //     if (index==3) {
        //         break;
        //     }
        //     bottom3.push(treeSet.pollLast());
            
        //     index++;
        // }

        // index=0;
        // while(!treeSet.isEmpty()){
        //     if (index==3) {
        //         break;
        //     }
        //     System.out.println(bottom3.pop());
        //     index++;
        // }

        // System.out.println(treeSet);


        NavigableSet<Integer> ts = new TreeSet<>();
        ts.add(3);
        ts.add(7);
        ts.add(0);
        ts.add(1);

        System.out.println(ts); 
        System.out.println("First: "+ts.first());
        System.out.println("Last: "+ts.last());
        System.out.println();
        System.out.println("Ceiling of 1 : "+ ts.ceiling(1));
        System.out.println("Floor of 1   : "+ ts.floor(1));
        System.out.println("Higher of 1  : "+ ts.higher(1));
        System.out.println("Lower of 1   : "+ ts.lower(1));
        System.out.println();
        System.out.println("Ceiling of 2 : "+ ts.ceiling(2));
        System.out.println("Floor of 2   : "+ ts.floor(2));
        System.out.println("Higher of 2  : "+ ts.higher(2));
        System.out.println("Lower of 2   : "+ ts.lower(2));



    }
}
