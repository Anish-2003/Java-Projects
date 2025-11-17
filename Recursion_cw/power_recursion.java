package cli.Recursion_cw;

public class power_recursion {

    static int power(int n ,int x){
        if(x==0){
            return 1;
        }
        if(n==0){
            return 0;
        }
        return power(n,x-1) * n;
    }
    public static void main(String[] args) {
        System.out.println(power(3, 05));
    }
    
}
