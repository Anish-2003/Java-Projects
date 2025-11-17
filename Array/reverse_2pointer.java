package cli.Array;

import java.util.Scanner;

public class reverse_2pointer {

    static void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    static void printArray(int arr[]){
        int n= arr.length;
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        System.out.println();
    }

    static void reverse(int arr[]){
        int zeroes=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                zeroes++;
            }
        }
        
        for(int i=0;i<n;i++){
            if(i<zeroes){
                arr[i]=0;
            }
            else{
                arr[i]=1;
            }
        }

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
        reverse(arr);
        printArray(arr);
    }
    
}
