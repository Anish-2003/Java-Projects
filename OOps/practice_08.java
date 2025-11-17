package cli.OOps;

interface Animal{
    void walk();
}

class Horse implements Animal {
    public void walk(){
        System.out.println("Horse can walk on 4 legs");
    }
}

class Chicken implements Animal{
    public void walk(){
        System.out.println("chicken can walk on 2 legs");
    }
}



public class practice_08 {
    public static void main(String[] args) {
        Horse h1 = new Horse();
        Chicken c1=new Chicken();
        h1.walk();
        c1.walk();

    }
    
}

