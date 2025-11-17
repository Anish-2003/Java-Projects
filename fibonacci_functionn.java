package cli;
import java.util.Scanner;

public class fibonacci_functionn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number : ");
        int n = sc.nextInt();
        printFibonacci(n);
      

    }
    public static void printFibonacci(int n) {
      int t1 =0 , t2=1;
     
      
      for(int i=0;i<n;i++){
        System.out.print(t1 + ", ");
       
      
       int nextTerm =t1+t2;
        t1=t2;
        t2=nextTerm;
      } 
        
    }
    
}
