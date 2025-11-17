package cli.units;

public class armstrong {
    public static void main(String[] args) {
        int number=153, original_no ,remainder, result=0;
        original_no=number;
        while(original_no!=0){
            remainder= original_no % 10;
            result+=remainder*remainder*remainder;
            original_no/=10;


        }
        if(result == number)
        System.out.println(number + " is a armstrong number");
        else
        System.out.println(number + " is not a armstrong no");
    }
    
}
