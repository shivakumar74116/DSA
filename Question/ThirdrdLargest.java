public class ThirdrdLargest 
{
    public static void main(String[] args)
    {
        int[] arr = {3,2,1,4};
        System.out.println(getThirdLargest(arr));
    }

    public static int getThirdLargest(int[] arr)
    {
        int firstLargest = Integer.MIN_VALUE;
        int secLargest = Integer.MIN_VALUE;
        int thirdLargest = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == firstLargest || arr[i] == secLargest || arr[i] == thirdLargest)
            {
                continue;
            }

            if(arr[i] > firstLargest )
            {
                thirdLargest = secLargest;
                secLargest = firstLargest;
                firstLargest = arr[i];
            }

            else if(arr[i] > secLargest)
            {
                thirdLargest = secLargest;
                secLargest = arr[i];
            }

            else if(arr[i] > thirdLargest)
            {
                thirdLargest = arr[i];
            }

        }
        
        if(thirdLargest == Integer.MIN_VALUE )
        {
            return firstLargest;
        }

        return thirdLargest;
    }

}
