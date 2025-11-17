package cli.OOps;
import java.util.*;

class Complex_01{
    double real,imag;

    Complex_01(double r,double i){
        real=r;
        imag=i;
    }

    Complex_01 Add(Complex_01 ob1,Complex_01 ob2){
       // Complex_01 ob3=new Complex_01(0,0);
        Complex_01 ob4= new Complex_01(0,0);
       // ob3.real=(ob1.real+ob2.real);
       // ob3.imag=(ob1.imag+ob2.imag);
        ob4.real=(ob1.real-ob2.real);
        ob4.imag=(ob1.imag-ob2.imag);


       return ob4;
       
    }




    public static void main(String[] args) {
        double a,b,c,d;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter ist complex no:");
        a=sc.nextDouble();
        b=sc.nextDouble();
        Complex_01 ob1= new Complex_01(a,b);

        System.out.println("enter 2nd complex no:");
        c=sc.nextDouble();
        d=sc.nextDouble();
        Complex_01 ob2 = new Complex_01(c,d);
        Complex_01 R = new  Complex_01(a,b);
       R= R.Add(ob1,ob2);
        
        System.out.println("addition of two complex no is: " + R.real + " + " + R.imag + "i");
       // System.out.println("addition of two complex no is: " + R.real + " + " + R.imag + "i");
        

    }
    
}

