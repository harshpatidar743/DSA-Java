package CollectionFramework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class C1ArrayListOps {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        List<Integer> nums = new ArrayList();

        nums.add(10);
        nums.add(20);
        nums.add(30);

          //To print 
        //1
        for(int i: nums){
            System.out.println(i); 
        //print as
        //10
        //20
        //30
        }

        //2
        System.out.println(nums); // print as "[10, 20, 30]"


        //   //replace a element
        // System.out.print("Choose which index and then element with whome you want to replace: ");
        // int replaceIndex = sc.nextInt();
        // int ele=sc.nextInt();

        // System.out.println("Element that got replaced is " + nums.set(replaceIndex, ele)); 
        // //nums.set(1, 200): it will replace the element and returns the previous element at index 1.
        // System.out.println(nums); 

          //Coping a collection into a list
        System.out.println("\nCoping a Collection into a ArrayList");
        List<Integer> nums2 = new ArrayList<>(nums); // u can pass any collection into this list nums2.
        nums2.add(40);
        nums2.add(30);
        System.out.println(nums2);
        System.out.println();
        System.out.println("We are coping a collection to a list later using \"addAll\"");
        //U can also add element of a collection into another later
        nums2.addAll(nums);
        System.out.println(nums2);


          //finding index of elements
        System.out.println("finding index of any 30: "+ nums2.indexOf(30));
        System.out.println("Finding the last index of 30: "+ nums2.lastIndexOf(30));


          //subset of any list
        System.out.print("\nCreating a sublist from nums2 from (1, 5): ");
        List<Integer> nums3 = nums2.subList(1, 5);
        System.out.println(nums3);
        System.out.println("Adding 100 into nums3" );
        nums3.add(100);
        System.out.println("Nums3 = "+nums3);
        System.out.println("Now printing nums2"); // changing into a sublist will also change the list from which it is derived.
        System.out.println(nums2);


        //List Iterator

        System.out.println();
        ListIterator<Integer> ite = nums2.listIterator();

        System.out.println(ite.next());
        System.out.println(ite.next());
        System.out.println(ite.nextIndex());
        System.out.println(ite.previousIndex());
        System.out.println(ite.hasNext());
        System.out.println(ite.previous());
        System.out.println(ite.next());
        System.out.println(ite.next());
        
    }
}
