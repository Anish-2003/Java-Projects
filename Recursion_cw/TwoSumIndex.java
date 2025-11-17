package cli.Recursion_cw;

public class TwoSumIndex {

    static int[] findIndices(int arr[],int target ,int i,int j){
        if(i>=arr.length-1){
            return new int[] {-1,-1};
        }
        if(j>=arr.length){
            return findIndices(arr, target, i+1, i+2);
        }
        if(arr[i]+arr[j]==target){
            return new int[] {i,j};
        }
        return findIndices(arr, target, i, j+1);

    }

    public static void main(String[] args) {

        int arr[]={2,4,8,3,9,7};
        int target = 11;
        int result[] = findIndices(arr, target,0,1);

        if(result[0]!=-1){
            System.out.println("indices :" + result[0] + " and " + result[1]);
        }
        else{
            System.out.println("no such indices");
        }

        
    }
    
}
