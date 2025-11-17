package cli.units;
public class array_03 {
    public static void main(String[] args) {
        double [] num={34.8,89.7,67.0,10.7,35.4,56.3};
        
        double largest= num[0];

        for(double element: num){
            if(largest < element)
               largest= element;
        }
        System.out.format("the largest no is = %.2f",largest);
    }
    
}
