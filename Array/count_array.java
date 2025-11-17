package cli.Array;
import java.util.Scanner;

class count_array{

    static boolean sort(int arr[]){
        boolean check=true;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){
                check=false;
                break;
            }
        }
        return check;
    }

    static int lastOcuurence(int arr[],int x)
{
    int lastIndex=-1;
    for(int i=0;i<arr.length;i++){
        if(arr[i]==x){
            lastIndex=i;
        }
    }
    return lastIndex;
}   
   static int countOccurance (int[] arr,int x) {
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                count++;
            }
            
        }
        return count;
     }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array:");
        int n=sc.nextInt();

        int[] arr=new int[n];
        System.out.println("enter the array elements:");
        for(int i=0; i < arr.length; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter x :");
        int x=sc.nextInt();
        System.out.println("count is :" + countOccurance(arr, x));
       System.out.println("last occurance is:" + lastOcuurence(arr, x));
      System.out.println("is sorted " + sort(arr));

    }
}
