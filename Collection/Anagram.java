import java.util.*;
public class Anagram 
{
    public static void main(String[] args)
    {
        String str1 = "gdshgdehsgfb";
        String str2 = "ekjfhwebhbbb";
        boolean anagram = isAnagram(str1,str2); 
        System.out.println(anagram);

    }

    public static  boolean isAnagram(String str1, String str2)
    {
        boolean result = true;
        HashMap<Character, Integer> str1Map = new HashMap<>();
        

        for(int i = 0; i < str1.length(); i++)
        {
            Character ch = str1.charAt(i);
            if(str1Map.containsKey(ch))
            {
                Integer count = str1Map.get(ch);
                count++;
                str1Map.put(ch, count);
            }
            else
            {
                str1Map.put(ch, 1);
            }
        }

        for(Character ch : str1Map.keySet())
        {
            System.out.println(ch + " "+ str1Map.get(ch));
        }

        for(int i = 0; i < str2.length(); i++)
        {
            Character ch = str2.charAt(i);
            if(!str1Map.containsKey(i))
            {
                result = false;
                break;
            }
            else
            {
                Integer count = str1Map.get(ch);
                count--;
                str1Map.put(ch, count);
            }
        }

        if(result == true)
        {
            //check if all the key have zero count

            for(Character ch : str1Map.keySet())
            {
                Integer count = str1Map.get(ch);
                if(count != 0)
                {
                    result = false;
                    break;
                }
            }
        }
        return result;
        

        
    }
    
}
