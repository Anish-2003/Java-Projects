package cli.Two_Darray;
import java.util.*;

public class rotate_matrix {

    static void printMatrix(int[][] matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }  

static void transposeInplace(int[][] matrix,int r,int c){
    for(int i=0;i<c;i++){
        for(int j=i;j<r;j++){

            int temp=matrix[i][j];
            matrix[i][j]=matrix[j][i];
            matrix[j][i]=temp;
        }
    }
}

static void reverse(int [] arr){
    int i = 0;
    int j=arr.length - 1;

    while(i<j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        i++;
        j--;
    }

}

static void rotate(int matrix[][],int n){
    transposeInplace(matrix,n,n);
    for(int i=0;i<n;i++){
        reverse(matrix[i]);
    }
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of rows");
        int r=sc.nextInt();
        System.out.println("enter no of coulmns");
        int c= sc.nextInt();
        int[][] matrix=new int[r][c];
        System.out.println("enter elements:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                matrix[i][j]=sc.nextInt();
            }
        }

        System.out.println("input matrix:");
       // int[][] matrix = new int[c][r];
        printMatrix(matrix);

        rotate(matrix, r);

        System.out.println("rotation of matrix");
        printMatrix(matrix);
        
    }
}
