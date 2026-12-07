public class Q2022_Convert1DTo2D 
{
    public static void main(String[] args)
    {
        int[] original = {1,2,3,4};
        int m = 2;
        int n = 2;
        int[][] result = get2DArray(original,m,n);
        for(int row = 0; row < result.length; row++)
        {
            for(int col = 0; col < result[row].length; col++)
            {
                System.out.print(result[row][col] + " ");
            }
            System.out.println();
        }
        
    }

    static int[][] get2DArray(int[]original, int m, int n)
    {
        if(original.length != m * n)
        { 
            return new int[0][0];
        }
        int[][] array = new int[m][n];

        int index = 0;
            for(int row = 0; row < m  ; row++)
            {
                for(int col = 0; col < n; col++)
                {
                    
                    array[row][col] = original[index];
                    index++;
                         
                }

            }
        
            return array;
    }
    
}
