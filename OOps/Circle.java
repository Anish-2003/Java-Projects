package cli.OOps;

class Circle {
   public int radiuse;

    Circle(){
        System.out.println("non parametrized circle");
    }

    Circle(int r){
        System.out.println("parameterized circle:");
        this.radiuse=r;
    }

    public double area(){
        return Math.PI*this.radiuse*this.radiuse;
    }
}

class Cylinder extends Circle {
  public  int hight,radiuse;
    Cylinder(int r,int h){
       
        System.out.println("parameterized cylinder:");
        this.hight=h;
        this.radiuse=r;
    } 

    public double volume(){
        return Math.PI*this.radiuse*this.radiuse*this.hight;
    }



    public static void main(String[] args) {
        Circle c=new Circle(4);
        Cylinder cy = new Cylinder(4,5);
        System.out.println("area of circle: " + c.area());
        System.out.println("volume of cylinder: " + cy.volume());

        
    }
    
}

