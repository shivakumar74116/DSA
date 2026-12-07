public class PrintCol 
{
    public static void main(String[] args)
    {
        int[][]data = {{11,12,13,14,15},
                      {21,22,23,24,25},
                      {31,32,33,34,35},
                      {41,42,43,44,45},
                      {51,52,53,54,55}
                     };

        for(int col = 0; col < data[0].length; col++)
        {
            for(int row = 0; row < data.length; row++)
            {
                System.out.print(data[row][col] + " ");
            }
            System.out.println();
        }
    }
    
}
