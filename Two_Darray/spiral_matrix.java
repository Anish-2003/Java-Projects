package cli.Two_Darray;
import java.util.Scanner;

public class spiral_matrix {

    static void printMatrix(int[][] matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j]+ " ");
            }
            System.out.println();
        }
    }

    static void printSPIRAL(int matrix[][],int r,int c){
        int topRow=0,bottomRow=r-1,leftCol=0,rightCol=c-1;
        int TotalElements=0;

        while(TotalElements < r*c){
            for(int j=leftCol;j<=rightCol && TotalElements<r*c;j++){
                System.out.println(matrix[topRow][j] + " ");
                TotalElements++;
            }
            topRow++;

            for(int i=topRow;i<=bottomRow && TotalElements<r*c;i++){
                System.out.println(matrix[i][rightCol] + " ");
                TotalElements++;
            }
            rightCol--;

            for(int j=rightCol;j>=leftCol && TotalElements<r*c;j--){
                System.out.println(matrix[bottomRow][j]+ " ");
                TotalElements++;
            }
            bottomRow--;

            for(int i=bottomRow;i>=topRow && TotalElements<r*c;i--){
                System.out.println(matrix[i][leftCol] + " ");
                TotalElements++;
            }
            leftCol++;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter row & column:");
        int r = sc.nextInt();
        int c= sc.nextInt();
        int matrix[][]=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        System.out.println("input matrix");
        printMatrix(matrix);

        System.out.println("spiral order:");
        printSPIRAL(matrix, r, c);
        printMatrix(matrix);

        
    }
    
}
