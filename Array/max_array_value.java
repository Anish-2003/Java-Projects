package cli.Array;
import java.util.*;

public class max_array_value {

    static int maxvalue(int arr[]){
        int mx=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>mx){
                mx=arr[i];
            }
        }
        return mx;
    }
    static int Secondmax(int arr[]){
        int mx=maxvalue(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i]==mx){
                arr[i]=Integer.MIN_VALUE;
            }
        }
       int secondMx=maxvalue(arr);
       return secondMx;
    }

    

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no of array:");
        int n=sc.nextInt();

        int arr[] = new int[n];
        System.out.println("enter the array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(" largest element is: " + maxvalue(arr));
        System.out.println("2nd largest element is: " + Secondmax(arr));
        
    }
    
}
