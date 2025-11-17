package cli.OOps;
import java.util.*;

class Media{
    String title,publication;
    void read()
    {}
    void show()
    {}
    
}

class Book extends Media{
    int PageNo;
    Scanner sc = new Scanner(System.in);
    void read(){
        System.out.println("enter title:");
        title=sc.nextLine();
        System.out.println("enter publication:");
        publication=sc.nextLine();
        System.out.println("enter no of pages:");
        PageNo=sc.nextInt();
    }

    void show(){
        System.out.println("title - " + title + " publication - " + publication + " no of pages -" + PageNo);
    }
}

class Tape extends Media{
    int playtime;
    Scanner sc = new Scanner(System.in);
    void read(){
        System.out.println("enter title:");
        title=sc.nextLine();
        System.out.println("enter publication:");
        publication=sc.nextLine();
        System.out.println("enter playtime:");
        playtime=sc.nextInt();
    }

    void show(){
        System.out.println("title - " + title + ", publication -" + publication + ", playtime - " + playtime);

    }
}

public class BookShop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("press 1 for book \n press 2 for video tape \n press 0 to exit");
         int n=sc.nextInt();
         switch(n){
            case 1:
            Book ob1 = new Book();
            ob1.read();
            ob1.show();
            break;

            case 2:
            Tape ob2 = new Tape();
            ob2.read();
            ob2.show();
            break;

            case 0:
            System.exit(0);
            break;
            default:
            System.out.println("wrong option");
         }
        }
        
    }
    
}

