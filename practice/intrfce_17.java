package cli.practice;

interface A{
      void read();
}

interface B{
    void write();
}

interface C extends A,B{
    void run();
}

class Concreate{
    void method(){
        System.out.println("concrete method");
    }
}

class Derived extends Concreate implements C{
    public void read(){
        System.out.println("reading books");
    }

    public void write(){
        System.out.println("writing notes");
    }
    public void run(){
        System.out.println("run program");
    }
}

public class intrfce_17 {
    public static void takeA(A i1){
        i1.read();
    }

    public static void takeB(B i2){
        i2.write();
    }

    public static void takeC(C i3){
        i3.run();
    }
    public static void main(String[] args) {
        Derived ob = new Derived();
        takeA(ob);
        takeB(ob);
        takeC(ob);

        ob.method();        
    }
    
}
