package cli.OOps;

import java.util.Scanner;

class Shape {
    double l1,l2,l3,area;

    public Shape(double r)
    {
        l1=r;
        area=(22/7)*r*r;
    }

    public Shape(double l,double w){
        l1=l;
        l2=w;
        area=l*w;
    }

    public Shape(double b,double h,double k){
        l1=b;
        l2=h;
        l3=k;
        double S =(l1+l2+l3)/2;
        area=Math.sqrt(S*(S-l1)*(S-l2)*(S-l3));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a,b,c;
 
        do{
            
            System.out.println("press 1:for circle\n press 2: for rectangle\n press 3: for triangle\n");
            System.out.println("enter your choice:");
            int choice= sc.nextInt();
            switch(choice)
            {
                case 1:
                System.out.println("enter the radiuse of circle: ");
                a=sc.nextDouble();
                Shape circle=new Shape(a);
                System.out.println("area of cirecle:" + circle.area);
                break;

                case 2:
                System.out.println("enter the length and breath of rectangle: ");
                a=sc.nextDouble();
                b=sc.nextDouble();
                Shape rectangle=new Shape(a,b);
                System.out.println("area of rectangle: " + rectangle.area);
                break;

                case 3:
                System.out.println("enter three sides of triangle:");
                a=sc.nextDouble();
                b=sc.nextDouble();
                c=sc.nextDouble();
                Shape triangle = new Shape(a,b,c);
                System.out.println("area of triangle is:" + triangle.area);
                break;
                default:
                System.exit(0);



            }
        }
        while(true);
    }
   

    }
    



