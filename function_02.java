package cli;
import java.util.Scanner;

public class function_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the age: ");
        int age = sc.nextInt();
        printAge(age);

    }
    public static void printAge(int age) {
        if(age>18)
        System.out.println(" eligible to vote:");
        else
        System.out.println("not eligible to vote");
    }
    
}
