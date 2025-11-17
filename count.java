package cli;

public class count {
    public static void main(String[] args) {
        int num=5647,count=0;
        while(num!=0){
            num/=10;
            ++count;

        }
       System.out.println("no of digits :" + count);
    }
    
}
