import java.util.HashMap;
import java.util.Map;
public class SingleNumber136 
{
    public static void main(String[] args)
    {
        int[] num = {2,2,1};
        System.out.println(singleNumber(num));
    }

    public static int singleNumber(int[] num)
    {
        int sigValue = 0;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < num.length; i++)
        {
            map.put(num[i],map.getOrDefault(num[i],0)+1);

        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet())
        {
            if(entry.getValue() == 1)
            {
                sigValue =  entry.getKey();
            }
        }

        return sigValue;

    }
    
}
