public class UseForEach
{
    public static void main(String[] args)
    {
        int[][] arr = {{1,2,3},{4,5,6}};
        printEle(arr);
    }

    static void printEle(int[][]arr)
    {
        for(int[] row:arr)
        {
            for(int col : row)
            {
                System.out.print(col + " ");
            }
            System.out.println();

        }
    }
}