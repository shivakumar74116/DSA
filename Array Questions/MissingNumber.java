
public class MissingNumber 
{
    public static void main(String[] args)
    {
        int[] arr = {1,2, 3, 4, 5};
        int n = 6;

        System.out.println(getMissingNumber(arr, n));
    }

    public static int getMissingNumber(int[] arr, int n)
    {
        if(arr.length == 0)
        {
            return 1;
        }

        if(arr[0] != 1)
        {
            return 1;
        }

        for(int i = 0; i < arr.length-1; i++)
        {
            if(arr[i+1] != arr[i]+1)
            {
                return arr[i]+1;
            }
        }
        return n;


    }
}
