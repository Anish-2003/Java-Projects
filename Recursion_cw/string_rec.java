package cli.Recursion_cw;
import java.util.Scanner;

public class string_rec {

    public static String remove_Chr(String s,int idx){
        if(idx==s.length()) return " ";

        String smallAns=remove_Chr(s, idx+1);
        char currChar = s.charAt(idx);
        if(currChar!='a'){
            return currChar+smallAns;
        }
        else{
            return smallAns;
        }
        
    }

    public static String reverse(String s,int idx){
        if(idx==s.length()) return " ";

        String ans = reverse(s, idx+1);
        return ans+s.charAt(idx);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(remove_Chr(s, 0));
        System.out.println(reverse(s, 0));
    }
    
}
