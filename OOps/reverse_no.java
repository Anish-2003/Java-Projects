package cli.OOps;

import java.util.Scanner;



public class reverse_no {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no:");
        int n = sc.nextInt();
        int reverse=0;
        

        while(n!=0){
            int remainder=n%10;
            reverse=reverse*10+remainder;
            n/=10;
        }
        System.out.println(reverse);
       
        
    }
    

    
}

