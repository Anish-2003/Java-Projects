package cli.OOps.A;

class myThr1 extends Thread{
    public myThr1(String name){
        super(name);
    }
    public void run(){
        int i=0;
        while(i<10){
            System.out.println("thank you " + this.getName());
            i++;
        }
    }
}


public class thread_priority {
    public static void main(String[] args) {
       myThr1 t1 = new myThr1("harry");
       myThr1 t2 = new myThr1("carry");
       myThr1 t3 = new myThr1("jarry");
       myThr1 t4 = new myThr1("marry");
       myThr1 t5 = new myThr1("darry(most important)");

       t5.setPriority(Thread.MAX_PRIORITY);
       t1.setPriority(Thread.MIN_PRIORITY);
       t2.setPriority(Thread.MIN_PRIORITY);
       t3.setPriority(Thread.MIN_PRIORITY);
       t4.setPriority(Thread.MIN_PRIORITY);
       t5.setPriority(Thread.MIN_PRIORITY);

       t1.start();
       t2.start();
       t3.start();
       t4.start();
       t5.start();


    }
    
}

