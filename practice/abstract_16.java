package cli.practice;

abstract class shape{
    abstract double area();
    abstract void display();
}

class circle extends shape{
    double r;
    public circle(double r){
        this.r=r;
    }
    
    double area(){
        return Math.PI *r*r;
    }
    void display(){
        System.out.println(area());
    }
}

class rect extends shape{
    double l,b;
    public rect(double l,double b){
        this.l=l;
        this.b=b;
    }
    double area(){
        return l*b;
    }
    void display(){
        System.out.println(area());
    }
}

class tri extends shape{
    double B,h;
    public tri(double B ,double h){
        this.B=B;
        this.h=h;
    }
    double area(){
        return 0.5*B*h;
    }
    void display(){
        System.out.println(area());
    }
}

public class abstract_16 {
    public static void main(String[] args) {
        circle c = new circle(5);
        System.out.println("area of circle is:");
        c.display();

        rect r = new rect(5, 4);
        System.out.println("area of rectangle is:");
        r.display();

        tri t = new tri(10,8);
        System.out.println("area of triangle is:");
        t.display();
        
    }
    
}
