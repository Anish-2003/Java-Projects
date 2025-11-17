package cli.OOps;

import java.util.*;

class Circle_1{
double radiuse,circumefrence;



Circle_1(double r){
radiuse=r;
}

double circumefrence(){
    return (2*3.14*radiuse);
}
}

public class qurs_03 {
    public static void main(String[] args) {
        double r;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the radiuse :");
        r=sc.nextDouble();
        Circle_1 C =new Circle_1(r);
        System.out.println(C.circumefrence());
    }
    
}

