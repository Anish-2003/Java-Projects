package cli.Array;

public class swap_array {

    static void swap(int a,int b){
        System.out.println("original values before swap:");
        System.out.println("a :" + a);
        System.out.println("b :" + b );

        a=a+b;b=a-b;a=a-b;

        System.out.println("after swap:");  
        System.out.println("a :" + a);
        System.out.println("b :" + b );
           }

           public static void main(String[] args) {
            int a=7;
            int b=9;
            swap(a, b);
           }
    
}
