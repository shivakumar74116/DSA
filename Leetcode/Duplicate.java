import java.util.*;
public class Duplicate
{
    public static void main(String[] args)
    {
        int[] nums = {1,2,3};
        System.out.println(isDuplicate(nums));
    }

    public static boolean isDuplicate(int[] nums)
    {
        HashSet<Integer> dupli = new HashSet<>();
        for(int new1 : nums)
        {
            dupli.add(new1);
        }

        if(dupli.size() == nums.length)
        {
            return false;
        }
        return true;
    }
}