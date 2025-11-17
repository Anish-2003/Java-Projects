package cli.units;
import java.util.Scanner;

public class average_function {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the first number: ");
        int a= sc.nextInt();

        System.out.println("enter the second number : ");
        int b= sc.nextInt();

        System.out.println("enter the third number : ");
        int c= sc.nextInt();
        printAverage(a,b,c);


    }
    public static int printAverage(int a, int b, int c) {
    
    int Average=(a+b+c)/3;
    System.out.println("the average of 3 no is : " + Average);
    return Average;

    }
}
