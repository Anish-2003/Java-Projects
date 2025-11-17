package cli;
import java.util.Scanner;

class Time {
    int hour,min,sec;
    
    public Time(){
        hour=0;
        min=0;
        sec=0;
    }

    public Time(int h,int m,int s){
        hour=h;
        min=m;
        sec=s;
        
    }

    public void add(Time ob1,Time ob2){
        Time ob3= new Time();
        ob3.hour=ob1.hour+ob2.hour;
        ob3.min=ob1.min+ob2.min;
        ob3.sec=ob1.sec+ob2.sec;

        if(ob3.sec>=60)
        {
            if(ob3.min>=60)
            {
            ob3.min=(ob3.min%60)+1;
            ob3.hour=ob3.hour+1;
            ob3.sec=ob3.sec%60;
        }
        
        else
        {
            ob3.min=(ob3.min%60)+1;
            ob3.sec=ob3.sec%60;
        }
    }
            else
            {
                if(ob3.min>=60)
                {
            ob3.min=(ob3.min%60)+1;
            ob3.hour=ob3.hour+1;
            ob3.sec=ob3.sec%60;
                }
                else{
                    ob3.min=(ob3.min%60)+1;       
                    ob3.sec=ob3.sec%60;
                }
            }      
 System.out.println(" Hour :" + ob3.hour + " minute:" + ob3.min + " second:" + ob3.sec);

}

    public static void main(String args[]) 
    {
        
        Scanner in =new Scanner(System.in);
        System.out.println("enter the hour,min,sec for ist time:");
        int h1=in.nextInt();
        int m1=in.nextInt();
        int s1=in.nextInt();
        System.out.println("enter the hour,min,sec for ist time:");
        int h2=in.nextInt();
        int m2=in.nextInt();
        int s2=in.nextInt();
        
        Time A=new Time(h1,m1,s1);
        Time B = new Time(h2,m2,s2);
        A.add(A,B);
        
         
    }
    
}

