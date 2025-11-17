package cli.Recursion_cw;

public class recursion_03 {
    public static void printFact(int n,int fact) {
        if(n==0){
            System.out.println(fact);
            return;
        }
        fact*=n;
       
        printFact(n-1,fact);
    }
    public static void main(String[] args) {
        System.out.println("the fact of num is :");
        printFact(5,1);
        
    }
    
}
