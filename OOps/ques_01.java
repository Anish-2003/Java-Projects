package cli.OOps;
import java.util.Scanner;

class Triangle{

    int length,width,height;
    Triangle(){
        length=2;width=3;height=4; 
    }

   

    Triangle (int l,int w,int h){
        length=l;width=w;height=h;
    }

    int area(){
        return length*width*height;
    }

    int perimeter(){
        return length+width+height;
    }
}



public class ques_01 {
    public static void main(String[] args) {
        int a,b,c;
        Scanner sc=new Scanner(System.in);
        Triangle r = new Triangle();
        System.out.println("area of triangle is :" + r.area());
        System.out.println("perimeter of triangle is : " + r.perimeter());
       
        System.out.println("enter length,width,height of triangle : ");
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        Triangle T = new Triangle(a,b,c);
        System.out.println("area of triangle is :" + T.area());
        System.out.println("perimeter of triangle is : " + T.perimeter());

    }
    
}


