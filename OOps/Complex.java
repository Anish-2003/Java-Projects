package cli.OOps;
 
import java.util.Scanner;

class Complex {

    double real,imaginary;

     Complex(double r,double i){
        real=r;
        imaginary=i;
    }

    void Multiply(Complex ob1,Complex ob2){
        Complex ob3=new Complex(0,0);
        ob3.real=(ob1.real*ob2.real)-(ob1.imaginary*ob2.imaginary);
        ob3.imaginary=(ob1.real*ob2.imaginary)+(ob1.imaginary*ob2.real);
    System.out.println("multiplication of two complex no is :" + ob3.real + "+" + ob3.imaginary + "i");
    }



    public static void main(String[] args) {
        double r1,r2,i1,i2;
        Scanner sc = new Scanner(System.in);

        System.out.println("enter first real and imag no:"); 
        r1=sc.nextDouble();
        i1=sc.nextDouble();
        Complex ob1=new Complex(r1,i1);

        System.out.println("enter second real and imag no:");
        r2=sc.nextDouble();
        i2=sc.nextDouble();
        Complex ob2=new Complex(r2,i2);

        ob1.Multiply(ob1,ob2);


        
    }
    
}

