public class Boundary 
{
    public static void main(String[] args)
    {
        int[][]A = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        getBoundaryEle(A);
    }
    
    static void getBoundaryEle(int[][]A)
    {
        for(int row = 0; row < A.length; row++)
        {
            for(int col = 0; col < A[row].length; col++)
            {
                if(row < A.length-1 && row > 0)
                {
                    if(col < A.length-1 && col > 0)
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
