package CollectionFramework;

import java.util.Queue;
import java.util.Stack;
import java.util.LinkedList;
import java.util.List;

public class C4QueueAndStack {
    public static void main(String[] args) {
        Queue <Integer> que= new LinkedList<>();
        que.offer(10);
        que.offer(20);
        que.offer(30);
        que.add(40);

        System.out.println(que);
        for(int x: que){
            System.out.print(x+ " ");
        }
        System.out.println();
        System.out.println(que.peek());
        System.out.println(que.poll());
        System.out.println(que.peek());
        System.out.println(que.remove());
        System.out.println(que.peek());
        System.out.println(que.isEmpty());


        Stack <Integer> stk= new Stack<>();

        stk.push(100);
        stk.push(200);
        stk.push(300);

        while (!stk.isEmpty()) {
            System.out.println(stk.peek());
            stk.pop();
        }
    }
}
