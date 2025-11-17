package cli.Recursion_cw;

public class recursion_09 {
    public static int printSum (int n) {
        if(n==0) {
        return 0;
        }

        return n+printSum(n-1);
    }
    public static void main(String[] args) {
        int c= printSum(10);
        System.out.println(c);
        
    }
    
}
