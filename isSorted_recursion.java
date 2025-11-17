package cli;

public class isSorted_recursion {
    public static boolean checkIfIncreasing(int arr[],int index){
        if(index==arr.length-1){
            return true;
        }
        if(! checkIfIncreasing(arr,index+1)){
            return false;
        }
        return arr[index]<arr[index+1];
    }

    public static void main(String[] args) {
        int arr1[]={1,2,3,4,5};
        int arr2[]={1,8,9};

        if(checkIfIncreasing(arr2,0)){
            System.out.println("strictly increasing ");
        }else{

        
            System.out.println("not strictly increasing:");
        }
    }
}
