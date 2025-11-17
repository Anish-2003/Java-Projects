package cli.akb.assignment;
import java.util.*;

abstract class Shape{
    abstract double area();
    abstract void display();
}

class Circle_02 extends Shape{
    private double r;

  public Circle_02(double r){
        this.r=r;
    }
    @Override
    double area(){
        return Math.PI * r *r;
    }
    @Override
    void display(){
        System.out.println("Area of circle:" + area());
    }
}

class Rectangle extends Shape{
    private double l;
    private double b;

    public Rectangle(double l,double b){
        this.l=l;
        this.b=b;
    }

    double area(){
        return l*b;
    }
    void display(){
        System.out.println("area of rectangle: " +area());
    }
}

class Triangle extends Shape{
    private double B;
    private double h;

    public Triangle(double B,double h){
        this.B=B;
        this.h=h;
    }

    double area(){
        return 0.5*h*B;
    }

    void display(){
        System.out.println("area of triangle: " + area());
    }
}
public class abstract_16 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("enter radiuse of circle:");
            double a = sc.nextDouble();
            Circle_02 k = new Circle_02(a);
             k.display();

             System.out.println("enter length and breadth:");
             double l = sc.nextDouble();
             double b =sc.nextDouble();
             Rectangle r = new Rectangle(l,b);
             r.display();

             System.out.println("enter base and height:");
        }
        Triangle t = new Triangle(5,10);
         t.display();
        
    }
 
}
