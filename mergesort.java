package cli;

public class mergesort {
   
    public static void divide(int arr[],int sIndx,int eIndx) {//sIndx=starting index and eIndx= ending index
        if(sIndx>=eIndx){
            return;
        }

        int mid = (sIndx+eIndx)/2;
        divide(arr,sIndx,mid);
        divide(arr,mid+1,eIndx);
        conquer(arr,sIndx,mid,eIndx);

        
    }
    public static void conquer(int arr[],int sIndx,int mid,int eIndx) {
        int merged []= new int[eIndx-sIndx+1];
        int Index1=sIndx;
        int Index2 = mid+1;
        int x=0;
        while(Index1<=mid && Index2<=eIndx){
            if(arr[Index1]<=arr[Index2]){
                merged[x]=arr[Index1];
                x++;
                Index1++;
            }
            else{
                merged[x]=arr[Index2];
                x++;Index2++;
            }
        }
        while(Index1<=mid){
           merged[x]=arr[Index1];
           x++;Index1++;
        }
        while(Index2<=eIndx){
           merged[x]=arr[Index2];
           x++;Index2++;
        }
        for(int i=0,j=sIndx;i<merged.length;i++,j++){
            arr[j]=merged[i];
        }

    }
    public static void main(String[] args) {
        int arr[]={10,8,2,1,9};
        int n= arr.length;
        System.out.println("given array is :");
        divide(arr,0,n-1);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
