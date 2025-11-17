package cli;
import java.util.Scanner;

public class grater_function {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the first number: ");
        int a= sc.nextInt();

        System.out.println("enter the second number : ");
        int b= sc.nextInt();
        printGrater(a,b);

        
    }
    public static void printGrater(int a,int b) {
        if(a>b)
        System.out.println("the max no is : " + a);

        else
        System.out.println("the max no is :" + b);
    }
    
}
