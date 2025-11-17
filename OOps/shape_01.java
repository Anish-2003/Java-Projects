package cli.OOps;

abstract class shape_01 {

    abstract void area();
    
}

class circle_01 extends shape_01{
    void area(){
        System.out.println("area of circle pi*r*r");
    }
}

    class rectangle_01 extends shape_01{
        void area(){
            System.out.println("area is l*b");
        }
    
        public static void main(String[] args) {
            shape_01 s=new circle_01();
            s.area();
            shape_01 p=new rectangle_01();
            p.area();
        }
    }
    
    




