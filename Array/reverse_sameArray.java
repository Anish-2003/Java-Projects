package cli.Array;

public class reverse_sameArray {

    static void swap(int[] arr,int i,int j){
       int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    static void reverse(int[] arr){
        int i=0,j=arr.length-1;
        while(i<j){
            swap(arr,i,j);
            i++;
            j--;
        }
    }
    static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");

        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[]={3,9,0,5,2,3,7};
        reverse(arr);
        printArray(arr);
    }
    
}
