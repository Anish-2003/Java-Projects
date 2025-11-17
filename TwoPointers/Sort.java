package cli.TwoPointers;

import java.util.Scanner;

public class Sort {

     static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

     static void Swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    static void reverse(int arr[]){
        int n=arr.length;
        int i=0,j=n-1;
        while(i<=j){
            Swap(arr,i,j);
            i++;j--;
        }
    }

    //sorted 0s and 1s in a single loop
    // public static void  Sort(int arr[]){
    // int n=arr.length;
    // int left =0 ,right = n-1;
    // while(left<right){
    //     if(arr[left]==1 && arr[right]==0){
    //         Swap(arr,left,right);
    //         left++;
    //         right--;
    //     }
    //     if(arr[left]==0){
    //         left++;
//         }
//         if(arr[right]==1){
//             right--;
//         }
//     }
// }

//sorted even no in begining and odd no in end
static void sort(int arr[]){
    int n=arr.length;
    int i=0,j=n-1;
    while(i < j) {
        if(arr[i]%2 != 0 && arr[j]%2 == 0){
            Swap(arr,i,j);
            i++;
            j--;
        }
        if(arr[i]%2==0) i++;
        if(arr[j]%2 != 0) j--;
    }
}

//sorted square of numbers in non decresing with non decresing input
     static int[] sortSquares(int arr[]){
        int n = arr.length;
        int i=0,j=n-1;
        int[] ans = new int[n];
        int k = 0;

        while(i <= j) {
            if(Math.abs(arr[i]) > Math.abs(arr[j])){
                ans[k++] = arr[i] * arr[i];
                i++;
            }
            else{
                ans[k++] = arr[j] * arr[j];
                j--;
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
        
        //sort(arr);
        int[] ans = sortSquares(arr);
        System.out.println("after sorting: ");
        reverse(ans);
        printArr(ans);
    }
}
