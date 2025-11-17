package cli.Array;
import java.util.*;

 class prefix_array {

   static int[] prefixSum(int arr[]){
  // static int[] suffixSum(int arr[]){
        int n= arr.length;
        int prex[]=new int[n];
        prex[0]=arr[0];
        for(int i=1;i<n;i++){

            prex[i]=arr[i-1]+arr[i];
        }
        return prex;
    }

    static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int prex[]=prefixSum(arr);
        printArray(prex);

    }
    
}
