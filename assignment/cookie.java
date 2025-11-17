package cli.assignment;

class Cookie{
    public static void main(String[] args) {
        if(args.length>3){
            System.out.println("invalid size of input");
        }
        else{
            int a,b;
            String s = args[0];
            String sv = " ",sv1=" ";
            try{
                a=Integer.parseInt(args[1]);
                b=Integer.parseInt(args[2]);
                sv=s.substring(a,a+b);
            }
            catch(NumberFormatException e){
                System.out.println("number taken should be a integer");
            }
            catch(StringIndexOutOfBoundsException e){
                System.out.println("size is larger than the input");
            }
            for(int i=0;i<sv.length();i++){
                sv1=sv.substring(i,i+1)+sv1;
            }
            System.out.println(sv + " is the substring of " + " whose reverse is "+sv1);
        }
    }
}
