package cli.units;

public class array_02 {
    public static void main(String[] args) {
        //int[] num ={34,78,32,90,18};
       // int marks=34;
        //for(int element:num){
            //if(marks==element)
               // System.out.println("the element is present in the array");
            
             int [] marks={45,78,65,90,87};
             int average=0;
             int sum=0;
             for(int element:marks){
                sum+=element;
                average=sum/marks.length;
             }
             {
                System.out.println("the average of marks : " + average);

            
        }

    }
}
    

