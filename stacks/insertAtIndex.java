package cli.stacks;
import java.util.*;

public class insertAtIndex {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(2);
        st.push(5);
        st.push(10);
        st.push(12);
        st.push(19);
        System.out.println(st);

        Stack<Integer> rt = new Stack<>();
        // while(st.size()>0){
        //     rt.push(st.pop());
        // }
        // st.push(7);
        // while(rt.size()>0){
        //     st.push(rt.pop());
        // }
        // System.out.println(st);
        
       int n=st.size();
       int arr[]=new int[n];
       for(int i=n-1;i>=0;i--){
        arr[i]=st.pop();
       }
       for(int i=0;i<=n-1;i++){
        System.out.print(arr[i] + " ");
        st.push(arr[i]);
       }
       
    }
    
}
