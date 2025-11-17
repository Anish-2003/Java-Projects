package cli.Recursion_cw;

public class sum_int {

     static int sum(int n){
     if(n>=0 && n<=9){
             return n;
         }
         return (sum(n/10) + n%10);
    }
    static int count(int c){
        if(c>=0 && c<=9){
            return 1;
        }
        int ans = count(c/10);
        return ans+1;
    }

    public static void main(String[] args) {
        System.out.println(sum(9986));
       System.out.println(count(1987));
    }
    
}
