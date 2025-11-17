package cli.OOps.A;

class cwh1 extends Thread{
    public void run(){
        try{
            for(int i=0;i<5;i++){
                System.out.println("child thread");
                Thread.sleep(4000);
            }
        }
        catch (InterruptedException e){
            System.out.println("child thread interrupt");
        }
        System.out.println("thread is running");
    }
}

public class interrupt_method {
    public static void main(String[] args) {
        cwh1 t=new cwh1();
        t.start();
        t.interrupt();
        System.out.println("main thread");
    }
    
}

