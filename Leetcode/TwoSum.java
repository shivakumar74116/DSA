//import java.util.Arrays;
import java.util.HashMap;
public class TwoSum 
{
    public static void main(String[] args)
    {
        int[] nums = {3,2,4};
        int target = 6;

        int[] result = twoSum(nums,target);
        for(int val : result)
        {
            System.out.println(val);
        }
    }

    public static int[] twoSum(int[]nums,int target)
    {
        //Not Work at all Places
        /** 
        Arrays.sort(nums);

        int start = 0;
        int last = nums.length-1;
        while(start < last)
        {
            int value = nums[start] + nums[last];
            if(value == target)
            {
                return new int[]{start,last};
            }
            
            if(value > target)
            {
                last--;
            }
            
            else
                start++;
        }
        return new int []{0,0};
        */

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++)
        {
            int campl = target - nums[i];
            if(map.containsKey(campl))
            {
                return new int[]{map.get(campl),i};
            }

            map.put(nums[i],i);
        }
        return new int[]{};

    }
    
}
