package cli.Recursion_cw;

public class recursion_07 {
    public static int first =-1;
    public static int last =-1;

    public static void getIndex(String str,char element,int index) {
        if(index==str.length()){
            return;
        }
        if(str.charAt(index)==element){
            if(first==-1){
                first=index;
            }
            else{
                last=index;
            }
        }
        getIndex(str,element,index+1);
        
    }

    public static void main(String[] args) {
        String str ="afgdscad";
        char element = 'a';
        getIndex(str,element,0);
        System.out.println("first occurence :" + first);
        System.out.println("last occurence :" + last);
    }
    
}
