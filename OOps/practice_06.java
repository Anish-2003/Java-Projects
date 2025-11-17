package cli.OOps;

class Student{
    String name;
    int age;

    public void printInfo()
{
    System.out.println(this.name);
    System.out.println(this.age);
}
//Student(){
   // System.out.println("constructor called"); // non parameterized constructor
//}

Student(String name,int age)
{
    this.name = name;
    this.age = age;
}
}

public class practice_06 {
    public static void main(String[] args) {
        Student s1 = new Student("aman",22);
      //  s1.name = "anish";
       // s1.age = 22;

        s1.printInfo();

    }
    
}

