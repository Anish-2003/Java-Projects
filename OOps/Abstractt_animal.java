package cli.OOps;

abstract class animal{
    abstract void walk();
    animal(){
        System.out.println("create an animal ");
    }
   
}

class cow extends animal{

    cow(){
        System.out.println("create a cow");
    }

    void walk(){
        System.out.println("walk in four legs");
    }
}

class cock extends animal{
    cock(){
        System.out.println("create a cock");
    }
    void walk(){
        System.out.println("walk on 2 legs");
    }
}


public class Abstractt_animal {
    public static void main(String[] args) {
        
       // animal A = new animal();
        cow c = new cow();
        c.walk();
        
    }
    
}

