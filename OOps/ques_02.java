package cli.OOps;
import java.util.*;

class Average{

    double a,b,c;

    Average(double n1,double n2,double n3){
        a=n1;b=n2;c=n3;
    }

    double cal(){
        return (a+b+c)/3;
    }
}

public class ques_02 {
    public static void main(String[] args) {
        double a,b,c;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the thrree numbers : ");
        a=sc.nextDouble();
        b=sc.nextDouble();
        c=sc.nextDouble();
        Average A = new Average(a,b,c);
        System.out.println("avrage of three no is: " + A.cal());
    }
    
}

