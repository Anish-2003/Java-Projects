package cli.Recursion_cw;

public class fib_recursion {

    static int Fibonacci(int n){
        if(n==0){
            return 1;
        }
        if(n==1){
            return 1;
        }
        return Fibonacci(n-1)+Fibonacci(n-2);
    }
    public static void main(String[] args) {
        System.out.println(Fibonacci(5));
        
    }
    
}
