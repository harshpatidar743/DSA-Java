package CollectionFramework;

import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;

public class C13_Tree_Map {
    public static void main(String[] args) {
        NavigableMap <Integer, String> tmap = new TreeMap<>();               //Comparable:  It is using Natural Ordering 
        // NavigableMap <Integer, String> tmap = new TreeMap<>((a,b)-> b-a); //Comparator:  It is using TOTAL ordering 
        tmap.put(26, "Mukku");
        tmap.put(02, "Harsh");
        tmap.put(27, "Arpit");

        //Printing a Tree map
        System.out.println(tmap);

        //printing or Interating using the EntrySet
        Set<Map.Entry<Integer, String>> tset = tmap.entrySet();
        for(Map.Entry<Integer, String> kv : tset)
            System.out.println(kv.getKey() +" "+ kv.getValue());


        System.out.println(tmap.size());
        System.out.println(tmap.pollLastEntry());
        System.out.println(tmap);

        System.out.println("0" + tmap.floorEntry(3).getKey() + tmap.ceilingEntry(3).getKey());
    }
}
