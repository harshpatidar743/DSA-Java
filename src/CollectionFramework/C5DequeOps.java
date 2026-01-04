package CollectionFramework;

import java.util.Deque;
import java.util.ArrayDeque;


public class C5DequeOps {
    public static void main(String[] args) {
        Deque<Integer> deq= new ArrayDeque<>();
        deq.offerFirst(11);
        deq.offerFirst(22);
    
        System.out.println(deq); // prints: 22, 11

        deq.offerLast(33); // our current queue: 22, 11, 33
        System.out.println(deq.pollFirst()); // removes first: 22. Our remaining queue is : 11, 33
        System.out.println(deq.peekFirst());
        System.out.println(deq.peekLast());
        System.out.println(deq);
    }
}
