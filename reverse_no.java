
package cli;
public class reverse_no {

    public static void main(String[] args) {
        int number = 0,reverse=0;

        while(number!=0){
            int remainder=number%10;
            reverse=reverse*10+remainder;
            number/=10;
        }
        System.out.println("reverse of 4567 is:" + reverse);
    }
    
}
