public class MoveZero
{
    public static void main(String[] args)
    {
        int[] arr = {0,1,0,3,12};
        int[]result = removeZeroAtStart(arr);
        for(int i = 0; i < result.length; i++)
        {
            System.out.println(result[i]);
        }
    }

    static int[] removeZeroAtStart(int[] arr)
    {
        int[] result = new int[arr.length];
        int k = 0;

        for(int i = 0; i < arr.length; i++)
        { 
            if(arr[i] != 0)
            {
                result[k] = arr[i];
                k++;

            }
        }
        return result;

    }
}