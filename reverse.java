package cli;

public class reverse {
    public static void main(String[] args) {
        int num=1426526,reverse=0;
        while(num!=0){
            int digit = num %10;
            reverse= reverse*10 +digit;
            num/=10;

        }
        System.out.println("the reverse no is : " + reverse);
    }
    
}
