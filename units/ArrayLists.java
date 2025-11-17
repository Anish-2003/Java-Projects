package cli.units;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayLists {
    public static void main(String[] args) {
        ArrayList<Integer>list= new ArrayList<Integer>();
        ArrayList<String>list2 = new ArrayList<String>();
        ArrayList<Boolean>list3 = new ArrayList<Boolean>();

        //add elements
        list.add(5);
        list.add(8);
        list.add(4);
        list.add(1);

        System.out.println(list);

        //to get an element

       int element =list.get(0);
        System.out.println(element);

        //add element

        list.add(1,2);
        System.out.println(list);

        //delete element

        list.remove(2);
        System.out.println(list);

        //set element

        list.set(0,9);
        System.out.println(list);

        //size of list
        int size=list.size();
        System.out.println(size);

        //sorting list

        //list.add(0);
        Collections.sort(list);

    }
}
