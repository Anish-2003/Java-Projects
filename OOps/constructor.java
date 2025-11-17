package cli.OOps;

class MyEmployee {

    private String name;
    private int Id;

    public MyEmployee (String MyName ,int myId) {

        Id = myId;
        name =MyName;
    }

    public String getName() {
        return name;
    }


    public void setName(String n) {
        this.name = n;
    }



    public void setId(int i) {
        this.Id = i;
    }

    public int getId() {
        return Id;
            }
}

public class constructor {
    public static void main(String[] args) {
        MyEmployee Me = new MyEmployee("anish",45); 
        MyEmployee em = new MyEmployee("manish",95); 

    System.out.println(Me.getName()); 
System.out.println(Me.getId()); 
System.out.println();
System.out.println(em.getName()); 

System.out.println(em.getId());}
    
}

