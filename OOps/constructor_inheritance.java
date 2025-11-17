package cli.OOps;

class base {
    base(){
        System.out.println("i m a constructor");
    }

    base(int x){
        System.out.println("constructor of value x :" + x);
    }

}

class derived extends base {
    derived(){
        System.out.println("i m a derived constructor");
    }
    
    derived(int x,int y){
        super(x);
        System.out.println("constructor of value y: " + y);
    }
}

class child extends derived{
    child(){
        System.out.println("i m a child constructor");
    }
    child(int x,int y,int z){
        super(x,y);
        System.out.println("child constructor of value z : " + z);
    }
}

public class constructor_inheritance {
    public static void main(String[] args) {
     
        
        child c= new child(13,45,89);
       derived d = new derived();
    }
    
}

