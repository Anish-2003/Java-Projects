package cli;

public class occurence_recursion {
    public static int first = -1;
    public static int last = -1;
    public static void getIndices(String str,char ele,int index) {
        if(index==str.length()){
            return;
        }
        if(str.charAt(index)==ele){
            if(first==-1){
                first=index;
            }
            else{
                last=index;
            }
        }
        getIndices(str,ele,index+1);
    }

    public static void main(String[] args) {
        String str = "wjabvhab";
        char ele = 'b';
        getIndices(str,ele,0);
        System.out.println("first occurence :" + first);
        System.out.println("second occurence :" + last);
    }
}
