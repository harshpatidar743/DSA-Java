package CollectionFramework;// package Iterators;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class C7StudentsMarksPrint {
    public static void main(String[] args){

        //We want to print the top3 students according to the maths marks.
        List<C7StudentMarks> stuMarks= new ArrayList<>();
        stuMarks.add(new C7StudentMarks(70, 87));
        stuMarks.add(new C7StudentMarks(92, 76));
        stuMarks.add(new C7StudentMarks(100, 58));
        stuMarks.add(new C7StudentMarks(72, 85));
        stuMarks.add(new C7StudentMarks(87, 96));
        stuMarks.add(new C7StudentMarks(67, 88));

        PriorityQueue<C7StudentMarks> student= new PriorityQueue<>(stuMarks); //passing stuMarks into student PriorityQueue

        List<C7StudentMarks> top3= new ArrayList<>();
        int index=0;
        while(!student.isEmpty()){
            if (index==3)  
                break;
            top3.add(student.poll());
            index++;
        }

        System.out.println(top3);
    }
}
