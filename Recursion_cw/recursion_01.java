package cli.Recursion_cw;

public class recursion_01 {
    public static void printNum(int n) {
        //if(n==0)
       if(n==6)
       {
        return;
       }
       System.out.println(n);
        //printNum(n-1);
       printNum(n+1);
    }
    public static void main(String[] args) {
        int n=0;
        printNum(n+1);
        //printNum(n-1);
      

    }
}
