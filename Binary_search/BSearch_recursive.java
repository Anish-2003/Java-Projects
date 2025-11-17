package cli.Binary_search;


public class BSearch_recursive {

    // static boolean binarysearch(int arr[],int val,int beg,int end){
    //     int n=arr.length;
    //      beg=0;
    //      end=n-1;
    //     if(beg>end){
    //         return false;
    //     }
    //     int mid=(beg+end)/2;
    //     if(val==arr[mid]){
    //         return true;
    //     }
    //     else if (val>arr[mid]){
    //         return binarysearch(arr, val,mid+1,end);
    //     }
    //     else{
    //         return binarysearch(arr, val, beg, mid-1);
    //     }
    // }

    static int BINARYsearch(int arr[],int val,int beg,int end){
      
        if(end>=beg){
        int mid=beg+(end-beg)/2;
        if(arr[mid]==val){
            return mid;
        }
         if(arr[mid]>val){
         return BINARYsearch(arr, val, beg, mid-1);
         }
         else{
             return BINARYsearch(arr, val, mid+1, end);
         }
    }
    return -1;
    }
    public static void main(String[] args) {
       // BSearch_recursive ob = new BSearch_recursive();
        int arr[]={1,2,4,6,8,9};
        int n=arr.length-1;
        int val=8;
       
       //System.out.println( binarysearch(arr, val, 0, n-1));
        int result = BINARYsearch(arr, val,0, n-1);
        if(result==-1){
            System.out.println("does not exist");
        }
        else
        System.out.println("index is:" + result);
    }
    
}
