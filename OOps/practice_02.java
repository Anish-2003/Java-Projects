package cli.OOps;

class cellphone{
    public void ring(){
        System.out.println("Ringing...");
    }

    public void vibrate(){
        System.out.println("vVibrating");
    }
    public void callFriend(){
        System.out.println("CallFriend");
}
}

public class practice_02 {
    public static void main(String[] args) {
        
    
    cellphone asus = new cellphone();
    asus.callFriend();
    asus.vibrate();
    asus.ring();

}
}

