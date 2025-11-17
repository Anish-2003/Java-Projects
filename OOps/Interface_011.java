package cli.OOps;

interface  Phone{

    void call();
    void music();

    
}

class nokia implements Phone{
   
    public void call(){
        System.out.println("call logs in nokia");
    }

    public void music(){
        System.out.println("music not play");
    }
}

public class Interface_011 {
public static void main(String[] args) {
    nokia n=new nokia();
    n.call();
    n.music();
}
    
    
    
}

