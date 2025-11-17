package cli.Array_List;
import java.util.ArrayList;
import java.util.Collections;

public class reverse_List {

    static void printReverse(ArrayList<Integer> list){
    Integer i =0,j=list.size()-1;
        while(i<j){
            Integer temp = Integer.valueOf(list.get(i));
            list.set(i,list.get(j));
            list.set(j,temp);
            i++;
            j--;
        }

    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(8);
        list.add(10);
        list.add(11);
        list.add(3);
        System.out.println(list);
        //printReverse(list);
        Collections.reverse(list);
        System.out.println("reverse list is:" + list);
        Collections.sort(list);
        System.out.println("acending order list is:" + list);
        Collections.sort(list,Collections.reverseOrder());
        System.out.println("decending order list is:" + list);
       
        ArrayList<String> l1 = new ArrayList<>();
        l1.add("welcome");
        l1.add("to");
        l1.add("vs");
        l1.add("code");
        Collections.reverse(l1);
        System.out.println(l1);
        Collections.sort(l1);
        System.out.println(l1);
        
    }
    
}
