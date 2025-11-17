package cli.Recursion_cw;

public class recursion_08 {
    public static void printMult (int n) {
for(int i=1;i<=10;i++) {
    System.out.format("%d x %d = %d\n" ,n,i,n*i);
}
    }
    public static void main(String[] args) {
        printMult(7);
        
    }
    
}
