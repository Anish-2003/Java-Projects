package cli.string_java;
import java.util.*;

public class toggle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string:");
        StringBuilder str = new StringBuilder(sc.nextLine());

        
        //problem is convert PHysiCS --> phYSIcs
        for(int i=0;i<str.length();i++){
            
          
            boolean flag=true;    //true -> capital
            char ch=str.charAt(i);  //A

            
            if(ch==' ') continue;
           
            int asci = (int)ch; // 65
            if(asci>=97) flag=false; //small
            if(flag==true){ //capital
                asci+=32;
                char dh=(char)asci;  //a
                str.setCharAt(i, dh);
            }
            else{
                asci-=32;
                char dh =(char)asci;
                str.setCharAt(i,dh);

            }
        }
        
        System.out.println(str);

    }

    
}
