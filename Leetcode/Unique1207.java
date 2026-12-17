import java.util.*;
public class Unique1207 
{
    public static void main(String[] args)
    {
        int[] nums = {3,5,-2,-3,-6,-6};
        System.out.println(uniqueOccurrences(nums)); 
    }

    public static boolean uniqueOccurrences(int[] nums)
    {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++)
        {
            if(map.containsKey(nums[i]))
            {
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            }
            else
            {
                map.put(nums[i], 1);
            }
        }

        HashSet<Integer> set = new HashSet<>();

        for(int  count : map.values())
        {
            set.add(count);
        }

        if(map.size() == set.size())
        {
            return true;
        }

        return false;

       
    }
    
}
