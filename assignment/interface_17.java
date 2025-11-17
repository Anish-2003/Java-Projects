package cli.assignment;

interface A{
    void read();
}

interface B{
    void write();
}

interface C extends A,B{
    void run();
}

class concrete{
    public void concreteMethod(){
        System.out.println("method of concrete class");
    }
}

class Myclass extends concrete implements C{

    @Override
    public void read(){
        System.out.println("read satatement:");
    }

    @Override
    public void write(){
        System.out.println("write code");
    }

    @Override
    public void run(){
        System.out.println("run code");
    }
}




public class interface_17 {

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

        Myclass ob = new Myclass();
        takeA(ob);
        takeB(ob);
        takeC(ob);

        ob.concreteMethod();
        
    }
    
}
