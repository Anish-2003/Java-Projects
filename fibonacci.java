package cli;

public class fibonacci {
    public static void main(String[] args) {
        int num=10;
       int firstterm=0;
       int secondterm=1;
     

       for(int i=1;i<=num;++i){
        System.out.print(firstterm + ", ");
       

       int nextterm=firstterm+secondterm;
       firstterm=secondterm;
       secondterm=nextterm;
    }
}
    
}
