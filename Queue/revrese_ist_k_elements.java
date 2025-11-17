package cli.Queue;
import java.util.*;

public class revrese_ist_k_elements {
   static Queue<Integer> rev(Queue<Integer> q,int k){
        solve(q,k);
        int s=q.size()-k;
        while(s-->0){
            int x=q.remove();
            q.add(x);
        }
        return q;
   }
   static void solve(Queue<Integer> q,int k){
    if(k==0) return;
    int e=q.remove();
    solve(q,k-1);
    q.add(e);
   }

    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        q.add(2);
        q.add(1);
        q.add(3);
        q.add(6);
        q.add(7);
        q.add(9);
        System.out.println(q);
        int k=4;
        q=rev(q,k);
        while(!q.isEmpty()){
            System.out.print(q.remove() + " ");
        }      
    }
}
    

