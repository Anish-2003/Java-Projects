package cli.Binary_search;

public class BSearch_iterative {

    static boolean binarySearch(int arr[],int target){
        int n=arr.length;
        int beg=0,end=n-1;
        while(beg<=end){
            int mid=(beg+end)/2;
            if(target==arr[mid]){
                return true;
            }
            else if(target<arr[mid]){
                   end=mid-1;
            }
            else{
                beg=mid+1;
            }
        }
        return false;
    }

    static int Binarysearch(int arr[],int target){
        
        int n = arr.length;
        int beg=0,end=n-1;
       
        while(beg<=end){ 
            int mid = (beg+end)/2;
            if(target==arr[mid]){
                return mid;
            }
            else if(target<arr[mid]){
                end=mid-1;
            }
            else {
                beg=mid+1;
            }
            
        }
        return -1;

    }
    public static void main(String[] args) {
        int arr[]={2,7,8,9,10};
        int target = 10;
        int result=Binarysearch(arr, target);
        if(result==-1){
            System.out.println("element does not exist:");
        }
        else
      //  System.out.println(binarySearch(arr, target));
        System.out.println("element is present at:" + "index " + result);
        
    }
    
}
