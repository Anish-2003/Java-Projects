package cli.Two_Darray;
import java.util.*;

public class mult_2D_array {

    static void printMatrix(int[][] matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void multiply(int a[][],int r1,int c1,int b[][],int r2,int c2){
        if(c1!=r2){
            System.out.println("wrong input");
            return;
        }
        int[][] mult=new int[r1][c2];

        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                for(int k=0;k<c1;k++){
                    mult[i][j]+=(a[i][k]*b[k][j]);
                }
            }
        }
        System.out.println("product of two matrix is:");
         printMatrix(mult);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the ist row and coulmn:");
        int r1=sc.nextInt();
        int c1=sc.nextInt();
        int[][] a = new int[r1][c1];
        System.out.println("enter the values:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("enter the 2nd row and coulmn:");
        int r2=sc.nextInt();
        int c2=sc.nextInt();
        int[][] b=new int[r2][c2];
        System.out.println("enter the values");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                b[i][j]=sc.nextInt();

            }   
     }
     System.out.println("matrix 1:");
     printMatrix(a);
     System.out.println("matrix2:");
     printMatrix(b);
     multiply(a, r1, c1, b, r2, c2);
        
    }
    
}
