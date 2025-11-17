package cli.Array;
import java.util.*;

public class array_03 {

    static int sum_3No(int arr[],int sum){
        int n=arr.length,ans=0;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n-1;j++){
                for(int k=j+1;k<n-1;k++){
                    if(arr[i]+arr[j]+arr[k]==sum){
                        ans++;
                    }
                }
            }
        }
        return ans;
    }

    static int sumPairs(int arr[],int target){
        int n=arr.length;
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==target){
                    ans++;
                }
            }
        }
        return ans;  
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
        System.out.println("enter the target:");
        int x=sc.nextInt();
        System.out.println("sumPairs is :" + sumPairs(arr, x));
       
        System.out.println("enter the sum:");
        int y=sc.nextInt();
       // System.out.println("sumPairs is :" + sumPairs(arr, x));
        System.out.println("sum of triplates is :" + sum_3No(arr, y));
    }

    
}
