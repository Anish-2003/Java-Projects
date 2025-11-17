package cli.OOps;

import java.util.*;

class Student_01{
    String Name;
    int Roll;
    int Total=200;
    int m1,m2;

    Student_01(String n,int r){
        Name=n;
        Roll=r;
    }

    Student_01(int a,int b){
        m1=a;m2=b;
    }

    public String getName(){
        return Name;
    }

    public void setname(String n){
        Name=n;
    }

    public int getRoll(){
        return Roll;
    }

    public void setRoll(int r){
        Roll=r;
    }

     

   int calculate(){
    return m1+m2;
 
    }

   double percentage(){
        return (m1+m2)*100/Total;   
         }


    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int c,d;
       
        Student_01 S = new Student_01("Anish",45);
        System.out.println("enter the name with roll-no:");
        System.out.println(S.getName());
        System.out.println(S.getRoll());
       
       System.out.println("enter the marks of two sub :");
        c=sc.nextInt();
        d=sc.nextInt();
        Student_01 s=new Student_01(c,d);
        s.calculate();
       //s.percentage();
        System.out.println("total no is : " + s.calculate());
            System.out.println("percentage is : " + s.percentage() + "%");

        

    }
    
}

