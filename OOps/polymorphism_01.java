package cli.OOps;

interface camera{
    void takeSnap();
    void recordVideo();
    private void greet(){
        System.out.println("good morning");
    }

    default void record4kVideo(){
        greet();
        System.out.println("record in 4k...");
    }
}

interface myWIFI{
    String[] getNetworks();
}

class myCellphone{
    void callNo(int phNo){
        System.out.println("calling" + phNo);
    }
}

class mySmartph extends myCellphone implements myWIFI,camera{

    public void takeSnap(){
        System.out.println("took a snap..");
    }

    public void recordVideo(){
        System.out.println("take a video...");
    }

    public String[] getNetworks(){
        System.out.println("getting list of networks...");
        String[] networkList={"anish","harry"};
        return networkList;
    }


}
public class polymorphism_01 {
    public static void main(String[] args) {
        mySmartph sp = new mySmartph();
        sp.callNo(56879);
        sp.getNetworks();
        sp.recordVideo();


        camera c=new mySmartph();
        c.record4kVideo();
    }
    
}

