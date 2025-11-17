package cli.Recursion_cw;

public class recursion_pattrn {
    public static void printPattern(int n) {
        for(int i=0;i<n;i++){
            for(int j=0;j<i+1;j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printPattern(4);
    }
    
}
