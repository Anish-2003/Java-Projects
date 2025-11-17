package cli.units;

public class Addmatrix {
    public static void main(String[] args) {
        int rows=2;
        int columns=3;

        int [][] IstMatrix={{2,4,7},{2,9,7}};
        int [][] secondMatrix ={{3,8,6},{1,9,4}};
int [][] sum = new int[rows][columns];
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                sum[i][j]=IstMatrix[i][j]+secondMatrix[i][j];

            }
        }
        System.out.println("the sum of matrices is :");
 for(int[] row : sum){
   for(int column : row){
        System.out.print(column + "  ");
    }
    System.out.println();
}
    }
    
}
