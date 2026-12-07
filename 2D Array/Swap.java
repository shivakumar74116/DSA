public class Swap 
{
    public static void main(String[] args)
    {
        int[][] arr = {{3,1,9,5,6},
                        {7,3,2,6,7},
                        {4,8,7,6,7},
                        {2,6,9,7,8}};

        
        // int[][]result = getSwapArray(arr);
        // for(int row = 0; row < result.length; row++)
        // {
        //     for(int col = 0; col < result.length; col++)
        //     {
        //         System.out.print(result[row][col] + " ");
        //     }
        //     System.out.println();
        // }

        getSwapArray(arr);
    }

    // it is only for left to right ele shift and only 3*3
    /* 
    static int[][] getSwapArray(int[][]arr)
    {
        int[][]result = new int[arr.length][arr[0].length];
        for(int row = 0; row < arr.length; row++)
        {
            int first = arr[row][0];
            int sec = arr[row][arr[row].length-1];
            int temp = 0;

            temp = first;
            first = sec;
            sec = temp;

            for(int col = 0; col < arr[row].length; col++)
            {
                if(col == 0)
                {
                    result[row][col] = first;
                }

                else if(col == arr[row].length-1)
                {
                    result[row][col] = sec;
                }

                else
                {
                    result[row][col] = arr[row][col];
                }

            }
        }
        return result;
    }*/

    static void getSwapArray(int[][] arr)
{
    for(int row = 0; row < arr.length; row++)
    {
        int left = 0;
        int right = arr[row].length - 1;
        int temp = 0;

        while(left < right)
        {
            // swap
            temp = arr[row][left];
            arr[row][left] = arr[row][right];
            arr[row][right] = temp;

            left++;
            right--;
        }
    }

    // print array
    for(int row = 0; row < arr.length; row++)
    {
        for(int col = 0; col < arr[row].length; col++)
        {
            System.out.print(arr[row][col] + " ");
        }
        System.out.println();
    }
}
    
}
