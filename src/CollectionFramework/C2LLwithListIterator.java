package CollectionFramework;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class C2LLwithListIterator {
    public static void main(String[] args){
        List<Integer> lk= new LinkedList<>();

        //Linked list implements all the fuctions used in array list because that all are part of List Interface.
        lk.add(10);
        lk.add(20);
        lk.add(30);


        //List Iterator
        ListIterator<Integer> ite = lk.listIterator();

        System.out.println(ite.next()); // 10: t will print the current and then it increments the cursor
        System.out.println(ite.next()); //20: It will also do the same
        System.out.println(ite.previous()); //20: But this willl firstly decrement the curson and then it prints the current.

        System.out.println(lk);

    }
}
