package cli.stacks;
import java.util.*;

public class stacksCreation {
    public static void main(String[] args) {
        
        Stack<Integer> st = new Stack<>();
        st.push(2);
        st.push(5);
        st.push(10);
        st.push(12);
        st.push(19);
        System.out.println(st.size());
        System.out.println(st);
        st.pop();
        System.out.println(st);
        System.out.println(st.size());
        System.out.println(st.peek());
        while(st.size()>1){
            st.pop();
        }
    System.out.println(st.peek());

    }
    
}
