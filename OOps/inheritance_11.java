package cli.OOps;

class ACCOUNT{

     String Name;
     int AccNo;
     String AccType;
     double balance;
  
}

class Savn_Acct extends ACCOUNT {
double compound,A;

      double getBalance(){
        return balance;
     }

      void setBalance(double b){
        this.balance=b;
     }


    void deposite(double amount){
        balance+=amount;
 }

void CI(double r,double t,double balance){
    A=balance*(Math.pow((1+r/100), t));
    compound=A-balance;
    balance=A-compound;
}

    void withdraw(double amount){
        balance-=amount;
    }

     String getName(){
        return Name;
    }

     void setName(String n){
        this.Name=n;
    }

}

class Curr_Acct extends ACCOUNT{
    double balance;

     double getBalance(){
        return balance;
     }

      void setBalance(double b){
        this.balance=b;
     }

    void deposite(double amount){

        balance+=amount;
    }

    void withdraw(double amount){
        balance-=amount;
    }

    void maintainBalance(){
        if(balance<1000){
            balance-=100;
        }
    }
    
         String getNAME(){
            return Name;
        }

         void setNAME(String k){
            this.Name=k;
        }
   
}

public class inheritance_11 {
    public static void main(String[] args) {
   
        Savn_Acct sv = new Savn_Acct();
        
        
        sv.setName("anish");
        System.out.println("cust name is : " + sv.getName());

        sv.setBalance(1200);
        System.out.println("display balance :" + sv.getBalance());

        sv.deposite(100);
        System.out.println("after deposite 100 rs :" + sv.getBalance());

        sv.withdraw(200);
        System.out.println("after withdraw 200 rs :" + sv.getBalance());

        sv.CI(4,5,1100);
        System.out.println("total balance  is: " + sv.A);
        System.out.println("compound interest is :" + sv.compound);

        System.out.println();

        
        Curr_Acct cr = new Curr_Acct();
        
        cr.setNAME("aditya kumar");
        System.out.println("customer name is : " + cr.getNAME());

        cr.setBalance(1300);
        System.out.println("display balance :" + cr.getBalance());

        cr.deposite(200);
        System.out.println("after deposite 200 rs :" + cr.getBalance());

        cr.withdraw(600);
        System.out.println("after withdraw 600 rs :" + cr.getBalance());

        cr.maintainBalance();
        System.out.println(cr.getBalance());


        
    }
    
}

