package cli.OOps;

class Ab{
    public int a;
    public int anish(){
        return 4;
    }

    public void demo(){
        System.out.println("method of class A");
}
}
class B extends Ab{
    
    public void demo2(){
        System.out.println("method of 1 of class B");
    }
    @Override
    public void demo(){
        System.out.println("method of 2 of class B");
    }
}



public class overriding {
    public static void main(String[] args) {
        Ab a=new Ab();
        B b=new B();
        a.demo();
        b.demo();
    }
    
}

