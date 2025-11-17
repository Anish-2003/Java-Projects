package cli.Two_Darray;
import java.util.*;

public class arr_00 {
    static void printMatrix(int[][] matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    static void Transpose(int matrix[][],int r,int c){
        for(int i=0;i<c;i++){
            for(int j=i;j<r;j++){
                int temp = matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
    }
    static void Reverse(int[] arr){
       int i=0;
       int j=arr.length-1;
       while(i<j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        i++;
        j--;
       }
    }

    static void Rotate(int matrix[][],int n){
        Transpose(matrix, n, n);
        for(int i=0;i<n;i++){
            Reverse(matrix[i]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows and coulmn");
        int r = sc.nextInt();
        int c=sc.nextInt();
        int[][] matrix = new int[r][c];
        System.out.println("enter the values:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        System.out.println("input matrix");
        printMatrix(matrix);
         
        System.out.println("transpose of matrix is:");
        Transpose(matrix, c, r);
        printMatrix(matrix);

        System.out.println("rotate of matrix is:");
        Rotate(matrix, c);
        printMatrix(matrix);
        
    }
    
}
