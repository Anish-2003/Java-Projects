package cli.OOps;

abstract class Parent2{
    public Parent2(){
        System.out.println(" i m base constructor");
    }

    public void sayHallo(){
        System.out.println("hello");
    }
    abstract public void greet();
    abstract public void greet2();
}

class Child2 extends Parent2{

    @Override
    public void greet(){
        System.out.println("good morning");
    }
    @Override
    public void greet2(){
        System.out.println("good knight");
    }
}

abstract class child3 extends Parent2{
    public void the(){
        System.out.println("i m good");
    }
}

public class abstract_method{
    public static void main(String[] args) {
        
        Child2 c=new Child2();
        Parent2 p = new Child2();
        c.sayHallo();
    }
    
}

