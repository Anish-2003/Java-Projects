package cli.OOps;



    class Employee{
        int salary;
        String name;

        public int getSalary(){
            return salary;

        }
        public  String getName(){
            return name;
        }
        public void setName(String n){
            name =n;
        }

    }
    public class practice_01 {
    public static void main(String[] args) {
        Employee em = new Employee();
        em.setName("Anish");
        em.salary =234;
        System.out.println(em.getSalary());
        System.out.println(em.getName());


    }
    
}

