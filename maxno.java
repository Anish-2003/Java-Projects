package cli;
import java.util.Scanner;

public class maxno {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter no 1:");
        int a=sc.nextInt();

        System.out.println("enter no 2:");
        int b=sc.nextInt();

        System.out.println("enter no 3:");
        int c=sc.nextInt();

        if(a>b && a>c)
        System.out.println(a + " is max");

        else if(b>c && b>a)
        System.out.println(b + "is max");

        else
        System.out.println(c + "is max");

    }

    
}
