package cli.Recursion_cw;

public class abcv {
    static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i] + " ");
        }
    }

    static void merge(int arr[],int l,int mid,int r){
        
        int n1=mid-l+1;
        int n2=r-mid;

        int left[] = new int[n1];
        int right[] = new int[n2];

       
        for(int i=0;i<n1;i++) left[i]=arr[l+i];
        for(int j=0;j<n2;j++) right[j]=arr[mid+j+1];
        int i,j,k;
        i=0;
        j=0;
        k=l;

        while(i<n1 && i<n2){
            if(left[i] <= right[j]){
            arr[k]=left[i];
          i++;
        }
        else
        {
            arr[k]=right[j];
            j++;
        }
       k++; 
    }
    while(i<n1){
        arr[k]=left[i];
    i++;
    k++;
    }
    while(j<n2){
        arr[k++]=right[j++];
        j++;
        k++;
    }
    
}

    
    static void mergeSort(int arr[],int l,int r){
        if(l<r) return;
        int mid = (l+r)/2;
       mergeSort(arr, l, mid);
       mergeSort(arr, mid+1, r);
        merge(arr, l, mid, r);     
         
}

    public static void main(String[] args) {
        int arr[]={3,8,1,5,0,7};
        int n=arr.length;
    
        System.out.println("input array");
        printArray(arr);
       mergeSort(arr,0,n-1);
        System.out.println("after sort array");
       printArray(arr);
        
    
    }
}
