package cli.OOps;

 class BankAccount {
      int AccountNo;
      double balance;
      String Name;

     public BankAccount(int AccountNo,String name,double balance){
        this.AccountNo=AccountNo;
        this.balance=balance;
        this.Name=name;
        
     }

     public void deposite(double amount){
        balance+=amount;
     }

     public void withdraw(double amount){
        if(balance>=amount){
            balance-=amount;
        }
        else{
            System.out.println("insufficient amount");
        }
     }

     public double getBalance(){
        return balance;
     }

     
    public static void main(String[] args) {
        
       
        
      BankAccount ba= new BankAccount(34568904,"anish kumar",6786);
      
         System.out.println("Name of account holder is: " + ba.Name);

         System.out.println("create a account no with balance:");


         System.out.println("account no is: " + ba.AccountNo);
         System.out.println("bank balance is:" + ba.balance );

         ba.deposite(1000);
         System.out.println("deposite amount into the bankbalance:" );
         System.out.println("new balance after deposite : " + ba.getBalance());

         
         System.out.println("withdraw 600$ from account :");
         ba.withdraw(600);
         System.out.println("after withdrawing balance is :" + ba.getBalance());
         
         
         
         
         
    }
    
    }

    
