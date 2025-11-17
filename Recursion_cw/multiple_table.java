package cli.Recursion_cw;

public class multiple_table {

    static void  mult(int n,int k){
        if(k==1){
           System.out.println(n);
            return ;
        }
       
       mult(n,k-1);
       System.out.println(n*k);
       
      
    }
    public static void main(String[] args) {

        mult(2, 05);
    }
    
}
