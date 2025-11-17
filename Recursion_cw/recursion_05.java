package cli.Recursion_cw;

public class recursion_05 {
    public static int printPow(int x,int n) {
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }
        int a=printPow(x,n-1);
        int b=x*a;
        return b;
    }
    public static void main(String[] args) {
        int x=2,n=7;
        //int output=printPow(x,n);
        System.out.println(printPow(x,n));
        
    }
    
}
