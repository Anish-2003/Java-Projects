package cli.newpackage;

import java.util.Scanner;

abstract class demo{
  public  abstract double area();
    public abstract double perimeter();

}

    class vrit extends demo{
        double r;

        public vrit(double radiuse){
            r=radiuse;
        }
        //@Override
        public double area(){
            return (3.14)*r*r;
        }
        //@Override
        public double perimeter(){
            return 2*(3.14)*r;
        }
    }

    class ayat extends demo{
         double l;
         double b;

        public ayat(double len,double wid){
            l=len;
            b=wid;
        }
       // @Override
        public double area(){
            return l*b;
        }
        //@Override
        public double perimeter(){
            return 2*(l+b);
        }
    }


public class to_dShape {
    public static void main(String[] args) {
        double a,k;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter radiuse of circle:");
        a=sc.nextDouble();
        demo c = new vrit(a);
        System.out.println(c.area());
        System.out.println(c.perimeter());

        System.out.println("enter len and breadth of rectangle:");

        a=sc.nextDouble();
        k=sc.nextDouble();
        demo r = new ayat(a,k);
        System.out.println(r.area());
        System.out.println(r.perimeter());
        
    }
    
}

