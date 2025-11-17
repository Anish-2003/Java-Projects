package cli.TwoPointers;

public class removeDuplicate {

    public static int RemoveDuplicate(int arr[]){
        int n=arr.length;
        int ans[]=new int[n];
        if(n==0 || n==1){
            return n;
        }
       
       int j=0;
       for(int i=0;i<n;i++){
        if(arr[i] != arr[j]){
            j++;
            arr[j]=arr[i];
        }
    }
    return j+1;
        
    }
    public static void main(String[] args) {
       int arr[] = {1,1,2,3,3,4,4,5,6,6};
       
       int n = 0;
       int ans[] = new int[n];
            System.out.println("after removing duplicate elements:");
            for(int i=0;i<n;i++){
                System.out.print(ans[i] + " ");
            }
    }
}
