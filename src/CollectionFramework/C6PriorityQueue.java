package CollectionFramework;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;


public class C6PriorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq= new PriorityQueue<>();
        pq.offer(1);
        pq.offer(3);
        pq.offer(0);
        pq.offer(100);
        pq.offer(2);

        System.out.println(pq);
        // while(!pq.isEmpty()){

        // }
        // System.out.println(pq.peek());

        // System.out.println("We are running while loop");
        // int index=0;
        // while(!pq.isEmpty()){
        //     if(index==2)
        //         break;
        //     System.out.println(pq.poll());
        //     index++;
        // }
        // System.out.println("while loop ended");

        List<Integer> bottom2 = new ArrayList<>();
        int index=0;
        while(!pq.isEmpty()){
            if (index==2) 
                break;
            bottom2.add(pq.poll());
            index++;           
        }
    

        System.out.println(bottom2); 
        // For finding Top2 element out of a Pririty queue we will learn it later.
        // System.out.println(pq.poll());
        System.out.println(pq);
    }

}

