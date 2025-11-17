package cli.Recursion_cw;

public class recursion_02 {
    public static void printSum(int n,int sum) {
        if(n==0){
           System.out.println(sum);
            return;
        }
        sum+=n;
        printSum(n-1,sum);
    }
    public static void main(String[] args) {
       
        printSum(10,0);
        
    }
}
