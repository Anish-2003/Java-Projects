package cli.OOps;

class t1 implements Runnable{
    @Override

    public void run(){
        int i=0;
        while(i<5){
            System.out.println("thresd 1");
            System.out.println("print th t1");
            i++;
        }
    }
}

class t2 implements Runnable{
    @Override

    public void run(){
        int x=0;
        while(x<5){
            System.out.println("thread2");
            System.out.println("print the t2");
            x++;
        }
    }
}

public class runnableThread {
    public static void main(String[] args) {
        t1 bullet1 = new t1();
        Thread gun1 = new Thread(bullet1);

        t2 bullet2 = new t2();
        Thread gun2 = new Thread(bullet2);

        gun1.start();
        gun2.start();
    }
}

