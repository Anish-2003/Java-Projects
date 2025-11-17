package cli.Recursion_cw;


public class GCD_recursion {

//iterative

    static int igcd(int n ,int x){
        while(n%x!=0){
            int rem = n%x;
            n=x;
            x=rem;
        }
        return x;
    }

    //recursive
    static int rgcd(int n,int x){
        if(x==0) return n;
        return rgcd(x, n%x);
    }
    public static void main(String[] args) {
        System.out.println(igcd(24, 16));
        System.out.println(rgcd(24, 16));
        
    }
    
}
