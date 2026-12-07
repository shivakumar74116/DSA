public class PrintRowBYRowAndColByCol
{
    public static void main(String[] args)
    {
        int[][] arr = {{10,20,30},{40,50,60}};
        printRowByRow(arr);
        printColByCol(arr);
    }

    static void printRowByRow(int[][]arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[0].length; j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void printColByCol(int[][]arr)
    {
        for(int i = 0; i < arr[0 ].length; i++)
        {
            for(int j = 0; j < arr.length; j++)
            {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }

    }
    
}
