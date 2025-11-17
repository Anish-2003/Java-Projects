package cli;
import java.util.Scanner;

public class function_oddSum {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number :");
        int num = sc.nextInt();
        printSum(num);

    }
    public static void printSum(int num) {
        int sum=0;
        for(int i=0;i<=num;i++){
            sum=sum+(2*i+1);
        }
        System.out.println(sum);
    }


}
