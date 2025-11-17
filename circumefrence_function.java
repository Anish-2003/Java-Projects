package cli;
import java.util.Scanner;

public class circumefrence_function {
    public static void main(String[] args) {
        
    try (Scanner sc = new Scanner(System.in)) {
        System.out.println("enter the radiuse of circle: ");
        int radiuse = sc.nextInt();
        double result = Math.round(circumefrence(radiuse)*1000)/1000.0;
        System.out.println("circumefrence = " + result);
    }

    }
    public static double circumefrence(double radiuse) {
        double pi=3.14;
        double cir = 2*pi*radiuse;
        return cir;
    }
   
}
