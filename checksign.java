package cli;
import java.util.Scanner;

public class checksign {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("enter no :");
            int a=sc.nextInt();

            if(a>0)
System.out.println(a + " is positive");
else
System.out.println(a + "  is negative");
        }        
    }
    
}
