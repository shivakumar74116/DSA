public class TCSQ2FindMaxSum 
{
    public static void main(String[] args)
    {
        int n = 7;
        int[]arr = {1, 2, 3, 2, 5, 6, 7};
        System.out.println(getMaxSum(arr,n));
    }

    static int getMaxSum(int[] arr, int n)
    {
        int maxSum = arr[0];
        int currentSum = arr[0];

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > arr[i-1])
            {
                currentSum += arr[i];
            }
            else
            {
                currentSum = arr[i];
            }

            if(maxSum < currentSum)
            {
                maxSum = currentSum;
            }
        }
        return maxSum;
    }
    
}
