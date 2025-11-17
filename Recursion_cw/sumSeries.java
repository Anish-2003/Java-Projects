package cli.Recursion_cw;

public class sumSeries {

    static int seriesSum(int n){
        if(n==0){
            return 0;
        }
        if(n%2==0){
            return seriesSum(n-1)-n;
        }
        
            return seriesSum(n-1)+n;
        
    }
    public static void main(String[] args) {
        System.out.println(seriesSum(10));
        
    }
    
}
