public class Edge 
{
    public static void main(String[] args)
    {
        int[][]A = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        printEdge(A);
    }

    static void printEdge(int[][]A)
    {
        for(int row = 0; row < A.length; row++)
        {
            for(int col = 0; col < A[0].length; col++)
            {
                if(row == col || (row == 0 || row == A.length-1))
                {
                    if(col == 0 || col == A.length-1)
                    {
                        System.out.print(A[row][col]);
                    }
                }
                System.out.print(" ");

            }
            System.out.println();
        }
    }
    
}
