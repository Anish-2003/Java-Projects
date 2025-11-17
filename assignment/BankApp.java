package cli.assignment;

class Account {
    String customerName;
    String accountNumber;
    String accountType;
    double balance;

    // Method to initialize account details
    public void setDetails(String customerName, String accountNumber, String accountType) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = 0.0;
    }


    // Method to accept deposit and update balance
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ". New balance: " + balance);
    }

    // Method to display balance
    public void displayBalance() {
        System.out.println("Account Number: " + accountNumber + ", Balance: " + balance);
    }

    // Placeholder methods for subclasses
    public void computeInterest() {}

    public void withdraw(double amount) {}

    public void checkMinBalance() {}

    public void imposePenalty() {}
}

class CurrAcct extends Account {
    static final double MIN_BALANCE = 1000;
    static final double SERVICE_CHARGE = 100;

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Insufficient funds.");
        }
        checkMinBalance();
    }

    @Override
    public void checkMinBalance() {
        if (balance < MIN_BALANCE) {
            imposePenalty();
        }
    }

    @Override
    public void imposePenalty() {
        balance -= SERVICE_CHARGE;
        System.out.println("Service charge imposed. New balance: " + balance);
    }
}

class SavnAcct extends Account {
    static final double INTEREST_RATE = 0.05; // 5% interest

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    @Override
    public void computeInterest() {
        double interest = balance * INTEREST_RATE;
        deposit(interest);
        System.out.println("Interest of " + interest + " added.");
    }
}

// Example usage
public class BankApp {
    /**
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("for current account::::");
        CurrAcct cA = new CurrAcct();
     cA.setDetails("John Doe", "CA12345", "Current Account");
      System.out.println("Customer Name:" + cA.customerName + " ,having AccNo:" + cA.accountNumber + " ,type:" + cA.accountType);
         cA.deposit(1200);
        cA.withdraw(300);

        System.out.println();


         System.out.println("for saving account::::::");
        SavnAcct sv = new SavnAcct();
        sv.setDetails("toni Doe", "SA54321", "Savings Account");
        System.out.println("Customer Name:" + cA.customerName + ",having AccNo:" + cA.accountNumber + ",type:" + cA.accountType);
        sv.deposit(1000);
        sv.computeInterest();
        sv.withdraw(500);
}
}