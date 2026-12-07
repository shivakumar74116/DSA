public class TCSQ2StartEnd 
{
    public static void main(String[] args)
    {
        int[] arr = {1, 2, 3, 2, 5, 6, 7};
        getMaxSumIndex(arr);

    }

    static void getMaxSumIndex(int[] arr)
    {
        int maxSum = arr[0];
        int currentSum = arr[0];

        int start = 0;
        int end = 0;
        int tempStart = 0;

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > arr[i-1])
            {
                currentSum += arr[i];
            }
            else
            {
                currentSum = arr[i];
                tempStart = i;
            }

            if(maxSum < currentSum)
            {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
        }

        System.out.println("Start:"+start);
        System.out.println("End:"+end);
        System.out.println("maxSum: "+maxSum);


    }
    
}
