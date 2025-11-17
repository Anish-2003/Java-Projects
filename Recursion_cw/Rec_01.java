package cli.Recursion_cw;
import java.util.Scanner;

public class Rec_01 {

    static void pDecreasing(int n){
        if(n==1){
            System.out.println(1);
            return;
        }
        System.out.println(n);
        pDecreasing(n-1);
    }

    static void printIncreasing(int n){
        // base case:
       if(n==1){
        System.out.println(1);
        return;
       }
        printIncreasing(n-1);
       System.out.println(n);
    }
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.println("enter the number:");
     int n = sc.nextInt();
     printIncreasing(n);
     System.out.println();
     pDecreasing(n);
        
    }
    
}
