package cli;

public class sorting {

    public static void printArray(int arr[]) {
        int n = arr.length;
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        
    }
    public static void main(String[] args) {
        int arr[]={6,9,2,3,5,1};
        int n = arr.length;
       // int temp;
//BubbleSort...
        // for(int i=0;i<n-1;i++){
           // for(int j=0;j<n-i-1;j++){

               // if(arr[j]>arr[j+1]){
            
                     //   temp=arr[j];
                       // arr[j]=arr[j+1];
                        //arr[j+1]=temp;
//selectionSort...
                      //  for(int i=0;i<n-1;i++){
                        //    int smallest =i;
                          //  for(int j=i+1;j<n;j++){
                            //    if(arr[smallest]>arr[j]){
                              //      smallest=j;
                                //}
                           // }
                            //temp=arr[smallest];
                            //arr[smallest]=arr[i];
                            //arr[i]=temp;
                      //  }

// insertionSort...  int arr[]={6,9,2,3,5,1};

                      for(int i=1;i<n;i++){
                        int current =arr[i];
                        int j =i-1;
                        while(j>=0 && arr[j]> current){
                            arr[j+1]=arr[j];
                            j--;
                        }
                        arr[j+1]=current;
                      }


                
    printArray(arr);
}
}
