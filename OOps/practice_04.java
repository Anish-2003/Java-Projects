package cli.OOps;

class Square{
    int side;
    public int area(){
        return side*side;
    }

    public int parimeter(){
        return 4*side;
    }
}

public class practice_04 {
    public static void main(String[] args) {
        Square sq =new Square();
        sq.side =3;
        System.out.println(sq.area());
        System.out.println(sq.parimeter());
    }
    }
    


