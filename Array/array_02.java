package cli.Array;

class Arrex{

    void demo2(){
        int arr[]={6,8,2,5};
        int x=5;
        int index=-1;
        for(int i=0;i<4;i++){
            if(arr[i]==x){
                index=i;
            }
            
        }
        System.out.println("index is " + index);
    }

    void demo1(){
        int arr[]={2,9,6};
        int max=0;
        for(int i=0;i<3;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("max no is " + max);

    }

    void demoArray(){
        int[] no = {1,5,3};
        int sum=0;
        for(int i=0;i<3;i++){

            sum=sum+no[i];
        }
            System.out.println("sum of array is:" + sum);

    }
}



public class array_02 {
    public static void main(String[] args) {
        Arrex ob1=new Arrex();
        ob1.demoArray();
        ob1.demo1();
        ob1.demo2();
        
    }
    
}
