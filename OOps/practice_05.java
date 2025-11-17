package cli.OOps;

class pen{
    String color;
    String type;

    public void write(){
        System.out.println("writing something");
        //System.out.println(color);
        //System.out.println(type);
    }
    public void printColor(){
        System.out.println(this.color);
    }
}

public class practice_05 {
    public static void main(String[] args) {
        pen pen1=new pen();
        pen1.color ="blue";
        pen1.type ="gel";

        pen pen2=new pen();
        pen2.color = "black";
        pen2.type = "ballpoint";


        pen1.printColor();
        pen2.printColor();
        }
    
}

