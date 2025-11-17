package cli.HASHMAP;
import java.util.*;

public class MaxFreq {
    public static void main(String[] args) {
        int arr[] = {1,2,4,1,5,2,1,8,2,3,4,1};
         Map<Integer,Integer> freq = new HashMap<>();
        for(int el : arr){
            if(!freq.containsKey(el)){
                freq.put(el,1);
            }
            else{
                freq.put(el,freq.get(el)+1);
            }
        }
        System.out.println(freq.entrySet());
        int MaxFreq=0,ansKey = -1;
        for(var e:freq.entrySet()){
            if(e.getValue()>MaxFreq){
                MaxFreq= e.getValue();
                ansKey = e.getKey();
            }
        }
        System.out.println( " the max freq of the array is: "+ ansKey + " with freq "+ MaxFreq);
    }
}
