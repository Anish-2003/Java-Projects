package cli.stacks;
import java.util.*;

public class nextGraterElement {

    public static int[] grater(int[] nums){
        int n=nums.length;
        int nge[]=new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while (st.isEmpty()==false && st.peek()<=nums[i%n] ) {
                st.pop();
            }
            if(i<n){
                if(st.isEmpty()== false) nge[i] = st.peek();
                else nge[i]=-1;
            }
            st.push(nums[i%n]);
        }
        return nge;
        
    }  
    public static void main(String[] args) {
        int arr[]={5,7,1,2,6,0};
        int arr2[] = grater(arr);
        System.out.println("the next grater element are:");
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i] + " ");
        }   
    }   
}
