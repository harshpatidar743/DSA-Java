package CollectionFramework;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class C12_Harsh_Map {
    public static void main(String[] args){

        //Creating a Map
        Map<String, Integer> map = new HashMap<>();

        map.put("Harsh", 02);
        map.put("Shraddha", 25);
        map.put("Samarth", 15);
        map.put("Kapil", 22);
        map.put("shital", 15);
        map.put("Mukku", 26);
        map.put("Pawan", 22);


        // System.out.println(map.getOrDefault("Samarth", 0));
        System.out.println(map.get("Shraddha")); //May run into an exception.
        // System.out.println(map.getOrDefault("Shraddha", 0));
        
        // System.out.println(map.containsKey("Harsh"));
        // map.remove("shital");
        // System.out.println(map.containsKey("shital"));

        //Creating a Adjacency List
        Map<Integer , List<Integer>> adj = new HashMap<>();
        
        if(adj.get(1) == null)
            adj.put(1, new ArrayList<>());
        adj.get(1).add(2);
        adj.get(1).add(5);

        //this three line of code firstly checks the key is present or not, if not then it adds a key and arraylist attached to it and then we can add values to the List. And if the key is already present then directly adds the integer to the list
        //Or 
        //We do the same task with just one line check, create and add values.

        adj.computeIfAbsent(1,f -> new ArrayList<>()).add(3);
        adj.get(1).add(6);
        adj.computeIfAbsent(2,f -> new ArrayList<>()).add(4);
      
        System.out.println(adj.get(1));
        // System.out.println(adj.get(2));

        // Iterating over a MAP

        //EntrySet: For both <Keys, Values>
        Set<Map.Entry<String, Integer>> EntrySet= map.entrySet();
        for (Map.Entry<String, Integer> entries : EntrySet)
            System.out.println(entries.getKey() +" "+ entries.getValue());
        System.out.println();

        //For only Keys
        Set<String> keys= map.keySet();
        for(String key: keys)
            System.out.println(key);

        //For values (Direct method)
        System.out.println(map.values());


    }
}
