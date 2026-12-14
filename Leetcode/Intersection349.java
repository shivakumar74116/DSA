import java.util.*;
public class Intersection349 
{
    public static void main(String[] args)
    {
        int[] num1 = {1,2,2,1};
        int [] num2 = {2,2};

        int[] result = intersection(num1, num2);
        for(int i = 0; i < result.length; i++)
        {
            System.out.println(result[i]);
        }
    }

    public static int[] intersection(int[] num1, int[] num2)
    {
        
        HashSet<Integer> set = new HashSet<>();
        for(int new1 : num2)
        {
            set.add(new1);
        }

        HashSet<Integer> set2 = new HashSet<>();
        for(int new2 : num1)
        {
            set2.add(new2);
        }

        ArrayList<Integer> set3 = new ArrayList<Integer>();
        
        for(int new3 : set)
        {
            if(set2.contains(new3))
            {
                set3.add(new3);
            }
        }

        int [] result = new int[set3.size()];
        for(int i = 0; i < set3.size(); i++)
        {
            result[i] = set3.get(i);
        }

        return result;


    }
    
}
