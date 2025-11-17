package cli.OOps;

class Ekclass {
    int a;
    public int getA(){
        return a;
    }

    Ekclass(int a){
        this.a=a;
    }

}

class Twoclass extends Ekclass {
    Twoclass(int c){
        super(c);
        
        System.out.println("i m a constructor");
    }
}

public class superKeyword {
    public static void main(String[] args) {
        Ekclass e = new Ekclass(5);
        Twoclass t = new Twoclass(34);
        System.out.println(e.getA());
        System.out.println(t.getA());
        
    
}
    
}

