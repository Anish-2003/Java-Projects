package cli.string_java;


public class reverse_eachWord {
    public static void main(String[] args) {

        String str = "I AM AN EDUCATOR";
        String ans="";
        StringBuilder sb = new StringBuilder("");
        System.out.println(str.length());
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch!=' '){
                sb.append(ch);
            }
            else{
                sb.reverse();
                ans+=sb;
                ans+=" ";
                sb=new StringBuilder("");
            }
        }  
        
        sb.reverse();
        ans+=sb;
        System.out.println(ans);    
    }
    
    
}
