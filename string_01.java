package cli;
import java.util.Scanner;

public class string_01 {
    public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the first string name:");
    String firstName = sc.next();

    System.out.println("enter the second string name :");
    String secondName = sc.next();

    String fullName = firstName + " " + secondName;
    for(int i=0;i<fullName.length();i++){
        System.out.println(fullName.charAt(i));
    }
    System.out.println(fullName);
    System.out.println(fullName.length());
    }
    
}
