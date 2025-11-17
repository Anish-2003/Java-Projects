package cli.akb.assignment;

import java.util.*;

public class Deletestring {
    public static void delete(String str,int m){
        String temp="";
        for(int i=0;i<str.length();i++){
            if(i==m){
                temp+=str.substring(0, i);
                temp+=str.substring(i+1);
            }
        }
        System.out.println(temp);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a string:");
        String str = sc.nextLine();
        System.out.println("enter the position:");
        int m= sc.nextInt();
        delete(str, m);
    }
    
}
