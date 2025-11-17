package cli.akb.assignment;

class A {
    static{
        System.out.println("execute static");
    }
    A(){
        System.out.println("constructor A");
    }
}

    class B extends A{
        static{
            System.out.println("execute child static");
        }
        B(){
            System.out.println("constructor B");
        }
    public static void main(String[] args) {   
        System.out.println("main method:");
    } 
    }
    
 

