package cli;

public class swap {
    public static void main(String[] args) {
        int a=16;
        int b=18;
        int temp = a;
        a=b;
        b=temp;

        System.out.println("after swapping : ");
        System.out.println("first number is : " + a);
        System.out.println("second number is : " + b);

    }
}
