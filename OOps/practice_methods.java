package cli.OOps;

public class practice_methods {

    static int logic(int x,int y) {
        int z;

        if(x>y){
            z= x+y;
        }
        else {
            z= (x+y)*5;
        }
        x=565;
        return z;
    }
    public static void main(String[] args) {

        int a=2;
        int b= 3;
        int c;

        c=logic(a,b);
       // System.out.println(a + " " + b);
        System.out.println(c);
        
    }
    
}

