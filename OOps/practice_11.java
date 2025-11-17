package cli.OOps;

abstract class telephone{

    abstract void lift();
    abstract void disconnect();
}

class smartTelephone extends telephone{
    void lift(){
        System.out.println("there are a lift");
    }

    void disconnect(){
        System.out.println("disconnect the phone");
    }

}

public class practice_11 {
    public static void main(String[] args) {
        telephone T = new smartTelephone();
        T.lift();
        T.disconnect();
    }
    
}

