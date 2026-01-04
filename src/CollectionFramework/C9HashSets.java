package CollectionFramework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class C9HashSets {
    public static void main(String[] args) {
        // List<Integer> nums=new ArrayList<>();
        // nums.add(1);
        // nums.add(2);
        // nums.add(3);
        
        // System.out.println("List: "+ nums);

        // Set<Integer> set1= new HashSet<>(nums);
        // set1.add(1);
        // set1.add(2);
        // set1.add(4);
        
        // System.out.println("set 1: " + set1);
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

        List<C7StudentMarks> stuMarks = new ArrayList<>();

        stuMarks.add(new C7StudentMarks(70, 87));
        stuMarks.add(new C7StudentMarks(92, 76));
        stuMarks.add(new C7StudentMarks(100, 58));
        stuMarks.add(new C7StudentMarks(72, 85));
        stuMarks.add(new C7StudentMarks(87, 96));
        stuMarks.add(new C7StudentMarks(67, 88));

        Set<C7StudentMarks> students= new HashSet<>(stuMarks);
        for(C7StudentMarks x: students){
            System.out.println(x+ ", ");
        }

        
            
        System.out.println(students.contains(new C7StudentMarks(100, 58)));

        //this will return false because in hashSet the values are stored in hash table and we are creating a new object to search for the stored entity. So it goes to new bucket so, we are unable to find the value using this.
        // so we have to Override the equals() and hashcode() of our custom class before using it in hashset.
        //done in C7SudentMarks

        

        //Interview Question: why should we override equals() and HashCode() function





    }
}
