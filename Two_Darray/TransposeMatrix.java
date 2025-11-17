package cli.Two_Darray;
import java.util.*;

public class TransposeMatrix {

    static void printMATRIX(int matrix[][]){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j]+ " ");
            }
            System.out.println();
        }
    }

    static int[][] transposeMat(int matrix[][],int r,int c){
        int ans[][]=new int[c][r];

        for(int i=0;i<c;i++){
            for(int j=0;j<r;j++){
                ans[i][j]=matrix[j][i];
            }
        }
        return ans;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the row & coulmn of matrix:");
        int r=sc.nextInt();
        int c=sc.nextInt();
        int [][] matrix = new int[r][c];
       
        System.out.println("enter the values:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        System.out.println("input matrix");
        printMATRIX(matrix);

        System.out.println("transpose of matrix:");
        int[][] ans=transposeMat(matrix, r, c);
        printMATRIX(ans);
        
    }
    
}
