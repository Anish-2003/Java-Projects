package cli;

public class sum_2D_array {
    public static void main(String[] args) {
        int [][] mat1={{3,7,8},
                            {3,9,6}};
        int [][] mat2= {{4,10,7},{0,12,3}};

        int [][] result = {{0,0,0},{0,0,0}};

        for(int i=0;i<mat1.length;i++){
            for(int j=0;j<mat1[i].length;j++){

                System.out.format(" setting value for i=%d and j=%d\n" ,i,j);
                result[i][j]=mat1[i][j]+mat2[i][j];
            }
            }

        for(int i=0;i<mat1.length;i++){
            for(int j=0;j<mat1[i].length;j++){
                System.out.print(result[i][j] + " ");
                result[i][j]=mat1[i][j]+mat2[i][j];
            }
            System.out.println("");
        }
    }
    
}
