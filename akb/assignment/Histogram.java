package cli.akb.assignment;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Histogram {
    public static void main(String[] args) throws IOException{
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("enter the string");
        String str = in.readLine();
        int l=str.length(),i,j,count=0;
        for( i=0;i<l;i++){
            count=1;
            boolean flag = false;
            for(j=0;j<i;j++){
                if(str.charAt(i)==str.charAt(j)){
                    flag=true;
                    break;
                }

            }
            if(flag)
            continue;
            for(j=i+1;j<l;j++){
                if(str.charAt(i)==str.charAt(j))
                count++;
            }
            System.out.println(str.charAt(i)+"Has Occured" + count + "Times");
        }
        
    }
}
