package cli.HASHMAP;

import java.util.*;

public class Basics_Map {

    static void HashMethods(){

        //create hashmap
        Map<String,Integer> mp = new HashMap<>();

        //add elements
        mp.put("Aakash", 22);
        mp.put("Yash", 30);
        mp.put("Nikki",19);

        //get elements
        System.out.println(mp.get("Yash"));
        System.out.println(mp.get("Aakash"));

        //update elements
        mp.put("Nikki",23);
        System.out.println(mp.get("Nikki"));

        //remove elements
        mp.remove("Aakash");
        System.out.println(mp.get("Aaksh"));

        //get element if exist
        System.out.println(mp.containsKey("Aakash"));
        System.out.println(mp.containsKey("Yash"));

        //add element if keys are not present
        mp.putIfAbsent("Riya", 18);
        mp.putIfAbsent("Yash", 45);
        mp.putIfAbsent("Priya", 28);
        //print all keys
        System.out.println(mp.keySet());

        //all values
        System.out.println(mp.values());

        //all entry set
        System.out.println(mp.entrySet());

        //traversal
        System.out.println();
        for(var e : mp.entrySet()){
            System.out.printf("age of %s is %d\n",e.getKey(),e.getValue());
        }



    }
    
    public static void main(String[] args) {
        HashMethods();
    }
}
