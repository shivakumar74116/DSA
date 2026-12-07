public class MyBubbleSort 
{
    public static void main(String[] args)
    {
        int[] nums = {5, 7, 8, 9, 3, 1};

        int[] result = getSortedArray(nums);

        for(int i = 0; i < result.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }

    static int[] getSortedArray(int[] nums)
    {
       for(int i = 0; i < nums.length-1; i++)
       {
        for(int j = 0; j < nums.length - 1 - i; j++)
        {
            if(nums[j] > nums[j+1])
            {
                int temp = nums[j];
                nums[j] = nums[j+1];
                nums[j+1] = temp;
            }
        }
       }
       return nums;
    }
}