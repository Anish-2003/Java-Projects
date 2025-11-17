package cli;
import java.util.Scanner;

public class sum_by_function {
    public static void main(String[] args) {
        int a,b,sum;
        Scanner sc=new Scanner(System.in);

        System.out.print("enter a:");
        a=sc.nextInt();

        System.out.print("enter b: ");
        b=sc.nextInt();
         sum = sum(a,b);

System.out.println("the sum of two no is : " + sum);
        
    }
    public static int  sum(int a,int b) {
        int sum =a *b;
        return sum; 
    }
    
}
