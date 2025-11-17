package cli.Exception;
import java.util.*;

class MyException extends Exception{
    public String toString(){
        return "i am toString()";
    }
    @Override
    public String getMessage(){
          return "i am getMessage()";
    }
}

class MaxAge extends Exception{
    @Override
    public String toString() {
            return "age cannot be grater than 125";
    }
    @Override
    public String getMessage(){
        return "make sure value is correct";
        }
}

public class Exception_class {
    public static void main(String[] args) {
        int a;
        try (Scanner sc = new Scanner(System.in)) {
            a=sc.nextInt();
        }
        if(a<9){
            try{
            throw new ArithmeticException("this is an exception::");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            System.out.println(e.toString());
            e.printStackTrace();
            System.out.println("finished");
        }
        System.out.println("yes finished");
    }
} 
}
