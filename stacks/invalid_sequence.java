package cli.stacks;

import java.util.*;

public class invalid_sequence {
    public static boolean isBalance(String str){
        Stack<Character> st = new Stack<>();
        int n=str.length();
        for(int i=0;i<n;i++){
            char ch = str.charAt(i);
            if(ch=='(' || ch=='{' || ch=='['){
                st.push(ch);
            }
            else {
                 if (!st.empty() && ((st.peek()=='(' && ch==')') || (st.peek()=='{' && ch=='}') ||  (st.peek()=='[' && ch==']'))){
                    st.pop();
                 }
                 else {
                    return false;
                 }
            }
        }
        return st.empty();
    }
          
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string:");
        String str = sc.nextLine();
        if(isBalance(str))
        System.out.println("true");
        else
        System.out.println("false");
        
    }
    
    
}
