package cli.OOps;

class calculate {

    public static int add(int ...arr) {
        int result = 0;
        for(int a : arr) {
            result = result +a;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(add(4,5,6));
        System.out.println(add(5,9,3,0));
        
    }
    
}

