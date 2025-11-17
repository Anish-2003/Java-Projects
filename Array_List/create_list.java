package cli.Array_List;

import java.util.ArrayList;

public class create_list {
    public static void main(String[] args) {
        
        Integer in = Integer.valueOf(04);
        System.out.println(in);

        Float f = Float.valueOf(2.5f);
        System.out.println(f);

        //add element:

        ArrayList<Integer> l1= new ArrayList<>();
        l1.add(4);
        l1.add(5);
        l1.add(7);
        l1.add(12);

        //add at perticuler index:
        l1.add(1,6);

        //set perticuler value at index:
        l1.set(2,0);
        
        //remove at index value:
        l1.remove(3);

        //remove perticuler value:
        l1.remove(Integer.valueOf(12));

        boolean ans = l1.contains(Integer.valueOf(15));
        System.out.println(ans);
        // for(int i=0;i<l1.size();i++){
        //      System.out.println(l1.get(i));
        // }
        System.out.println(l1);

        }
    }
    

