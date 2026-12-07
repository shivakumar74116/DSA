public class SecLargest 
{
    public static void main(String[] args)
    {
        int[] arr = {10,10,10};
        System.out.println(getSecLargest(arr));
    }

    public static int getSecLargest(int[] arr)
    {

        if(arr == null)
        {
            return -1;
        }

        if(arr.length < 2)
        {
            return -1;
        }
        int secMax = Integer.MIN_VALUE;
        int firstMax = arr[0];
        
        for(int i = 1; i < arr.length; i++)
        {
            if(firstMax < arr[i])
            {
                secMax = firstMax;
                firstMax = arr[i];
            }

            if(secMax < arr[i] && arr[i] < firstMax)
            {
                secMax = arr[i];
            }

        }

        if(secMax == Integer.MIN_VALUE)
        {
            return -1;
        }
        return secMax;
    }
    
}
