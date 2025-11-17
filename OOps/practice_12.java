package cli.OOps;

interface TvRemote{

    void Tvstart();
    void Tvoff();

    

}

class smartTvremote implements TvRemote{

   public void Tvstart(){
        System.out.println("start the tv");
    }

  public  void Tvoff(){
        System.out.println("of the tv");
    }

   public  void run(){
    System.out.println("extend the channel");
   }
}

public class practice_12 {
    public static void main(String[] args) {
        smartTvremote T = new smartTvremote();
        T.Tvstart();
        T.Tvoff();
        T.run();
    }
    
}

