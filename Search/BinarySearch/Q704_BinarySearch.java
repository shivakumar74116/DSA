public class Q704_BinarySearch 
{
    public static void main(String[] args)
    {
        int[] nums = {-1,0,3,5,9,12};
        int target = 2;
        System.out.println(getIndexOfTarget(nums,target));
    }

    static int getIndexOfTarget(int[] nums, int target)
    {
        int left = 0;
        int right = nums.length-1;
        int mid = 0;
        while(left <= right)
        {
            mid = left+(right - left)/2;

            if(nums[mid] == target)
            {
                return mid;
            }

            if(nums[mid] > target)
            {
                right = mid - 1;
            }

            if(nums[mid] < target)
            {
                left = mid + 1;
            }
        }
        return -1;


    }
    
}
