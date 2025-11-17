package cli.Binary_search;

public class istOccurance {

    static int firstOcc(int arr[],int val){
        int n=arr.length;
        int beg=0,end=n-1;
        int fo=-1;
        while(beg<=end){
            int mid =(beg+end)/2;
            if(val==arr[mid]){
               fo=mid;
               end=mid-1;
            }
            else if(val<arr[mid]){
                end=mid-1;
            }
            else{
                beg=mid+1;
            }
        }
        return fo;
    }
    public static void main(String[] args) {
        int arr[]={5,5,5,5,6,7,9,10};
        int val=5;
        System.out.println(firstOcc(arr, val));
    }
    
}
