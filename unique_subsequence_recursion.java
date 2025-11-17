package cli;
import java.util.HashSet;

public class unique_subsequence_recursion {
public static void printSubseq(String str,int index,String res ,HashSet<String>allSubseq) {
    if(index==str.length())
{
    if(allSubseq.contains(res)){
        return;
    }
    allSubseq.add(res);
    System.out.println(res);
    return;
}    

printSubseq(str,index+1,res+str.charAt(index),allSubseq);

printSubseq(str,index+1,res,allSubseq);

}
public static void main(String[] args) {
    String str1="abc";
String str2="abc";
HashSet<String>allSubseq = new HashSet<>();

printSubseq(str2,0,"",allSubseq);
}
    
}
