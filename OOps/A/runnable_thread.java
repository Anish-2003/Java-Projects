package cli.OOps.A;

class t1 implements Runnable{
    public void run(){
        int i=0;
        while(i<7){
            System.out.println("i am thread 1");
            i++;
        }
    }

}

class t2 implements Runnable{
    public void run(){
        int i=0;
        while(i<7){
            System.out.println(" i m thread 2");
            i++;
        }
    }
}


public class runnable_thread {
    public static void main(String[] args) {
        t1 bullet1 = new t1();
        Thread gun1=new Thread(bullet1);
        t2 bullet2 = new t2();

        
        Thread gun2=new Thread(bullet2);

        gun1.start();
        gun2.start();
    }
    
}

