package cli.Binary_search;

public class search_in2D {

    static boolean searchMatrix(int arr[][],int target){
        int n = arr.length;int m=arr[0].length;
        int st=0,end=n*m-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            int midElt=arr[mid/m][mid%n];
            if(midElt==target) return true;
                if(target<midElt) {
    end= mid-1;
 }
 else {
    st=mid+1;
 }
    }
    return false;
}
    public static void main(String[] args) {
        int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        System.out.println(searchMatrix(arr,18 ));
        
    }
    
}
