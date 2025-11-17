package cli.OOps;

class phone {
    void ShowTime(){
        System.out.println("it is 8 am");
    }

    void on(){
        System.out.println("phone is turning on");
    }
}

class smartphone extends phone{
    void music(){
        System.out.println("play music");
    }

    void on(){
        super.on();
        System.out.println("smartphone is turning on");
    }
}

public class MethodDispatch {
    public static void main(String[] args) {
        
        phone ph=new smartphone();
        // smartshphone sp = new smartphone();
       ph.on();
       ph.ShowTime();
    //    smartphone s = new smartphone();
    //    s.on();
    //    s.music();
       

    }
    
}

