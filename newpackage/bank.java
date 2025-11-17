package cli.newpackage;

//access modifiers{public,protected,private,default}

class Account{
    public String name;
    protected String email;
    private String password ;

    public String getPassword(){
        return this.password;
    }
//getters::
    public void setPassword(String pass){
        this.password = pass;
    }
   //setters::

}

public class bank {
    public static void main(String[] args) {
        Account a1 = new Account();
        a1.name = "apna college";
    a1.email = "hello@22";
    a1.setPassword("fhjsfkjs");
    System.out.println("the password is :" + a1.getPassword());
    System.out.println(a1.email);
    System.out.println(a1.name);
    }
    
}

