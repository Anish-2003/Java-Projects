package cli.HashSet;
import java.util.*;


public class Basics {
    public static void main(String[] args) {
        
        HashSet<Integer> set = new HashSet<>();
        //inserting
        set.add(2);
        set.add(5);
        set.add(8);
        set.add(2);
        System.out.println(set);
        System.out.println(set.size());

        if(set.contains(2)){
            System.out.println("set contain 2");
        }

        System.out.println(set.remove(5));
        System.out.println(set);

        Iterator it = set.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
       
    }
}

