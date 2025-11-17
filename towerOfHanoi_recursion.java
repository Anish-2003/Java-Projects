package cli;

public class towerOfHanoi_recursion {
    public static void towerOfHanoi(int n,String source,String helper,String dist) {
        if(n==1){
            System.out.println("transfer disk " + n + " from " + source + " to " + dist);
            return;
        }
        towerOfHanoi(n-1,source,dist,helper);

        System.out.println("transfer disk " + n + " from " + source + " to " + helper);

        towerOfHanoi(n-1,helper,source,dist);
    }
    public static void main(String[] args) {
        int n=3;
        towerOfHanoi(n,"A","B","C");
    }
    
}
