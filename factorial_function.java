package cli;
import java.util.Scanner;

public class factorial_function {
    public static void main(String[] args) {
       
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the number: ");
        int num=sc.nextInt();
        printFactorial(num);
        
  
    }

    public static void printFactorial(int num){
        
        int factorial=1;
        for(int i=num;i>=1;i--){
            factorial=factorial*i;
        }
        System.out.println(factorial);
        return;
        
    }
    
}
