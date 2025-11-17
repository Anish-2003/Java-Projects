package cli.stacks;
import java.util.*;

public class moveStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
           
        System.out.println("enetr size of stack:");
        int n=sc.nextInt();
        System.out.println("enter elements:");
        for(int i=1;i<=n;i++){
            int x=sc.nextInt();
            st.push(x);
        }
        System.out.println(st);  

        Stack<Integer> rt = new Stack<>();
        while(st.size()>0){
            rt.push(st.pop());
        }
       // System.out.println(rt);

        Stack<Integer> t = new Stack<>();
        while(rt.size()>0){
            t.push(rt.pop());
        }
        System.out.println(t);
    } 
}
