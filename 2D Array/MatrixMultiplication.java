public class MatrixMultiplication 
{
    public static void main(String[] args)
    {
        int[][]A = {{3,5,9},{7,6,2},{4,8,1}};
        int [][]B = {{1,0,0},{0,1,0},{0,0,1}};

        int[][] result = getMatixMulti(A,B);
        for(int row = 0; row < result.length; row++)
        {
            for(int col = 0; col < result[row].length; col++)
            {
                System.out.print(result[row][col] + " ");
            }
            System.out.println();
        }
    }

    static int[][] getMatixMulti(int[][]A,int[][]B)
    {
        int[][]result = new int[A.length][B.length];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j <B[0].length; j++)
            {
                for(int k = 0; k <A[0].length; k++)
                {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return result;
    }
    
}
