package cli.OOps.A;

class thread1 extends Thread{
    @Override
    public void run(){
        int i=0;
        while(i<4){
            System.out.println("thread 1 is print");
            System.out.println("i m happy");
            i++;
        }
    }
}

class thread2 extends Thread{
    @Override
    public void run(){
        int i=0;
        while(i<4){
            System.out.println("thread 2 is print");
            System.out.println("i m sad! ");
            i++;
        }
    }
}

public class thread {
    public static void main(String[] args) {
        thread1 t1 = new thread1();
        thread2 t2 = new thread2();
        t1.start();
        t2.start();
        
    }
    
}

