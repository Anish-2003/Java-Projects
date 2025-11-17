package cli.units;

public class array_01 {
    public static void main(String[] args) {
        // create an array contain 5 float no and calculate their sum.

        float [] marks = {45.4f,29.8f,78.9f,80.6f,64.2f};
    float sum =0;
for(float element: marks){
    sum=sum+element;

}   
System.out.println(sum);
System.out.println(marks.length);
 }
    
}
