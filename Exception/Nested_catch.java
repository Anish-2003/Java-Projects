package cli.Exception;
import java.util.*;

public class Nested_catch {
    public static void main(String[] args) {
        int marks[]=new int[3];
        marks[0]=4;
        marks[1]=56;
        marks[2]=6;
        try (Scanner sc = new Scanner(System.in)) {
            boolean flag=true;
            while(flag){
                System.out.println("enter the value of index:");
                int i=sc.nextInt();
                try{
                    System.out.println("welcome code");
                    try{
                        System.out.println(marks[i]);
                        flag=false;
                    }
                    catch(ArrayIndexOutOfBoundsException e){
                        System.out.println("does not exist");
                        System.out.println("exception in level 2");
                    }
                }
                catch (Exception e){
                    System.out.println("exception in level 1");
                }
            }
        }
        System.out.println("thanks");
    }
    
}
