public class RainWater 
{
    public static void main(String[] args)
    {
        int[] arr = {1,8,6,2,5,4,8,3,7};
        int n = 9;
        System.out.println(getMaximumWater(arr,n));
    }

    public static int getMaximumWater(int[] arr, int n)
    {
        int left = 0;
        int right = arr.length - 1;

        int maxWater = 0;
        
        while(left < right)
        {
            int min = Math.min(arr[left],arr[right]);
            int width = right - left;
            int water = min * width;

            if(water > maxWater)
            {
                maxWater = water;
            }

            if(arr[left] < arr[right])
            {
                left++;
            }
            else
            {
                right--;
            }
           
            
        }
        return maxWater;

    }
    
}
