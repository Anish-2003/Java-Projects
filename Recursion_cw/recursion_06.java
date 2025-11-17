package cli.Recursion_cw;

public class recursion_06 {
    public static String revstring(String str) {
        if(str.length()==1){
            return str;
      }
        char currentChar = str.charAt(0);
        String nextString = revstring(str.substring(1));
        return nextString + currentChar;

        
    }
    public static void main(String[] args) {
        String str="ajkn";
        String reversed = revstring(str);
        System.out.println(reversed);
        System.out.println(str.length());

    }
}
