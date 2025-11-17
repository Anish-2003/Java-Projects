package cli;
import java.util.Scanner;

public class sorting_userInput {

    public static void printArray(int arr[]) {
        int n = arr.length;
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("enter the no of element in the array :");
       int num = sc.nextInt();
       int arr[] = new int[num];
       System.out.println("enter all elements :");

       for(int i=0;i<num;i++){
        arr[i]=sc.nextInt();
       }
       int temp;

       for(int i=0;i<num-1;i++){
           for(int j=0;j<num-i-1;j++){

               if(arr[j]>arr[j+1]){
           
                       temp=arr[j];
                       arr[j]=arr[j+1];
                       arr[j+1]=temp;
               }
            }
        }
        System.out.println("element after sorting: ");
        printArray(arr);
    }
}
    

