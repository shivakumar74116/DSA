public class FindMax 
{
    public static void main(String[] args)
    {
        int[][]arr = {{2,4,6},{10,1,2},{5,5,7}};
        System.out.println(getMaxEle(arr));
    }

    static int getMaxEle(int[][] arr)
    {
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                if(max < arr[i][j])
                {
                    max = arr[i][j];
                }

            }
        }
        return max;
    }
    
}
