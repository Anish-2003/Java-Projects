package cli.stacks;

import java.util.Stack;

public class stack_reverse {

public static void displayReverse(Stack<Integer> st){
    if(st.size()==0) return;
    int top=st.pop();
    System.out.print(top + " ");
    displayReverse(st);
    st.push(top);
}
 public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();
        st.push(2);
        st.push(5);
        st.push(10);
        st.push(12);
        st.push(19);
        displayReverse(st);
        
    }
    
}
