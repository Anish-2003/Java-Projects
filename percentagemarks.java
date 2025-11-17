package cli;


import java.util.Scanner;

class Subject{
    int max=100;
    int obtd;
}
public class percentagemarks {
    public static void main(String[] args) {
        Subject s1=new Subject();
        System.out.println("enter maths marks:");
        Scanner sc =new Scanner(System.in);
        s1.obtd=sc.nextInt();
        Subject s2=new Subject();
        System.out.println("enter science marks:");
        s2.obtd=sc.nextInt();
        Subject s3=new Subject();
        System.out.println("enter hindi marks:");
        s3.obtd=sc.nextInt();
        int tobtd=(s1.obtd)+(s2.obtd)+(s3.obtd);
        int per=(tobtd*100/300);
        System.out.println("percentage obtained:");
        System.out.println(per);

        
    }
    
}
