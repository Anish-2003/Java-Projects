package cli.Recursion_cw;

public class recursion_fib {

    public static int printFib (int n) {
        if(n==1){
            return 0;
        }
        else if(n==2) {
            return 1;
        }
        else {
            return printFib(n-1) + printFib(n-2);
        }
    }
    public static void main(String[] args) {
        int result=printFib(4);
        System.out.println(result);
        
    }
    
}
