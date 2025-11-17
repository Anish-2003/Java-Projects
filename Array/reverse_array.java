package cli.Array;

public class reverse_array {

    static int[] reverse(int arr[]){
        int n=arr.length;
        int[] ans=new int[n];
        int i=0;
        for(int j=n-1;j>=0;j--){
            ans[i]=arr[j];
            i++;
        }
        return ans;
    }    

    static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[]={5,8,9,2,0};
        int ans[]=reverse(arr);
        printArray(ans);
    }
}
