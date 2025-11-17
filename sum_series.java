package cli;

class sum_series{
    static double sum(int x,int n){
        double i,total=1.0,mult=x;
        System.out.print(" 1 ");
    
        for( i=1;i<=n;i++){
            total=total+mult;
            System.out.print(mult);
            System.out.print("  ");
            mult=mult*x;
        }

        System.out.println();
        return total;
    }



    public static void main(String[] args) {
        int x=2;
        int n=10;
        System.out.printf(" %.2f ", sum (x,n));
        
    }
    
}
