public class MatrixAdd 
{
    public static void main(String[] args)
    {
        int[][] A = {{1,2,3},{4,5,6},{7,8,9}};
        int[][] B = {{1,0,0},{0,1,0},{0,0,1}};
        int[][] result = getSum(A,B);
        for(int i = 0; i < result.length; i++)
        {
            for(int j = 0; j < result[i].length; j++)
            {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();

        }
    }

    static int[][] getSum(int[][]A, int[][]B)
    {
        int[][] C = new int[3][3];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                C[i][j] = A[i][j] + B[i][j];
            
            }

        }
        return C;

        
    }
    
}
