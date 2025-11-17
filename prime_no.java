package cli;

public class prime_no {
    public static void main(String[] args) {
        int num=37,i=2;
        boolean flag=false;
        while(i<=num/2){
            if(num % 2==0){
                flag=true;
                break;
            }
            ++i;
        }
        if(!flag)
        System.out.println(num + " is a prime no");
        else
        System.out.println(num + " is not a prime  no");
    }
    
}
