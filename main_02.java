package cli;

public class main_02 {
    public static void main(String[] args) {
        int num=100;
        System.out.print("factors of " + num + " are: ");
        for(int i=1;i<=100;i++){
            if(num % i==0){
                
                System.out.print(i + " "  );
            }
        }
    }
    
}
