package cli.OOps;

 class rectangle {

    private int length;
        private int breadth;
    
    public rectangle(int length,int breadth) {
        this.length=length;
        this.breadth = breadth;
    }

    public int getLength(){
        return length;
    }
    public int getBreadth(){
        return breadth;
    }

    public int Area(){
        return length*breadth;
    }
    
    public static void main(String[] args) {
rectangle re = new rectangle(5,4);
        System.out.println(  re.getLength()); 
        System.out.println( re.getBreadth()); 
        System.out.println(re.Area());
        
    }
    
}

