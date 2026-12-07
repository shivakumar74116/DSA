public class SumOfRow 
{
    public static void main(String[] args)
    {
        int[][] arr = {{10,20,30},{40,50,60},{70,80,90}};
        int[] result = getSumOfRow(arr);
        int[] result2 = getSumOfCol(arr);

        for(int i = 0; i < result.length; i++)
        {
            System.out.println(result[i] + " ");
        }

        for(int i = 0; i < result2.length; i++)
        {
            System.out.println(result2[i] + " ");
        }
    }

    static int[] getSumOfRow(int[][] arr)
    {
        int[] result = new int[arr.length];
        int k = 0;

        for(int i = 0; i < arr.length; i++)
        {
            int sum = 0;
            for(int j = 0; j < arr[i].length; j++)
            {
                sum = sum + arr[i][j];
            }
            result[k] = sum;
            k++;
        }

        return result;
    }
    
    static int[] getSumOfCol(int[][] arr)
    {
        int[] result2 = new int[arr.length];
        int k = 0;

        for(int i = 0; i < arr.length; i++)
        {
            int sum = 0;
            for(int j = 0; j < arr[i].length; j++)
            {
                sum = sum + arr[j][i];
            }
            result2[k] = sum;
            k++;
        }

        return result2;
    }
}
