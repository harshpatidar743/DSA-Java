package CollectionFramework;

public class C7StudentMarks implements Comparable<C7StudentMarks> {
    private int physics;
    private int maths;

    public String toString(){
        return "StudentMarks [maths=" + maths + ", physics=" + physics + "]";
    }

    public int getMaths(){
        return maths;
    }

    public int getPhysics(){
        return physics;
    }

    public C7StudentMarks(int maths, int physics){
        this.maths= maths;
        this.physics= physics;
    }

    //Comparable Interface
    public int compareTo(C7StudentMarks o){
        /*
            current object < other object 
                return -1;
            current object > other object
                return 1;
            current object == other object 
                return 0;
        */
        // if(this.maths< o.maths)
        //     return -1;
        // if(this.maths > o.maths)
        //     return 1;
        // if(this.maths > o.maths)
        //     return 0;

        //The above 6 lines of code can be replaced with the single line of code written below.
        System.out.println("Comparable, compare to is called");
        return o.maths - this.maths;
    }

    //For C9HashSet Question
    public int hashCode(){
        final int prime = 31;
        int result =1;
        result= prime* result + maths;
        result= prime* result + physics;
        return result;
    }

    public boolean equals(Object obj){
        if (this == obj) 
            return true;
        if (obj == null) 
            return false;
        if (getClass() != obj.getClass()) 
            return false;
        C7StudentMarks other = (C7StudentMarks) obj;
        if (maths!= other.maths)      
            return false;
        if (physics != other.physics) 
            return false;
        return true;
        
        
    }

}
