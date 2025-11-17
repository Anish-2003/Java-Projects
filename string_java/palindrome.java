package cli.string_java;

public class palindrome {
    public static void main(String[] args) {
        String str = new String("abcdcba");
        int i=0,j=str.length()-1;
        boolean flag=true;

        while(i<j){
           if(str.charAt(i)!=str.charAt(j)){
            flag=false;
            break;
           }
           i++;
           j--;
        }
    if(flag==true) System.out.println("palindrome");
    else System.out.println("not palindrome");    
    }
    
    
}
