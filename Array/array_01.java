package cli.Array;

class ArrExample{

    void demoArray(){
        int[] age = new int[4];
        float[] weight = new float[3];
        String[] name = new String[3];

        age[0]=5;age[1]=8;age[2]=19;
        weight[0]=23.7f;
        weight[1]=56.9f;
        weight[2]=34.9f;

        name[0]="anish";name[1]="manish";name[2]="tanish";

        System.out.println("name " + " age " + " weight ");
        System.out.println(name[0] + "  " + age[0] + "  " + weight[0]);
        System.out.println(name[1] + "  " + age[1] + "  " + weight[1]);
        System.out.println(name[2] + "  " + age[2] + "  " + weight[2]);
    }
}

public class array_01 {
    public static void main(String[] args) {
        ArrExample ob1 = new ArrExample();
        ob1.demoArray();
    }
    
}
