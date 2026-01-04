package CollectionFramework;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class C8Top3Student {
    public static void main(String[] args) {
        /*
        // PriorityQueue<Integer> stuMarks = new PriorityQueue<>(new C8Top3MarksComparator()); 
        //OR
        PriorityQueue<Integer> stuMarks = new PriorityQueue<>((a,b)-> b-a); 
        //the task we are doing with the class 'C8Top3MarksComparator()' we can do it directly, we can also call them lambas.

        //new C8Top3MarksComparator(): This is our comparator here which is a replacement of comparable. This comparator can allow any order of our choice.
        // here in above line we have ordering by both "Integer" class and out custom "Comparator" class.
        // Comparable -> Natural Ordering: whatever order the class is implementing.
        // Comparator -> Total Ordering: whatever ordering you are passing to a PriorityQueue as a Comparator. 
        stuMarks.offer(96);
        stuMarks.offer(82);
        stuMarks.offer(68);
        stuMarks.offer(88);
        stuMarks.offer(93);

        List<Integer> top3 = new ArrayList<>();
        int index = 0;
        while (!stuMarks.isEmpty()) {
            if (index == 3)
                break;
            top3.add(stuMarks.poll());
            index++;
        }
        System.out.println(top3);

        */
        List<C7StudentMarks> marks = new ArrayList<>();
        marks.add(new C7StudentMarks(79, 89));
        marks.add(new C7StudentMarks(90, 56));
        marks.add(new C7StudentMarks(89, 79));
        marks.add(new C7StudentMarks(74, 72));
        marks.add(new C7StudentMarks(97, 90));
        marks.add(new C7StudentMarks(100, 85));

        PriorityQueue<C7StudentMarks> pq= new PriorityQueue<C7StudentMarks>((s1,s2)-> 
        {
            System.out.println("Comparator's compareTo is called...");
            return s2.getMaths() - s1.getMaths();

        });
        
        //Here natural ordering is done by C7Top3Maths i.e., comparable and
        //and Total ordering is done by (s1,s2)-> s2.getMaths() - s1.getMaths() i.e., comparator.
        //ALWAYS REMEMBER: a comparator will always override a comparable.
        for(C7StudentMarks sm: marks){
            pq.add(sm);
        }
        
        List<C7StudentMarks> top3 = new ArrayList<>();
        int index=0;
        while(!pq.isEmpty()){
            if (index==3) {
                break;
            }
            top3.add(pq.poll());
            index++;
        }

        System.out.println(marks);
        System.out.println(top3);
        System.out.println(pq);

    }
}


// Task: create a custom class to store students name with thier maths marks and print the name of top 3 students with thier name.